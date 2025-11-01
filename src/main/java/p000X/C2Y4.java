package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2Y4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Y4 {
    public final FbUserSession A00;
    public final C273418w A01 = C273518x.A00(131091);
    public final C273418w A02 = C273318u.A00(68259);
    public final C273418w A03;
    public final EnumC35341fo A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;

    public C2Y4(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC88804Cb interfaceC88804Cb, EnumC35341fo enumC35341fo, MigColorScheme migColorScheme) {
        this.A00 = fbUserSession;
        this.A04 = enumC35341fo;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68254);
        Integer num = C0RG.A01;
        this.A06 = AnonymousClass016.A00(num, new C61812rB(context, 35));
        this.A05 = AnonymousClass016.A00(num, C2Y5.A00);
        this.A09 = AnonymousClass016.A00(num, new C61962rQ(2, interfaceC88804Cb, c0x0, migColorScheme, this));
        this.A0A = AnonymousClass016.A00(num, new C61922rM(3, migColorScheme, context, this));
        this.A0B = AnonymousClass016.A00(num, new C61862rG(20, migColorScheme, this));
        this.A08 = AnonymousClass016.A00(num, new C61862rG(19, migColorScheme, this));
        this.A07 = AnonymousClass016.A00(num, new C61862rG(18, migColorScheme, this));
    }

    public static final boolean A00(C2Y4 c2y4) {
        if (c2y4.A04 != EnumC35341fo.A0A) {
            return false;
        }
        c2y4.A02.A00.get();
        return C28B.A01(c2y4.A00);
    }

    public static final boolean A01(C2Y4 c2y4) {
        EnumC35341fo enumC35341fo = c2y4.A04;
        if (enumC35341fo != EnumC35341fo.A0A && enumC35341fo != EnumC35341fo.A08) {
            return false;
        }
        c2y4.A02.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340331735356163L);
    }

    public static final boolean A02(C2Y4 c2y4) {
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c2y4.A01.A00.get())).Ac4(36318960714529538L);
    }
}
