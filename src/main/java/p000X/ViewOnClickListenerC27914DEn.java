package p000X;

import android.content.Intent;
import android.view.View;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;

/* renamed from: X.DEn */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27914DEn implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1177$t;
    public final Object A00;
    public final String A01;

    public ViewOnClickListenerC27914DEn(String str, Object obj, int i) {
        this.f1177$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f1177$t) {
            case 0:
                iA05 = C0DX.A05(718287874);
                Intent intentA0D = AbstractC93734aB.A0D(C0C4.A04(this.A01));
                intentA0D.putExtra(AbstractC44809L6o.A00(21), AbstractC27654CzP.A01(C0RG.A09));
                intentA0D.setFlags(268435456);
                GamingLoginNativeToSFragment gamingLoginNativeToSFragment = (GamingLoginNativeToSFragment) this.A00;
                ((C06I) C273418w.A0D(gamingLoginNativeToSFragment.A0L)).A02().A0B(gamingLoginNativeToSFragment.getContext(), intentA0D);
                i = -1454275734;
                break;
            case 1:
                iA05 = C0DX.A05(661098978);
                ((C147216tr) this.A00).A00(null, new AiBotFeedbackParams(this.A01, C0RG.A0j, null), false);
                i = 1508286075;
                break;
            default:
                iA05 = C0DX.A05(1476727232);
                AnonymousClass843.A00((AnonymousClass843) this.A00, this.A01);
                i = 712708765;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
