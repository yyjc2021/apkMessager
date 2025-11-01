package p000X;

import com.facebook.auth.credentials.PasswordCredentials;

/* renamed from: X.Nev, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49008Nev implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$10";
    public final /* synthetic */ NjO A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C49008Nev(NjO njO, String str, String str2, String str3) {
        this.A00 = njO;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A00;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        C48187MvZ c48187MvZ = new C48187MvZ(new PasswordCredentials(this.A03, C0RG.A0u, this.A02), strA0a, strBGI, null, null, this.A01, null, null, C18P.A1Q(101239));
        return AbstractC44813L6s.A0X(njO.A0C, null, AbstractC44812L6r.A0W(), this, c48187MvZ);
    }
}
