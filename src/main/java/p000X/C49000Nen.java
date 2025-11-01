package p000X;

import com.facebook.auth.protocol.messengeraccountlogin.ConfirmedMessengerCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nen, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49000Nen implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$13";
    public final /* synthetic */ NjO A00;
    public final /* synthetic */ ConfirmedMessengerCredentials A01;

    public C49000Nen(NjO njO, ConfirmedMessengerCredentials confirmedMessengerCredentials) {
        this.A00 = njO;
        this.A01 = confirmedMessengerCredentials;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C1UK c1ukA0W = AbstractC44812L6r.A0W();
        NjO njO = this.A00;
        String strA0a = AbstractC44813L6s.A0a(njO);
        ConfirmedMessengerCredentials confirmedMessengerCredentials = this.A01;
        boolean zA1Q = C18P.A1Q(101239);
        C24750yX.A0G(confirmedMessengerCredentials, 1);
        MRs mRs = new MRs();
        mRs.A00 = confirmedMessengerCredentials;
        mRs.A02 = zA1Q;
        mRs.A01 = strA0a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0Y(njO.A0K, c1ukA0W, this, mRs);
    }
}
