package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Mac;

/* renamed from: X.OKl */
/* loaded from: classes9.dex */
public final class C50290OKl extends ThreadLocal {
    public final /* synthetic */ O5J A00;

    public C50290OKl(final O5J this$0) {
        this.A00 = this$0;
    }

    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() throws InvalidKeyException {
        try {
            C48616NCk c48616NCk = C48616NCk.A05;
            O5J o5j = this.A00;
            MF8 mf8 = O5J.A04;
            Mac mac = (Mac) c48616NCk.A00.Ato(o5j.A00);
            mac.init(o5j.A01);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
