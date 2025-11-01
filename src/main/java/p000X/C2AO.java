package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2AO */
/* loaded from: classes2.dex */
public final class C2AO {
    public final Context A04;
    public final C0M4 A00 = C273518x.A00(131090);
    public final C273418w A03 = C273318u.A00(68116);
    public final C273418w A02 = C273518x.A00(131194);
    public final C273418w A01 = C273518x.A00(67365);

    public C2AO() {
        this.A04 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public static final int A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return C1Vd.A00(AbstractC1080555l.A00, C1CO.A08(), 259200);
    }

    @NeverInline
    public static final boolean A01() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36315816798464290L);
    }

    public static final boolean A02() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((Boolean) AbstractC272018e.A05(98344)).booleanValue() && C18N.A1X(C1CO.A08(), 36323208437190671L);
    }

    public static final boolean A03() {
        C1BN.A09();
        return C18N.A1V(C1DO.A07, C1CO.A08(), 36310787394897285L);
    }

    public static final boolean A04(C2AO c2ao) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        if (((C34331dm) c2ao.A01.A00.get()).A03(C1BN.A06(interfaceC90234Iy), 38)) {
            return C18N.A1V(C1DO.A09, C1CO.A08(), 36315498970883918L);
        }
        return false;
    }

    public final boolean A05() {
        C1BN.A09();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        return C18N.A1V(c1do, interfaceC90164IoA08, 36316551237938396L) && C18N.A1V(c1do, C1CO.A08(), 36316551237872859L);
    }

    public final boolean A06() {
        if (A0C()) {
            return A04(this) || A01() || A05() || A02();
        }
        return false;
    }

    public final boolean A07() {
        C1BN.A09();
        C1BN.A09();
        return C18N.A1V(C1DO.A07, C1CO.A08(), 36310787394569602L) && C18N.A1X(C1CO.A08(), 36310787394635139L);
    }

    public final boolean A08() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A09()) {
            return !((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36310787399943579L);
        }
        return false;
    }

    public final boolean A09() {
        boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A03.A00.get();
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).Ac4(18298927208668176L)) {
            return false;
        }
        if (zBooleanValue) {
            return true;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        if (((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36310787392144761L)) {
            return true;
        }
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36310787399419289L);
    }

    public final boolean A0A() {
        boolean zA1X = C18N.A1X(C18N.A0N(this.A00), 18298927209782301L);
        PackageManager packageManager = (PackageManager) C273418w.A0D(this.A02);
        return zA1X ? C0Nt.A04(packageManager, "com.facebook.pages.app") : packageManager.getLaunchIntentForPackage("com.facebook.pages.app") != null;
    }

    public final boolean A0B() {
        if (!C18P.A1O() || A0A()) {
            return false;
        }
        C1BN.A09();
        return !C18N.A1X(C1CO.A08(), 36310787397059985L);
    }

    public final boolean A0C() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        if (((C34331dm) this.A01.A00.get()).A03(C1BN.A06(interfaceC90234Iy), 49) && A09()) {
            return C18N.A1V(C1DO.A07, C1CO.A08(), 36310787394176382L);
        }
        return false;
    }

    public final boolean A0D() {
        if (A09()) {
            return C18N.A1V(C1DO.A07, C1CO.A08(), 36310787394241919L);
        }
        return false;
    }
}
