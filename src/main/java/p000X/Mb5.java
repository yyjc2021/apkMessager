package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes9.dex */
public abstract class Mb5 {
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(NG9 ng9, BTP btp) {
        Integer num;
        BTN btn;
        C48213Mw2 c48213Mw2 = ng9.A07;
        C46102LqD c46102LqD = c48213Mw2.A0A;
        C99424kh c99424kh = ng9.A0D;
        if (AbstractC47061Mbf.A00(c48213Mw2, c99424kh)) {
            C24750yX.A0G(c99424kh, 0);
            C28471Ev c28471Ev = AbstractC99644l3.A0G;
            InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
            if ((interfaceC90164Io.Ac6(c28471Ev) && c48213Mw2.A05.A05.A01) || AbstractC48726NNo.A01(c48213Mw2, c99424kh) || c46102LqD.A02 == C0RG.A0N || C18N.A1X(interfaceC90164Io, 36311728008335157L)) {
                Integer num2 = c46102LqD.A05;
                num = C0RG.A0C;
                if (num2 != num || C18N.A1X(interfaceC90164Io, 36311728008335157L)) {
                    if (NQJ.A0J(c48213Mw2.A04.A04)) {
                        btn = new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 2, true);
                    } else {
                        num = C0RG.A0I;
                    }
                }
                if (btn.A01) {
                    MZY mzy = ng9.A0B;
                    if (mzy != null) {
                        mzy.A00();
                    }
                    Integer num3 = (Integer) btn.A00;
                    if (num3 == null) {
                        NHD.A02(ng9.A0N, "No Prompt reason can't be null");
                        return;
                    } else {
                        AbstractC48723NNk.A03(ng9, btp, num3, null);
                        return;
                    }
                }
                C46102LqD c46102LqD2 = ng9.A07.A0A;
                Integer num4 = C0RG.A01;
                C24750yX.A0G(num4, 0);
                c46102LqD2.A05 = num4;
                MZY mzy2 = ng9.A0B;
                if (mzy2 != null) {
                    ng9.A07.A0A.A01 = btp;
                    mzy2.A01();
                    return;
                }
                return;
            }
            num = C0RG.A0A;
        } else {
            num = C0RG.A0D;
        }
        btn = new BTN(2, (Object) num, false);
        if (btn.A01) {
        }
    }
}
