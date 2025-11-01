package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.N2s */
/* loaded from: classes9.dex */
public final class C48400N2s {
    public static final C0Js A02;
    public C99424kh A00;
    public QuickPerformanceLogger A01;

    static {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        A02 = awakeTimeSinceBootClock;
    }

    public final Integer A00(int i, int i2) {
        int iA00;
        if (AbstractC44810L6p.A1T(this.A00, AbstractC99644l3.A05)) {
            iA00 = i2 == 0 ? ECG.A00() : i2;
            this.A01.markerStart(i, iA00, false);
        } else {
            iA00 = i2;
        }
        if (i2 == 0) {
            return Integer.valueOf(iA00);
        }
        return null;
    }

    public final void A01(Integer num, int i) {
        if (!AbstractC44810L6p.A1T(this.A00, AbstractC99644l3.A05) || num == null) {
            return;
        }
        this.A01.markerEnd(i, num.intValue(), (short) 2);
    }

    public final void A02(Integer num, String str, String str2, int i) {
        if (!AbstractC44810L6p.A1T(this.A00, AbstractC99644l3.A05) || num == null) {
            return;
        }
        this.A01.markerAnnotate(i, num.intValue(), str, str2);
    }
}
