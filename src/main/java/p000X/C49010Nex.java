package p000X;

import com.facebook.auth.protocol.CreateMessengerAccountCredentials;
import com.facebook.auth.protocol.InstagramUserInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nex, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49010Nex implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$12";
    public final /* synthetic */ NjO A00;
    public final /* synthetic */ CreateMessengerAccountCredentials A01;
    public final /* synthetic */ InstagramUserInfo A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C49010Nex(NjO njO, CreateMessengerAccountCredentials createMessengerAccountCredentials, InstagramUserInfo instagramUserInfo, String str, boolean z) {
        this.A00 = njO;
        this.A01 = createMessengerAccountCredentials;
        this.A04 = z;
        this.A03 = str;
        this.A02 = instagramUserInfo;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C1UK c1ukA0W = AbstractC44812L6r.A0W();
        NjO njO = this.A00;
        String strA0a = AbstractC44813L6s.A0a(njO);
        CreateMessengerAccountCredentials createMessengerAccountCredentials = this.A01;
        boolean zA1Q = C18P.A1Q(101239);
        boolean z = this.A04;
        String str = this.A03;
        InstagramUserInfo instagramUserInfo = this.A02;
        MUk mUk = new MUk();
        mUk.A00 = createMessengerAccountCredentials;
        mUk.A05 = zA1Q;
        mUk.A04 = z;
        mUk.A02 = str;
        mUk.A03 = strA0a;
        mUk.A01 = instagramUserInfo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0Y(njO.A0E, c1ukA0W, this, mUk);
    }
}
