package p000X;

import com.facebook.auth.credentials.RoomGuestCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Neu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49007Neu implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$18";
    public final /* synthetic */ NjO A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C49007Neu(NjO njO, String str, String str2) {
        this.A00 = njO;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A00;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        String str = this.A02;
        String str2 = this.A01;
        RoomGuestCredentials roomGuestCredentials = new RoomGuestCredentials("ROOMS_GUEST_USER", C0RG.A0K, "ROOMS_GUEST_USER");
        roomGuestCredentials.A01 = str;
        roomGuestCredentials.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46826MRq c46826MRq = new C46826MRq();
        c46826MRq.A00 = roomGuestCredentials;
        c46826MRq.A02 = strA0a;
        c46826MRq.A01 = strBGI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0X(AbstractC44810L6p.A0F(njO.A0p), null, AbstractC44812L6r.A0W(), this, c46826MRq);
    }
}
