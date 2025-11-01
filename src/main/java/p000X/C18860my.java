package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* renamed from: X.0my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18860my extends AbstractC197749Un {
    public AnonymousClass109 A00 = (AnonymousClass109) C272118f.A01(298);
    public final InterfaceC12540aG A01 = (InterfaceC12540aG) C272118f.A01(16518);
    public final C0NH A02;
    public final C0V8 A03;
    public final C0V8 A04;

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) throws Exception {
        try {
            Intent intentA00 = A00(context, intent);
            if (intentA00 == null) {
                return false;
            }
            context.startActivity(intentA00);
            this.A00.A04(intentA00, context);
            return true;
        } catch (Exception e) {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(intent.getComponent());
            Log.w("DefaultIntentHandler", String.format("Exception while trying to start activity[%s] componentState[%s]. error[%s]", intent.getComponent().getClassName(), componentEnabledSetting != 0 ? componentEnabledSetting != 1 ? componentEnabledSetting != 2 ? componentEnabledSetting != 3 ? componentEnabledSetting != 4 ? "NA" : "DISABLED_UNTIL_USED" : "DISABLED_USER" : "DISABLED" : "ENABLED" : "DEFAULT", e.getMessage()));
            throw e;
        }
    }

    private Intent A00(Context context, Intent intent) {
        Intent intentA0B = this.A03.A0B(context, intent, null);
        if (intentA0B == null) {
            intentA0B = this.A04.A0B(context, intent, null);
            if (intentA0B == null) {
                return null;
            }
            C56332fO c56332fOA01 = A01(this.A01);
            if (C0JZ.A00(c56332fOA01)) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    arrayListA0t.add(stackTraceElement.toString());
                }
                c56332fOA01.A0C("callsite", "DefaultInternalIntentHandler");
                c56332fOA01.A0C("scheme", intent.getScheme());
                c56332fOA01.A0D("stack_traces", arrayListA0t);
                c56332fOA01.Beo();
                return intentA0B;
            }
        }
        return intentA0B;
    }

    public static final C18860my A02() {
        return new C18860my();
    }

    public C18860my() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A02 = c0nh;
        C070309c c070309cA00 = C070309c.A00(((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36592653211010089L));
        C83953vD c83953vD = new C83953vD(c0nh, "DefaultInternalIntentHandler");
        this.A04 = new C0FH(c070309cA00, c83953vD, C0RG.A01);
        this.A03 = new C070809h(c070309cA00, c83953vD);
    }

    public static C56332fO A01(InterfaceC12540aG interfaceC12540aG) {
        return C56332fO.A07(interfaceC12540aG);
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        Intent intentA00 = A00(activity, intent);
        if (intentA00 == null) {
            return false;
        }
        activity.startActivityForResult(intentA00, i);
        this.A00.A04(intentA00, activity);
        return true;
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        Context context = fragment.getContext();
        AnonymousClass066.A00(context);
        Intent intentA00 = A00(context, intent);
        if (intentA00 == null) {
            return false;
        }
        fragment.startActivityForResult(intentA00, i);
        this.A00.A04(intentA00, fragment.getContext());
        return true;
    }
}
