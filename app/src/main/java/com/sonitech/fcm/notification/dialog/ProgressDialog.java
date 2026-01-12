package com.sonitech.fcm.notification.dialog;


import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.ProgressBar;

import com.sonitech.fcm.notification.R;

public class ProgressDialog extends Dialog {

    private static ProgressDialog dialog;
    Activity c;

    public static ProgressDialog createInstance(Activity context){
//        if(dialog==null){
            dialog = new ProgressDialog(context);
//        }
        return dialog;
    }

    public static ProgressDialog getInstance(Activity context){
        if(dialog==null){
            dialog = new ProgressDialog(context);
        }
        return dialog;
    }

    public ProgressDialog(Activity context) {
        super(context, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
        c=context;
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.custom_progress);
        View view = getWindow().getDecorView();

        //  ProgressBar progressBar = (ProgressBar)findViewById(R.id.progress);
  //      ProgressBar progressBar = view.findViewById(R.id.progress);
//        Sprite doubleBounce = new Wave();
//        progressBar.setIndeterminateDrawable(doubleBounce);

        setCancelable(false);
        setCanceledOnTouchOutside(false);
        view.setBackgroundResource(android.R.color.transparent);
    }

    public void showProgressDialog(){
        if(!c.isFinishing()&&!isShowing())
            show();
    }

    public void dismissProgressDialog(){
        if(isShowing()){
            cancel();
        }
        ProgressDialog.dialog=null;
    }

    public void setDialogCancellable(Boolean cancellable){
        this.setCancelable(cancellable);
    }
}
