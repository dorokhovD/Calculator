package com.dorox.calculator

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dorox.calculator.ui.theme.CalculatorTheme

@Composable
fun Calculator(
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {
    val state = viewModel.state.collectAsState()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(
                        topStart = 0.dp,
                        topEnd = 0.dp,
                        bottomStart = 40.dp,
                        bottomEnd = 40.dp
                    )
                )
                .weight(1f)
                .padding(bottom = 16.dp, end = 40.dp, start = 40.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End

        ) {


            when(val currentState = state.value) {
                is CalculatorState.Error -> {
                    Text(
                        text = currentState.expression,
                        lineHeight = 36.sp,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.error,

                        )
                    Text(
                        text = "",
                        lineHeight = 17.sp,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                }
                CalculatorState.Initial -> {}
                is CalculatorState.Input -> {
                    Text(
                        text = currentState.expression,
                        lineHeight = 36.sp,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,

                        )
                    Text(
                        text = currentState.result,
                        lineHeight = 17.sp,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                }
                is CalculatorState.Success -> {
                    Text(
                        text = currentState.result,
                        lineHeight = 36.sp,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,

                        )
                    Text(
                        text = "",
                        lineHeight = 17.sp,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                }
            }

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
                //.padding(start = 16.dp, 8.dp, 16.dp, 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
                Text(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            viewModel.processCommand(CalculatorCommand.Input(Symbol.SQRT))
                        },
                    textAlign = TextAlign.Center,
                    text = "√",
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 30.sp,
                )
                Text(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            viewModel.processCommand(CalculatorCommand.Input(Symbol.PI))
                        },
                    textAlign = TextAlign.Center,
                    text = "π",
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 30.sp,
                )
                Text(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            viewModel.processCommand(CalculatorCommand.Input(Symbol.POWER))
                        },
                    textAlign = TextAlign.Center,
                    text = "^",
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 30.sp,
                )
                Text(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            viewModel.processCommand(CalculatorCommand.Input(Symbol.FACTORIAL))
                        },
                    textAlign = TextAlign.Center,
                    text = "!",
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 30.sp,
                )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        Log.d("Calculator", "The 'AC' button is clicked")
                        viewModel.processCommand(CalculatorCommand.Clear)
                    }
                    .background(color = MaterialTheme.colorScheme.secondary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "AC",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.PARENTHESIS))
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "( )",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.PERCENT))
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "%",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIVIDE))
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "÷",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_7))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "7",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_8))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "8",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_9))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "9",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.MULTIPLY))
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Х",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_4))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "4",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_5))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "5",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_6))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "6",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.ADD))
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "+",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_1))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "1",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_2))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "2",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_3))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "3",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.SUBTRACT))
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "-",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_0))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(2f)
                    .aspectRatio(2f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "0",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Input(Symbol.DOT))
                    }
                    .background(color = MaterialTheme.colorScheme.primary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = ",",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable {
                        viewModel.processCommand(CalculatorCommand.Evaluate)
                    }
                    .background(color = MaterialTheme.colorScheme.tertiary)
                    .weight(1f)
                    .aspectRatio(1f), //устанавливает соотношение сторон элемента
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "=",
                    fontWeight = FontWeight.Normal,
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
        }
    }
}

@Preview
@Composable
fun CalculatorPreview() {
    CalculatorTheme {
        Calculator()
    }
}