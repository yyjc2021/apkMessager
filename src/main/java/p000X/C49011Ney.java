package p000X;

import com.facebook.auth.credentials.PasswordCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ney, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49011Ney implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$AlohaPasswordAuthOperation";
    public final PasswordCredentials A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final /* synthetic */ NjO A06;

    public C49011Ney(PasswordCredentials passwordCredentials, NjO njO, String str, String str2, String str3, String str4, String str5) {
        this.A06 = njO;
        this.A00 = passwordCredentials;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A01 = str4;
        this.A02 = str5;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A06;
        String strA0a = AbstractC44813L6s.A0a(njO);
        PasswordCredentials passwordCredentials = this.A00;
        boolean zA1Q = C18P.A1Q(101239);
        String str = this.A04;
        String str2 = this.A05;
        String str3 = this.A03;
        String str4 = this.A01;
        String str5 = this.A02;
        MVX mvx = new MVX();
        mvx.A00 = passwordCredentials;
        mvx.A06 = strA0a;
        mvx.A07 = zA1Q;
        mvx.A05 = str;
        mvx.A04 = str2;
        mvx.A03 = str3;
        mvx.A01 = str4;
        mvx.A02 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0Y(njO.A09, AbstractC44812L6r.A0W(), this, mvx);
    }
}
