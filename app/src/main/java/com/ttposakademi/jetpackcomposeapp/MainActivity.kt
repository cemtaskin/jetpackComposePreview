package com.ttposakademi.jetpackcomposeapp

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewDynamicColors
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import coil.size.Size
import com.ttposakademi.jetpackcomposeapp.ui.theme.JetPackComposeAPPTheme





class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            JetPackComposeAPPTheme {
                //ScreenUI()
                //TextEditExample()
                //TextStyleExample()
                //ImageSample()
                //ImageSwitch()
                ProfileScreen(activity = this, nameSurname = "Ali Duru", email = "aliduru@trakya.edu.tr", gender = "Male" )
            }
        }
    }
}

@Composable
fun getActivity(): Activity? {
    var context = LocalContext.current
    while (context is android.content.ContextWrapper) {
        if (context is Activity) {
            return context
        }
        context = context.baseContext
    }
    return null
}

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun ProfileScreen(activity: Activity,nameSurname: String,email: String,gender: String){
    val windowSizeClass = calculateWindowSizeClass(activity)

    when(windowSizeClass.widthSizeClass){
        WindowWidthSizeClass.Compact->{
            Compact(nameSurname,email, gender)}
        WindowWidthSizeClass.Expanded->{
            Expanded(nameSurname,email, gender)}
        WindowWidthSizeClass.Medium->{
            Medium(nameSurname,email, gender)}
    }
}



@Preview(showBackground = true)
@Composable
fun UserInfoPreview(){
    UserInfo(nameSurname = "Ali Duru", email = "aliduru@trakya.edu.tr", gender = "Male")
}


@Composable
fun Compact(nameSurname: String,email: String,gender: String){
    UserInfo(nameSurname = nameSurname, email = email, gender = gender)
}

@PreviewDynamicColors
@Preview(showBackground = true, device = Devices.DESKTOP)
@Composable
fun MediumPreview(){
    Medium(nameSurname = "Ali Duru", email = "aliduru@trakya.edu.tr", gender = "Male")
}

@Composable
fun UserInfo (nameSurname:String,email:String,gender:String){
    Column {
        Text(text ="Name Surname", fontWeight = FontWeight.Bold)
        Text(text =nameSurname )
        Spacer(modifier = Modifier.height(20.dp))
        Text(text ="E-Mail" , fontWeight = FontWeight.Bold)
        Text(text =email )
        Spacer(modifier = Modifier.height(20.dp))
        Text(text ="Gender" , fontWeight = FontWeight.Bold)
        Text(text =gender )

    }
}

@Preview(showBackground = true)
@Composable
fun userLabelPreview (){
    UserLabel(nameSurname = "Ali Duru")
}



@Composable
fun UserLabel (nameSurname : String){
    Box(modifier = Modifier
        .background(MaterialTheme.colorScheme.primary)
        .clip(RoundedCornerShape(40.dp))
        .width(60.dp)
        .height(60.dp),
        contentAlignment = Alignment.Center
    ){
        Text(text = nameSurname.first().toString(), fontSize = 50.sp)
    }
}



@Composable
fun Expanded(nameSurname: String,email: String,gender: String){
    Row {
        UserLabel(nameSurname = nameSurname)
        UserInfo(nameSurname =nameSurname , email =email , gender = gender)
    }
}

@Composable
fun Medium(nameSurname: String,email: String,gender: String){
    Column {
        UserLabel(nameSurname = nameSurname)
        UserInfo(nameSurname =nameSurname , email =email , gender = gender)
    }
}





@Composable
fun ImageSwitch (){
    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Image(
            modifier = Modifier
                .padding(20.dp)
                .clip(RoundedCornerShape(20.dp)),
            painter = painterResource(id = R.drawable.camera),
            contentDescription = null
        )
        val imageUrl = "https://i.neredekal.com/i/neredekal/75/690x404/605f6d99715f8325adf8dbf2"
        val model = ImageRequest.Builder(LocalContext.current)
            .data(imageUrl)
            .size(Size.ORIGINAL)
            .build()

        val imageState = rememberAsyncImagePainter(model = model).state

        Box(modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
        ){
            when(imageState){
                is AsyncImagePainter.State.Error -> {
                    Icon(
                        modifier = Modifier
                            .size(100.dp)
                            .align(Alignment.Center),
                        imageVector = Icons.Rounded.Clear, contentDescription =null)
                }
                is AsyncImagePainter.State.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(100.dp)
                            .align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                is AsyncImagePainter.State.Success -> {
                    Image(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .align(Alignment.Center),
                        painter = imageState.painter,
                        contentScale = ContentScale.FillWidth,
                        contentDescription = null
                    )
                }

                else -> {}
            }
        }


    }
}


