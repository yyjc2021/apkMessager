package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;

/* loaded from: classes6.dex */
public final class DP6 implements InterfaceC30084E7v {
    public final /* synthetic */ SwipeableSavedRepliesTrayCreationView A00;

    public DP6(SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView) {
        this.A00 = swipeableSavedRepliesTrayCreationView;
    }

    @Override // p000X.InterfaceC30084E7v
    public void Buc() {
        SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = this.A00;
        if (swipeableSavedRepliesTrayCreationView.A0X()) {
            Context context = swipeableSavedRepliesTrayCreationView.getContext();
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(context);
            ((C34419GQl) swipeableSavedRepliesTrayCreationView.A04.get()).A03(fbUserSessionA0N);
            SwipeableSavedRepliesTrayCreationView.A02(swipeableSavedRepliesTrayCreationView, context.getResources().getString(2132032578));
            KDN kdn = new KDN(fbUserSessionA0N, swipeableSavedRepliesTrayCreationView, 1);
            boolean zA1S = AnonymousClass001.A1S(swipeableSavedRepliesTrayCreationView.A0D);
            C34422GQo c34422GQo = (C34422GQo) swipeableSavedRepliesTrayCreationView.A05.get();
            if (!zA1S) {
                c34422GQo.A07(kdn, swipeableSavedRepliesTrayCreationView.A0A, AbstractC22356AkH.A0p(swipeableSavedRepliesTrayCreationView.A01), AbstractC22356AkH.A0p(swipeableSavedRepliesTrayCreationView.A00));
            } else {
                long jLongValue = swipeableSavedRepliesTrayCreationView.A0D.longValue();
                c34422GQo.A08(kdn, swipeableSavedRepliesTrayCreationView.A0A, AbstractC22356AkH.A0p(swipeableSavedRepliesTrayCreationView.A01), AbstractC22356AkH.A0p(swipeableSavedRepliesTrayCreationView.A00), jLongValue);
            }
        }
    }
}
