package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nf0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49013Nf0 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$NativeSSOAuthOperation";
    public final BrowserToNativeSSOCredentials A00;
    public final String A01;
    public final /* synthetic */ NjO A02;

    public C49013Nf0(BrowserToNativeSSOCredentials browserToNativeSSOCredentials, NjO njO, String str) {
        this.A02 = njO;
        this.A00 = browserToNativeSSOCredentials;
        this.A01 = str;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        NjO njO = this.A02;
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        BrowserToNativeSSOCredentials browserToNativeSSOCredentials = this.A00;
        String str = this.A01;
        boolean zA1Q = C18P.A1Q(101239);
        MTJ mtj = new MTJ();
        mtj.A00 = browserToNativeSSOCredentials;
        mtj.A02 = str;
        mtj.A03 = zA1Q;
        mtj.A01 = strBGI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (AuthenticationResult) AbstractC44813L6s.A0X(AbstractC44810L6p.A0F(njO.A0V), null, AbstractC44812L6r.A0W(), this, mtj);
    }
}
