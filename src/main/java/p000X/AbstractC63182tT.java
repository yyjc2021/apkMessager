package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.BaseMigColorScheme;

/* renamed from: X.2tT */
/* loaded from: classes2.dex */
public abstract class AbstractC63182tT extends AbstractC878046y {
    public static final MigColorScheme A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return ((C33141bN) AbstractC29061Hl.A05(null, C1BN.A06(interfaceC90234Iy), 68394)).A01((BaseMigColorScheme) C272118f.A01(16650));
    }

    public static final MigColorScheme A01() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return ((C33141bN) AbstractC29061Hl.A05(null, C1BN.A06(interfaceC90234Iy), 68394)).A01((BaseMigColorScheme) C272118f.A01(16708));
    }

    public static final MigColorScheme A02() {
        return ((C33141bN) AbstractC29061Hl.A05(null, C1BN.A08(AbstractC272018e.A08(null, null, 65552)), 68394)).A01((BaseMigColorScheme) (AbstractC33231bW.A00(C18N.A0F(FbInjector.A00())) ? C272118f.A01(16650) : C272118f.A01(16708)));
    }

    public static final MigColorScheme A03() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return ((C33141bN) ((C33131bM) AbstractC29061Hl.A05(null, C1BN.A06(interfaceC90234Iy), 66206)).A00.A00.get()).A00();
    }
}
