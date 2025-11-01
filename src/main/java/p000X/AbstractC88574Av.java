package p000X;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.facebook.orca.R;

/* renamed from: X.4Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88574Av extends AppWidgetProvider {
    public final C273418w A00 = C273518x.A00(16518);

    private final void A00(C39D c39d, C4SI c4si) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "meta_ai_widget_interaction");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c4si, "interaction_type");
            c62112rgA0A.A5q(A02(), "surface_type");
            c62112rgA0A.A5q(c39d, AbstractC50862Ofx.A00(7));
            c62112rgA0A.Beo();
        }
    }

    public abstract int A01();

    public abstract C39H A02();

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        C24750yX.A0G(context, 0);
        super.onDisabled(context);
        A00(C39D.TEXT, C4SI.WIDGET_REMOVED);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        C24750yX.A0G(context, 0);
        super.onEnabled(context);
        A00(C39D.TEXT, C4SI.WIDGET_ADDED);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        int i;
        String action;
        String str;
        int iA01 = C0DX.A01(747834655);
        if (C07950Cz.A03().A04(context, intent, this)) {
            super.onReceive(context, intent);
            Intent intent2 = new Intent(intent);
            intent2.setClassName("com.facebook.orca", "com.facebook.orca.auth.StartScreenActivity");
            if (intent != null && (action = intent.getAction()) != null) {
                int iHashCode = action.hashCode();
                String strA00 = C18M.A00(373);
                if (iHashCode != 203034729) {
                    if (iHashCode != 1352118113) {
                        if (iHashCode == 2001239414 && action.equals("com_facebook_messaging_appwidget_meta_ai_action_voice")) {
                            A00(C39D.VOICE, C4SI.WIDGET_TAPPED);
                            str = "voice";
                            intent2.putExtra(strA00, str);
                            if (context != null) {
                                AbstractC10200Or.A09(context, intent2);
                            }
                        }
                    } else if (action.equals("com_facebook_messaging_appwidget_meta_ai_action_camera")) {
                        A00(C39D.CAMERA, C4SI.WIDGET_TAPPED);
                        str = "camera";
                        intent2.putExtra(strA00, str);
                        if (context != null) {
                        }
                    }
                } else if (action.equals("com_facebook_messaging_appwidget_meta_ai_action_text")) {
                    A00(C39D.TEXT, C4SI.WIDGET_TAPPED);
                    str = "text";
                    intent2.putExtra(strA00, str);
                    if (context != null) {
                    }
                }
            }
            i = -1605355068;
        } else {
            i = 859047011;
        }
        C0DX.A0D(i, iA01, intent);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        C24750yX.A0I(context, appWidgetManager);
        C24750yX.A0G(iArr, 2);
        for (int i : iArr) {
            Class<?> cls = getClass();
            Intent intentA0E = C18N.A0E(context, cls);
            intentA0E.setAction("com_facebook_messaging_appwidget_meta_ai_action_text");
            C072409y c072409y = new C072409y();
            c072409y.A0C(intentA0E);
            PendingIntent pendingIntentA02 = c072409y.A02(context, 0, 201326592);
            Intent intentA0E2 = C18N.A0E(context, cls);
            intentA0E2.setAction("com_facebook_messaging_appwidget_meta_ai_action_camera");
            C072409y c072409y2 = new C072409y();
            c072409y2.A0C(intentA0E2);
            PendingIntent pendingIntentA022 = c072409y2.A02(context, 0, 201326592);
            Intent intentA0E3 = C18N.A0E(context, cls);
            intentA0E3.setAction("com_facebook_messaging_appwidget_meta_ai_action_voice");
            C072409y c072409y3 = new C072409y();
            c072409y3.A0C(intentA0E3);
            PendingIntent pendingIntentA023 = c072409y3.A02(context, 0, 201326592);
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), A01());
            remoteViews.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b0155, pendingIntentA02);
            remoteViews.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b03c7, pendingIntentA022);
            remoteViews.setOnClickPendingIntent(R.id._name_removed__res_0x7f0b187d, pendingIntentA023);
            appWidgetManager.updateAppWidget(i, remoteViews);
        }
    }
}
