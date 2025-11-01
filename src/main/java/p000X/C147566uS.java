package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.6uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147566uS implements EC8 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C0K4 A02;
    public final Context A03;

    public C147566uS(Context context, FbUserSession fbUserSession, BlueServiceOperationFactory blueServiceOperationFactory, EnumC147146tj enumC147146tj) {
        C24750yX.A0G(blueServiceOperationFactory, 1);
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C186738qX(15, blueServiceOperationFactory, this, enumC147146tj));
        this.A01 = C273518x.A00(16436);
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        ListenableFuture listenableFutureAWD = ((InterfaceC146526si) this.A02.getValue()).AWD(bundle);
        FbUserSession fbUserSession = this.A00;
        Context context = this.A03;
        AO4 ao4 = new AO4();
        ao4.A01 = fbUserSession;
        ao4.A00 = context;
        ao4.A02 = AbstractC29061Hl.A02(fbUserSession, 69428);
        ao4.A03 = C273318u.A00(69266);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return C2AA.A02(ao4, listenableFutureAWD, C273418w.A0E(this.A01));
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void Co0(Object obj) {
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void add(Object obj) {
        C24750yX.A0G(obj, 0);
        ((EC8) this.A02.getValue()).add(obj);
    }
}
