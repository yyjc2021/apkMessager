package p000X;

import androidx.compose.foundation.HoverableNode;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tbl */
/* loaded from: classes11.dex */
public final class C58734Tbl implements InterfaceC21921Acf, UBZ, U95, InterfaceC60090U7k, InterfaceC21919Acd, U6B {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public UBD A06;
    public C59779TxW A07;
    public UCC A08;
    public UCC A09;
    public C58602TZa A0A;
    public InterfaceC60140UAg A0B;
    public C58734Tbl A0C;
    public C58734Tbl A0D;
    public S7C A0E;
    public UCE A0F;
    public UAj A0G;
    public InterfaceC60178UCi A0H;
    public EnumC56738STv A0I;
    public Integer A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public int A0T;
    public C57125Seu A0U;
    public C59567Tsa A0V;
    public Integer A0W;
    public boolean A0X;
    public final C58452TGr A0Y;
    public final C57126Sev A0Z;
    public final TV7 A0a;
    public final boolean A0b;
    public final C59779TxW A0c;
    public static final AbstractC58693Tb5 A0f = new S79();
    public static final Function0 A0e = U19.A00;
    public static final UAj A0g = new C58732Tbj();
    public static final Comparator A0d = new C56262RzE(3);

    public C58734Tbl(boolean z, int i) {
        this.A0b = z;
        this.A02 = i;
        this.A04 = 9223372034707292159L;
        this.A03 = 0L;
        this.A05 = 9223372034707292159L;
        this.A0R = true;
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C58734Tbl[16]);
        C56252Rz4 c56252Rz4 = new C56252Rz4(this, 8);
        C57126Sev c57126Sev = new C57126Sev();
        c57126Sev.A00 = c59779TxWA02;
        c57126Sev.A01 = c56252Rz4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Z = c57126Sev;
        this.A0c = C59779TxW.A02(new C58734Tbl[16]);
        this.A0X = true;
        this.A0B = A0f;
        this.A0H = TIq.A00;
        this.A0I = EnumC56738STv.A02;
        this.A0G = A0g;
        this.A06 = TKM.A00;
        Integer num = C0RG.A0C;
        this.A0J = num;
        this.A0W = num;
        TV7 tv7 = new TV7();
        tv7.A06 = this;
        C56406S5a c56406S5a = new C56406S5a();
        c56406S5a.A00 = -1;
        tv7.A08 = c56406S5a;
        S80 s80 = new S80(this);
        C56407S5b c56407S5b = new C56407S5b();
        s80.A01 = c56407S5b;
        c56407S5b.A0E(s80);
        s80.A00 = this.A0D != null ? new S7D(s80) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tv7.A05 = s80;
        tv7.A09 = s80;
        C56407S5b c56407S5b2 = s80.A01;
        tv7.A04 = c56407S5b2;
        tv7.A03 = c56407S5b2;
        tv7.A02 = C59779TxW.A02(new UCC[16]);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0a = tv7;
        C58452TGr c58452TGr = new C58452TGr();
        c58452TGr.A04 = this;
        c58452TGr.A07 = C0RG.A0Y;
        C56445S6u c56445S6u = new C56445S6u();
        c56445S6u.A0C = c58452TGr;
        c56445S6u.A04 = Integer.MAX_VALUE;
        c56445S6u.A03 = Integer.MAX_VALUE;
        c56445S6u.A0D = num;
        c56445S6u.A05 = 0L;
        c56445S6u.A0T = true;
        C56450S6z c56450S6z = new C56450S6z();
        c56450S6z.A00 = c56445S6u;
        c56450S6z.A03 = true;
        c56450S6z.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56445S6u.A0B = c56450S6z;
        c56445S6u.A08 = C59779TxW.A02(new C56445S6u[16]);
        c56445S6u.A0K = true;
        c56445S6u.A06 = TVn.A06(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
        c56445S6u.A0G = new C56252Rz4(c56445S6u, 10);
        c56445S6u.A0F = new C56252Rz4(c56445S6u, 9);
        c56445S6u.A07 = 0L;
        c56445S6u.A0H = new C56252Rz4(c56445S6u, 11);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58452TGr.A06 = c56445S6u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Y = c58452TGr;
        this.A0M = true;
        this.A08 = UCC.A00;
    }

    public static final C57125Seu A00(C58734Tbl c58734Tbl) {
        C57125Seu c57125Seu = c58734Tbl.A0U;
        if (c57125Seu != null) {
            return c57125Seu;
        }
        InterfaceC60140UAg interfaceC60140UAg = c58734Tbl.A0B;
        C57125Seu c57125Seu2 = new C57125Seu();
        c57125Seu2.A01 = c58734Tbl;
        c57125Seu2.A00 = AbstractC58634Ta7.A03(interfaceC60140UAg);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58734Tbl.A0U = c57125Seu2;
        return c57125Seu2;
    }

