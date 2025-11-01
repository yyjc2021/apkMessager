package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;

/* renamed from: X.KAl */
/* loaded from: classes8.dex */
public final class C42513KAl implements InterfaceC55672RmZ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LiveLocationActiveXMAView A01;

    public C42513KAl(FbUserSession fbUserSession, LiveLocationActiveXMAView liveLocationActiveXMAView) {
        this.A01 = liveLocationActiveXMAView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC55672RmZ
    public void CDi() {
        LiveLocationActiveXMAView.A02(this.A01);
    }
}
