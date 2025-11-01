package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.84W, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84W extends AbstractC188098th {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final InterfaceC147926v3 A02;
    public final Function1 A03;
    public final boolean A04;

    @NeverInline
    public C84W(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC147926v3 interfaceC147926v3, Function1 function1, boolean z) {
        this.A01 = migColorScheme;
        this.A02 = interfaceC147926v3;
        this.A04 = z;
        this.A03 = function1;
        this.A00 = fbUserSession;
    }
}
