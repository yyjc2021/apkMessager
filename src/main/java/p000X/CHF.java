package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CHF extends AbstractC188148tm {
    public static final EnumC45451zD A0H = EnumC45451zD.A05;
    public static final EnumC45451zD A0I = EnumC45451zD.A04;
    public final FbUserSession A00;
    public final AnonymousClass873 A01;
    public final ThreadKey A02;
    public final C26955CmJ A03;
    public final MigColorScheme A04;
    public final InterfaceC22034AeW A05;
    public final InterfaceC875945w A06;
    public final InterfaceC22138AgO A07;
    public final C2YN A08;
    public final InterfaceC22278Aiy A09;
    public final InterfaceC22290AjA A0A;
    public final AbstractC187958sr A0B;
    public final InterfaceC22078AfE A0C;
    public final E95 A0D;
    public final C6SF A0E;
    public final InterfaceC44803L6i A0F;
    public final Function1 A0G;

    public CHF(FbUserSession fbUserSession, ThreadKey threadKey, C26955CmJ c26955CmJ, MigColorScheme migColorScheme, InterfaceC22034AeW interfaceC22034AeW, InterfaceC875945w interfaceC875945w, InterfaceC22138AgO interfaceC22138AgO, C2YN c2yn, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22290AjA interfaceC22290AjA, AbstractC187958sr abstractC187958sr, InterfaceC22078AfE interfaceC22078AfE, E95 e95, InterfaceC44803L6i interfaceC44803L6i) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(threadKey, migColorScheme, interfaceC22290AjA, c2yn, interfaceC875945w);
        AbstractC22362AkN.A1U(interfaceC22078AfE, interfaceC22278Aiy, abstractC187958sr);
        C24750yX.A0G(interfaceC22138AgO, 14);
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = migColorScheme;
        this.A0A = interfaceC22290AjA;
        this.A08 = c2yn;
        this.A06 = interfaceC875945w;
        this.A0C = interfaceC22078AfE;
        this.A09 = interfaceC22278Aiy;
        this.A0B = abstractC187958sr;
        this.A0D = e95;
        this.A05 = interfaceC22034AeW;
        this.A03 = c26955CmJ;
        this.A0F = interfaceC44803L6i;
        this.A07 = interfaceC22138AgO;
        this.A0G = AbstractC144746pK.A01;
        this.A01 = new AnonymousClass873(C18O.A0g(threadKey));
        this.A0E = new C6SF();
    }

    public static final C23907BQk A00(C42864KOm c42864KOm) {
        String str;
        Uri uri;
        String str2;
        Uri uriA04;
        String str3;
        C41767JnC c41767JnC = c42864KOm.A01;
        String strA00 = AbstractC26616Cgg.A00(Long.valueOf(c41767JnC.A02), c41767JnC.A03, c41767JnC.A04);
        String str4 = "";
        if (strA00 == null) {
            strA00 = "";
        }
        Uri uriA042 = null;
        try {
            uriA042 = C0C4.A04(strA00);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA042 != null) {
            C41767JnC c41767JnC2 = c42864KOm.A00;
            String strA002 = AbstractC26616Cgg.A00(Long.valueOf(c41767JnC2.A02), c41767JnC2.A03, c41767JnC2.A04);
            if (strA002 == null) {
                strA002 = "";
            }
            try {
                Uri uriA043 = C0C4.A04(strA002);
                if (uriA043 != null) {
                    int i = (int) c41767JnC.A00;
                    int i2 = (int) c41767JnC.A01;
                    JZI jzi = c42864KOm.A02;
                    if (jzi != null) {
                        str = jzi.A02;
                        uri = jzi.A00;
                        str2 = jzi.A03;
                        C41767JnC c41767JnC3 = jzi.A01;
                        if (c41767JnC3 != null && (str3 = c41767JnC3.A03) != null) {
                            str4 = str3;
                        }
                    } else {
                        str = null;
                        uri = null;
                        str2 = null;
                    }
                    try {
                        uriA04 = C0C4.A04(str4);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                        uriA04 = null;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    Integer numValueOf2 = Integer.valueOf(i);
                    C23907BQk c23907BQk = new C23907BQk();
                    c23907BQk.A03 = uriA042;
                    c23907BQk.A05 = numValueOf;
                    c23907BQk.A04 = numValueOf2;
                    c23907BQk.A00 = uriA043;
                    c23907BQk.A08 = str;
                    c23907BQk.A07 = str2;
                    c23907BQk.A02 = uri;
                    c23907BQk.A01 = uriA04;
                    c23907BQk.A06 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c23907BQk;
                }
            } catch (SecurityException | UnsupportedOperationException unused3) {
            }
        }
        return null;
    }

    public static final void A01(C26u c26u, C1H4 c1h4, EnumC45451zD enumC45451zD) {
        C26u c26uA00 = C26D.A00(c26u.A01);
        AbstractC93744aC.A1D(c26uA00, enumC45451zD);
        c26uA00.A2P(c1h4);
        c26u.A2O(c26uA00);
    }

    public static final boolean A02(ThreadKey threadKey, AnonymousClass473 anonymousClass473) {
        if (threadKey.A13()) {
            return false;
        }
        return C18N.A1X(C1CO.A08(), 36325351627381036L) || C18N.A1X(C1CO.A0A(anonymousClass473), 36325351627708721L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    @Override // p000X.AbstractC188148tm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C1GB A03(C188138tl c188138tl, C41681s6 c41681s6, Object obj) throws NoSuchMethodException, SecurityException {
        C1GB c38580IQw;
        C40348JAr c40348JAr;
        C42868KOq c42868KOq;
        EnumC40033Iyx enumC40033Iyx;
        EnumC40033Iyx enumC40033Iyx2;
        C142726lw c142726lw = (C142726lw) obj;
        boolean z = false;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c142726lw);
        InterfaceC44803L6i interfaceC44803L6i = this.A0F;
        if (interfaceC44803L6i != null) {
            C82K.A00 = C18N.A17(AbstractC93744aC.A0n(this.A02), interfaceC44803L6i);
        }
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        Integer num = null;
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        AbstractC165617oR.A1C(c26uA0X, EnumC45451zD.A05);
        C9DC c9dcA01 = AbstractC210189zT.A01(c142726lw);
        if (c9dcA01 != null) {
            Object obj2 = c188138tl.A01;
            ThreadKey threadKey = this.A02;
            C40977Ja7 c40977Ja7A09 = this.A0E.A09(c9dcA01);
            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c188138tl.A02;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            if (!abstractC187088rA.A0F) {
                boolean z2 = AbstractC22355AkG.A1Z(fbUserSession, abstractC187088rA.A05.A06);
                C28557Dcl c28557Dcl = new C28557Dcl(c188138tl, this, c40977Ja7A09);
                C41780JnQ c41780JnQA00 = C41691Jls.A06.A00(fbUserSession);
                boolean zA0G = C6EI.A0G(interfaceC164647mX);
                if (A02(threadKey, fbUserSession)) {
                    boolean zA1Y = C18O.A1Y(obj2, zA0Q);
                    if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325351627708721L)) {
                        int iA08 = C18N.A08(C1CO.A0B(fbUserSession, 0), 36606826604470267L);
                        C42867KOp c42867KOp = new C42867KOp();
                        c42867KOp.A00 = iA08;
                        c42868KOq = c42867KOp;
                    } else {
                        C42868KOq c42868KOq2 = new C42868KOq();
                        c42868KOq2.A00 = 0.65d;
                        c42868KOq = c42868KOq2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C42868KOq c42868KOq3 = c42868KOq;
                    if (z2) {
                        enumC40033Iyx = EnumC40033Iyx.A2U;
                        enumC40033Iyx2 = EnumC40033Iyx.A3j;
                    } else {
                        enumC40033Iyx = EnumC40033Iyx.A2Q;
                        enumC40033Iyx2 = EnumC40033Iyx.A3i;
                    }
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(57.0d);
                    Float fValueOf = Float.valueOf(12.0f);
                    EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0h;
                    c40348JAr = new C40348JAr();
                    c40348JAr.A03 = enumC40033Iyx;
                    c40348JAr.A01 = c42868KOq3;
                    c40348JAr.A06 = zA1Y;
                    c40348JAr.A08 = zA0Q;
                    c40348JAr.A05 = fValueOf;
                    c40348JAr.A04 = enumC40028Iys;
                    c40348JAr.A07 = zA0Q;
                    c40348JAr.A02 = enumC40033Iyx2;
                    c40348JAr.A00 = jDoubleToRawLongBits;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c40348JAr = null;
                }
                C40348JAr c40348JAr2 = c40348JAr;
                c38580IQw = new C38580IQw(fbUserSession, c28557Dcl, new C28558Dcm(c188138tl, threadKey, this, fbUserSession), this.A01, new C41780JnQ(c40348JAr2, c41780JnQA00.A01, c41780JnQA00.A02, c41780JnQA00.A03, AbstractC93744aC.A0n(threadKey), zA0G, c41780JnQA00.A09, c41780JnQA00.A08, c41780JnQA00.A06, zA0Q, c41780JnQA00.A07, z2), c40977Ja7A09);
            }
        } else {
            for (C194969Hl c194969Hl : c142726lw.A00) {
                if (C194969Hl.A00(4, c194969Hl)) {
                    MigColorScheme migColorScheme = this.A04;
                    InterfaceC22290AjA interfaceC22290AjA = this.A0A;
                    AbstractC187958sr abstractC187958sr = this.A0B;
                    InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) c188138tl.A02;
                    C40937JYr c40937JYr = (C40937JYr) c194969Hl.A00;
                    A01(c26uA0X, new C9OO(fbUserSession, migColorScheme, (Capabilities) c188138tl.A00, interfaceC164647mX2, interfaceC22290AjA, abstractC187958sr, num, c40937JYr.A00, c40937JYr.A01, 1792, z), A0I);
                } else if (C194969Hl.A00(5, c194969Hl)) {
                    KOR kor = (KOR) c194969Hl.A00;
                    AnonymousClass873 anonymousClass873 = this.A01;
                    C24750yX.A0G(kor, 2);
                    C24311Bdk c24311Bdk = new C24311Bdk();
                    c24311Bdk.A01 = fbUserSession;
                    c24311Bdk.A02 = kor;
                    c24311Bdk.A00 = anonymousClass873;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A01(c26uA0X, c24311Bdk, A0H);
                } else if (C194969Hl.A00(zA0Q ? 1 : 0, c194969Hl)) {
                    KOQ koq = (KOQ) c194969Hl.A00;
                    AnonymousClass873 anonymousClass8732 = this.A01;
                    C24750yX.A0G(koq, 2);
                    C24310Bdj c24310Bdj = new C24310Bdj();
                    c24310Bdj.A01 = fbUserSession;
                    c24310Bdj.A02 = koq;
                    c24310Bdj.A00 = anonymousClass8732;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A01(c26uA0X, c24310Bdj, A0H);
                } else if (C194969Hl.A00(3, c194969Hl)) {
                    A01(c26uA0X, new IP5(this.A01, this.A04, this.A0D, (List) c194969Hl.A00), A0H);
                } else if (C194969Hl.A00(2, c194969Hl)) {
                    C44101wk c44101wk = new C44101wk(c41681s6);
                    C2YN c2yn = this.A08;
                    InterfaceC875945w interfaceC875945w = this.A06;
                    InterfaceC22078AfE interfaceC22078AfE = this.A0C;
                    List list = (List) c194969Hl.A00;
                    AnonymousClass873 anonymousClass8733 = this.A01;
                    C24750yX.A0G(c2yn, 3);
                    C24750yX.A0G(interfaceC875945w, 4);
                    AbstractC22361AkM.A0z(5, interfaceC22078AfE, list, anonymousClass8733);
                    C24751Bkq c24751Bkq = new C24751Bkq();
                    c24751Bkq.A00 = fbUserSession;
                    c24751Bkq.A03 = c44101wk;
                    c24751Bkq.A05 = c2yn;
                    c24751Bkq.A04 = interfaceC875945w;
                    c24751Bkq.A06 = interfaceC22078AfE;
                    c24751Bkq.A02 = c188138tl;
                    c24751Bkq.A07 = list;
                    c24751Bkq.A01 = anonymousClass8733;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA0X.A2P(c24751Bkq);
                } else if (C194969Hl.A00(0, c194969Hl)) {
                    J94 j94 = (J94) c194969Hl.A00;
                    AnonymousClass873 anonymousClass8734 = this.A01;
                    C24750yX.A0G(j94, zA0Q ? 1 : 0);
                    C24162BbL c24162BbL = new C24162BbL();
                    c24162BbL.A01 = j94;
                    c24162BbL.A00 = anonymousClass8734;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A01(c26uA0X, c24162BbL, A0H);
                } else if (C194969Hl.A00(6, c194969Hl)) {
                    continue;
                } else {
                    if (!C194969Hl.A00(7, c194969Hl)) {
                        throw C18N.A16();
                    }
                    C44101wk c44101wk2 = new C44101wk(c41681s6);
                    MigColorScheme migColorScheme2 = this.A04;
                    C2YN c2yn2 = this.A08;
                    InterfaceC875945w interfaceC875945w2 = this.A06;
                    InterfaceC22078AfE interfaceC22078AfE2 = this.A0C;
                    List list2 = (List) c194969Hl.A00;
                    C24750yX.A0G(migColorScheme2, 2);
                    AbstractC22361AkM.A0y(3, c2yn2, interfaceC875945w2, interfaceC22078AfE2);
                    C24750yX.A0G(list2, 7);
                    C24714BkF c24714BkF = new C24714BkF();
                    c24714BkF.A01 = c44101wk2;
                    c24714BkF.A02 = migColorScheme2;
                    c24714BkF.A04 = c2yn2;
                    c24714BkF.A03 = interfaceC875945w2;
                    c24714BkF.A05 = interfaceC22078AfE2;
                    c24714BkF.A00 = c188138tl;
                    c24714BkF.A06 = list2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A01(c26uA0X, c24714BkF, A0H);
                }
            }
            c38580IQw = c26uA0X.A00;
        }
        InterfaceC164647mX interfaceC164647mX3 = (InterfaceC164647mX) c188138tl.A02;
        InterfaceC22290AjA interfaceC22290AjA2 = this.A0A;
        Context contextA00 = C41681s6.A00(c41681s6);
        int iAzL = interfaceC22290AjA2.AzL(contextA00, interfaceC164647mX3);
        return new C169377vq(fbUserSession, c38580IQw, new C44101wk(c41681s6), this.A09, (String) this.A0G.invoke(interfaceC164647mX3), interfaceC22290AjA2.AzO(contextA00, interfaceC164647mX3), iAzL, 255);
    }
}
