package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.3ls */
/* loaded from: classes3.dex */
public final class C79043ls extends C1H4 {
    public final EnumC34141dR A00;
    public final C2JK A01;
    public final C89744Gn A02;
    public final C89744Gn A03;
    public final C29X A04;
    public final U9Q A05;
    public final U9Q A06;
    public final U9Q A07;
    public final EnumC79033lr A08;
    public final C4VK A09;
    public final MigColorScheme A0A;
    public final CharSequence A0B;
    public final boolean A0C;

    public C79043ls(EnumC34141dR enumC34141dR, C2JK c2jk, C89744Gn c89744Gn, C89744Gn c89744Gn2, C29X c29x, U9Q u9q, U9Q u9q2, U9Q u9q3, EnumC79033lr enumC79033lr, C4VK c4vk, MigColorScheme migColorScheme, CharSequence charSequence, boolean z) {
        C24750yX.A0G(enumC34141dR, 1);
        C24750yX.A0G(c2jk, 2);
        C24750yX.A0G(migColorScheme, 3);
        this.A00 = enumC34141dR;
        this.A01 = c2jk;
        this.A0A = migColorScheme;
        this.A0B = charSequence;
        this.A02 = c89744Gn;
        this.A0C = z;
        this.A08 = enumC79033lr;
        this.A09 = c4vk;
        this.A05 = u9q;
        this.A06 = u9q2;
        this.A07 = u9q3;
        this.A04 = c29x;
        this.A03 = c89744Gn2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
        c79063luA05.A2R(fbUserSessionA06);
        c79063luA05.A2S(this.A00);
        c79063luA05.A2L(this.A0B);
        c79063luA05.A2T(this.A01);
        c79063luA05.A2Y(this.A0A);
        c79063luA05.A2M(this.A0C);
        c79063luA05.A2X(this.A08);
        C4VK c4vk = this.A09;
        C79053lt c79053lt = c79063luA05.A01;
        c79053lt.A0B = c4vk;
        c79063luA05.A1a(this.A02);
        c79063luA05.A1i(this.A03);
        c79063luA05.A2V(this.A05);
        c79053lt.A05 = null;
        c79063luA05.A2W(this.A06);
        c79053lt.A09 = this.A07;
        c79053lt.A08 = null;
        AbstractC49322Fi.A00(c79063luA05, this.A04);
        return c79063luA05.A2O();
    }
}
