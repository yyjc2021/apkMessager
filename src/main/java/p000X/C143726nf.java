package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.6nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143726nf extends AbstractC159287dO {
    public final MigColorScheme A00;

    @NeverInline
    public C143726nf(MigColorScheme migColorScheme, C142566lf c142566lf) {
        C24750yX.A0G(migColorScheme, 2);
        this.A01 = c142566lf;
        super.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = migColorScheme;
    }
}
