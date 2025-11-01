package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnN */
/* loaded from: classes6.dex */
public final class C22543AnN extends AbstractC51015OiZ {
    public FbUserSession A00;
    public C27377Ctq A01;
    public MigColorScheme A02;
    public List A03;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0E(C44C c44c) {
        C23213Az5 c23213Az5 = (C23213Az5) c44c;
        C24750yX.A0G(c23213Az5, 0);
        c23213Az5.A01.Bki(C0RG.A00);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
        C23213Az5 c23213Az5 = (C23213Az5) c44c;
        C24750yX.A0G(c23213Az5, 0);
        c23213Az5.A01.Bki(C0RG.A0C);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0H(C44C c44c) {
        C23213Az5 c23213Az5 = (C23213Az5) c44c;
        C24750yX.A0G(c23213Az5, 0);
        c23213Az5.A01.Bki(C0RG.A01);
    }

    @Override // p000X.AbstractC51015OiZ
    public int A0J() {
        return this.A03.size();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C23213Az5 c23213Az5 = (C23213Az5) c44c;
        C24750yX.A0G(c23213Az5, 0);
        List list = this.A03;
        C22795Arn c22795Arn = (C22795Arn) list.get(i % list.size());
        C24750yX.A0G(c22795Arn, 0);
        View view = c23213Az5.A0I;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        LithoView lithoView = (LithoView) view;
        Bs7 bs7 = new Bs7(c23213Az5.A00, null, null, c22795Arn, c23213Az5.A02, c23213Az5.A03, null, null, 0, 0, 0, 0, 8176);
        ComponentTree componentTree = lithoView.A00;
        if (componentTree != null) {
            componentTree.A0L(bs7);
            return;
        }
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(bs7, lithoView.A0A);
        anonymousClass209A01.A05 = c23213Az5.A01;
        AbstractC22354AkF.A1L(anonymousClass209A01, lithoView);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        List list = C44C.A0J;
        FbUserSession fbUserSession = this.A00;
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(viewGroup.getContext());
        MigColorScheme migColorScheme = this.A02;
        C27377Ctq c27377Ctq = this.A01;
        C24750yX.A0G(c27377Ctq, 4);
        C23213Az5 c23213Az5 = new C23213Az5(lithoViewA0N);
        c23213Az5.A00 = fbUserSession;
        c23213Az5.A03 = migColorScheme;
        c23213Az5.A02 = c27377Ctq;
        c23213Az5.A01 = new C1071651o(C0RG.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23213Az5;
    }
}