    private final String A01(int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (int i2 = 0; i2 < i; i2++) {
            sbA0k.append("  ");
        }
        sbA0k.append("|-");
        AnonymousClass001.A1H(sbA0k, this);
        sbA0k.append('\n');
        C59779TxW c59779TxWA0E = A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i3 = c59779TxWA0E.A00;
        for (int i4 = 0; i4 < i3; i4++) {
            sbA0k.append(((C58734Tbl) objArr[i4]).A01(i + 1));
        }
        String string = sbA0k.toString();
        if (i != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    private final void A02() {
        TH1 th1;
        UCE uce = this.A0F;
        if (uce == null) {
            C58734Tbl c58734TblA0F = A0F();
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z("Cannot detach node that is already detached!  Tree: ", c58734TblA0F != null ? c58734TblA0F.A01(0) : null));
        }
        C58734Tbl c58734TblA0F2 = A0F();
        if (c58734TblA0F2 != null) {
            c58734TblA0F2.A0J();
            c58734TblA0F2.A0L();
            C58452TGr c58452TGr = this.A0Y;
            C56445S6u c56445S6u = c58452TGr.A06;
            Integer num = C0RG.A0C;
            c56445S6u.A0D = num;
            C56444S6t c56444S6t = c58452TGr.A05;
            if (c56444S6t != null) {
                c56444S6t.A09 = num;
            }
        }
        C58452TGr c58452TGr2 = this.A0Y;
        TH1 th12 = c58452TGr2.A06.A0B;
        th12.A03 = true;
        th12.A05 = false;
        th12.A04 = false;
        th12.A01 = null;
        C56444S6t c56444S6t2 = c58452TGr2.A05;
        if (c56444S6t2 != null && (th1 = c56444S6t2.A05) != null) {
            th1.A03 = true;
            th1.A05 = false;
            th1.A04 = false;
            th1.A01 = null;
        }
        TV7 tv7 = this.A0a;
        S7C s7c = ((S7C) tv7.A05).A07;
        for (S7C s7c2 = tv7.A09; !C24750yX.areEqual(s7c2, s7c) && s7c2 != null; s7c2 = s7c2.A07) {
            s7c2.A0o();
        }
        for (AbstractC58722TbZ abstractC58722TbZ = tv7.A04; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A04) {
            if (abstractC58722TbZ.A09) {
                abstractC58722TbZ.A0C();
            }
        }
        this.A0L = true;
        C59779TxW c59779TxW = this.A0Z.A00;
        Object[] objArr = c59779TxW.A01;
        int i = c59779TxW.A00;
        for (int i2 = 0; i2 < i; i2++) {
            ((C58734Tbl) objArr[i2]).A02();
        }
        this.A0L = false;
        for (AbstractC58722TbZ abstractC58722TbZ2 = tv7.A04; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A04) {
            if (abstractC58722TbZ2.A09) {
                abstractC58722TbZ2.A09();
            }
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) uce;
        androidComposeView.A0Q.A05(this.A02);
        TVt tVt = androidComposeView.A0i;
        TFj tFj = tVt.A02;
        tFj.A01.A00(this);
        tFj.A02.A00(this);
        tFj.A00.A00(this);
        tVt.A04.A01.A0G(this);
        androidComposeView.A0B = true;
        androidComposeView.A0w.A07(this);
        A8Q a8q = androidComposeView.A0X;
        if (a8q != null) {
            S1G s1g = a8q.A03;
            int i3 = this.A02;
            if (s1g.A06(i3)) {
                ((C58645TaI) a8q.A04).A00.notifyViewVisibilityChanged(a8q.A01, i3, false);
            }
        }
        this.A0F = null;
        this.A04 = 9223372034707292159L;
        A07(null);
        this.A00 = 0;
        C56445S6u c56445S6u2 = c58452TGr2.A06;
        c56445S6u2.A03 = Integer.MAX_VALUE;
        c56445S6u2.A04 = Integer.MAX_VALUE;
        c56445S6u2.A0L = false;
        C56444S6t c56444S6t3 = c58452TGr2.A05;
        if (c56444S6t3 != null) {
            c56444S6t3.A00 = Integer.MAX_VALUE;
            c56444S6t3.A01 = Integer.MAX_VALUE;
            c56444S6t3.A08 = C0RG.A0C;
        }
        if (tv7.A09(8)) {
            C59567Tsa c59567Tsa = this.A0V;
            this.A0V = null;
            this.A0P = false;
            androidComposeView.A0v.A01(c59567Tsa, this);
            uce.CTH();
        }
    }

    private final void A03() {
        if (this.A04 != 9223372034707292159L) {
            this.A04 = 9223372034707292159L;
            C59779TxW c59779TxWA0E = A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                ((C58734Tbl) objArr[i2]).A03();
            }
        }
    }

