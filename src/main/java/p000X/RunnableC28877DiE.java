package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.DiE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28877DiE implements Runnable {
    public static final String __redex_internal_original_name = "PeopleYouMayKnowItemActionHandler$onOpenImmersiveProfileForUser$1$1";
    public final /* synthetic */ EnumC131656Hr A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C27809D5j A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ UserKey A04;

    public RunnableC28877DiE(EnumC131656Hr enumC131656Hr, FbUserSession fbUserSession, C27809D5j c27809D5j, ThreadKey threadKey, UserKey userKey) {
        this.A04 = userKey;
        this.A01 = fbUserSession;
        this.A02 = c27809D5j;
        this.A03 = threadKey;
        this.A00 = enumC131656Hr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27401CuO c27401CuO = (C27401CuO) AbstractC272018e.A05(66214);
        User userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), this.A04.f3830id);
        FbUserSession fbUserSession = this.A01;
        c27401CuO.A00(this.A02.A01, this.A00, fbUserSession, this.A03, userA0i);
    }
}
