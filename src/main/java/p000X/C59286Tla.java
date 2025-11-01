package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Tla, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59286Tla implements U8W {
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cd A[PHI: r0
      0x00cd: PHI (r0v24 java.lang.String) = (r0v23 java.lang.String), (r0v25 java.lang.String) binds: [B:19:0x00c3, B:21:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.U8W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object Clm(Object obj, Object obj2) {
        C1O1 c1o1;
        C1O1 c1o12;
        boolean z;
        boolean z2;
        C1O2 c1o2;
        String str;
        int i;
        boolean z3;
        C1O3 c1o3;
        C1O0 c1o0 = (C1O0) obj;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj2;
        if (abstractC57240SjS instanceof SOQ) {
            SOQ soq = (SOQ) abstractC57240SjS;
            C1O1 c1o13 = c1o0.A03;
            boolean z4 = c1o0.A07;
            boolean z5 = c1o0.A06;
            C1O2 c1o22 = c1o0.A01;
            String str2 = c1o0.A05;
            C1O3 c1o32 = c1o0.A02;
            int i2 = c1o0.A00;
            boolean z6 = c1o0.A08;
            C1O2 c1o23 = soq.A00;
            C59345Tmh c59345TmhA00 = C59309Tlx.A00(c1o23, c1o0);
            C59345Tmh c59345Tmh = new C59345Tmh(c59345TmhA00.A03, ((AbstractC57240SjS) soq).A00, c59345TmhA00.A02, c59345TmhA00.A01);
            C1O1 c1o14 = new C1O1(c1o0.A04);
            AbstractC56224RyX.A1F(c1o14, c1o0.A00(c1o23), c59345Tmh);
            if (c1o23 == C1O2.NORMAL) {
                z4 = true;
            } else {
                z5 = true;
            }
            return new C1O0(c1o22, c1o32, c1o13, c1o14, str2, i2, z4, z5, z6);
        }
        if (abstractC57240SjS instanceof C56668SNz) {
            return new C1O0(c1o0.A01, c1o0.A02, c1o0.A03, c1o0.A04, c1o0.A05, c1o0.A00, false, false, c1o0.A08);
        }
        if (abstractC57240SjS instanceof SNT) {
            SNT snt = (SNT) abstractC57240SjS;
            boolean z7 = c1o0.A07;
            boolean z8 = c1o0.A06;
            C1O2 c1o24 = c1o0.A01;
            String str3 = c1o0.A05;
            C1O3 c1o33 = c1o0.A02;
            boolean z9 = c1o0.A08;
            C1O2 c1o25 = snt.A00;
            String strA00 = c1o0.A00(c1o25);
            C1O1 c1o15 = new C1O1(c1o0.A03);
            C72403Ug c72403Ug = snt.A01;
            AbstractC56224RyX.A1F(c1o15, strA00, c72403Ug);
            C59345Tmh c59345TmhA002 = C59309Tlx.A00(c1o25, c1o0);
            long j = c59345TmhA002.A00;
            long j2 = c59345TmhA002.A02;
            long j3 = c59345TmhA002.A01;
            String str4 = c72403Ug.A0H;
            String str5 = XplatRemoteAsset.UNKNOWN;
            if (str4 != null) {
                String str6 = "enabled";
                if (!str4.equals("enabled")) {
                    str6 = "disabled";
                    if (str4.equals("disabled")) {
                        str5 = str6;
                    }
                }
            }
            C59345Tmh c59345Tmh2 = new C59345Tmh(str5, j, j2, j3);
            C1O1 c1o16 = new C1O1(c1o0.A04);
            AbstractC56224RyX.A1F(c1o16, c1o0.A00(c1o25), c59345Tmh2);
            if (c1o25 == C1O2.NORMAL) {
                z7 = false;
            } else {
                z8 = false;
            }
            return new C1O0(c1o24, c1o33, c1o15, c1o16, str3, 3, z7, z8, z9);
        }
        if (abstractC57240SjS instanceof SNR) {
            C1O1 c1o17 = c1o0.A03;
            C1O1 c1o18 = c1o0.A04;
            boolean z10 = c1o0.A07;
            boolean z11 = c1o0.A06;
            return new C1O0(((SNR) abstractC57240SjS).A00, c1o0.A02, c1o17, c1o18, c1o0.A05, c1o0.A00, z10, z11, c1o0.A08);
        }
        if (abstractC57240SjS instanceof C5Ha) {
            String str7 = c1o0.A05;
            str = ((C5Ha) abstractC57240SjS).A00;
            if (!str7.equals(str)) {
                c1o1 = c1o0.A03;
                c1o12 = c1o0.A04;
                z = c1o0.A07;
                z2 = c1o0.A06;
                c1o2 = c1o0.A01;
                c1o3 = c1o0.A02;
                i = c1o0.A00;
                z3 = c1o0.A08;
            }
            return c1o0;
        }
        if (abstractC57240SjS instanceof SNS) {
            SNS sns = (SNS) abstractC57240SjS;
            C1O2 c1o26 = sns.A00;
            C59345Tmh c59345TmhA003 = C59309Tlx.A00(c1o26, c1o0);
            C59345Tmh c59345Tmh3 = new C59345Tmh(sns.A01, c59345TmhA003.A00, c59345TmhA003.A02, c59345TmhA003.A01);
            c1o12 = new C1O1(c1o0.A04);
            AbstractC56224RyX.A1F(c1o12, c1o0.A00(c1o26), c59345Tmh3);
        } else if ((abstractC57240SjS instanceof C56648SNf) || (abstractC57240SjS instanceof C56653SNk)) {
            C1O0 c1o02 = new C1O0();
            c1o1 = c1o02.A03;
            c1o12 = c1o02.A04;
            z = c1o02.A07;
            z2 = c1o02.A06;
            c1o2 = c1o02.A01;
            str = c1o02.A05;
            i = c1o02.A00;
            z3 = c1o02.A08;
            c1o3 = c1o0.A02;
        } else {
            if (!(abstractC57240SjS instanceof SNW)) {
                if (abstractC57240SjS instanceof SNN) {
                    C1O1 c1o19 = c1o0.A03;
                    C1O1 c1o110 = c1o0.A04;
                    boolean z12 = c1o0.A07;
                    boolean z13 = c1o0.A06;
                    C1O2 c1o27 = c1o0.A01;
                    String str8 = c1o0.A05;
                    return new C1O0(c1o27, c1o0.A02, c1o19, c1o110, str8, ((SNN) abstractC57240SjS).A00 ? c1o0.A00 * 3 : 3, z12, z13, c1o0.A08);
                }
                if (abstractC57240SjS instanceof SNO) {
                    c1o1 = c1o0.A03;
                    c1o12 = c1o0.A04;
                    z = c1o0.A07;
                    z2 = c1o0.A06;
                    c1o2 = c1o0.A01;
                    str = c1o0.A05;
                    c1o3 = c1o0.A02;
                    i = c1o0.A00;
                    z3 = ((SNO) abstractC57240SjS).A00;
                }
                return c1o0;
            }
            SNW snw = (SNW) abstractC57240SjS;
            C1O2 c1o28 = snw.A01;
            C59345Tmh c59345TmhA004 = C59309Tlx.A00(c1o28, c1o0);
            String str9 = c59345TmhA004.A03;
            long j4 = c59345TmhA004.A00;
            long j5 = c59345TmhA004.A02;
            long j6 = c59345TmhA004.A01;
            boolean z14 = snw.A02;
            long j7 = snw.A00;
            if (z14) {
                j5 = j7;
            } else {
                j6 = j7;
            }
            c1o12 = new C1O1(c1o0.A04);
            AbstractC56224RyX.A1F(c1o12, c1o0.A00(c1o28), new C59345Tmh(str9, j4, j5, j6));
        }
        c1o1 = c1o0.A03;
        z = c1o0.A07;
        z2 = c1o0.A06;
        c1o2 = c1o0.A01;
        str = c1o0.A05;
        c1o3 = c1o0.A02;
        i = c1o0.A00;
        z3 = c1o0.A08;
        return new C1O0(c1o2, c1o3, c1o1, c1o12, str, i, z, z2, z3);
    }
}
