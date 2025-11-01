package p000X;

import android.content.Context;

/* renamed from: X.0og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19780og {
    public final synchronized AnonymousClass025 A00(Context context) {
        AnonymousClass025 anonymousClass025;
        C24750yX.A0G(context, 0);
        anonymousClass025 = AnonymousClass025.A00;
        if (anonymousClass025 == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            anonymousClass025 = new AnonymousClass025(context, AnonymousClass026.A00(context));
            AnonymousClass025.A00 = anonymousClass025;
        }
        return anonymousClass025;
    }
}