@Composable
fun ImageSample (){

    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Image(
            modifier = Modifier
                .padding(20.dp)
                .clip(RoundedCornerShape(20.dp)),
            painter = painterResource(id = R.drawable.camera),
            contentDescription = null
        )

        val imageUrl = "https://i.neredekal.com/i/neredekal/75/690x404/605f6d99715f8325adf8dbf2"
        val model = ImageRequest.Builder(LocalContext.current)
            .data(imageUrl)
            .size(Size.ORIGINAL)
            .build()

        val imageState = rememberAsyncImagePainter(model = model).state
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
        ){
            if (imageState is AsyncImagePainter.State.Success){
                Image(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .align(Alignment.Center),
                    painter = imageState.painter,
                    contentScale = ContentScale.FillWidth,
                    contentDescription = null
                )
            }
            if (imageState is AsyncImagePainter.State.Error) {
                Icon(
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.Center),
                    imageVector = Icons.Rounded.Clear, contentDescription =null)
            }
            if (imageState is AsyncImagePainter.State.Loading) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.Center),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }





    }
}

@Composable
fun TextStyleExample(){
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
        Spacer(modifier = Modifier
            .height(200.dp)
        )



        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(
                    color=Color.Blue
                )){
                    append("Some text")
                }

                withStyle(SpanStyle(
                    color = Color.Red,
                    fontSize = 30.sp,
                    textDecoration = TextDecoration.Underline
                )){
                    append("is written")
                }
            },

        )

        
        
    }
}

@Composable
fun TextEditExample (){

    var textField by remember{
        mutableStateOf("")
    }

    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        BasicTextField(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50.dp))
                .padding(16.dp)
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(16.dp)
            ,
            maxLines = 1,
            value =textField ,
            singleLine = true,
            textStyle = TextStyle(
                color=MaterialTheme.colorScheme.background,
                fontSize = 18.sp
            ),
            decorationBox = {
                Row {
                    Icon(imageVector = Icons.Default.Search, contentDescription = null)
                    Box(modifier = Modifier.weight(1.0f)){
                        if (textField.length==0){
                            Text(text ="Search", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f) )
                        }
                        it()
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        modifier = Modifier
                            .clickable {
                                       textField=""
                            },
                        imageVector = Icons.Default.Clear, contentDescription = null)
                }

            },
            onValueChange =  {
            textField=it
        })
    }
    
}


@Composable
fun ScreenUI(){
    Column(modifier = Modifier.fillMaxSize(), 
        verticalArrangement = Arrangement.Center, 
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val textVisibilityState = remember{
            mutableStateOf(true)
        }
        val textValue = if (textVisibilityState.value) "Visible Text" else  "InVisible Text"
        Text(
            modifier = Modifier.
            alpha(if (textVisibilityState.value) 1.0f else 0.5f),
            text = textValue
        )

        Spacer(modifier = Modifier.height(50.dp))
        Button(onClick = {
            textVisibilityState.value=!textVisibilityState.value
        }) {
            Text(text = "Change Text Visibility")
        }
    }
}



@Composable
fun MyFirstComposable(){
    Column {
        Row (
            modifier =
            Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(MaterialTheme.colorScheme.primaryContainer)
                ,
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
           Button(
               modifier = Modifier
                   .align(alignment = Alignment.Bottom ),
               onClick = { /*TODO*/ },) {
               Text(text = "Hello World")
           }
            Button(
                modifier = Modifier
                    .align(alignment = Alignment.Top),
                onClick = { /*TODO*/ }) {
                Text(text = "Ali Duru")
            }

        }

        Column {
            Text(text = "Ali Duru")
            Text(text = "Hello World")
        }
    }
}

