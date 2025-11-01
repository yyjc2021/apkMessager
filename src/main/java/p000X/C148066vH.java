package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148066vH implements InterfaceC164847mr {
    public final ThreadViewColorScheme A00;
    public final InterfaceC22133AgJ A01;
    public final C0K4 A02;
    public final boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final MigColorScheme A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;

    public C148066vH(Context context, FbUserSession fbUserSession, ThreadViewColorScheme threadViewColorScheme, InterfaceC22133AgJ interfaceC22133AgJ, C0K4 c0k4, boolean z) {
        C24750yX.A0G(threadViewColorScheme, 3);
        C24750yX.A0G(interfaceC22133AgJ, 4);
        this.A04 = fbUserSession;
        this.A00 = threadViewColorScheme;
        this.A01 = interfaceC22133AgJ;
        this.A03 = z;
        this.A09 = c0k4;
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        C24750yX.A0C(migColorScheme);
        this.A07 = migColorScheme;
        Integer num = C0RG.A0C;
        this.A02 = AnonymousClass016.A00(num, C148076vI.A00);
        this.A05 = C27791Ba.A00(context, 83129);
        this.A08 = AnonymousClass016.A01(new C186648qN(this, 41));
        this.A06 = C273318u.A00(67523);
        this.A0A = AnonymousClass016.A00(num, new C186688qS(35, context, this));
    }

    @Override // p000X.InterfaceC164847mr
    public MigColorScheme Af6() {
        return this.A07;
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 AmX() {
        return this.A08;
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 Ax9() {
        return this.A09;
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 AzV() {
        return this.A02;
    }

    @Override // p000X.InterfaceC164847mr
    public C0K4 B8k() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC164847mr
    public C1514572w BDe() {
        return (C1514572w) this.A05.A00.get();
    }

    @Override // p000X.InterfaceC164847mr
    public ThreadViewColorScheme BJF() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164847mr
    public C30341Nf BJt() {
        return (C30341Nf) this.A06.A00.get();
    }
}
