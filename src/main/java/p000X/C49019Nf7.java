package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.PasswordCredentials;

/* renamed from: X.Nf7, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49019Nf7 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$PasswordAuthOperation";
    public final PasswordCredentials A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final /* synthetic */ NjO A06;

    public C49019Nf7(PasswordCredentials passwordCredentials, NjO njO, String str) {
        this(passwordCredentials, njO, null, str, null, null, null);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        NjO njO = this.A06;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        C48187MvZ c48187MvZ = new C48187MvZ(this.A00, strA0a, strBGI, this.A01, this.A04, this.A02, this.A05, this.A03, C18P.A1Q(101239));
        return (AuthenticationResult) AbstractC44813L6s.A0X(njO.A0C, null, AbstractC44812L6r.A0W(), this, c48187MvZ);
    }

    public C49019Nf7(PasswordCredentials passwordCredentials, NjO njO, String str, String str2, String str3, String str4, String str5) {
        this.A06 = njO;
        this.A00 = passwordCredentials;
        this.A01 = str;
        this.A02 = str3;
        this.A05 = str4;
        this.A03 = str5;
        this.A04 = AbstractC29281Ij.A0A(str2) ? passwordCredentials.A04 : str2;
    }
}
