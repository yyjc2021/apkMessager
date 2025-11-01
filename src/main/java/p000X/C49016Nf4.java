package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nf4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49016Nf4 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$DblAuthOperation";
    public String A00;
    public final DeviceBasedLoginCredentials A01;
    public final String A02;
    public final /* synthetic */ NjO A03;

    public C49016Nf4(DeviceBasedLoginCredentials deviceBasedLoginCredentials, NjO njO, String str, String str2) {
        this.A03 = njO;
        this.A01 = deviceBasedLoginCredentials;
        this.A02 = str;
        this.A00 = str2;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        if (AbstractC29281Ij.A0A(this.A00)) {
            String strA0a = AbstractC44813L6s.A0a(this.A03);
            this.A00 = strA0a;
            if (strA0a == null) {
                strA0a = "";
            }
            this.A00 = strA0a;
        }
        NjO njO = this.A03;
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        DeviceBasedLoginCredentials deviceBasedLoginCredentials = this.A01;
        String str = this.A00;
        boolean zA1Q = C18P.A1Q(101239);
        String str2 = this.A02;
        MUD mud = new MUD();
        mud.A00 = deviceBasedLoginCredentials;
        mud.A03 = str;
        mud.A01 = strBGI;
        mud.A04 = zA1Q;
        mud.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (AuthenticationResult) AbstractC44813L6s.A0X(AbstractC44810L6p.A0F(njO.A0U), null, AbstractC44812L6r.A0W(), this, mud);
    }
}
