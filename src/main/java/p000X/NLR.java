package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NLR {
    public final int A00;
    public final Random A01 = new Random();
    public final C47339MgS A02;
    public final C0K4 A03;
    public final C0K4 A04;

    @NeverInline
    public NLR(C47339MgS c47339MgS, C0K4 c0k4, C0K4 c0k42, int i) {
        this.A04 = c0k4;
        this.A03 = c0k42;
        this.A02 = c47339MgS;
        this.A00 = i;
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 817890648;
            case 1:
                return 817902756;
            case 2:
                return 817890565;
            default:
                return 817898731;
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "Reclassification";
            case 1:
                return "Unwrap";
            case 2:
                return "EvaluatorError";
            default:
                return "FlowsToCheck";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OYT A02(Integer num) {
        NyG nyG;
        C24750yX.A0G(num, 0);
        int i = this.A00;
        if (i <= 0 || this.A01.nextInt(i) != 0) {
            return new NyH();
        }
        if (num.equals(C0RG.A01)) {
            C0K4 c0k4 = this.A03;
            C47339MgS c47339MgS = this.A02;
            C24750yX.A0J(c0k4, c47339MgS);
            NyF nyF = new NyF();
            nyF.A02 = c0k4;
            nyF.A00 = c47339MgS;
            nyF.A01 = ((LightweightQuickPerformanceLogger) c0k4.getValue()).markEventBuilder(A00(num), A01(num));
            nyG = nyF;
        } else {
            C0K4 c0k42 = this.A04;
            C47339MgS c47339MgS2 = this.A02;
            C24750yX.A0J(c0k42, c47339MgS2);
            NyG nyG2 = new NyG();
            nyG2.A02 = c0k42;
            nyG2.A00 = c47339MgS2;
            int iA00 = A00(num);
            nyG2.A01 = ((C0NX) c0k42.getValue()).ACl(A01(num), iA00);
            nyG = nyG2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nyG;
    }
}
