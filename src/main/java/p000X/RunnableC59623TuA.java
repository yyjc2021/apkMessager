package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.analytics.CampaignTrackingReceiver;

/* renamed from: X.TuA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59623TuA implements Runnable {
    public static final String __redex_internal_original_name = "zzbe";
    public final /* synthetic */ C56685SRo A00;

    public RunnableC59623TuA(C56685SRo c56685SRo) {
        this.A00 = c56685SRo;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws PackageManager.NameNotFoundException {
        boolean zBooleanValue;
        ActivityInfo receiverInfo;
        C56685SRo c56685SRo = this.A00;
        c56685SRo.A0N();
        C58400TDc.A00();
        Context context = ((TVA) c56685SRo).A00.A00;
        if (!TRf.A00(context)) {
            TVA.A0F(c56685SRo, "AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.", 5);
        } else if (!TMD.A01(context)) {
            TVA.A0F(c56685SRo, "AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.", 6);
        }
        C1ZW.A02(context);
        Boolean bool = CampaignTrackingReceiver.A00;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, "com.google.android.gms.analytics.CampaignTrackingReceiver"), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (receiverInfo == null || !((ComponentInfo) receiverInfo).enabled) {
                zBooleanValue = false;
                CampaignTrackingReceiver.A00 = Boolean.valueOf(zBooleanValue);
            } else {
                boolean z = ((ComponentInfo) receiverInfo).exported;
                zBooleanValue = true;
                if (!z) {
                }
                CampaignTrackingReceiver.A00 = Boolean.valueOf(zBooleanValue);
            }
        }
        if (!zBooleanValue) {
            TVA.A0F(c56685SRo, "CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.", 5);
        }
        C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
        TRs.A01(c56678SRh);
        c56678SRh.A0O();
        if (C32851as.A00(((TVA) c56685SRo).A00.A00).A00.checkCallingOrSelfPermission(AnonymousClass000.A00(111)) != 0) {
            TVA.A0F(c56685SRo, "Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions", 6);
            c56685SRo.A0N();
            C58400TDc.A00();
            c56685SRo.A09 = true;
            c56685SRo.A01.A0O();
            c56685SRo.A0P();
        }
        if (C32851as.A00(((TVA) c56685SRo).A00.A00).A00.checkCallingOrSelfPermission(AnonymousClass000.A00(112)) != 0) {
            TVA.A0F(c56685SRo, "Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions", 6);
            c56685SRo.A0N();
            C58400TDc.A00();
            c56685SRo.A09 = true;
            c56685SRo.A01.A0O();
            c56685SRo.A0P();
        }
        if (TMD.A01(((TVA) c56685SRo).A00.A00)) {
            TVA.A0F(c56685SRo, "AnalyticsService registered in the app manifest and enabled", 2);
        } else {
            TVA.A0F(c56685SRo, "AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.", 5);
        }
        if (!c56685SRo.A09 && C56686SRp.A00(c56685SRo.A02) != 0) {
            C56685SRo.A04(c56685SRo);
        }
        c56685SRo.A0P();
    }
}