    private final void A04() {
        C58734Tbl c58734Tbl;
        if (this.A0T > 0) {
            this.A0S = true;
        }
        if (!this.A0b || (c58734Tbl = this.A0C) == null) {
            return;
        }
        c58734Tbl.A04();
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x00cb A[PHI: r10
      0x00cb: PHI (r10v2 boolean) = (r10v1 boolean), (r10v8 boolean) binds: [B:173:0x00a1, B:175:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(UCC ucc) {
        String str;
        C56406S5a c56406S5a;
        TV7 tv7 = this.A0a;
        boolean zA09 = tv7.A09(16);
        boolean zA092 = tv7.A09(1024);
        this.A08 = ucc;
        AbstractC58722TbZ abstractC58722TbZ = tv7.A03;
        C56406S5a c56406S5a2 = tv7.A08;
        if (abstractC58722TbZ != c56406S5a2) {
            abstractC58722TbZ.A04 = c56406S5a2;
            c56406S5a2.A02 = abstractC58722TbZ;
            C59779TxW c59779TxWA02 = tv7.A01;
            int i = 0;
            int i2 = c59779TxWA02 != null ? c59779TxWA02.A00 : 0;
            C59779TxW c59779TxWA022 = tv7.A00;
            if (c59779TxWA022 == null) {
                c59779TxWA022 = C59779TxW.A02(new UCB[16]);
            }
            C59779TxW c59779TxW = tv7.A02;
            c59779TxW.A0E(ucc);
            U3P u3pA00 = null;
            while (true) {
                int i3 = c59779TxW.A00;
                if (i3 == 0) {
                    break;
                }
                UCC ucc2 = (UCC) c59779TxW.A06(i3 - 1);
                if (ucc2 instanceof C58640TaD) {
                    C58640TaD c58640TaD = (C58640TaD) ucc2;
                    c59779TxW.A0E(c58640TaD.A00);
                    c59779TxW.A0E(c58640TaD.A01);
                } else if (ucc2 instanceof UCB) {
                    c59779TxWA022.A0E(ucc2);
                } else {
                    if (u3pA00 == null) {
                        u3pA00 = U3P.A00(c59779TxWA022, 24);
                    }
                    ucc2.A8A(u3pA00);
                }
            }
            int i4 = c59779TxWA022.A00;
            C59779TxW c59779TxW2 = null;
            String str2 = "expected prior modifier list to be non-empty";
            if (i4 == i2) {
                AbstractC58722TbZ abstractC58722TbZ2 = c56406S5a2.A02;
                int i5 = 0;
                while (true) {
                    if (abstractC58722TbZ2 == null || i5 >= i2) {
                        break;
                    }
                    if (c59779TxWA02 == null) {
                        break;
                    }
                    UCB ucb = (UCB) c59779TxWA02.A01[i5];
                    UCB ucb2 = (UCB) c59779TxWA022.A01[i5];
                    if (!C24750yX.areEqual(ucb, ucb2)) {
                        if (ucb.getClass() != ucb2.getClass()) {
                            abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                            break;
                        }
                        TV7.A05(ucb, ucb2, abstractC58722TbZ2);
                    }
                    abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                    i5++;
                }
                if (i5 < i2) {
                    if (c59779TxWA02 != null) {
                        if (abstractC58722TbZ2 != null) {
                            TV7.A04(c59779TxWA02, c59779TxWA022, abstractC58722TbZ2, tv7, i5, !AnonymousClass001.A1S(tv7.A06.A09));
                            i = 1;
                        } else {
                            str2 = "structuralUpdate requires a non-null tail";
                        }
                    }
                    throw AnonymousClass001.A0P(str2);
                }
                tv7.A01 = c59779TxWA022;
                if (c59779TxWA02 != null) {
                    c59779TxWA02.A08();
                    c59779TxW2 = c59779TxWA02;
                }
                tv7.A00 = c59779TxW2;
                c56406S5a = tv7.A08;
                if (c56406S5a2 == c56406S5a) {
                    AbstractC58722TbZ abstractC58722TbZ3 = c56406S5a.A02;
                    if (abstractC58722TbZ3 == null) {
                        abstractC58722TbZ3 = tv7.A04;
                    }
                    abstractC58722TbZ3.A04 = null;
                    c56406S5a.A02 = null;
                    c56406S5a.A00 = -1;
                    c56406S5a.A0E(null);
                    if (abstractC58722TbZ3 != c56406S5a) {
                        tv7.A03 = abstractC58722TbZ3;
                        if (i != 0) {
                            tv7.A08();
                        }
                        boolean zA093 = tv7.A09(16);
                        boolean zA094 = tv7.A09(1024);
                        this.A0Y.A02();
                        if (this.A0D == null && tv7.A09(512)) {
                            A07(this);
                        }
                        if (zA09 == zA093 && zA092 == zA094) {
                            return;
                        }
                        C58571TUp c58571TUp = ((AndroidComposeView) TIq.A00(this)).A0w;
                        if (this.A0F != null) {
                            C58437TFk c58437TFk = c58571TUp.A04;
                            int i6 = this.A02 & 67108863;
                            long[] jArr = c58437TFk.A01;
                            int i7 = c58437TFk.A00;
                            for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
                                int i9 = i8 + 2;
                                long j = jArr[i9];
                                if ((((int) j) & 67108863) == i6) {
                                    jArr[i9] = ((zA094 ? 1L : 0L) * 4611686018427387904L) | ((-4611686018427387905L) & j & Long.MAX_VALUE) | ((zA093 ? 1L : 0L) * Long.MIN_VALUE);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    str = "trimChain did not update the head";
                } else {
                    str = "trimChain called on already trimmed chain";
                }
            } else {
                C58734Tbl c58734Tbl = tv7.A06;
                boolean z = false;
                if (c58734Tbl.A09 != null) {
                    z = true;
                    if (i2 == 0) {
                        AbstractC58722TbZ abstractC58722TbZA01 = c56406S5a2;
                        while (i < c59779TxWA022.A00) {
                            abstractC58722TbZA01 = TV7.A01((UCB) c59779TxWA022.A01[i], abstractC58722TbZA01);
                            i++;
                        }
                        int i10 = 0;
                        for (AbstractC58722TbZ abstractC58722TbZ4 = tv7.A04.A04; abstractC58722TbZ4 != null && abstractC58722TbZ4 != tv7.A08; abstractC58722TbZ4 = abstractC58722TbZ4.A04) {
                            i10 |= abstractC58722TbZ4.A01;
                            abstractC58722TbZ4.A00 = i10;
                        }
                    } else {
                        if (i4 == 0) {
                            if (c59779TxWA02 != null) {
                                AbstractC58722TbZ abstractC58722TbZ5 = c56406S5a2.A02;
                                for (int i11 = 0; abstractC58722TbZ5 != null && i11 < c59779TxWA02.A00; i11++) {
                                    abstractC58722TbZ5 = TV7.A02(abstractC58722TbZ5).A02;
                                }
                                S80 s80 = tv7.A05;
                                C58734Tbl c58734TblA0F = c58734Tbl.A0F();
                                ((S7C) s80).A08 = c58734TblA0F != null ? c58734TblA0F.A0a.A05 : null;
                                tv7.A09 = s80;
                                tv7.A01 = c59779TxWA022;
                                if (c59779TxWA02 != null) {
                                }
                                tv7.A00 = c59779TxW2;
                                c56406S5a = tv7.A08;
                                if (c56406S5a2 == c56406S5a) {
                                }
                            }
                            throw AnonymousClass001.A0P(str2);
                        }
                        if (c59779TxWA02 == null) {
                            c59779TxWA02 = C59779TxW.A02(new UCB[16]);
                        }
                        TV7.A04(c59779TxWA02, c59779TxWA022, c56406S5a2, tv7, 0, !z);
                    }
                    i = 1;
                    tv7.A01 = c59779TxWA022;
                    if (c59779TxWA02 != null) {
                    }
                    tv7.A00 = c59779TxW2;
                    c56406S5a = tv7.A08;
                    if (c56406S5a2 == c56406S5a) {
                    }
                }
            }
        } else {
            str = "padChain called on already padded chain";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    private final void A06(C58734Tbl c58734Tbl) {
        if (c58734Tbl.A0Y.A00 > 0) {
            this.A0Y.A03(r1.A00 - 1);
        }
        if (this.A0F != null) {
            c58734Tbl.A02();
        }
        c58734Tbl.A0C = null;
        if (c58734Tbl.A01 > 0) {
            A0U(this.A01 - 1);
        }
        c58734Tbl.A0a.A09.A08 = null;
        if (c58734Tbl.A0b) {
            this.A0T--;
            C59779TxW c59779TxW = c58734Tbl.A0Z.A00;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            for (int i2 = 0; i2 < i; i2++) {
                ((C58734Tbl) objArr[i2]).A0a.A09.A08 = null;
            }
        }
        A04();
        A0P();
    }

    private final void A07(C58734Tbl c58734Tbl) {
        if (C24750yX.areEqual(c58734Tbl, this.A0D)) {
            return;
        }
        this.A0D = c58734Tbl;
        C58452TGr c58452TGr = this.A0Y;
        if (c58734Tbl != null) {
            if (c58452TGr.A05 == null) {
                C56444S6t c56444S6t = new C56444S6t();
                c56444S6t.A06 = c58452TGr;
                c56444S6t.A01 = Integer.MAX_VALUE;
                c56444S6t.A00 = Integer.MAX_VALUE;
                Integer num = C0RG.A0C;
                c56444S6t.A09 = num;
                c56444S6t.A02 = 0L;
                c56444S6t.A08 = num;
                S70 s70 = new S70();
                s70.A00 = c56444S6t;
                s70.A03 = true;
                s70.A02 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c56444S6t.A05 = s70;
                c56444S6t.A03 = C59779TxW.A02(new C56444S6t[16]);
                c56444S6t.A0C = true;
                c56444S6t.A0F = true;
                c56444S6t.A0A = c58452TGr.A06.A0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c58452TGr.A05 = c56444S6t;
            }
            TV7 tv7 = this.A0a;
            S7C s7c = ((S7C) tv7.A05).A07;
            for (S7C s7c2 = tv7.A09; !C24750yX.areEqual(s7c2, s7c) && s7c2 != null; s7c2 = s7c2.A07) {
                if (s7c2 instanceof S81) {
                    S81 s81 = (S81) s7c2;
                    if (s81.A02 == null) {
                        s81.A02 = new S7E(s81);
                    }
                } else {
                    S80 s80 = (S80) s7c2;
                    if (s80.A00 == null) {
                        s80.A00 = new S7D(s80);
                    }
                }
            }
        } else {
            c58452TGr.A05 = null;
            c58452TGr.A0E = false;
            c58452TGr.A0G = false;
        }
        A0L();
    }

    public static final void A08(C58734Tbl c58734Tbl) {
        c58734Tbl.A0W = c58734Tbl.A0J;
        c58734Tbl.A0J = C0RG.A0C;
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            if (c58734Tbl2.A0J == C0RG.A01) {
                A08(c58734Tbl2);
            }
        }
    }

    public static final void A09(C58734Tbl c58734Tbl) {
        C58452TGr c58452TGr = c58734Tbl.A0Y;
        Integer num = c58452TGr.A07;
        if (num.intValue() != 4) {
            throw C18O.A0W("Unexpected state ", AbstractC57409Smn.A00(num));
        }
        if (c58452TGr.A0G) {
            A0B(c58734Tbl, true, true, true);
            return;
        }
        if (c58452TGr.A0E) {
            c58734Tbl.A0c(true);
        }
        C56445S6u c56445S6u = c58452TGr.A06;
        if (c56445S6u.A0Q) {
            A0C(c58734Tbl, true, true, true);
        } else if (c56445S6u.A0O) {
            c58734Tbl.A0d(true);
        }
    }

    public static final void A0A(C58734Tbl c58734Tbl) {
        TV7 tv7 = c58734Tbl.A0a;
        for (AbstractC58722TbZ abstractC58722TbZ = tv7.A04; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A04) {
            if (abstractC58722TbZ.A09) {
                abstractC58722TbZ.A0A();
            }
        }
        for (AbstractC58722TbZ abstractC58722TbZ2 = tv7.A04; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A04) {
            if (abstractC58722TbZ2.A09) {
                abstractC58722TbZ2.A0C();
            }
        }
        for (AbstractC58722TbZ abstractC58722TbZ3 = tv7.A04; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A04) {
            if (abstractC58722TbZ3.A09) {
                abstractC58722TbZ3.A09();
            }
        }
    }

    public static final void A0B(C58734Tbl c58734Tbl, boolean z, boolean z2, boolean z3) {
        C58734Tbl c58734Tbl2;
        C58734Tbl c58734TblA0F;
        TFj tFj;
        Integer num;
        C58734Tbl c58734TblA0F2;
        if (c58734Tbl.A0D == null) {
            AbstractC58463THh.A01("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
            throw C0RU.createAndThrow();
        }
        UCE uce = c58734Tbl.A0F;
        if (uce == null || c58734Tbl.A0L || c58734Tbl.A0b) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) uce;
        TVt tVt = androidComposeView.A0i;
        C58452TGr c58452TGr = c58734Tbl.A0Y;
        int iIntValue = c58452TGr.A07.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 0 || iIntValue == 3 || iIntValue == 2) {
                C59779TxW c59779TxW = tVt.A01;
                Sg3 sg3 = new Sg3();
                sg3.A00 = c58734Tbl;
                sg3.A02 = true;
                sg3.A01 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59779TxW.A0E(sg3);
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                if (!c58452TGr.A0G || z) {
                    c58452TGr.A0G = true;
                    c58452TGr.A06.A0Q = true;
                    if (!c58734Tbl.A0O) {
                        if ((C18O.A1Y(c58734Tbl.A0G(), true) || TVt.A05(c58734Tbl)) && ((c58734TblA0F = c58734Tbl.A0F()) == null || !c58734TblA0F.A0Y.A0G)) {
                            tFj = tVt.A02;
                            num = C0RG.A00;
                        } else {
                            if ((c58452TGr.A06.A0L || TVt.A06(c58734Tbl)) && ((c58734TblA0F2 = c58734Tbl.A0F()) == null || !c58734TblA0F2.A0Y.A06.A0Q)) {
                                tFj = tVt.A02;
                                num = C0RG.A0C;
                            }
                            if (!tVt.A06 && z2) {
                                AndroidComposeView.A0C(c58734Tbl, androidComposeView);
                            }
                        }
                        tFj.A01(c58734Tbl, num);
                        if (!tVt.A06) {
                            AndroidComposeView.A0C(c58734Tbl, androidComposeView);
                        }
                    }
                }
            }
        }
        if (z3) {
            C56444S6t c56444S6t = c58452TGr.A05;
            C24750yX.A0F(c56444S6t);
            C58734Tbl c58734Tbl3 = c56444S6t.A06.A04;
            C58734Tbl c58734TblA0F3 = c58734Tbl3.A0F();
            Integer num2 = c58734Tbl3.A0J;
            if (c58734TblA0F3 == null || num2 == C0RG.A0C) {
                return;
            }
            do {
                c58734Tbl2 = c58734TblA0F3;
                if (c58734TblA0F3.A0J != num2) {
                    break;
                } else {
                    c58734TblA0F3 = c58734TblA0F3.A0F();
                }
            } while (c58734TblA0F3 != null);
            int iIntValue2 = num2.intValue();
            if (iIntValue2 == 0) {
                if (c58734Tbl2.A0D != null) {
                    A0B(c58734Tbl2, z, true, true);
                    return;
                } else {
                    A0C(c58734Tbl2, z, true, true);
                    return;
                }
            }
            if (iIntValue2 != 1) {
                throw AnonymousClass001.A0P("Intrinsics isn't used by the parent");
            }
            if (c58734Tbl2.A0D != null) {
                c58734Tbl2.A0c(z);
            } else {
                c58734Tbl2.A0d(z);
            }
        }
    }

    public static final void A0C(C58734Tbl c58734Tbl, boolean z, boolean z2, boolean z3) {
        UCE uce;
        C58734Tbl c58734Tbl2;
        if (c58734Tbl.A0L || c58734Tbl.A0b || (uce = c58734Tbl.A0F) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) uce;
        if (androidComposeView.A0i.A0C(c58734Tbl, z) && z2) {
            AndroidComposeView.A0C(c58734Tbl, androidComposeView);
        }
        if (z3) {
            C58734Tbl c58734Tbl3 = c58734Tbl.A0Y.A06.A0C.A04;
            C58734Tbl c58734TblA0F = c58734Tbl3.A0F();
            Integer num = c58734Tbl3.A0J;
            if (c58734TblA0F == null || num == C0RG.A0C) {
                return;
            }
            do {
                c58734Tbl2 = c58734TblA0F;
                if (c58734TblA0F.A0J != num) {
                    break;
                } else {
                    c58734TblA0F = c58734TblA0F.A0F();
                }
            } while (c58734TblA0F != null);
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                A0C(c58734Tbl2, z, true, true);
            } else {
                if (iIntValue != 1) {
                    throw AnonymousClass001.A0P("Intrinsics isn't used by the parent");
                }
                c58734Tbl2.A0d(z);
            }
        }
    }

    public final C59779TxW A0D() {
        if (this.A0X) {
            C59779TxW c59779TxW = this.A0c;
            c59779TxW.A08();
            c59779TxW.A0B(A0E(), c59779TxW.A00);
            c59779TxW.A0C(A0d);
            this.A0X = false;
        }
        return this.A0c;
    }

    public final C59779TxW A0E() {
        A0T();
        if (this.A0T == 0) {
            return this.A0Z.A00;
        }
        C59779TxW c59779TxW = this.A07;
        C24750yX.A0F(c59779TxW);
        return c59779TxW;
    }

    public final C58734Tbl A0F() {
        C58734Tbl c58734Tbl = this.A0C;
        while (c58734Tbl != null && c58734Tbl.A0b) {
            c58734Tbl = c58734Tbl.A0C;
        }
        return c58734Tbl;
    }

    public final Boolean A0G() {
        C56444S6t c56444S6t = this.A0Y.A05;
        if (c56444S6t != null) {
            return Boolean.valueOf(c56444S6t.BZx());
        }
        return null;
    }

    public final List A0H() {
        C56444S6t c56444S6t = this.A0Y.A05;
        C24750yX.A0F(c56444S6t);
        C58734Tbl c58734Tbl = c56444S6t.A06.A04;
        c58734Tbl.A0E().A07();
        boolean z = c56444S6t.A0C;
        C59779TxW c59779TxW = c56444S6t.A03;
        if (z) {
            C59779TxW c59779TxWA0E = c58734Tbl.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
                int i3 = c59779TxW.A00;
                C56444S6t c56444S6t2 = c58734Tbl2.A0Y.A05;
                if (i3 <= i2) {
                    C24750yX.A0F(c56444S6t2);
                    c59779TxW.A0E(c56444S6t2);
                } else {
                    C24750yX.A0F(c56444S6t2);
                    c59779TxW.A01[i2] = c56444S6t2;
                }
            }
            c59779TxW.A09(C59779TxW.A00(c58734Tbl.A0E()), c59779TxW.A00);
            c56444S6t.A0C = false;
        }
        return c59779TxW.A07();
    }

    public final void A0I() {
        this.A0W = this.A0J;
        Integer num = C0RG.A0C;
        this.A0J = num;
        C59779TxW c59779TxWA0E = A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl = (C58734Tbl) objArr[i2];
            if (c58734Tbl.A0J != num) {
                c58734Tbl.A0I();
            }
        }
    }

    public final void A0J() {
        if (this.A0M) {
            TV7 tv7 = this.A0a;
            S7C s7c = tv7.A05;
            S7C s7c2 = tv7.A09.A08;
            this.A0E = null;
            while (true) {
                if (C24750yX.areEqual(s7c, s7c2)) {
                    break;
                }
                if (s7c == null) {
                    s7c = null;
                } else {
                    if (s7c.A09 != null) {
                        this.A0E = s7c;
                        break;
                    }
                    s7c = s7c.A08;
                }
            }
        }
        S7C s7c3 = this.A0E;
        if (s7c3 != null) {
            if (s7c3.A09 == null) {
                throw AnonymousClass001.A0P("layer was not set");
            }
            s7c3.A0l();
        } else {
            C58734Tbl c58734TblA0F = A0F();
            if (c58734TblA0F != null) {
                c58734TblA0F.A0J();
            }
        }
    }

    public final void A0K() {
        TV7 tv7 = this.A0a;
        S80 s80 = tv7.A05;
        for (S7C s7c = tv7.A09; s7c != s80; s7c = s7c.A07) {
            C24750yX.A0K(s7c, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
            if (interfaceC60142UAi != null) {
                interfaceC60142UAi.invalidate();
            }
        }
        InterfaceC60142UAi interfaceC60142UAi2 = s80.A09;
        if (interfaceC60142UAi2 != null) {
            interfaceC60142UAi2.invalidate();
        }
    }

    public final void A0L() {
        if (this.A0b) {
            C58734Tbl c58734TblA0F = A0F();
            if (c58734TblA0F != null) {
                c58734TblA0F.A0L();
                return;
            }
            return;
        }
        if (this.A0D != null) {
            A0B(this, false, true, true);
        } else {
            A0C(this, false, true, true);
        }
    }

    public final void A0M() {
        if (this.A0N) {
            return;
        }
        if (this.A0a.A08.A02 != null || this.A09 != null) {
            this.A0P = true;
            return;
        }
        C59567Tsa c59567Tsa = this.A0V;
        this.A0N = true;
        C03G c03g = new C03G();
        c03g.element = new C59567Tsa();
        C57268Sk1 c57268Sk1 = ((AndroidComposeView) TIq.A00(this)).A0j;
        c57268Sk1.A00(this, new L73(2, this, c03g), c57268Sk1.A07);
        this.A0N = false;
        this.A0V = (C59567Tsa) c03g.element;
        this.A0P = false;
        UCE uceA00 = TIq.A00(this);
        ((AndroidComposeView) uceA00).A0v.A01(c59567Tsa, this);
        uceA00.CTH();
    }

    public final void A0N() {
        C58734Tbl c58734TblA0F;
        if (this.A0J == C0RG.A0C) {
            A08(this);
        }
        C56444S6t c56444S6t = this.A0Y.A05;
        C24750yX.A0F(c56444S6t);
        try {
            c56444S6t.A0H = true;
            if (!c56444S6t.A0G) {
                AbstractC58463THh.A01("replace() called on item that was not placed");
                throw C0RU.createAndThrow();
            }
            c56444S6t.A0E = false;
            boolean zBZx = c56444S6t.BZx();
            C56444S6t.A02(c56444S6t.A04, c56444S6t, c56444S6t.A0B, c56444S6t.A02);
            if (zBZx && !c56444S6t.A0E && (c58734TblA0F = c56444S6t.A06.A04.A0F()) != null) {
                c58734TblA0F.A0c(false);
            }
        } finally {
            c56444S6t.A0H = false;
        }
    }

    public final void A0O() {
        this.A0R = true;
        C59779TxW c59779TxWA0E = A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            ((C58734Tbl) objArr[i2]).A03();
        }
    }

    public final void A0P() {
        if (!this.A0b) {
            this.A0X = true;
            return;
        }
        C58734Tbl c58734TblA0F = A0F();
        if (c58734TblA0F != null) {
            c58734TblA0F.A0P();
        }
    }

    public final void A0Q() {
        C57126Sev c57126Sev = this.A0Z;
        C59779TxW c59779TxW = c57126Sev.A00;
        int i = c59779TxW.A00;
        while (true) {
            i--;
            if (-1 >= i) {
                c57126Sev.A00.A08();
                c57126Sev.A01.invoke();
                return;
            }
            A06((C58734Tbl) c59779TxW.A01[i]);
        }
    }

    public final void A0R() {
        C58734Tbl c58734TblA0F;
        if (this.A0J == C0RG.A0C) {
            A08(this);
        }
        C56445S6u c56445S6u = this.A0Y.A06;
        try {
            c56445S6u.A0V = true;
            if (!c56445S6u.A0U) {
                AbstractC58463THh.A01("replace called on unplaced item");
                throw C0RU.createAndThrow();
            }
            boolean z = c56445S6u.A0L;
            long j = c56445S6u.A05;
            C56445S6u.A02(c56445S6u.A09, c56445S6u, c56445S6u.A0I, c56445S6u.A00, j);
            if (z && !c56445S6u.A0S && (c58734TblA0F = c56445S6u.A0C.A04.A0F()) != null) {
                c58734TblA0F.A0d(false);
            }
        } finally {
        }
    }

    public final void A0S() {
        C59779TxW c59779TxWA0E = A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl = (C58734Tbl) objArr[i2];
            Integer num = c58734Tbl.A0W;
            c58734Tbl.A0J = num;
            if (num != C0RG.A0C) {
                c58734Tbl.A0S();
            }
        }
    }

    public final void A0T() {
        if (this.A0T <= 0 || !this.A0S) {
            return;
        }
        this.A0S = false;
        C59779TxW c59779TxWA02 = this.A07;
        if (c59779TxWA02 == null) {
            c59779TxWA02 = C59779TxW.A02(new C58734Tbl[16]);
            this.A07 = c59779TxWA02;
        }
        c59779TxWA02.A08();
        C59779TxW c59779TxW = this.A0Z.A00;
        Object[] objArr = c59779TxW.A01;
        int i = c59779TxW.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl = (C58734Tbl) objArr[i2];
            if (c58734Tbl.A0b) {
                c59779TxWA02.A0B(c58734Tbl.A0E(), c59779TxWA02.A00);
            } else {
                c59779TxWA02.A0E(c58734Tbl);
            }
        }
        C58452TGr c58452TGr = this.A0Y;
        c58452TGr.A06.A0K = true;
        C56444S6t c56444S6t = c58452TGr.A05;
        if (c56444S6t != null) {
            c56444S6t.A0C = true;
        }
    }

