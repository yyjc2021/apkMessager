package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsContext;
import java.util.List;

/* renamed from: X.Mvz */
/* loaded from: classes9.dex */
public final class C48210Mvz {
    public Intent A00;
    public IabCommonTrait A01;
    public InterfaceC44638Kzx A02;
    public InterfaceC44638Kzx A03;
    public InterfaceC44638Kzx A04;
    public InterfaceC44638Kzx A05;
    public InterfaceC44638Kzx A06;
    public InterfaceC44638Kzx A07;
    public C49085NgG A08;
    public C49079NgA A09;
    public N2a A0A;
    public OZQ A0B;
    public C47661Mm7 A0C;
    public C49086NgH A0D;
    public N14 A0E;
    public InterfaceC50561OYr A0F;
    public C273418w A0G;
    public Integer A0H;
    public List A0I;
    public List A0J;
    public List A0K;
    public List A0L;
    public List A0M;

    public static final void A00(C48210Mvz c48210Mvz) {
        N2a n2a;
        EnumC46584MGr enumC46584MGr;
        IABAdsContext iABAdsContext;
        IABAdsContext iABAdsContext2;
        Intent intent = c48210Mvz.A00;
        if (intent != null) {
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c48210Mvz.A0G);
            boolean z = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", false);
            boolean z2 = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_SHOW_TABS_ICON_IN_HEADER", false);
            boolean z3 = intent.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false);
            IabCommonTrait iabCommonTrait = c48210Mvz.A01;
            if ((iabCommonTrait instanceof IABAdsContext) && (iABAdsContext2 = (IABAdsContext) iabCommonTrait) != null) {
                iABAdsContext2.A0Q.contains(MJC.A02);
            }
            InterfaceC44638Kzx interfaceC44638KzxA00 = null;
            if ((iabCommonTrait instanceof IABAdsContext) && (iABAdsContext = (IABAdsContext) iabCommonTrait) != null) {
                iABAdsContext.A0Q.contains(MJC.A02);
            }
            if (z && z2) {
                n2a = c48210Mvz.A0A;
                if (n2a != null) {
                    enumC46584MGr = EnumC46584MGr.A0M;
                    interfaceC44638KzxA00 = n2a.A00(fbUserSessionA04, enumC46584MGr);
                }
                C24750yX.A0O("staticActionProvider");
                throw C0RU.createAndThrow();
            }
            if (z3) {
                n2a = c48210Mvz.A0A;
                if (n2a != null) {
                    enumC46584MGr = EnumC46584MGr.A0F;
                    interfaceC44638KzxA00 = n2a.A00(fbUserSessionA04, enumC46584MGr);
                }
                C24750yX.A0O("staticActionProvider");
                throw C0RU.createAndThrow();
            }
            c48210Mvz.A02 = interfaceC44638KzxA00;
        }
    }
}
