package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.0Ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC10140Ok extends AbstractC878046y {
    public static final C20640qF A00() {
        return new C20640qF();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ol] */
    public static final C10150Ol A01() {
        return new InterfaceC93454Zf() { // from class: X.0Ol
            public static final String __redex_internal_original_name = "MessengerPlayIntegrityAttestationConditionalWorkerInfo";
            public final InterfaceC12750aj A00 = new InterfaceC12750aj() { // from class: X.0Om
                public static final InterfaceC162087iA A00() {
                    return (InterfaceC162087iA) C273318u.A04(270);
                }

                @Override // p000X.InterfaceC12750aj
                public /* bridge */ /* synthetic */ Object get() {
                    return A00();
                }
            };

            @Override // p000X.InterfaceC93454Zf
            public long AuI(FbUserSession fbUserSession) {
                C24750yX.A0G(fbUserSession, 0);
                return ((MobileConfigUnsafeContext) C1CO.A02()).AxI(72621110927098251L) * 1000;
            }

            @Override // p000X.InterfaceC93454Zf
            public C106134yn BAc(FbUserSession fbUserSession) {
                C24750yX.A0G(fbUserSession, 0);
                C106094yj c106094yj = new C106094yj();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A02();
                EnumC106114yl enumC106114yl = mobileConfigUnsafeContext.Ac4(2378182645164149016L) ? EnumC106114yl.BACKGROUND : EnumC106114yl.FOREGROUND_OR_BACKGROUND;
                if (mobileConfigUnsafeContext.Ac4(2378182645164214553L)) {
                    c106094yj.A03(AnonymousClass513.A01);
                }
                c106094yj.A02(enumC106114yl);
                c106094yj.A05(EnumC106214yv.CONNECTED);
                return c106094yj.A01();
            }

            @Override // p000X.InterfaceC93454Zf
            public boolean D7l(FbUserSession fbUserSession) {
                C24750yX.A0G(fbUserSession, 0);
                return ((MobileConfigUnsafeContext) C1CO.A02()).Ac4(72339635950323991L);
            }

            @Override // p000X.InterfaceC93454Zf
            public InterfaceC12750aj Afg() {
                return this.A00;
            }

            @Override // p000X.InterfaceC93454Zf
            public AnonymousClass501 BL6() {
                return AnonymousClass501.STATE_CHANGE;
            }

            @Override // p000X.InterfaceC93454Zf
            public String getFriendlyName() {
                return __redex_internal_original_name;
            }

            @Override // p000X.InterfaceC93454Zf
            public C53582a8 B7b() {
                return new C53582a8(627446925311111L);
            }
        };
    }
}
