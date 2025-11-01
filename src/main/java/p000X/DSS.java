package p000X;

import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DSS implements C4GZ {

    /* renamed from: $t */
    public final int f1316$t;
    public final Object A00;

    public DSS(Object obj, int i) {
        this.f1316$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GZ
    public final void Cpo() {
        String str;
        switch (this.f1316$t) {
            case 0:
                C23339B4j c23339B4j = (C23339B4j) this.A00;
                LithoView lithoView = c23339B4j.A02;
                if (lithoView != null) {
                    C18P.A11(lithoView, AbstractC165627oS.A0o(c23339B4j.A08));
                    return;
                } else {
                    str = "lithoView";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            case 1:
                C23373B5u c23373B5u = (C23373B5u) this.A00;
                c23373B5u.A04 = AbstractC22361AkM.A0V(c23373B5u);
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c23373B5u.A01;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.hide();
                }
                c23373B5u.A01 = null;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c23373B5u.A00;
                if (dialogInterfaceC37358Hog2 != null) {
                    dialogInterfaceC37358Hog2.hide();
                }
                c23373B5u.A00 = null;
                C23373B5u.A02(c23373B5u);
                return;
            case 2:
                B60 b60 = (B60) this.A00;
                b60.A08 = AbstractC22361AkM.A0V(b60);
                if (b60.A00 == 0) {
                    B60.A03(b60, C18N.A0c());
                    return;
                } else {
                    B60.A02(b60);
                    return;
                }
            case 3:
                B6A.A04((B6A) this.A00);
                return;
            case 4:
                B4V b4v = (B4V) this.A00;
                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b4v);
                b4v.A0D = migColorSchemeA0V;
                View view = b4v.mView;
                if (view != null) {
                    if (migColorSchemeA0V != null) {
                        C18P.A11(view, migColorSchemeA0V);
                    }
                    str = "colorScheme";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                B4V.A02(b4v);
                return;
            case 5:
                C23376B5x c23376B5x = (C23376B5x) this.A00;
                c23376B5x.A04 = AbstractC22361AkM.A0V(c23376B5x);
                C23376B5x.A01(c23376B5x.requireContext(), c23376B5x);
                return;
            default:
                AbstractC140106h3 abstractC140106h3 = (AbstractC140106h3) this.A00;
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(abstractC140106h3, 66203);
                MigColorScheme migColorScheme2 = abstractC140106h3.A0B;
                if (migColorScheme2 != null) {
                    if (migColorScheme2.equals(migColorScheme)) {
                        return;
                    }
                    C24750yX.A0G(migColorScheme, 0);
                    abstractC140106h3.A0B = migColorScheme;
                    abstractC140106h3.A1i();
                    return;
                }
                str = "colorScheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