    public final void A0U(int i) {
        C58734Tbl c58734TblA0F;
        int i2;
        int i3 = this.A01;
        if (i3 != i) {
            if (i > 0) {
                if (i3 == 0 && (c58734TblA0F = A0F()) != null) {
                    i2 = c58734TblA0F.A01 + 1;
                    c58734TblA0F.A0U(i2);
                }
            } else if (i == 0 && i3 > 0 && (c58734TblA0F = A0F()) != null) {
                i2 = c58734TblA0F.A01 - 1;
                c58734TblA0F.A0U(i2);
            }
            this.A01 = i;
        }
    }

    public final void A0V(int i, int i2) {
        if (i2 < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("count (", ") must be greater than 0", i2));
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            C57126Sev c57126Sev = this.A0Z;
            A06((C58734Tbl) c57126Sev.A00.A01[i3]);
            c57126Sev.A00.A06(i3);
            c57126Sev.A01.invoke();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void A0W(int i, int i2, int i3) {
        if (i != i2) {
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = i;
                if (i > i2) {
                    i5 = i + i4;
                }
                int i6 = i2 + i4;
                if (i <= i2) {
                    i6 = (i2 + i3) - 2;
                }
                C57126Sev c57126Sev = this.A0Z;
                Object objA06 = c57126Sev.A00.A06(i5);
                c57126Sev.A01.invoke();
                c57126Sev.A00.A0A(i6, objA06);
                c57126Sev.A01.invoke();
            }
            A0P();
            A04();
            A0L();
        }
    }

