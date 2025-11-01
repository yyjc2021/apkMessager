package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DOE implements InterfaceC44613KzX {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C26107CSa A02;
    public final /* synthetic */ SharedAlbumMediaViewerArgs A03;
    public final /* synthetic */ ThreadKey A04;

    public DOE(C0X0 c0x0, FbUserSession fbUserSession, C26107CSa c26107CSa, SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs, ThreadKey threadKey) {
        this.A01 = fbUserSession;
        this.A04 = threadKey;
        this.A03 = sharedAlbumMediaViewerArgs;
        this.A02 = c26107CSa;
        this.A00 = c0x0;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BPs(String str) {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BPu() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQJ() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQL() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQZ() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQj() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQk(Function0 function0, int i) {
        C26182CWq c26182CWq = (C26182CWq) AbstractC29061Hl.A06(this.A01, 83175);
        ThreadKey threadKey = this.A04;
        SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = this.A03;
        c26182CWq.A00(threadKey, C24750yX.A07(sharedAlbumMediaViewerArgs.A02.get(i)), function0, sharedAlbumMediaViewerArgs.A00);
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQl(int i) {
        HRJ hrj = (HRJ) C273418w.A0D(this.A02.A01);
        FbUserSession fbUserSession = this.A01;
        hrj.D9y(this.A00, fbUserSession, EnumC113335Tj.A0v, this.A04, (String) this.A03.A02.get(i));
        return true;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQr() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQt() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BQy() {
        return false;
    }

    @Override // p000X.InterfaceC44613KzX
    public boolean BR8() {
        return false;
    }
}
