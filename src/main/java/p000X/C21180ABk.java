package p000X;

import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSharingRepository;
import com.facebook.user.model.User;

/* renamed from: X.ABk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21180ABk implements U9U {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MsysLiveLocationSharingRepository A01;
    public final /* synthetic */ C142346lG A02;
    public final /* synthetic */ InterfaceC09350Kg A03;

    public C21180ABk(MsysLiveLocationSharingRepository msysLiveLocationSharingRepository, C142346lG c142346lG, InterfaceC09350Kg interfaceC09350Kg, int i) {
        this.A03 = interfaceC09350Kg;
        this.A01 = msysLiveLocationSharingRepository;
        this.A02 = c142346lG;
        this.A00 = i;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        String str = this.A01.A02;
        C142346lG c142346lG = this.A02;
        C18960nH.A0K(str, "Failed to get user name for user: %d", th, C18N.A1a(c142346lG.mResultSet.getLong(this.A00, 1)));
        this.A03.resumeWith("");
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        this.A03.resumeWith(user.A0a.A00());
    }
}
