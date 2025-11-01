package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.app.NotificationCompat$BigTextStyle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.orca.R$drawable.C01892;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import p000X.AbstractC32871au;
import p000X.AbstractC70603Me;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C1518078k;
import p000X.C1ZW;
import p000X.C3CR;
import p000X.C65852yY;
import p000X.C65972yl;
import p000X.DialogFragmentC65822yV;
import p000X.HandlerC33701cV;
import p000X.L7F;
import p000X.NQV;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class GoogleApiAvailability extends L7F {
    public static final Object A01 = new Object();
    public static final GoogleApiAvailability A00 = new GoogleApiAvailability();

    public static final AlertDialog A00(Context context, DialogInterface.OnCancelListener onCancelListener, NQV nqv, int i) {
        int i2;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : new AlertDialog.Builder(context);
        builder.setMessage(AbstractC70603Me.A01(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = context.getResources();
        if (i == 1) {
            i2 = 2132020301;
        } else if (i != 2) {
            i2 = 2132020298;
            if (i != 3) {
                i2 = R.string.ok;
            }
        } else {
            i2 = 2132020308;
        }
        String string = resources.getString(i2);
        if (string != null) {
            builder.setPositiveButton(string, nqv);
        }
        String strA02 = AbstractC70603Me.A02(context, i);
        if (strA02 != null) {
            builder.setTitle(strA02);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", AnonymousClass001.A1Z(i)), new IllegalArgumentException());
        return builder.create();
    }

    public static GoogleApiAvailability A01() {
        return A00;
    }

    public static final void A02(Activity activity, Dialog dialog, DialogInterface.OnCancelListener onCancelListener, String str) {
        try {
            if (activity instanceof FragmentActivity) {
                C0X0 c0x0BH4 = ((FragmentActivity) activity).BH4();
                C65972yl c65972yl = new C65972yl();
                C1ZW.A03(dialog, "Cannot display null dialog");
                dialog.setOnCancelListener(null);
                dialog.setOnDismissListener(null);
                c65972yl.A00 = dialog;
                c65972yl.A01 = onCancelListener;
                c65972yl.A0x(c0x0BH4, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC65822yV dialogFragmentC65822yV = new DialogFragmentC65822yV();
        C1ZW.A03(dialog, "Cannot display null dialog");
        dialog.setOnCancelListener(null);
        dialog.setOnDismissListener(null);
        dialogFragmentC65822yV.A00 = dialog;
        dialogFragmentC65822yV.A01 = onCancelListener;
        dialogFragmentC65822yV.show(fragmentManager, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(PendingIntent pendingIntent, final Context context, final GoogleApiAvailability googleApiAvailability, int i) throws Resources.NotFoundException {
        String strA01;
        int i2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            new HandlerC33701cV(context, googleApiAvailability) { // from class: X.37G
                public final Context A00;
                public final /* synthetic */ GoogleApiAvailability A01;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
                    this.A01 = googleApiAvailability;
                    this.A00 = context.getApplicationContext();
                }

                @Override // android.os.Handler
                public final void handleMessage(Message message) throws Resources.NotFoundException {
                    int i3 = message.what;
                    if (i3 != 1) {
                        Log.w("GoogleApiAvailability", AbstractC10760Rg.A0V("Don't know how to handle this message: ", i3));
                        return;
                    }
                    GoogleApiAvailability googleApiAvailability2 = this.A01;
                    Context context2 = this.A00;
                    int iA05 = googleApiAvailability2.A05(context2, 12451000);
                    boolean z = GooglePlayServicesUtil.A00;
                    if (iA05 == 1 || iA05 == 2 || iA05 == 3 || iA05 == 9) {
                        Intent intentA06 = googleApiAvailability2.A06(context2, "n", iA05);
                        GoogleApiAvailability.A03(intentA06 == null ? null : PendingIntent.getActivity(context2, 0, intentA06, 201326592), context2, googleApiAvailability2, iA05);
                    }
                }
            }.sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strA03 = i == 6 ? AbstractC70603Me.A03(context, "common_google_play_services_resolution_required_title") : AbstractC70603Me.A02(context, i);
        if (strA03 == null) {
            strA03 = context.getResources().getString(2132020305);
        }
        if (i == 6 || i == 19) {
            String strA00 = AbstractC70603Me.A00(context);
            Resources resources = context.getResources();
            String strA032 = AbstractC70603Me.A03(context, "common_google_play_services_resolution_required_text");
            if (strA032 == null) {
                strA032 = resources.getString(2132020306);
            }
            strA01 = String.format(resources.getConfiguration().locale, strA032, strA00);
        } else {
            strA01 = AbstractC70603Me.A01(context, i);
        }
        Resources resources2 = context.getResources();
        Object systemService = context.getSystemService("notification");
        C1ZW.A02(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C1518078k c1518078k = new C1518078k(context, (String) null);
        c1518078k.A0e = true;
        c1518078k.A0M(true);
        c1518078k.A0K(strA03);
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
        notificationCompat$BigTextStyle.A0A(strA01);
        c1518078k.A0I(notificationCompat$BigTextStyle);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = AbstractC32871au.A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            AbstractC32871au.A00 = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            c1518078k.A08(((PackageItemInfo) context.getApplicationInfo()).icon);
            c1518078k.A03 = 2;
            if (AbstractC32871au.A00(context)) {
                c1518078k.A0C(pendingIntent, resources2.getString(2132020317), C01892.common_full_open_on_phone);
            } else {
                c1518078k.A0A(pendingIntent);
            }
        } else {
            c1518078k.A08(R.drawable.stat_sys_warning);
            c1518078k.A0L(resources2.getString(2132020305));
            c1518078k.A09(System.currentTimeMillis());
            c1518078k.A0A(pendingIntent);
            c1518078k.A0J(strA01);
        }
        synchronized (A01) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(2132020304);
        if (notificationChannel != null) {
            if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
            }
            c1518078k.A0S = "com.google.android.gms.availability";
            Notification notificationA06 = c1518078k.A06();
            if (i != 1 || i == 2 || i == 3) {
                GooglePlayServicesUtil.A02.set(false);
                i2 = 10436;
            } else {
                i2 = 39789;
            }
            notificationManager.notify(i2, notificationA06);
        }
        notificationChannel = new NotificationChannel("com.google.android.gms.availability", string, 4);
        notificationManager.createNotificationChannel(notificationChannel);
        c1518078k.A0S = "com.google.android.gms.availability";
        Notification notificationA062 = c1518078k.A06();
        if (i != 1) {
            GooglePlayServicesUtil.A02.set(false);
            i2 = 10436;
        }
        notificationManager.notify(i2, notificationA062);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003c, code lost:
    
        if (r5.getPackageManager().getApplicationInfo(com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, com.facebook.common.dextricks.Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED).enabled == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C65852yY A07(Context context, C3CR c3cr) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme(AnonymousClass000.A00(255));
        C65852yY c65852yY = new C65852yY();
        c65852yY.A01 = c3cr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(c65852yY, intentFilter, 2);
        } else {
            context.registerReceiver(c65852yY, intentFilter);
        }
        c65852yY.A00 = context;
        boolean z = GooglePlayServicesUtil.A00;
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (SignInWithGoogleFetchHelper.PROVIDER_PACKAGE.equals(it.next().getAppPackageName())) {
                        break;
                    }
                }
            }
            return c65852yY;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        c3cr.A00();
        c65852yY.A00();
        return null;
    }
}
