package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9XA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9XA extends AbstractC188148tm {
    public MigColorScheme A00;

    @NeverInline
    public C9XA(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
