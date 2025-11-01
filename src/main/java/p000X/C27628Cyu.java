package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cyu */
/* loaded from: classes6.dex */
public final class C27628Cyu {
    public C36571hz A00;
    public C51282Os A01;

    public static final C27628Cyu A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C27628Cyu c27628Cyu = new C27628Cyu();
        c27628Cyu.A00 = (C36571hz) C1C7.A04(anonymousClass473, 16670);
        c27628Cyu.A01 = (C51282Os) C1C7.A04(anonymousClass473, 16785);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27628Cyu;
    }

    public C51332Ox A01(EnumC53342Zk enumC53342Zk, ImmutableList immutableList) {
        C36571hz c36571hz = this.A00;
        EnumC51172Oe enumC51172Oe = enumC53342Zk.tileBadge;
        C51162Od c51162OdA03 = C36571hz.A03(c36571hz);
        c51162OdA03.A07 = C36571hz.A08(immutableList);
        c51162OdA03.A01(enumC51172Oe);
        return c51162OdA03.A00();
    }

    public C51332Ox A02(ImmutableList immutableList) {
        C36571hz c36571hz = this.A00;
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        C51162Od c51162OdA03 = C36571hz.A03(c36571hz);
        c51162OdA03.A07 = C36571hz.A08(immutableList);
        c51162OdA03.A01(enumC51172Oe);
        return c51162OdA03.A00();
    }

    public InterfaceC78183kB A03(User user) {
        EnumC51172Oe enumC51172OeA02 = EnumC51172Oe.A0T;
        C51282Os c51282Os = this.A01;
        if (c51282Os != null) {
            enumC51172OeA02 = c51282Os.A02(user);
        }
        return this.A00.A0S(user, enumC51172OeA02);
    }
}
