package p000X;

import android.graphics.Typeface;

/* renamed from: X.0TO, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0TO {
    public abstract void A01(int i);

    public abstract void A03(Typeface typeface);

    public final void A00(final int i) {
        AnonymousClass001.A09().post(new Runnable() { // from class: X.0TN
            public static final String __redex_internal_original_name = "ResourcesCompat$FontCallback$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                this.A01.A01(i);
            }
        });
    }

    public final void A02(final Typeface typeface) {
        AnonymousClass001.A09().post(new Runnable() { // from class: X.0TM
            public static final String __redex_internal_original_name = "ResourcesCompat$FontCallback$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.A03(typeface);
            }
        });
    }
}
