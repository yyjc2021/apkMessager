package p000X;

import com.facebook.auth.credentials.NonceCredentials;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ner, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49004Ner implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$NonceAuthOperation";
    public final NonceCredentials A00;
    public final /* synthetic */ NjO A01;

    public C49004Ner(NonceCredentials nonceCredentials, NjO njO) {
        this.A01 = njO;
        this.A00 = nonceCredentials;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A01;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        NonceCredentials nonceCredentials = this.A00;
        boolean zA1Q = C18P.A1Q(101239);
        MTK mtk = new MTK();
        mtk.A00 = nonceCredentials;
        mtk.A02 = strA0a;
        mtk.A01 = strBGI;
        mtk.A03 = zA1Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44813L6s.A0X(AbstractC44810L6p.A0F(njO.A0W), null, AbstractC44812L6r.A0W(), this, mtk);
    }
}
