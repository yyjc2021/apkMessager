package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* renamed from: X.9Pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196919Pk extends AbstractC63432tz {
    public static final C4CK A04;
    public static final C2SY A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187018r0 A03;

    static {
        C2SX c2sx = new C2SX();
        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
        c44261x0A00.A00 = 1.0f;
        c44261x0A00.A01(EnumC44251wz.A03);
        c2sx.A00 = c44261x0A00.A00();
        A05 = c2sx.A00();
        A04 = new C23190Ayi(0);
    }

    public C196919Pk() {
        super("HScrollAttachmentComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C94B c94b;
        C9QX c9qx = (C9QX) AbstractC165617oR.A0K(c41681s6);
        final FbUserSession fbUserSession = this.A00;
        final C181488gO c181488gO = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        InterfaceC187018r0 interfaceC187018r0 = this.A03;
        InterfaceC22304AjR interfaceC22304AjR = c9qx.A01;
        ImmutableList immutableListBuild = c9qx.A02;
        int i3 = c9qx.A00;
        C18O.A1M(fbUserSession, 3, c181488gO);
        AbstractC93754aD.A1M(interfaceC187048r6, interfaceC187018r0);
        Context context = c41681s6.A0C;
        final J8R j8r = (J8R) AbstractC165607oQ.A13(context, 114972);
        C27801Bb c27801Bb = new C27801Bb(context, 114973);
        InterfaceC22304AjR interfaceC22304AjR2 = c181488gO.A03.A09;
        if (interfaceC22304AjR2 == 0) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        final String strA0m = ((HT4) interfaceC22304AjR2).A0m();
        if (strA0m == null || strA0m.length() == 0) {
            throw C18N.A0k();
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR2.BG0();
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A02 = -1;
        c2sw.A07 = A05;
        C51982Sb c51982SbACS = c2sw.ACS();
        final ImmutableList immutableListA0z = c118265hNBG0.A0z();
        C24750yX.A0C(immutableListA0z);
        InterfaceC163777l0 interfaceC163777l0A00 = j8r.A00(immutableListA0z);
        if (!(interfaceC163777l0A00 instanceof C94B) || (c94b = (C94B) interfaceC163777l0A00) == null) {
            return null;
        }
        C40858JVk c40858JVk = (C40858JVk) c27801Bb.get();
        ImmutableList immutableListBGY = ((InterfaceC22305AjS) immutableListA0z.get(0)).BGY();
        C24750yX.A0C(immutableListBGY);
        c40858JVk.A00(immutableListBGY);
        boolean z = c181488gO.A0a;
        Resources resourcesA0F = C18N.A0F(context);
        int dimensionPixelSize = !z ? C18N.A0F(context).getDimensionPixelSize(C01882._name_removed__res_0x7f190043) : AbstractC165637oT.A00(resourcesA0F) + resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
        Resources resourcesA0F2 = C18N.A0F(context);
        int dimensionPixelSize2 = ((InterfaceC22305AjS) immutableListA0z.get(0)).BGY().contains(C6GL.A0z) ? context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900e3) : (View.MeasureSpec.getSize(i) - dimensionPixelSize) - (z ? resourcesA0F2.getDimensionPixelSize(C01882._name_removed__res_0x7f190009) : AbstractC165637oT.A00(resourcesA0F2));
        if (interfaceC22304AjR2 != interfaceC22304AjR || immutableListBuild == null) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C44301x5 c44301x5 = new C44301x5();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dimensionPixelSize2, Integer.MIN_VALUE);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int size = immutableListA0z.size();
            i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                InterfaceC22305AjS interfaceC22305AjS = (InterfaceC22305AjS) immutableListA0z.get(i4);
                boolean zA1O = AnonymousClass001.A1O(i4);
                boolean zA1P = AnonymousClass001.A1P(i4, immutableListA0z.size() - 1);
                C183028jP c183028jP = new C183028jP(C8ZE.A00(c181488gO.A0F), z);
                C24750yX.A0F(interfaceC22305AjS);
                C2GO c2goA0e = AbstractC165607oQ.A0e(c94b.A02(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjS, c181488gO, c183028jP, interfaceC187018r0), c41681s6);
                c2goA0e.A15(interfaceC187048r6.BPT());
                c2goA0e.A0Y(1.0f);
                c2goA0e.A0Z(1.0f);
                C2GM c2gmA2N = c2goA0e.A2N();
                C195259Iy c195259IyA05 = C196849Pd.A05(c41681s6);
                C196849Pd c196849Pd = c195259IyA05.A01;
                c196849Pd.A00 = fbUserSession;
                c195259IyA05.A02.set(1);
                c196849Pd.A09 = false;
                c196849Pd.A07 = zA1O;
                c196849Pd.A05 = zA1O;
                c196849Pd.A08 = zA1P;
                c196849Pd.A06 = zA1P;
                c196849Pd.A04 = true;
                c196849Pd.A01 = c2gmA2N.makeShallowCopy();
                BitSet bitSet = c195259IyA05.A02;
                bitSet.set(0);
                C196849Pd c196849Pd2 = c195259IyA05.A01;
                c196849Pd2.A03 = c181488gO;
                bitSet.set(2);
                c196849Pd2.A02 = interfaceC187048r6;
                bitSet.set(3);
                c195259IyA05.A1J(dimensionPixelSize2);
                c196849Pd2.A0A = false;
                AbstractC88894Cm.A02(bitSet, c195259IyA05.A03);
                c195259IyA05.A0D();
                C196849Pd c196849Pd3 = c195259IyA05.A01;
                C24750yX.A0C(c196849Pd3);
                c196849Pd3.measure(c41681s6, iMakeMeasureSpec, iMakeMeasureSpec2, c44301x5);
                int i5 = c44301x5.A00;
                if (i5 > i3) {
                    i3 = i5;
                }
                builderA0x.add((Object) c196849Pd3);
            }
            immutableListBuild = builderA0x.build();
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{interfaceC22304AjR2}, -2147483645);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AnonymousClass001.A1Z(i3), Process.WAIT_RESULT_STOPPED);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{immutableListBuild}, Process.WAIT_RESULT_RUNNING);
            }
        }
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        new C44101wk(c41681s6);
        C197109Qd c197109Qd = new C197109Qd();
        c197109Qd.A02 = immutableListA0z;
        c197109Qd.A01 = immutableListBuild;
        c197109Qd.A00 = i3;
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0L = c197109Qd;
        c2SdA05.A02.set(0);
        c2SdA05.A2R(new AbstractC89334Eq() { // from class: X.9AP
            @Override // p000X.AbstractC89334Eq
            public void A06(RecyclerView recyclerView, int i6) {
                int i7;
                C24750yX.A0G(recyclerView, 0);
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                C24750yX.A0K(abstractC882949k, AbstractC93724aA.A00(429));
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
                if (i6 == 0 || i6 == 2) {
                    int iA1r = linearLayoutManager.A1r();
                    if (linearLayoutManager.A1t() - iA1r > 1) {
                        iA1r++;
                    }
                    if (iA1r != -1) {
                        C8Z7 c8z7 = c181488gO.A06;
                        synchronized (c8z7) {
                            i7 = c8z7.A00;
                        }
                        if (iA1r != i7) {
                            c8z7.A01(iA1r);
                            j8r.A01(fbUserSession, (InterfaceC22305AjS) AbstractC93744aC.A0g(immutableListA0z, iA1r), strA0m, iA1r);
                        }
                    }
                }
            }
        });
        c2SdA05.A2Y(c51982SbACS);
        c2sv.A0W = false;
        c2SdA05.A2a(true);
        c2sv.A0d = false;
        c2SdA05.A2Q(A04);
        c2sv.A02 = dimensionPixelSize;
        c2SdA05.A0T();
        c2SdA05.A1l(c41681s6.A0C(C196919Pk.class, "HScrollAttachmentComponent"));
        c2sv.A06 = 0;
        return c2SdA05.A2N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C196919Pk c196919Pk = (C196919Pk) c4aq;
            C9QX c9qx = (C9QX) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
            FbUserSession fbUserSession = c196919Pk.A00;
            C181488gO c181488gO = c196919Pk.A02;
            boolean z = c9qx.A03;
            C24750yX.A0H(fbUserSession, 1, c181488gO);
            Context contextA00 = C41681s6.A00(c41681s6);
            C271918d c271918d = new C271918d(contextA00, 114972);
            C27801Bb c27801Bb = new C27801Bb(contextA00, 114973);
            if (!z) {
                InterfaceC22304AjR interfaceC22304AjR = c181488gO.A03.A09;
                if (interfaceC22304AjR == 0) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0m = ((HT4) interfaceC22304AjR).A0m();
                AnonymousClass066.A03(strA0m);
                C24750yX.A0C(strA0m);
                C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
                if (c118265hNBG0 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImmutableList immutableListA0z = c118265hNBG0.A0z();
                C24750yX.A0C(immutableListA0z);
                C40858JVk c40858JVk = (C40858JVk) c27801Bb.get();
                ImmutableList immutableListBGY = ((InterfaceC22305AjS) immutableListA0z.get(0)).BGY();
                C24750yX.A0C(immutableListBGY);
                c40858JVk.A00(immutableListBGY);
                ((J8R) c271918d.get()).A01(fbUserSession, (InterfaceC22305AjS) AbstractC93744aC.A0g(immutableListA0z, 0), strA0m, 0);
                if (c41681s6.A02 != null) {
                    AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(true), Integer.MIN_VALUE);
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QX();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QX c9qx = (C9QX) abstractC64162vT;
        c9qx.A03 = false;
        c9qx.A01 = null;
        c9qx.A02 = null;
        c9qx.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01, this.A03};
    }
}
