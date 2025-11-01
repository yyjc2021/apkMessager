package p000X;

import android.R;
import android.content.Context;

/* renamed from: X.3CZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3CZ {
    public C65952yj A00;
    public C65952yj A01;

    public final void A00(boolean z) {
        C65952yj c65952yj = this.A00;
        Context context = c65952yj.getContext();
        int i = R.color.darker_gray;
        if (z) {
            i = R.color.holo_red_light;
        }
        C18Q.A0L(context, c65952yj, i);
        C65952yj c65952yj2 = this.A01;
        Context context2 = c65952yj2.getContext();
        int i2 = R.color.darker_gray;
        if (z) {
            i2 = R.color.holo_red_light;
        }
        C18Q.A0L(context2, c65952yj2, i2);
    }
}
