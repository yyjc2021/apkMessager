package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.SkZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57291SkZ {
    public TFG A00;
    public C58321T9p A01;
    public C59767TxJ A02;
    public C58734Tbl A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:42:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ec A[Catch: all -> 0x0308, TryCatch #0 {all -> 0x0308, blocks: (B:6:0x0009, B:9:0x002e, B:11:0x0048, B:12:0x004e, B:15:0x00b8, B:17:0x00da, B:16:0x00d3, B:13:0x00a7, B:18:0x00de, B:20:0x00f4, B:22:0x0100, B:24:0x0104, B:27:0x010c, B:30:0x0115, B:32:0x011f, B:34:0x0123, B:86:0x0259, B:36:0x0127, B:38:0x014e, B:40:0x0156, B:43:0x015e, B:46:0x0170, B:48:0x017c, B:50:0x0187, B:52:0x0192, B:54:0x019f, B:56:0x01a4, B:58:0x01a8, B:60:0x01b5, B:61:0x01bf, B:63:0x01c7, B:65:0x01ec, B:66:0x01f6, B:68:0x0201, B:70:0x0207, B:73:0x0217, B:80:0x023c, B:81:0x024a, B:84:0x0253, B:85:0x0256, B:87:0x025d, B:108:0x02b2, B:111:0x02c3, B:113:0x02d9, B:119:0x02e6, B:121:0x02ed, B:123:0x02fb, B:125:0x02ff, B:116:0x02e0, B:90:0x026f, B:94:0x027f, B:96:0x0285, B:98:0x028e, B:99:0x029a, B:100:0x029d, B:102:0x02a1, B:104:0x02a7, B:109:0x02b8, B:105:0x02a9, B:107:0x02ad), top: B:131:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A00(C57124Set c57124Set, U9E u9e, boolean z) {
        boolean z2;
        int i;
        int i2;
        C56435S6j c56435S6j;
        Object objA03;
        Object obj;
        long j;
        boolean z3;
        long jCu6;
        if (this.A04) {
            return 0;
        }
        int i3 = 1;
        try {
            this.A04 = true;
            C58321T9p c58321T9p = this.A01;
            List list = c57124Set.A01;
            AnonymousClass033 anonymousClass033 = new AnonymousClass033(list.size());
            int size = list.size();
            int i4 = 0;
            while (true) {
                int i5 = i4;
                if (i5 >= size) {
                    break;
                }
                C57328SlS c57328SlS = (C57328SlS) list.get(i5);
                AnonymousClass033 anonymousClass0332 = c58321T9p.A00;
                Sg2 sg2 = (Sg2) anonymousClass0332.A06(c57328SlS.A02);
                if (sg2 == null) {
                    j = c57328SlS.A07;
                    jCu6 = c57328SlS.A04;
                    z3 = false;
                } else {
                    j = sg2.A01;
                    z3 = sg2.A02;
                    jCu6 = u9e.Cu6(sg2.A00);
                }
                long j2 = c57328SlS.A02;
                long j3 = c57328SlS.A07;
                long j4 = c57328SlS.A04;
                boolean z4 = c57328SlS.A0A;
                float f = c57328SlS.A00;
                int i6 = c57328SlS.A01;
                List list2 = c57328SlS.A08;
                long j5 = c57328SlS.A06;
                long j6 = c57328SlS.A03;
                C57329SlT c57329SlT = new C57329SlT();
                c57329SlT.A02 = j2;
                c57329SlT.A08 = j3;
                c57329SlT.A04 = j4;
                c57329SlT.A0D = z4;
                c57329SlT.A00 = f;
                c57329SlT.A06 = j;
                c57329SlT.A05 = jCu6;
                c57329SlT.A0E = z3;
                c57329SlT.A01 = i6;
                c57329SlT.A07 = j5;
                c57329SlT.A03 = 0L;
                c57329SlT.A0B = false;
                c57329SlT.A0C = false;
                c57329SlT.A0A = list2;
                c57329SlT.A03 = j6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass033.A0D(j2, c57329SlT);
                if (z4) {
                    long j7 = c57328SlS.A02;
                    long j8 = c57328SlS.A07;
                    long j9 = c57328SlS.A05;
                    boolean z5 = c57328SlS.A0A;
                    Sg2 sg22 = new Sg2();
                    sg22.A01 = j8;
                    sg22.A00 = j9;
                    sg22.A02 = z5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass0332.A0D(j7, sg22);
                } else {
                    anonymousClass0332.A0B(c57328SlS.A02);
                }
                i4++;
            }
            C57245SjX c57245SjX = new C57245SjX();
            c57245SjX.A00 = anonymousClass033;
            c57245SjX.A01 = c57124Set;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iA01 = anonymousClass033.A01();
            for (int i7 = 0; i7 < iA01; i7++) {
                C57329SlT c57329SlT2 = (C57329SlT) anonymousClass033.A05(i7);
                if (c57329SlT2.A0D || c57329SlT2.A0E) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
            int iA012 = anonymousClass033.A01();
            for (int i8 = 0; i8 < iA012; i8++) {
                C57329SlT c57329SlT3 = (C57329SlT) anonymousClass033.A05(i8);
                if (z2 || (!c57329SlT3.A0E && c57329SlT3.A0D)) {
                    C58734Tbl c58734Tbl = this.A03;
                    long j10 = c57329SlT3.A04;
                    C59767TxJ c59767TxJ = this.A02;
                    c58734Tbl.A0a.A09.A0t(c59767TxJ, S7C.A0N, c57329SlT3.A01, S7C.A07(c58734Tbl.A0a.A09, j10), true);
                    if (!c59767TxJ.isEmpty()) {
                        TFG tfg = this.A00;
                        long j11 = c57329SlT3.A02;
                        if (!c57329SlT3.A0E) {
                            boolean z6 = c57329SlT3.A0D;
                            THH thh = tfg.A02;
                            C42161t3 c42161t3 = tfg.A00;
                            c42161t3.A06();
                            int size2 = c59767TxJ.size();
                            boolean z7 = true;
                            for (int i9 = 0; i9 < size2; i9++) {
                                AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) c59767TxJ.get(i9);
                                if (abstractC58722TbZ.A09) {
                                    abstractC58722TbZ.A07 = new L73(1, tfg, abstractC58722TbZ);
                                    if (z7) {
                                        C59779TxW c59779TxW = thh.A01;
                                        Object[] objArr = c59779TxW.A01;
                                        int i10 = c59779TxW.A00;
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 >= i10) {
                                                obj = null;
                                                break;
                                            }
                                            obj = objArr[i11];
                                            if (C24750yX.areEqual(((C56435S6j) obj).A01, abstractC58722TbZ)) {
                                                break;
                                            }
                                            i11++;
                                        }
                                        c56435S6j = (C56435S6j) obj;
                                        if (c56435S6j != null) {
                                            c56435S6j.A06 = true;
                                            c56435S6j.A03.A00(j11);
                                            Object objA032 = c42161t3.A03(j11);
                                            if (objA032 == null) {
                                                objA032 = new C56376S3v(16);
                                                c42161t3.A07(j11, objA032);
                                            }
                                            ((C56376S3v) objA032).A06(c56435S6j);
                                            thh = c56435S6j;
                                        } else {
                                            z7 = false;
                                            c56435S6j = new C56435S6j();
                                            c56435S6j.A01 = abstractC58722TbZ;
                                            TFZ tfz = new TFZ();
                                            c56435S6j.A03 = tfz;
                                            c56435S6j.A00 = new AnonymousClass033(2);
                                            c56435S6j.A06 = true;
                                            c56435S6j.A05 = true;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            tfz.A00(j11);
                                            objA03 = c42161t3.A03(j11);
                                            if (objA03 == null) {
                                                objA03 = new C56376S3v(16);
                                                c42161t3.A07(j11, objA03);
                                            }
                                            ((C56376S3v) objA03).A06(c56435S6j);
                                            thh.A01.A0E(c56435S6j);
                                            thh = c56435S6j;
                                        }
                                    } else {
                                        c56435S6j = new C56435S6j();
                                        c56435S6j.A01 = abstractC58722TbZ;
                                        TFZ tfz2 = new TFZ();
                                        c56435S6j.A03 = tfz2;
                                        c56435S6j.A00 = new AnonymousClass033(2);
                                        c56435S6j.A06 = true;
                                        c56435S6j.A05 = true;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        tfz2.A00(j11);
                                        objA03 = c42161t3.A03(j11);
                                        if (objA03 == null) {
                                        }
                                        ((C56376S3v) objA03).A06(c56435S6j);
                                        thh.A01.A0E(c56435S6j);
                                        thh = c56435S6j;
                                    }
                                }
                            }
                            if (z6) {
                                long[] jArr = c42161t3.A02;
                                Object[] objArr2 = c42161t3.A04;
                                long[] jArr2 = c42161t3.A03;
                                int length = jArr2.length - 2;
                                if (length >= 0) {
                                    int i12 = 0;
                                    while (true) {
                                        long j12 = jArr2[i12];
                                        if ((AbstractC56224RyX.A0M(j12) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int iA06 = 8 - AbstractC56224RyX.A06(i12, length);
                                            for (int i13 = 0; i13 < iA06; i13++) {
                                                if ((255 & j12) < 128) {
                                                    int i14 = (i12 << 3) + i13;
                                                    tfg.A02.A01((C56376S3v) objArr2[i14], jArr[i14]);
                                                }
                                                j12 >>= 8;
                                            }
                                            if (iA06 != 8) {
                                                break;
                                            }
                                            if (i12 == length) {
                                                break;
                                            }
                                            i12++;
                                        }
                                    }
                                }
                            }
                            c59767TxJ.clear();
                        }
                    }
                }
            }
            TFG tfg2 = this.A00;
            THH thh2 = tfg2.A02;
            AnonymousClass033 anonymousClass0333 = c57245SjX.A00;
            InterfaceC60153UAx interfaceC60153UAx = tfg2.A03;
            if (thh2.A03(anonymousClass0333, c57245SjX, interfaceC60153UAx, z)) {
                i = 1;
                tfg2.A06 = true;
                boolean zA04 = thh2.A04(anonymousClass0333, c57245SjX, interfaceC60153UAx, z);
                if (!thh2.A05(c57245SjX) && !zA04) {
                    i = 0;
                }
                tfg2.A06 = false;
                if (tfg2.A07) {
                    tfg2.A07 = false;
                    C56376S3v c56376S3v = tfg2.A01;
                    int i15 = c56376S3v.A00;
                    for (int i16 = 0; i16 < i15; i16++) {
                        TFG.A00((AbstractC58722TbZ) c56376S3v.A01(i16), tfg2);
                    }
                    c56376S3v.A04();
                }
                if (tfg2.A05) {
                    tfg2.A05 = false;
                    if (tfg2.A06) {
                        tfg2.A05 = true;
                    } else {
                        tfg2.A02.A00();
                        tfg2.A01();
                    }
                }
                if (tfg2.A04) {
                    tfg2.A04 = false;
                    tfg2.A01();
                }
            } else {
                i = 0;
            }
            int iA013 = anonymousClass033.A01();
            int i17 = 0;
            while (true) {
                if (i17 >= iA013) {
                    i2 = 0;
                    break;
                }
                C57329SlT c57329SlT4 = (C57329SlT) anonymousClass033.A05(i17);
                if (C58570TUn.A01(c57329SlT4.A04, c57329SlT4.A05) != 0 && c57329SlT4.A01()) {
                    i2 = 1;
                    break;
                }
                i17++;
            }
            int iA014 = anonymousClass033.A01();
            int i18 = 0;
            while (true) {
                if (i18 >= iA014) {
                    i3 = 0;
                    break;
                }
                if (((C57329SlT) anonymousClass033.A05(i18)).A01()) {
                    break;
                }
                i18++;
            }
            return i | (i2 << 1) | (i3 << 2);
        } finally {
            this.A04 = false;
        }
    }

    public final void A01() {
        if (this.A04) {
            return;
        }
        this.A01.A00.A08();
        TFG tfg = this.A00;
        if (tfg.A06) {
            tfg.A05 = true;
        } else {
            tfg.A02.A00();
            tfg.A01();
        }
    }
}
