package p000X;

import android.view.View;

/* renamed from: X.Ndr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48947Ndr implements InterfaceC50439OSs {

    /* renamed from: $t */
    public final int f2866$t;
    public final Object A00;

    public C48947Ndr(Object obj, int i) {
        this.f2866$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50439OSs
    public final int B6c(View view, int i) {
        switch (this.f2866$t) {
            case 0:
                return (int) (i * C18N.A00(this.A00));
            case 1:
                return Math.min(i, AnonymousClass001.A01(this.A00));
            default:
                return 0;
        }
    }
}