    public final void A0X(UB7 ub7, GraphicsLayer graphicsLayer) {
        try {
            this.A0a.A09.A0q(ub7, graphicsLayer);
        } catch (Throwable th) {
            A0b(th);
            throw C0RU.createAndThrow();
        }
    }

    public final void A0Y(C59767TxJ c59767TxJ, long j, boolean z) {
        TV7 tv7 = this.A0a;
        tv7.A09.A0t(c59767TxJ, S7C.A0O, 1, S7C.A07(tv7.A09, j), z);
    }

    public final void A0Z(C58734Tbl c58734Tbl, int i) {
        if (c58734Tbl.A0C != null && c58734Tbl.A0F != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot insert ");
            sbA0k.append(c58734Tbl);
            sbA0k.append(" because it already has a parent or an owner. This tree: ");
            sbA0k.append(A01(0));
            sbA0k.append(" Other tree: ");
            C58734Tbl c58734Tbl2 = c58734Tbl.A0C;
            AbstractC58463THh.A01(AnonymousClass001.A0e(c58734Tbl2 != null ? c58734Tbl2.A01(0) : null, sbA0k));
            throw C0RU.createAndThrow();
        }
        c58734Tbl.A0C = this;
        C57126Sev c57126Sev = this.A0Z;
        c57126Sev.A00.A0A(i, c58734Tbl);
        c57126Sev.A01.invoke();
        A0P();
        if (c58734Tbl.A0b) {
            this.A0T++;
        }
        A04();
        UCE uce = this.A0F;
        if (uce != null) {
            c58734Tbl.A0a(uce);
        }
        if (c58734Tbl.A0Y.A00 > 0) {
            C58452TGr c58452TGr = this.A0Y;
            c58452TGr.A03(c58452TGr.A00 + 1);
        }
        if (c58734Tbl.A01 > 0) {
            A0U(this.A01 + 1);
        }
    }

