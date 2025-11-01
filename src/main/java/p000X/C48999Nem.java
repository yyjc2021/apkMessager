package p000X;

import com.facebook.auth.credentials.WorkUserSwitchCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nem, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48999Nem implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$11";
    public final /* synthetic */ WorkUserSwitchCredentials A00;
    public final /* synthetic */ NjO A01;

    public C48999Nem(WorkUserSwitchCredentials workUserSwitchCredentials, NjO njO) {
        this.A01 = njO;
        this.A00 = workUserSwitchCredentials;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A01;
        String strA0a = AbstractC44813L6s.A0a(njO);
        WorkUserSwitchCredentials workUserSwitchCredentials = this.A00;
        boolean zA1Q = C18P.A1Q(101239);
        C46827MRr c46827MRr = new C46827MRr();
        c46827MRr.A00 = workUserSwitchCredentials;
        c46827MRr.A01 = strA0a;
        c46827MRr.A02 = zA1Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0Y(njO.A0I, AbstractC44812L6r.A0W(), this, c46827MRr);
    }
}
