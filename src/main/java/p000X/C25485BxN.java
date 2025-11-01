package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxN */
/* loaded from: classes6.dex */
public final class C25485BxN extends AbstractC63432tz {
    public static final C4FK A0Q;
    public static final InterfaceC44603KzN A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4FK A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4CK A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A09;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0A;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0B;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0C;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4If A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC118555i8 A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30112E8y A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Object A0I;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0J;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0K;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    static {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A08 = false;
        A0R = c2sw.ACS();
        A0Q = new C51992Sc();
    }

    public C25485BxN() {
        super("ContentSearchResultsComponent");
        this.A00 = 2132020796;
        this.A03 = A0Q;
        this.A01 = 2132344837;
        this.A0F = A0R;
    }

    public static BZ0 A05(C41681s6 c41681s6) {
        C25485BxN c25485BxN = new C25485BxN();
        BZ0 bz0 = new BZ0(c25485BxN, c41681s6, 0, 0);
        bz0.A03 = new String[]{"contentSearchLoader", "fbUserSession", "initialQuery", "loaderServiceKey", "mediaItemSize", "renderResultEventHandler"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        bz0.A02 = bitSetA1D;
        bz0.A01 = c25485BxN;
        bz0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz0;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 1063035361) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C27201CqW c27201CqW = (C27201CqW) ((JTJ) obj).A03;
            C25485BxN c25485BxN = (C25485BxN) c4aq;
            C25557ByX c25557ByX = (C25557ByX) AbstractC165617oR.A0K(c41681s6);
            C89744Gn c89744Gn2 = c25485BxN.A0D;
            C89744Gn c89744Gn3 = c25485BxN.A0A;
            C89744Gn c89744Gn4 = c25485BxN.A09;
            List<C1GB> list = c25485BxN.A0K;
            c25557ByX.A01.set(c27201CqW);
            if (c27201CqW != null) {
                ImmutableList immutableList = c27201CqW.A00;
                if (!immutableList.isEmpty()) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (list != null) {
                        for (C1GB c1gb : list) {
                            C51502Pv c51502PvA00 = C2Pu.A00(new C44101wk(c41681s6));
                            c51502PvA00.A05(c1gb);
                            arrayListA0t.add(c51502PvA00);
                        }
                    }
                    C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                    if (!arrayListA0t.isEmpty()) {
                        for (int i2 = 0; i2 < arrayListA0t.size(); i2++) {
                            C4DK c4dk = (C4DK) arrayListA0t.get(i2);
                            if (c4dk != null) {
                                c45131yYA0W.A00.A00.add(c4dk.A01());
                            }
                        }
                    }
                    AbstractC22352AkD.A1I(c41681s6);
                    C2Q0 c2q0 = new C2Q0();
                    c2q0.A05 = immutableList;
                    c2q0.A02 = c89744Gn2;
                    c2q0.A00 = c89744Gn4;
                    c2q0.A01 = c89744Gn3;
                    c45131yYA0W.A01(c2q0);
                    return c45131yYA0W.A00;
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25557ByX c25557ByX = (C25557ByX) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A05;
        InterfaceC30112E8y interfaceC30112E8y = this.A0H;
        String str = this.A0J;
        int i = this.A02;
        Object obj = this.A0I;
        InterfaceC44603KzN interfaceC44603KzN = this.A0F;
        C89744Gn c89744Gn = this.A0C;
        C89744Gn c89744Gn2 = this.A0B;
        C1GB c1gbA2N = this.A06;
        C1GB c1gb = this.A08;
        int i2 = this.A00;
        C1GB c1gbA2N2 = this.A07;
        boolean z = this.A0P;
        C4FK c4fk = this.A03;
        List list = this.A0L;
        InterfaceC118555i8 interfaceC118555i8 = this.A0G;
        boolean z2 = this.A0N;
        boolean z3 = this.A0O;
        C4If c4If = this.A0E;
        boolean z4 = this.A0M;
        C4CK c4ck = c25557ByX.A00;
        AbstractC22352AkD.A1I(c41681s6);
        C25630Bzi c25630Bzi = new C25630Bzi();
        c25630Bzi.A00 = fbUserSession;
        c25630Bzi.A06 = obj;
        c25630Bzi.A07 = str;
        c25630Bzi.A05 = interfaceC30112E8y;
        c25630Bzi.A02 = c89744Gn;
        c25630Bzi.A01 = c89744Gn2;
        c25630Bzi.A03 = c41681s6.A0D(C25485BxN.class, "ContentSearchResultsComponent", 1063035361);
        c25630Bzi.A08 = z3;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2W(c25630Bzi);
        c2SdA05.A2Y(interfaceC44603KzN);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0O = interfaceC118555i8;
        c2sv.A0d = z2;
        c2sv.A03 = z4 ? 2 : 0;
        if (c1gbA2N == null) {
            C2IM c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A2W();
            c2imA05.A2r(i2);
            c2imA05.A2t(C01882._name_removed__res_0x7f190031);
            c2imA05.A2q(C01872._name_removed__res_0x7f1800dd);
            c2imA05.A0G();
            c2imA05.A0K();
            c2imA05.A0b(100.0f);
            c2imA05.A0q(100.0f);
            c2imA05.A31(EnumC49722Gy.A03);
            c1gbA2N = c2imA05.A2N();
        }
        c2SdA05.A2S(c1gbA2N);
        if (c1gbA2N2 == null) {
            C2IM c2imA052 = C2IK.A05(c41681s6, 0);
            c2imA052.A0G();
            c2imA052.A2W();
            c2imA052.A0K();
            c2imA052.A0b(100.0f);
            c2imA052.A0q(100.0f);
            c2imA052.A2r(2132020797);
            c2imA052.A2q(C01872._name_removed__res_0x7f1800dd);
            c2imA052.A2t(C01882._name_removed__res_0x7f190031);
            c2imA052.A31(EnumC49722Gy.A03);
            c1gbA2N2 = c2imA052.A2N();
        }
        c2SdA05.A2T(c1gbA2N2);
        if (c1gb == null) {
            AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
            c1071951tA05.A01.A00 = 0;
            int i3 = i / 2;
            c1071951tA05.A19(i3);
            c1071951tA05.A2O();
            c1071951tA05.A1J(i3);
            c1071951tA05.A0D();
            anonymousClass273A0S.A2P(c1071951tA05.A01);
            anonymousClass273A0S.A0q(100.0f);
            anonymousClass273A0S.A0b(100.0f);
            anonymousClass273A0S.A2V();
            anonymousClass273A0S.A2U();
            c1gb = anonymousClass273A0S.A00;
        }
        c2SdA05.A2U(c1gb);
        c2SdA05.A0Y(z ? 1.0f : 0.0f);
        c2SdA05.A2P(c4fk);
        c2SdA05.A2Q(c4ck);
        c2SdA05.A2Z(list);
        c2SdA05.A29("RESULTS_RECYCLER_KEY");
        c2SdA05.A2a(true);
        c2SdA05.A0q(100.0f);
        c2sv.A0K = c4If;
        if (!z) {
            c2SdA05.A19(i);
        }
        return c2SdA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25557ByX();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) throws Resources.NotFoundException {
        C25557ByX c25557ByX = (C25557ByX) abstractC64162vT;
        int i = this.A01;
        C4CK c2s7 = this.A04;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0G(immutableListM410of, 1);
        AtomicReference atomicReference = new AtomicReference(new C27201CqW(immutableListM410of, null));
        int dimensionPixelOffset = AbstractC165607oQ.A09(c41681s6).getDimensionPixelOffset(i);
        if (c2s7 == null) {
            c2s7 = new C2S7(dimensionPixelOffset, dimensionPixelOffset, false, 0);
        }
        c25557ByX.A01 = atomicReference;
        c25557ByX.A00 = c2s7;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[33];
        InterfaceC30112E8y interfaceC30112E8y = this.A0H;
        List list = this.A0K;
        Boolean boolValueOf = Boolean.valueOf(this.A0M);
        C1GB c1gb = this.A06;
        Integer numValueOf = Integer.valueOf(C01872._name_removed__res_0x7f1800dd);
        Integer numValueOf2 = Integer.valueOf(this.A00);
        Integer numValueOf3 = Integer.valueOf(C01882._name_removed__res_0x7f190031);
        System.arraycopy(new Object[]{interfaceC30112E8y, list, boolValueOf, c1gb, numValueOf, numValueOf2, numValueOf3, this.A07, numValueOf, 2132020797, numValueOf3, this.A05, this.A0I, this.A03, this.A0E, this.A0J, null, this.A08, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Boolean.valueOf(this.A0N), this.A09, this.A0A, this.A0B, this.A0C, this.A0L, 0}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{this.A0D, this.A04, this.A0F, Boolean.valueOf(this.A0O), Boolean.valueOf(this.A0P), this.A0G}, 0, objArr, 27, 6);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25485BxN c25485BxN = (C25485BxN) super.makeShallowCopy();
        c25485BxN.A06 = AbstractC22356AkH.A0L(c25485BxN.A06);
        c25485BxN.A07 = AbstractC22356AkH.A0L(c25485BxN.A07);
        C1GB c1gb = c25485BxN.A08;
        c25485BxN.A08 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25485BxN;
    }
}
