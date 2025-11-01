package p000X;

import android.content.ContentResolver;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DU3 implements C49V {

    /* renamed from: $t */
    public final int f1357$t;
    public final Object A00;

    public DU3(Object obj, int i) {
        this.f1357$t = i;
        this.A00 = obj;
    }

    public static D4v A00(ContentResolver contentResolver, Object obj) {
        DU3 du3 = new DU3(obj, 1);
        C60342oW c60342oW = new C60342oW();
        c60342oW.A00 = du3;
        D4v d4v = new D4v();
        d4v.A01 = c60342oW;
        d4v.A00 = contentResolver;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d4v;
    }

    @Override // p000X.C49V
    public final void CqS(Throwable th) {
        if (this.f1357$t != 0) {
            ((EAN) this.A00).softReport("IpcExceptionFactory_DESERIALIZATION_FAILED", th);
        } else {
            ((C0NH) this.A00).softReport("IpcExceptionFactory_DESERIALIZATION_FAILED", th);
        }
    }
}
