package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tlb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59287Tlb implements U8W {
    public final U8W A00;
    public final U8W A01 = new TlX();
    public final U8W A02;
    public final U8W A03;
    public final U8W A04;

    @NeverInline
    public C59287Tlb(U8W u8w, U8W u8w2, U8W u8w3, U8W u8w4) {
        this.A00 = u8w;
        this.A03 = u8w2;
        this.A02 = u8w3;
        this.A04 = u8w4;
    }

    @Override // p000X.U8W
    public /* bridge */ /* synthetic */ Object Clm(Object obj, Object obj2) {
        C58412TDu c58412TDu = (C58412TDu) obj;
        TD6 td6 = c58412TDu.A00;
        TD6 td62 = td6;
        TL3 tl3 = c58412TDu.A03;
        TL3 tl32 = tl3;
        TLR tlr = c58412TDu.A02;
        TLR tlr2 = tlr;
        C1O0 c1o0 = c58412TDu.A04;
        C1O0 c1o02 = c1o0;
        U8W u8w = this.A01;
        TLF tlf = c58412TDu.A01;
        TLF tlf2 = (TLF) u8w.Clm(tlf, obj2);
        boolean zA1X = AbstractC93744aC.A1X(tlf2, tlf);
        U8W u8w2 = this.A00;
        if (u8w2 != null) {
            td62 = (TD6) u8w2.Clm(td6, obj2);
            zA1X |= AbstractC93744aC.A1X(td62, td6);
        }
        U8W u8w3 = this.A03;
        if (u8w3 != null) {
            tl32 = (TL3) u8w3.Clm(tl3, obj2);
            zA1X |= AbstractC93744aC.A1X(tl32, tl3);
        }
        U8W u8w4 = this.A02;
        if (u8w4 != null) {
            tlr2 = (TLR) u8w4.Clm(tlr, obj2);
            zA1X |= AbstractC93744aC.A1X(tlr2, tlr);
        }
        U8W u8w5 = this.A04;
        if ((u8w5 == null || (c1o02 = (C1O0) u8w5.Clm(c1o0, obj2)) == c1o0) && !zA1X) {
            return c58412TDu;
        }
        boolean z = c58412TDu.A05;
        boolean z2 = c58412TDu.A06;
        boolean z3 = c58412TDu.A08;
        boolean z4 = c58412TDu.A0A;
        boolean z5 = c58412TDu.A07;
        boolean z6 = c58412TDu.A09;
        C58412TDu c58412TDu2 = new C58412TDu();
        c58412TDu2.A01 = tlf2;
        c58412TDu2.A00 = td62;
        c58412TDu2.A03 = tl32;
        c58412TDu2.A02 = tlr2;
        c58412TDu2.A04 = c1o02;
        c58412TDu2.A06 = z2;
        c58412TDu2.A05 = z;
        c58412TDu2.A0A = z4;
        c58412TDu2.A08 = z3;
        c58412TDu2.A07 = z5;
        c58412TDu2.A09 = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58412TDu2;
    }
}
