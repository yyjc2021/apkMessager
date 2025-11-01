package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Location;

/* renamed from: X.K3g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42327K3g implements InterfaceC36416HRw {
    public final /* synthetic */ InterfaceC36416HRw A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ Location A03;
    public final /* synthetic */ C119465kB A04;

    public C42327K3g(InterfaceC36416HRw interfaceC36416HRw, FbUserSession fbUserSession, C0M4 c0m4, Location location, C119465kB c119465kB) {
        this.A04 = c119465kB;
        this.A02 = c0m4;
        this.A01 = fbUserSession;
        this.A03 = location;
        this.A00 = interfaceC36416HRw;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        this.A00.onError(th);
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() {
        ((C42504KAc) this.A02.get()).ACs(this.A01, this.A03);
        this.A00.onSuccess();
    }
}
