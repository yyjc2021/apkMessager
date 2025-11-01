package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$color.C01872;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.851, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass851 {
    public C4ZN A00;
    public final Context A01;

    public AnonymousClass851() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    @NeverInline
    public C4ZN A00() {
        C4ZN c4zn = this.A00;
        if (c4zn != null) {
            return c4zn;
        }
        BPD bpd = new BPD(16, 4.0f, this.A01.getColor(C01872._name_removed__res_0x7f1802f5));
        this.A00 = bpd;
        return bpd;
    }
}