    public final void A0a(UCE uce) {
        StringBuilder sbA0k;
        String strA01;
        C58734Tbl c58734Tbl;
        C59567Tsa c59567TsaBCx;
        if (this.A0F == null) {
            strA01 = null;
            C58734Tbl c58734Tbl2 = this.A0C;
            if (c58734Tbl2 == null || C24750yX.areEqual(c58734Tbl2.A0F, uce)) {
                C58734Tbl c58734TblA0F = A0F();
                if (c58734TblA0F == null) {
                    C58452TGr c58452TGr = this.A0Y;
                    c58452TGr.A06.A0L = true;
                    C56444S6t c56444S6t = c58452TGr.A05;
                    if (c56444S6t != null) {
                        c56444S6t.A08 = C0RG.A00;
                    }
                }
                TV7 tv7 = this.A0a;
                tv7.A09.A08 = c58734TblA0F != null ? c58734TblA0F.A0a.A05 : null;
                this.A0F = uce;
                this.A00 = (c58734TblA0F != null ? c58734TblA0F.A00 : -1) + 1;
                UCC ucc = this.A09;
                if (ucc != null) {
                    A05(ucc);
                }
                this.A09 = null;
                AndroidComposeView androidComposeView = (AndroidComposeView) uce;
                androidComposeView.A0Q.A06(this.A02, this);
                C58734Tbl c58734Tbl3 = this.A0C;
                if (c58734Tbl3 == null || (c58734Tbl = c58734Tbl3.A0D) == null) {
                    c58734Tbl = this.A0D;
                }
                A07(c58734Tbl);
                if (this.A0D == null && tv7.A09(512)) {
                    A07(this);
                }
                if (!this.A0O) {
                    for (AbstractC58722TbZ abstractC58722TbZ = tv7.A03; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
                        abstractC58722TbZ.A08();
                    }
                }
                C59779TxW c59779TxW = this.A0Z.A00;
                Object[] objArr = c59779TxW.A01;
                int i = c59779TxW.A00;
                for (int i2 = 0; i2 < i; i2++) {
                    ((C58734Tbl) objArr[i2]).A0a(uce);
                }
                if (!this.A0O) {
                    tv7.A07();
                }
                A0L();
                if (c58734TblA0F != null) {
                    c58734TblA0F.A0L();
                }
                this.A0Y.A02();
                if (!this.A0O && tv7.A09(8)) {
                    A0M();
                }
                A8Q a8q = androidComposeView.A0X;
                if (a8q == null || (c59567TsaBCx = BCx()) == null || !c59567TsaBCx.A03.A05(T9h.A04)) {
                    return;
                }
                a8q.A03.A05(this.A02);
                ((C58645TaI) a8q.A04).A00.notifyViewVisibilityChanged(a8q.A01, this.A02, true);
                return;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Attaching to a different owner(");
            sbA0k.append(uce);
            sbA0k.append(") than the parent's owner(");
            C58734Tbl c58734TblA0F2 = A0F();
            sbA0k.append(c58734TblA0F2 != null ? c58734TblA0F2.A0F : null);
            sbA0k.append("). This tree: ");
            sbA0k.append(A01(0));
            sbA0k.append(" Parent tree: ");
            C58734Tbl c58734Tbl4 = this.A0C;
            if (c58734Tbl4 != null) {
                strA01 = c58734Tbl4.A01(0);
            }
        } else {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot attach ");
            sbA0k.append(this);
            sbA0k.append(" as it already is attached.  Tree: ");
            strA01 = A01(0);
        }
        AbstractC58463THh.A01(AnonymousClass001.A0e(strA01, sbA0k));
        throw C0RU.createAndThrow();
    }

    public final void A0b(Throwable th) {
        InterfaceC60083U7a interfaceC60083U7a = (InterfaceC60083U7a) TUZ.A05(AbstractC58479TIj.A00, (S52) this.A06);
        if (interfaceC60083U7a == null) {
            throw th;
        }
        interfaceC60083U7a.AAU(this, th);
        throw th;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x006e, code lost:
    
        if (r1.A0Q != true) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0c(boolean z) {
        UCE uce;
        TFj tFj;
        Integer num;
        if (this.A0b || (uce = this.A0F) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) uce;
        TVt tVt = androidComposeView.A0i;
        C58452TGr c58452TGr = this.A0Y;
        int iIntValue = c58452TGr.A07.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 0) {
                if (iIntValue == 3) {
                    return;
                }
                if (iIntValue != 2 && iIntValue != 4) {
                    throw C18N.A16();
                }
            }
            if ((c58452TGr.A0G || c58452TGr.A0E) && !z) {
                return;
            }
            c58452TGr.A0E = true;
            c58452TGr.A0F = true;
            C56445S6u c56445S6u = c58452TGr.A06;
            c56445S6u.A0O = true;
            c56445S6u.A0P = true;
            if (this.A0O) {
                return;
            }
            C58734Tbl c58734TblA0F = A0F();
            if (C18O.A1Y(A0G(), true)) {
                if (c58734TblA0F != null) {
                    C58452TGr c58452TGr2 = c58734TblA0F.A0Y;
                    if (c58452TGr2.A0G || c58452TGr2.A0E) {
                    }
                    tFj.A01(this, num);
                }
                tFj = tVt.A02;
                num = C0RG.A01;
                tFj.A01(this, num);
            } else if (c58452TGr.A06.A0L) {
                if (c58734TblA0F != null) {
                    C56445S6u c56445S6u2 = c58734TblA0F.A0Y.A06;
                    if (!c56445S6u2.A0O) {
                    }
                }
                tFj = tVt.A02;
                num = C0RG.A0N;
                tFj.A01(this, num);
            }
            if (tVt.A06) {
                return;
            }
            AndroidComposeView.A0C(null, androidComposeView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0d(boolean z) {
        UCE uce;
        boolean z2;
        boolean z3;
        if (this.A0b || (uce = this.A0F) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) uce;
        TVt tVt = androidComposeView.A0i;
        C58452TGr c58452TGr = this.A0Y;
        int iIntValue = c58452TGr.A07.intValue();
        if (iIntValue == 1 || iIntValue == 0 || iIntValue == 3 || iIntValue == 2) {
            return;
        }
        if (iIntValue != 4) {
            throw C18N.A16();
        }
        C58734Tbl c58734TblA0F = A0F();
        if (c58734TblA0F != null) {
            z2 = c58734TblA0F.A0Y.A06.A0L;
        }
        if (!z) {
            C56445S6u c56445S6u = c58452TGr.A06;
            if (c56445S6u.A0Q) {
                return;
            }
            if (c56445S6u.A0O && (z3 = c56445S6u.A0L) == z2 && z3 == c56445S6u.A0M) {
                return;
            }
        }
        C56445S6u c56445S6u2 = c58452TGr.A06;
        c56445S6u2.A0O = true;
        c56445S6u2.A0P = true;
        if (!this.A0O && c56445S6u2.A0M && z2) {
            if (c58734TblA0F != null) {
                C56445S6u c56445S6u3 = c58734TblA0F.A0Y.A06;
                if (!c56445S6u3.A0O && !c56445S6u3.A0Q) {
                    tVt.A02.A01(this, C0RG.A0N);
                }
            }
            if (tVt.A06) {
                return;
            }
            AndroidComposeView.A0C(null, androidComposeView);
        }
    }

    @Override // p000X.InterfaceC60090U7k
    public void AVO() {
        boolean z;
        if (this.A0D != null) {
            z = true;
            A0B(this, false, false, true);
        } else {
            z = true;
            A0C(this, false, false, true);
        }
        C56445S6u c56445S6u = this.A0Y.A06;
        if (!c56445S6u.A0R) {
            UCE uce = this.A0F;
            if (uce != null) {
                uce.Bjv(z);
                return;
            }
            return;
        }
        long j = ((TUX) c56445S6u).A04;
        UCE uce2 = this.A0F;
        if (uce2 != null) {
            uce2.Bjw(this, j);
        }
    }

    @Override // p000X.InterfaceC21921Acf
    public C59567Tsa BCx() {
        if (this.A0F == null || this.A0O || !this.A0a.A09(8)) {
            return null;
        }
        return this.A0V;
    }

    @Override // p000X.InterfaceC21919Acd
    public boolean BcT() {
        return this.A0F != null;
    }

    @Override // p000X.U95
    public void Bzb() {
        C58602TZa c58602TZa = this.A0A;
        if (c58602TZa != null) {
            C58602TZa.A04(c58602TZa, true);
        }
        this.A0O = true;
        A0A(this);
        UCE uce = this.A0F;
        if (uce != null) {
            this.A0V = null;
            this.A0P = false;
            AndroidComposeView androidComposeView = (AndroidComposeView) uce;
            androidComposeView.A0w.A07(this);
            A8Q a8q = androidComposeView.A0X;
            if (a8q != null) {
                S1G s1g = a8q.A03;
                int i = this.A02;
                if (s1g.A06(i)) {
                    U65 u65 = a8q.A04;
                    ((C58645TaI) u65).A00.notifyViewVisibilityChanged(a8q.A01, i, false);
                }
            }
        }
    }

    @Override // p000X.U95
    public void COi() {
        C58602TZa c58602TZa = this.A0A;
        if (c58602TZa != null) {
            c58602TZa.COi();
        }
        TV7 tv7 = this.A0a;
        S7C s7c = ((S7C) tv7.A05).A07;
        for (S7C s7c2 = tv7.A09; !C24750yX.areEqual(s7c2, s7c) && s7c2 != null; s7c2 = s7c2.A07) {
            s7c2.A0F = true;
            s7c2.A0L.invoke();
            s7c2.A0o();
            if (s7c2.A01 != 0) {
                s7c2.A0K.A0O();
            }
        }
    }

    @Override // p000X.UBZ
    public void CyP(InterfaceC60178UCi interfaceC60178UCi) {
        if (C24750yX.areEqual(this.A0H, interfaceC60178UCi)) {
            return;
        }
        this.A0H = interfaceC60178UCi;
        A0L();
        C58734Tbl c58734TblA0F = A0F();
        if (c58734TblA0F != null) {
            c58734TblA0F.A0J();
        }
        A0K();
        for (AbstractC58722TbZ abstractC58722TbZ = this.A0a.A03; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            if (abstractC58722TbZ instanceof S6O) {
                ((S6O) abstractC58722TbZ).Cs2();
            } else if (abstractC58722TbZ instanceof S6C) {
                S6C.A01((S6C) abstractC58722TbZ);
            } else if (abstractC58722TbZ instanceof HoverableNode) {
                HoverableNode.A02((HoverableNode) abstractC58722TbZ);
            } else if (abstractC58722TbZ instanceof DragGestureNode) {
                DragGestureNode dragGestureNode = (DragGestureNode) abstractC58722TbZ;
                if (dragGestureNode instanceof S4A) {
                    S4A s4a = (S4A) dragGestureNode;
                    s4a.CeB();
                    S4A.A00(s4a);
                    MouseWheelScrollingLogic mouseWheelScrollingLogic = s4a.A04;
                    if (mouseWheelScrollingLogic != null) {
                        mouseWheelScrollingLogic.A03 = TVU.A02(s4a).A0H;
                    }
                } else {
                    dragGestureNode.CeB();
                }
            } else if (abstractC58722TbZ instanceof S77) {
                ((S77) abstractC58722TbZ).CeB();
            }
        }
    }

    @Override // p000X.UBZ
    public void D0a(EnumC56738STv enumC56738STv) {
        S75 s75;
        boolean zA01;
        if (this.A0I != enumC56738STv) {
            this.A0I = enumC56738STv;
            A0L();
            C58734Tbl c58734TblA0F = A0F();
            if (c58734TblA0F != null) {
                c58734TblA0F.A0J();
            }
            A0K();
            for (AbstractC58722TbZ abstractC58722TbZ = this.A0a.A03; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
                if ((abstractC58722TbZ instanceof S75) && s75.A0C != (zA01 = S75.A01((s75 = (S75) abstractC58722TbZ)))) {
                    s75.A0C = zA01;
                    InterfaceC60138UAd interfaceC60138UAd = s75.A07;
                    EnumC56735STs enumC56735STs = s75.A05;
                    boolean z = s75.A0D;
                    s75.A0H(z ? s75.A00 : s75.A01, s75.A03, s75.A04, enumC56735STs, interfaceC60138UAd, s75.A08, z, s75.A0A, s75.A0B);
                }
            }
        }
    }

    @Override // p000X.UBZ
    @NeverInline
    public void D19(InterfaceC60140UAg interfaceC60140UAg) {
        if (C24750yX.areEqual(this.A0B, interfaceC60140UAg)) {
            return;
        }
        this.A0B = interfaceC60140UAg;
        C57125Seu c57125Seu = this.A0U;
        if (c57125Seu != null) {
            c57125Seu.A00.D60(interfaceC60140UAg);
        }
        A0L();
    }

    @Override // p000X.UBZ
    public void D1R(UCC ucc) {
        String str;
        if (this.A0b && this.A08 != UCC.A00) {
            str = "Modifiers are not supported on virtual LayoutNodes";
        } else {
            if (!this.A0O) {
                if (this.A0F == null) {
                    this.A09 = ucc;
                    return;
                }
                A05(ucc);
                if (this.A0P) {
                    A0M();
                    return;
                }
                return;
            }
            str = "modifier is updated when deactivated";
        }
        throw AnonymousClass001.A0L(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // p000X.UBZ
    public void D6c(UAj uAj) {
        if (C24750yX.areEqual(this.A0G, uAj)) {
            return;
        }
        this.A0G = uAj;
        AbstractC58722TbZ abstractC58722TbZ = this.A0a.A03;
        if ((abstractC58722TbZ.A00 & 16) != 0) {
            do {
                if ((abstractC58722TbZ.A01 & 16) != 0) {
                    C59779TxW c59779TxWA0V = null;
                    AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ;
                    do {
                        if (abstractC56408S5cA0W instanceof InterfaceC60170UCa) {
                            ((InterfaceC60170UCa) abstractC56408S5cA0W).CeB();
                        } else if ((abstractC56408S5cA0W.A01 & 16) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                            AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA0W.A00;
                            int i = 0;
                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                            while (abstractC58722TbZ2 != null) {
                                if ((abstractC58722TbZ2.A01 & 16) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC56408S5cA0W = abstractC58722TbZ2;
                                    } else {
                                        c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                        abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                        c59779TxWA0V.A0E(abstractC58722TbZ2);
                                    }
                                }
                                abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                                abstractC56408S5cA0W = abstractC56408S5cA0W;
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                    } while (abstractC56408S5cA0W != 0);
                }
                if ((abstractC58722TbZ.A00 & 16) == 0) {
                    return;
                } else {
                    abstractC58722TbZ = abstractC58722TbZ.A02;
                }
            } while (abstractC58722TbZ != null);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC57414Sms.A00(this));
        sbA0k.append(" children: ");
        sbA0k.append(C59779TxW.A00(A0E()));
        sbA0k.append(" measurePolicy: ");
        sbA0k.append(this.A0B);
        sbA0k.append(" deactivated: ");
        sbA0k.append(this.A0O);
        return sbA0k.toString();
    }

    public C58734Tbl() {
        this(false, AbstractC58484TIv.A00.addAndGet(1));
    }
}
