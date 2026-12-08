import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.recetaypunto.AppNav
import com.example.recetaypunto.ui.theme.RecetaYPuntoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecetaYPuntoTheme {   // el nombre del tema de tu proyecto
                AppNav()
            }
        }
    }
}