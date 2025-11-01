package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.prefs.theme.ThemePreferences$State;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Zp */
/* loaded from: classes2.dex */
public final class C32371Zp {
    public ThemePreferences$State A00;
    public boolean A01;
    public boolean A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C02P A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final AtomicBoolean A0F;
    public final boolean A0G;
    public final Set A0H;

    /* JADX WARN: Removed duplicated region for block: B:145:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C32371Zp(FbUserSession fbUserSession) {
        ThemePreferences$State themePreferences$State;
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A0D = C273518x.A00(65663);
        this.A09 = C273518x.A00(131142);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A06 = contextA00;
        C02P c02p = (C02P) C272118f.A01(131141);
        this.A08 = c02p;
        this.A0E = C273318u.A01(contextA00, 67004);
        this.A0A = C273518x.A00(16422);
        this.A0B = C273518x.A00(131140);
        Set setA0A = AbstractC272018e.A0A(16453);
        C24750yX.A0C(setA0A);
        this.A0H = setA0A;
        this.A0C = C273318u.A00(65674);
        this.A0F = new AtomicBoolean(false);
        this.A05 = true;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A0D.A00.get();
        C28061Ce c28061CeA03 = C28061Ce.A01.A03(AbstractC29191Ia.A1g, str);
        C02P c02p2 = this.A08;
        C02P c02p3 = C02P.A0V;
        int iAtr = fbSharedPreferences.Atr(c28061CeA03, c02p2 == c02p3 ? ThemePreferences$State.A04.state : 0);
        FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) this.A0D.A00.get();
        C28051Cd c28051Cd = AbstractC29191Ia.A02;
        if (!fbSharedPreferences2.BRj(c28051Cd)) {
            C48c c48cEdit = ((FbSharedPreferences) this.A0D.A00.get()).edit();
            c48cEdit.Ck8(c28051Cd, iAtr);
            c48cEdit.commit();
        }
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341530034707465L)) {
            if (!this.A0F.getAndSet(true)) {
                this.A02 = ((FbSharedPreferences) this.A0D.A00.get()).Ac7(AbstractC29191Ia.A09, false);
            }
            this.A02 = this.A02;
        }
        int iAtr2 = ((FbSharedPreferences) this.A0D.A00.get()).Atr(c28051Cd, this.A08 == c02p3 ? ThemePreferences$State.A04.state : 0);
        if (iAtr2 != 0) {
            themePreferences$State = ThemePreferences$State.A04;
            if (themePreferences$State.state != iAtr2) {
                themePreferences$State = ThemePreferences$State.A03;
                if (themePreferences$State.state != iAtr2) {
                    themePreferences$State = ThemePreferences$State.A02;
                }
            }
        }
        this.A00 = themePreferences$State;
        this.A01 = A01(this);
        int i = Build.VERSION.SDK_INT;
        this.A03 = i >= 29 ? A02() : "";
        this.A0B.A00.get();
        boolean z = A00();
        this.A0G = z;
        if (str.length() == 0 || str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            if (c02p == C02P.A0Q) {
                boolean z2 = ((Boolean) this.A09.A00.get()).booleanValue();
                if (!z || i < 29 || z2) {
                    this.A00 = ThemePreferences$State.A02;
                    this.A01 = false;
                } else {
                    this.A00 = ThemePreferences$State.A04;
                    this.A01 = true;
                }
            }
        }
        ThemePreferences$State themePreferences$State2 = this.A00;
        C06F c06fAQD = C32391Zs.A00(fbUserSession, (C32391Zs) this.A0C.A00.get(), 1093349884).AQD();
        c06fAQD.A08("enabled", themePreferences$State2.state);
        c06fAQD.A05();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314326444941681L)) {
            this.A00 = ThemePreferences$State.A02;
        }
    }

    private final boolean A00() {
        return (Build.VERSION.SDK_INT >= 29) && (this.A06.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean A01(C32371Zp c32371Zp) {
        C02P c02p = c32371Zp.A08;
        if (c02p == C02P.A0D || c02p == C02P.A0V || ((Boolean) c32371Zp.A09.A00.get()).booleanValue()) {
            return true;
        }
        c32371Zp.A0B.A00.get();
        return false;
    }

    public final String A02() {
        return Build.VERSION.SDK_INT >= 29 ? A00() ? "dark" : "light" : "unsupported";
    }

    public final void A03(Resources.Theme theme) {
        if (this.A04) {
            return;
        }
        this.A04 = true;
        theme.applyStyle(AbstractC33391bv.A00(false), true);
    }

    public final void A04(Resources.Theme theme, boolean z) {
        String str;
        if (this.A05) {
            ((Executor) this.A0A.A00.get()).execute(new Runnable() { // from class: X.1bk
                public static final String __redex_internal_original_name = "ThemePreferences$asyncLogAppInitialTheme$1";
                public final /* synthetic */ C32371Zp A00;

                public RunnableC33341bk(C32371Zp this) {
                    c32371Zp = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C33411bx c33411bx = (C33411bx) this.A01.A0E.A00.get();
                    C32371Zp c32371Zp = c32371Zp;
                    C33411bx.A01(c32371Zp, c33411bx, C33411bx.A00(c32371Zp, c33411bx, C0RG.A0Y));
                }
            });
            this.A05 = false;
        }
        theme.applyStyle(z ? AbstractC33391bv.A00(true) : AbstractC33391bv.A00(false), true);
        Iterator it = this.A0H.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("applyTheme");
        }
        if (Build.VERSION.SDK_INT < 29 || this.A00 != ThemePreferences$State.A04 || C24750yX.areEqual(this.A03, A02())) {
            return;
        }
        C33411bx c33411bx = (C33411bx) C273418w.A0D(this.A0E);
        String str2 = this.A03;
        C24750yX.A0G(str2, 1);
        Integer num = C0RG.A0N;
        HashMap mapA00 = C33411bx.A00(this, c33411bx, num);
        mapA00.put("current_os_theme", AbstractC33431bz.A00(AbstractC33421by.A00(str2)));
        mapA00.put("event", 3 - num.intValue() != 0 ? "initial_app_start" : "system_theme_change");
        switch (C0RG.A0C.intValue()) {
            case 0:
                str = "light";
                break;
            case 1:
                str = "dark";
                break;
            default:
                str = "system";
                break;
        }
        mapA00.put("new_fb_theme", str);
        mapA00.put("new_os_theme", AbstractC33431bz.A00(AbstractC33421by.A00(A02())));
        C33411bx.A01(this, c33411bx, mapA00);
        this.A03 = A02();
    }

    public final boolean A05() {
        return this.A01 && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314326444941681L);
    }

    public final boolean A06() {
        C02P c02p;
        if (EndToEnd.isRunningEndToEndTest() && EndToEnd.A06("fb.e2e.enable_dark_mode")) {
            return true;
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314326445138291L) && (c02p = this.A08) != C02P.A0D && c02p != C02P.A0V) {
            return JGK.A00(this.A06);
        }
        ThemePreferences$State themePreferences$State = this.A00;
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314326444941681L) && (themePreferences$State == ThemePreferences$State.A04 ? A00() : C18O.A1W(themePreferences$State, ThemePreferences$State.A03)) && this.A01;
    }
}
