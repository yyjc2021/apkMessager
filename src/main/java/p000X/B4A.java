package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4A extends C62082rd {
    public static final String __redex_internal_original_name = "ScenesRPGInfoFragment";
    public LithoView A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public B4A() {
        Integer num = C0RG.A0C;
        this.A05 = C22392Aks.A00(num, this, 11);
        this.A03 = C273318u.A00(49277);
        this.A01 = AbstractC22354AkF.A0V(this);
        this.A02 = AbstractC22358AkJ.A0R(this.A05, 82621);
        this.A04 = C22392Aks.A00(num, this, 7);
        this.A06 = C22392Aks.A00(num, this, 12);
        this.A07 = C22392Aks.A00(num, this, 13);
    }

    public static final C24830Bm7 A01(C23951BSo c23951BSo, B4A b4a) {
        if (c23951BSo == null) {
            return null;
        }
        Context contextRequireContext = b4a.requireContext();
        boolean z = false;
        int i = 2132031964;
        if (b4a.A07.getValue() == EnumC25904CJc.A02) {
            z = true;
            i = 2132031966;
        }
        String strA0v = AbstractC22353AkE.A0v(contextRequireContext, i);
        C22392Aks c22392Aks = new C22392Aks(b4a, 10);
        C29676DwV c29676DwVA00 = C29676DwV.A00(b4a, contextRequireContext, 45);
        String string = z ? null : contextRequireContext.getString(2132031965);
        Function0 c22392Aks2 = new C22392Aks(b4a, 9);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4a.A01);
        String str = c23951BSo.A02;
        String str2 = c23951BSo.A03;
        String str3 = c23951BSo.A01;
        String str4 = c23951BSo.A00;
        if (!z) {
            c22392Aks2 = C29220Dp7.A00;
        }
        C22392Aks c22392Aks3 = new C22392Aks(b4a, 8);
        if (z) {
            c29676DwVA00 = null;
        }
        C24750yX.A0G(migColorSchemeA0o, 1);
        AbstractC22363AkO.A1V(str, str2, str3, str4, strA0v);
        C24830Bm7 c24830Bm7 = new C24830Bm7();
        c24830Bm7.A00 = migColorSchemeA0o;
        c24830Bm7.A02 = str;
        c24830Bm7.A06 = str2;
        c24830Bm7.A05 = str3;
        c24830Bm7.A01 = str4;
        c24830Bm7.A03 = strA0v;
        c24830Bm7.A09 = c22392Aks2;
        c24830Bm7.A08 = c22392Aks3;
        c24830Bm7.A07 = c22392Aks;
        c24830Bm7.A04 = string;
        c24830Bm7.A0A = c29676DwVA00;
        c24830Bm7.A0B = !z;
        c24830Bm7.A0C = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24830Bm7;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2045527884);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A00 = lithoViewA0Q;
        C0DX.A08(-1230977276, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1056365349);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-955080094, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            C0B9.A00(lithoView, C27949DFx.A00);
            AbstractC42681u7.A02(null, null, new C22434AlY(lithoView, this, null, 33), AbstractC22355AkG.A0E(this), 3);
        }
    }
}
