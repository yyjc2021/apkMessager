package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Zy */
/* loaded from: classes.dex */
public final class C0Zy extends AbstractC12480a8 {
    @NeverInline
    public C0Zy() {
        this.A00 = C0RG.A00;
        this.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC12480a8
    public Boolean A02(Context context) {
        return AnonymousClass001.A0K();
    }
}
