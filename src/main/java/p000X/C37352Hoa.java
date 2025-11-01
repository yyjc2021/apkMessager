package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.messenger.free.AutoMessengerNuxActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptinActivity;
import com.facebook.zero.messenger.semi.activity.ZeroMessengerNuxActivity;

/* renamed from: X.Hoa */
/* loaded from: classes8.dex */
public final class C37352Hoa extends C0RY {

    /* renamed from: $t */
    public final int f2210$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37352Hoa(Object obj, int i) {
        super(true);
        this.f2210$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0RY
    public void A02() {
        QuickPerformanceLogger quickPerformanceLogger;
        int i;
        int i2;
        ZeroMessengerNuxActivity zeroMessengerNuxActivity;
        switch (this.f2210$t) {
            case 0:
                B41 b41 = (B41) this.A00;
                FragmentActivity activity = b41.getActivity();
                if (activity != null) {
                    C26197CYd c26197CYd = b41.A01;
                    if (c26197CYd == null) {
                        C24750yX.A0O("viewData");
                        throw C0RU.createAndThrow();
                    }
                    c26197CYd.A00();
                    activity.finish();
                    return;
                }
                return;
            case 1:
                AutoMessengerNuxActivity autoMessengerNuxActivity = (AutoMessengerNuxActivity) this.A00;
                quickPerformanceLogger = autoMessengerNuxActivity.A05;
                i = autoMessengerNuxActivity.A07.get();
                i2 = 238951010;
                zeroMessengerNuxActivity = autoMessengerNuxActivity;
                break;
            case 2:
                ZeroMessengerOptinActivity zeroMessengerOptinActivity = (ZeroMessengerOptinActivity) this.A00;
                QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(zeroMessengerOptinActivity.A04);
                int i3 = zeroMessengerOptinActivity.A08.get();
                C24750yX.A0G(quickPerformanceLoggerA0C, 0);
                quickPerformanceLoggerA0C.markerEnd(238958692, i3, (short) 4);
                return;
            case 3:
                ZeroMessengerNuxActivity zeroMessengerNuxActivity2 = (ZeroMessengerNuxActivity) this.A00;
                quickPerformanceLogger = zeroMessengerNuxActivity2.A0E;
                i = zeroMessengerNuxActivity2.A0G.get();
                i2 = 238947887;
                zeroMessengerNuxActivity = zeroMessengerNuxActivity2;
                break;
            default:
                ((AbstractC37436Hqc) this.A00).A05();
                return;
        }
        C24750yX.A0G(quickPerformanceLogger, 0);
        quickPerformanceLogger.markerEnd(i2, i, (short) 4);
        zeroMessengerNuxActivity.finish();
    }
}
