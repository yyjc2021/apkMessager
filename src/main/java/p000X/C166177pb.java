package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166177pb implements InterfaceC21913AcX {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final InterfaceC22548AnS A02;
    public final InterfaceC147926v3 A03;
    public final C0K4 A04;
    public final Function1 A05;
    public final boolean A06;

    public C166177pb(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC22548AnS interfaceC22548AnS, InterfaceC147926v3 interfaceC147926v3, Function1 function1, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(interfaceC22548AnS, 3);
        C24750yX.A0G(interfaceC147926v3, 4);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A02 = interfaceC22548AnS;
        this.A03 = interfaceC147926v3;
        this.A06 = z;
        this.A05 = function1;
        this.A04 = AnonymousClass016.A00(C0RG.A01, new C186528qB(this, 39));
    }
}
