package p000X;

import android.content.Context;
import android.os.Build;

/* renamed from: X.0nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19260nm {
    public C04g A00 = null;
    public boolean A01 = false;
    public final Context A02;
    public final boolean A03;

    public C04g A00(int i) {
        if (this.A01) {
            return this.A00;
        }
        synchronized (this) {
            if (!this.A01) {
                if (Build.VERSION.SDK_INT < 30) {
                    this.A01 = true;
                    return null;
                }
                this.A00 = C04g.A00(this.A02, i, this.A03);
                this.A01 = true;
            }
            return this.A00;
        }
    }

    public C19260nm(Context context, boolean z) {
        this.A02 = context;
        this.A03 = z;
    }
}
