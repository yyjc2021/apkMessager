package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.user.model.UserKey;

/* loaded from: classes6.dex */
public final class DAH {
    public final Context A00;
    public final C0X0 A01;
    public final LifecycleOwner A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final HNP A0B;
    public final HNP A0C;
    public final C4CP A0D;

    public DAH(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C4CP c4cp, HNP hnp, HNP hnp2) {
        AbstractC22360AkL.A1P(hnp, hnp2);
        this.A00 = context;
        this.A01 = c0x0;
        this.A02 = lifecycleOwner;
        this.A03 = fbUserSession;
        this.A0D = c4cp;
        this.A0C = hnp;
        this.A0B = hnp2;
        this.A04 = C273318u.A00(66214);
        this.A06 = C273318u.A01(context, 66826);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66825);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 69180);
        this.A0A = C273318u.A01(context, 82912);
        this.A08 = C273518x.A00(82999);
        this.A07 = C273518x.A00(66949);
    }

    public static final void A00(C2RE c2re, EnumC81693qi enumC81693qi, EnumC81763qp enumC81763qp, C2KS c2ks, DAH dah, InterfaceC30048E6l interfaceC30048E6l, CLL cll, String str, int i, int i2) {
        ((C27802D5c) C273418w.A0D(dah.A08)).A01(c2re, enumC81693qi, enumC81763qp, c2ks, interfaceC30048E6l, cll, Integer.valueOf(i), Integer.valueOf(i2), str);
    }

    public static final void A01(ThreadKey threadKey, DAH dah, CLL cll) {
        int iOrdinal = cll.ordinal();
        NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(iOrdinal != 0 ? iOrdinal != 1 ? C51R.A7I : C51R.A7K : C51R.A7J, "people_tab");
        C4CP c4cp = dah.A0D;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A02(EnumC28021Bz.A1u);
        c141006ie.A09 = navigationTriggerA00;
        c4cp.Cg8(new ThreadViewParams(c141006ie));
    }

    public static final void A02(DAH dah, CLL cll, UserKey userKey) {
        if (!C18N.A1X(AbstractC165617oR.A0Q(dah.A07), 72342595184436138L) || !C18N.A1X(C1CO.A03(), 72342595183453092L)) {
            A03(dah, cll, userKey);
        } else {
            AbstractC42681u7.A02(null, null, new C29049DmB(userKey, (InterfaceC09350Kg) null, dah, cll, 14), AbstractC22356AkH.A13(dah.A02), 3);
        }
    }

    public static final void A03(DAH dah, CLL cll, UserKey userKey) {
        AbstractC42681u7.A02(null, null, new C22378Ake(cll, userKey, dah, (InterfaceC09350Kg) null, 44), AbstractC22356AkH.A13(dah.A02), 3);
    }
}
