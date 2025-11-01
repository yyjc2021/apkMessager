package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes6.dex */
public final class DG5 implements InterfaceC11980Wo {
    public final /* synthetic */ AnonymousClass843 A00;
    public final /* synthetic */ String A01;

    public DG5(AnonymousClass843 anonymousClass843, String str) {
        this.A00 = anonymousClass843;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC11980Wo
    public final void C6n(String str, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(bundle, 1);
        String string = bundle.getString("dismiss_reason");
        if (string == null || !string.equals("story_load_failed")) {
            return;
        }
        AnonymousClass843 anonymousClass843 = this.A00;
        C62082rd c62082rd = anonymousClass843.A00;
        Context context = c62082rd.getContext();
        View view = c62082rd.mView;
        if (context == null || view == null) {
            return;
        }
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 66203);
        ((C93834aM) AbstractC22352AkD.A0J(context, 67082).get()).A01(new ViewOnClickListenerC27914DEn(this.A01, anonymousClass843, 2), view, AbstractC22354AkF.A0j(c271918dA0J), null, AbstractC93744aC.A0k(AbstractC93744aC.A05(c62082rd), 2132035602), AbstractC93744aC.A05(c62082rd).getString(2132035601), 0);
    }
}
