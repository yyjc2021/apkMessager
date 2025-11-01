package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Smz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57421Smz {
    public static final TNE A00(TNE tne, EnumC56738STv enumC56738STv) {
        TNE tne2 = TNE.A03;
        C58741Tbs c58741Tbs = tne.A02;
        UBX ubx = TRg.A03;
        UBX ubx2 = c58741Tbs.A0C;
        if (ubx2.equals(C58754Tc6.A00)) {
            ubx2 = TRg.A03;
        }
        long j = c58741Tbs.A01;
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        if ((j & 1095216660480L) == 0) {
            j = TRg.A01;
        }
        C59566TsV c59566TsV = c58741Tbs.A08;
        if (c59566TsV == null) {
            c59566TsV = C59566TsV.A04;
        }
        C57301Sko c57301Sko = c58741Tbs.A06;
        int i = c57301Sko != null ? c57301Sko.A00 : 0;
        C57301Sko c57301Sko2 = new C57301Sko();
        c57301Sko2.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57302Skp c57302Skp = c58741Tbs.A07;
        int i2 = c57302Skp != null ? c57302Skp.A00 : 65535;
        C57302Skp c57302Skp2 = new C57302Skp();
        c57302Skp2.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        T8Z t8z = c58741Tbs.A05;
        if (t8z == null) {
            t8z = T8Z.A01;
        }
        String str = c58741Tbs.A0E;
        if (str == null) {
            str = "";
        }
        long j2 = c58741Tbs.A02;
        if ((j2 & 1095216660480L) == 0) {
            j2 = TRg.A02;
        }
        C57304Skr c57304Skr = c58741Tbs.A0A;
        float f = c57304Skr != null ? c57304Skr.A00 : 0.0f;
        C57304Skr c57304Skr2 = new C57304Skr();
        c57304Skr2.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TMz tMz = c58741Tbs.A0D;
        if (tMz == null) {
            tMz = TMz.A02;
        }
        C59749Twk c59749TwkA00 = c58741Tbs.A09;
        if (c59749TwkA00 == null) {
            C59749Twk c59749Twk = C59749Twk.A02;
            c59749TwkA00 = AbstractC57425Sn4.A00();
        }
        long j3 = c58741Tbs.A00;
        if (j3 == 16) {
            j3 = TRg.A00;
        }
        TGU tgu = c58741Tbs.A0B;
        if (tgu == null) {
            tgu = TGU.A02;
        }
        C58449TGk c58449TGk = c58741Tbs.A03;
        if (c58449TGk == null) {
            c58449TGk = C58449TGk.A03;
        }
        SZ6 sz6 = c58741Tbs.A04;
        if (sz6 == null) {
            sz6 = C56430S6d.A00;
        }
        C58741Tbs c58741Tbs2 = new C58741Tbs(c58449TGk, sz6, t8z, c57301Sko2, c57302Skp2, c59566TsV, c59749TwkA00, c57304Skr2, tgu, ubx2, tMz, str, j, j2, j3);
        C58740Tbr c58740Tbr = tne.A00;
        long j4 = AbstractC58554TNy.A00;
        int i3 = c58740Tbr.A02;
        if (i3 == Integer.MIN_VALUE) {
            i3 = 5;
        }
        int i4 = c58740Tbr.A03;
        if (AnonymousClass001.A1P(i4, 3)) {
            int iOrdinal = enumC56738STv.ordinal();
            if (iOrdinal == 0) {
                i4 = 4;
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                i4 = 5;
            }
        } else if (i4 == Integer.MIN_VALUE) {
            int iOrdinal2 = enumC56738STv.ordinal();
            if (iOrdinal2 == 0) {
                i4 = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw C18N.A16();
                }
                i4 = 2;
            }
        }
        long j5 = c58740Tbr.A04;
        if ((j5 & 1095216660480L) == 0) {
            j5 = AbstractC58554TNy.A00;
        }
        C58446TGf c58446TGf = c58740Tbr.A07;
        if (c58446TGf == null) {
            c58446TGf = C58446TGf.A02;
        }
        C53587QQa c53587QQa = c58740Tbr.A05;
        C53595QQn c53595QQn = c58740Tbr.A06;
        int i5 = c58740Tbr.A01;
        if (i5 == 0) {
            i5 = 66305;
        }
        int i6 = c58740Tbr.A00;
        if (i6 == Integer.MIN_VALUE) {
            i6 = 1;
        }
        C58447TGg c58447TGg = c58740Tbr.A08;
        if (c58447TGg == null) {
            c58447TGg = C58447TGg.A02;
        }
        C58740Tbr c58740Tbr2 = new C58740Tbr(c53587QQa, c53595QQn, c58446TGf, c58447TGg, i3, i4, i5, i6, j5);
        C57300Skn c57300Skn = tne.A01;
        TNE tne3 = new TNE();
        tne3.A02 = c58741Tbs2;
        tne3.A00 = c58740Tbr2;
        tne3.A01 = c57300Skn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tne3;
    }
}
