package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aya, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23182Aya extends C4K7 {
    public final FbUserSession A00;
    public final C27377Ctq A01;
    public final MigColorScheme A02;
    public final List A03;
    public final boolean A04;

    public C23182Aya(FbUserSession fbUserSession, C27377Ctq c27377Ctq, MigColorScheme migColorScheme, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = c27377Ctq;
        this.A04 = z;
        this.A03 = AnonymousClass001.A0t();
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C23214Az6 c23214Az6 = (C23214Az6) c44c;
        int i2 = 0;
        C24750yX.A0G(c23214Az6, 0);
        List list = this.A03;
        C22795Arn c22795Arn = (C22795Arn) list.get(i % list.size());
        C24750yX.A0G(c22795Arn, 0);
        View view = c23214Az6.A0I;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        LithoView lithoView = (LithoView) view;
        Integer num = c22795Arn.A00;
        int iIntValue = num != null ? num.intValue() : c23214Az6.A03.AbD();
        C27377Ctq c27377Ctq = c22795Arn.A04;
        if (c27377Ctq == null) {
            c27377Ctq = c23214Az6.A02;
        }
        if (c23214Az6.A04) {
            lithoView.A11(new Bs7(c23214Az6.A00, null, 0 == true ? 1 : 0, c22795Arn, c27377Ctq, c23214Az6.A03, 0 == true ? 1 : 0, 0 == true ? 1 : 0, iIntValue, i2, i2, i2, 8112));
        } else {
            AbstractC22364AkP.A11(ComponentTree.A01(new Bs7(c23214Az6.A00, null, 0 == true ? 1 : 0, c22795Arn, c27377Ctq, c23214Az6.A03, 0 == true ? 1 : 0, 0 == true ? 1 : 0, iIntValue, i2, i2, i2, 8112), AbstractC22352AkD.A0L(c23214Az6.A01.getContext())), lithoView, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        List list = C44C.A0J;
        FbUserSession fbUserSession = this.A00;
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(viewGroup.getContext());
        MigColorScheme migColorScheme = this.A02;
        C27377Ctq c27377Ctq = this.A01;
        boolean z = this.A04;
        C24750yX.A0G(c27377Ctq, 4);
        C23214Az6 c23214Az6 = new C23214Az6(lithoViewA0N);
        c23214Az6.A00 = fbUserSession;
        c23214Az6.A01 = lithoViewA0N;
        c23214Az6.A03 = migColorScheme;
        c23214Az6.A02 = c27377Ctq;
        c23214Az6.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23214Az6;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A03.size();
    }
}
