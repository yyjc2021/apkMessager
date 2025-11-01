package com.facebook.sosource.bsod;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import p000X.AnonymousClass001;
import p000X.C072409y;
import p000X.C0DX;

/* loaded from: classes.dex */
public class BSODActivity extends Activity {
    public static void A00(Context context, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        Resources resources = context.getResources();
        Intent intent = new Intent(context, (Class<?>) BSODActivity.class);
        intent.addFlags(335544320);
        if (resources != null) {
            string = resources.getString(i4);
            String string4 = resources.getString(i3, string);
            intent.putExtra("com.facebook.sosource.bsod.application_name", string);
            intent.putExtra("com.facebook.sosource.bsod.bsod_cause_text", string4);
        } else {
            string = null;
        }
        Notification.Builder autoCancel = new Notification.Builder(context).setSmallIcon(C01892.sysnotif_message).setAutoCancel(true);
        if (resources != null) {
            string3 = resources.getString(i, string);
            string2 = resources.getString(i2, string);
            autoCancel.setContentText(string2);
        } else {
            string2 = "Unknown error. Please open for details.";
            autoCancel.setContentText("Unknown error. Please open for details.");
            string3 = "Application Error";
        }
        autoCancel.setContentTitle(string3);
        autoCancel.setTicker(string2);
        C072409y c072409y = new C072409y();
        c072409y.A0D(intent, context.getClassLoader());
        autoCancel.setContentIntent(c072409y.A01(context, 0, 134217728));
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        autoCancel.setChannelId("com.facebook.sosource.bsod");
        notificationManager.createNotificationChannel(new NotificationChannel("com.facebook.sosource.bsod", string, 4));
        notificationManager.notify(1, autoCancel.build());
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        RuntimeException runtimeExceptionA0T;
        int i;
        int iA00 = C0DX.A00(444714414);
        super.onCreate(bundle);
        Resources resources = getResources();
        Intent intent = getIntent();
        setContentView(C01932._name_removed__res_0x7f1e00dd);
        TextView textView = (TextView) findViewById(R.id._name_removed__res_0x7f0b0316);
        TextView textView2 = (TextView) findViewById(R.id._name_removed__res_0x7f0b0319);
        TextView textView3 = (TextView) findViewById(R.id._name_removed__res_0x7f0b0317);
        ImageView imageView = (ImageView) findViewById(R.id._name_removed__res_0x7f0b0318);
        String stringExtra = intent.getStringExtra("com.facebook.sosource.bsod.application_name");
        if (stringExtra != null) {
            String stringExtra2 = intent.getStringExtra("com.facebook.sosource.bsod.bsod_cause_text");
            if (stringExtra2 == null) {
                stringExtra2 = resources.getString(R.string._name_removed__res_0x7f14006e);
            }
            if (textView != null) {
                textView.setText(resources.getString(R.string._name_removed__res_0x7f14006e, stringExtra));
            }
            if (textView3 != null) {
                if (stringExtra2 != null) {
                    textView3.setText(Html.fromHtml(stringExtra2));
                    textView3.setMovementMethod(LinkMovementMethod.getInstance());
                } else {
                    runtimeExceptionA0T = AnonymousClass001.A0T("Missing description");
                    i = 927405545;
                }
            }
            int intExtra = intent.getIntExtra("com.facebook.sosource.bsod.bsod_msg_icon", 0);
            if (imageView != null && intExtra != 0) {
                imageView.setImageResource(intExtra);
                imageView.setVisibility(0);
            }
            String stringExtra3 = intent.getStringExtra("com.facebook.sosource.bsod.bsod_title_text");
            if (stringExtra3 != null && textView2 != null) {
                textView2.setText(stringExtra3);
                textView2.setVisibility(0);
            }
            C0DX.A07(-443158044, iA00);
            return;
        }
        runtimeExceptionA0T = AnonymousClass001.A0T("Missing app name");
        i = 1765954956;
        C0DX.A07(i, iA00);
        throw runtimeExceptionA0T;
    }

    @Override // android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(459820724);
        super.onStop();
        try {
            System.exit(10);
        } catch (Throwable unused) {
        }
        C0DX.A07(-1829284441, iA00);
    }
}
