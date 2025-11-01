package p000X;

import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138526eC {
    public final Resources A00;

    public C138526eC() {
        this.A00 = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getResources();
    }

    public String A00(int i) {
        return AbstractC93744aC.A0l(this.A00, Double.valueOf(Math.max(i / 1048576.0f, 0.1d)), 2132022771);
    }

    @NeverInline
    public String A01(int i) {
        Resources resources;
        int i2;
        if (i < 2048) {
            resources = this.A00;
            i2 = 2132019611;
        } else {
            i /= 1024;
            if (i < 2048) {
                resources = this.A00;
                i2 = 2132019612;
            } else {
                i /= 1024;
                resources = this.A00;
                i2 = 2132019613;
            }
        }
        return resources.getString(i2, AnonymousClass001.A1Z(i));
    }
}
