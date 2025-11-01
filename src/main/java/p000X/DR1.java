package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation;

/* loaded from: classes6.dex */
public final class DR1 implements HO1 {

    /* renamed from: $t */
    public final int f1279$t;
    public final Object A00;

    public DR1(Object obj, int i) {
        this.f1279$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HO1
    public final void DBq(Intent intent) {
        C070909i c070909iA0M;
        Context context;
        switch (this.f1279$t) {
            case 0:
                AbstractC22364AkP.A0k(intent);
                DKB dkb = (DKB) this.A00;
                c070909iA0M = C18O.A0M();
                context = dkb.A00;
                break;
            case 1:
                AbstractC22364AkP.A0k(intent);
                c070909iA0M = C18O.A0M();
                context = (Context) this.A00;
                break;
            default:
                AbstractC22364AkP.A0k(intent);
                c070909iA0M = C18O.A0M();
                context = ((CommunityProfileImageClickHandlerImplementation) this.A00).A00;
                break;
        }
        c070909iA0M.A0B(context, intent);
    }
}
