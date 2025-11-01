package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import java.util.List;

/* renamed from: X.IsL */
/* loaded from: classes8.dex */
public final class C39631IsL extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "EditCanvasLandingPageFragment";
    public boolean A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C39631IsL() {
        C43758Kkg c43758KkgA01 = C43758Kkg.A01(this, 1);
        Integer num = C0RG.A0C;
        this.A01 = C43758Kkg.A00(num, c43758KkgA01, 3);
        this.A02 = C43758Kkg.A00(num, C43758Kkg.A01(this, 2), 4);
        C43758Kkg c43758KkgA012 = C43758Kkg.A01(this, 8);
        C0K4 c0k4A00 = C43758Kkg.A00(num, C43758Kkg.A01(this, 5), 6);
        this.A03 = AbstractC22352AkD.A0C(C43758Kkg.A01(c0k4A00, 7), c43758KkgA012, C43753Kkb.A00(c0k4A00, null, 47), AbstractC93734aB.A1G(C37453Hqx.class));
    }

    public static final C41775JnL A01(C39631IsL c39631IsL, boolean z) {
        if (!AbstractC41825JoI.A02(c39631IsL).A0J) {
            return null;
        }
        Integer num = C0RG.A01;
        String strA0t = C18N.A0t(c39631IsL.requireContext(), 2132026521);
        String strA0t2 = C18N.A0t(c39631IsL.requireContext(), 2132026521);
        EnumC40033Iyx enumC40033Iyx = z ? EnumC40033Iyx.A20 : EnumC40033Iyx.A1G;
        C36628Had c36628HadA00 = C36628Had.A00(c39631IsL, 34);
        return new C41775JnL(null, enumC40033Iyx, z ? EnumC40033Iyx.A2G : EnumC40033Iyx.A1G, EnumC40028Iys.A0P, strA0t2, num, strA0t, c36628HadA00, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.Iyt] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.Iyu] */
    public static final void A02(C39631IsL c39631IsL, C41995JtQ c41995JtQ) {
        EnumC40032Iyw enumC40032Iyw;
        EnumC40033Iyx enumC40033Iyx;
        EnumC40033Iyx enumC40033Iyx2;
        int i;
        C43990Kol c43990KolA01;
        EnumC40032Iyw enumC40032Iyw2;
        C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(c39631IsL.A02);
        List listA1F = AbstractC16250gj.A1F(A01(c39631IsL, c41995JtQ.A0A));
        if (c39631IsL.A00) {
            enumC40032Iyw = EnumC40032Iyw.A0k;
            enumC40033Iyx = EnumC40033Iyx.A1S;
            enumC40033Iyx2 = EnumC40033Iyx.A3d;
            c43990KolA01 = C43990Kol.A01(c39631IsL, 23);
            enumC40032Iyw2 = null;
            i = 2132026370;
        } else {
            enumC40032Iyw = (AbstractC41825JoI.A02(c39631IsL).A0E || !AbstractC41825JoI.A02(c39631IsL).A0J) ? EnumC40032Iyw.A0k : EnumC40032Iyw.A0r;
            enumC40033Iyx = EnumC40033Iyx.A1S;
            enumC40033Iyx2 = EnumC40033Iyx.A3d;
            i = AbstractC41825JoI.A02(c39631IsL).A0E ? 2132026370 : 2132026375;
            c43990KolA01 = C43990Kol.A01(c39631IsL, 24);
            enumC40032Iyw2 = null;
        }
        C42023Ju0 c42023Ju0A00 = C42023Ju0.A00(null, null, c42023Ju0A1E, new C41778JnO(enumC40032Iyw, enumC40032Iyw2, enumC40033Iyx, enumC40033Iyx2, enumC40032Iyw2, enumC40032Iyw2, EnumC40028Iys.A02, enumC40032Iyw2, C0RG.A00, c43990KolA01, i), null, null, listA1F, 16776767, 0L, false, false, true, false);
        C24750yX.A0G(c42023Ju0A00, 0);
        ((AbstractC39424Ioo) ((AbstractC37436Hqc) c39631IsL).A02.getValue()).A0G(c42023Ju0A00);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
        C43335Kdc.A03(this, abstractC75223cg, lifecycleScope, 8);
        C43335Kdc.A03(this, abstractC75223cg, LifecycleOwnerKt.getLifecycleScope(this), 9);
        C43335Kdc.A03(this, abstractC75223cg, LifecycleOwnerKt.getLifecycleScope(this), 10);
    }
}
