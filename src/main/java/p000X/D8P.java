package p000X;

import android.text.format.DateUtils;

/* loaded from: classes6.dex */
public final class D8P {
    public static final C28061Ce A02 = AbstractC28041Cc.A0B.A06("fgf/");
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = AbstractC93734aB.A0d();

    public static final int A00(C28051Cd c28051Cd, C28051Cd c28051Cd2, D8P d8p, int i) {
        C0M4 c0m4 = d8p.A01.A00;
        if (C18N.A0R(c0m4).BRj(c28051Cd)) {
            int iAtr = C18N.A0R(c0m4).Atr(c28051Cd, i);
            if (C18N.A0R(c0m4).BRj(c28051Cd2)) {
                long jAxM = C18N.A0R(c0m4).AxM(c28051Cd2, 0L);
                if (jAxM > 0 && DateUtils.isToday(jAxM)) {
                    return iAtr;
                }
            }
        }
        return i;
    }
}
