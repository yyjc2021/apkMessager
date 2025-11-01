package p000X;

import com.facebook.messaging.cutover.plugins.openthreadviewbannerctahandler.OpenThreadViewBannerCtaHandlerImplementation;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8st */
/* loaded from: classes5.dex */
public final class C187978st implements C4Bx {

    /* renamed from: $t */
    public final int f546$t;
    public final Object A00;

    public C187978st(Object obj, int i) {
        this.f546$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        switch (this.f546$t) {
            case 0:
                C5UK c5uk = (C5UK) this.A00;
                boolean zA1W = C18O.A1W(user.A0s, C1CS.A02);
                ImmutableList immutableList = C5UK.A0Y;
                c5uk.A0M = zA1W;
                break;
            case 1:
                C24750yX.A0G(user, 0);
                OpenThreadViewBannerCtaHandlerImplementation.A00((OpenThreadViewBannerCtaHandlerImplementation) this.A00, user);
                break;
            default:
                C24750yX.A0G(user, 0);
                if (user.A02() != C2MA.NOT_BLOCKED) {
                    ((C0BN) this.A00).element = true;
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        switch (this.f546$t) {
            case 0:
                AbstractC19000nL.A04(AbstractC93724aA.A00(888), "Failed to fetch user for privacy restriction check", th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0E(AbstractC93724aA.A00(819), AbstractC10760Rg.A1C("failed to fetch other user, unable to navigate to e2ee thread ", th));
                break;
            default:
                AbstractC165647oU.A1H(th);
                break;
        }
    }
}
