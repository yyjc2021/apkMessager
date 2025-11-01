package p000X;

import android.app.Activity;
import android.content.Context;
import android.widget.CompoundButton;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class K9V implements L0J {
    public static final String __redex_internal_original_name = "DialtoneManualSwitcherController$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ CompoundButton A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ JPW A03;

    public K9V(Context context, CompoundButton compoundButton, FbUserSession fbUserSession, JPW jpw) {
        this.A03 = jpw;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = compoundButton;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C42039JuN c42039JuN = this.A03.A01;
        C0M4 c0m4 = c42039JuN.A08;
        AbstractC93734aB.A0S(c0m4).A0H();
        C0M4 c0m42 = c42039JuN.A0F;
        if (((C40925JYe) c0m42.get()).A02()) {
            Context context = this.A00;
            if (!(context instanceof Activity)) {
                C18N.A0I(c42039JuN.A0B).DBI(C42039JuN.class.getSimpleName(), "Context is not an activity when user click toggle");
                AbstractC93734aB.A0S(c0m4).A0A(C0RG.A09);
                return;
            }
            ((C40925JYe) c0m42.get()).A00(context, this.A02, new K5K(this));
        } else {
            AbstractC93734aB.A0S(c42039JuN.A08).A0A(C0RG.A0X);
        }
        this.A01.setChecked(true);
        C42039JuN.A02(this.A02, c42039JuN);
    }
}
