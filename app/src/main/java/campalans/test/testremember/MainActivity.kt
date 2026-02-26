package campalans.test.testremember

import android.os.Bundle
import android.view.Display
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import campalans.test.testremember.ui.theme.TestRememberTheme
import com.notkamui.keval.Keval

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Calculadora()
            }
        }
    }

@Composable
fun Calculadora()
{
    var display by rememberSaveable { mutableStateOf(value = "") }
    Column {
        Text("$display")
        Row {
            Button(onClick = { display = display + "1" })
            {
                Text("1")
            }
            Button(onClick = { display = display + "2" })
            {
                Text("2")
            }
            Button(onClick = { display = display + "3" })
            {
                Text("3")
            }
            Button(onClick = { display = display + "+" })
            {
                Text("+")
            }
        }
        Row {
            Button(onClick = { display = display + "4" })
            {
                Text("4")
            }
            Button(onClick = { display = display + "5" })
            {
                Text("5")
            }
            Button(onClick = { display = display + "5" })
            {
                Text("6")
            }
            Button(onClick = { display = display + "-" })
            {
                Text("-")
            }
        }
        Row {
            Button(onClick = { display = display + "7" })
            {
                Text("7")
            }
            Button(onClick = { display = display + "8" })
            {
                Text("8")
            }
            Button(onClick = { display = display + "9" })
            {
                Text("9")
            }
            Button(onClick = { display = display + "*" })
            {
                Text("*")
            }
        }
        Row {
            Button(onClick = { display = (Keval.eval(display).toString()) })
            {
                Text("=")
            }
            Button(onClick = { display = display + "," })
            {
                Text(",")
            }
            Button(onClick = { display = display + "0" })
            {
                Text("0")
            }
            Button(onClick = { display = display + "/" })
            {
                Text("/")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TestRememberTheme {
        Calculadora()
    }
}