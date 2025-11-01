package p000X;

import android.content.Context;

/* renamed from: X.026 */
/* loaded from: classes.dex */
public final class AnonymousClass026 {
    public static AnonymousClass027 A00;

    public static final synchronized AnonymousClass027 A00(Context context) {
        AnonymousClass027 anonymousClass027;
        C24750yX.A0G(context, 0);
        anonymousClass027 = A00;
        if (anonymousClass027 == null) {
            anonymousClass027 = new AnonymousClass027(context);
            A00 = anonymousClass027;
        }
        return anonymousClass027;
    }
}
