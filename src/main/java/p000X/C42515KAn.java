package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;

/* renamed from: X.KAn */
/* loaded from: classes8.dex */
public final class C42515KAn implements InterfaceC55673Rma {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LiveLocationActiveXMAView A01;

    public C42515KAn(FbUserSession fbUserSession, LiveLocationActiveXMAView liveLocationActiveXMAView) {
        this.A01 = liveLocationActiveXMAView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC55673Rma
    public boolean CDl(L0G l0g) {
        LiveLocationActiveXMAView.A02(this.A01);
        return true;
    }
}
