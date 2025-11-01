package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9X2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9X2 extends AbstractC188098th {
    public final MigColorScheme A00;
    public final InterfaceC147926v3 A01;
    public final boolean A02;
    public final FbUserSession A03;

    @NeverInline
    public C9X2(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        this.A00 = migColorScheme;
        this.A01 = interfaceC147926v3;
        this.A02 = z;
        this.A03 = fbUserSession;
    }
}
