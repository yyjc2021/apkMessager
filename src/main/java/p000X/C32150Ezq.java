package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ezq */
/* loaded from: classes7.dex */
public final class C32150Ezq extends C4C0 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public HNJ A05;
    public MigColorScheme A06;
    public ImmutableList A07;
    public C0K4 A08;

    public static final ArrayList A00(C32150Ezq c32150Ezq, String str) {
        Context context = c32150Ezq.A01;
        FbUserSession fbUserSession = c32150Ezq.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C47696Mmg c47696Mmg = (C47696Mmg) C1Y5.A00("com_facebook_messaging_nativepagereply_plugins_interfaces_toolstabiteminterface_ToolsTabItemInterfaceSpec", str, new Object[]{context, fbUserSession, c32150Ezq.A05, c32150Ezq.A06, C273418w.A0D(c32150Ezq.A03)});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47696Mmg.A00.AKe();
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A04);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        C28051Cd c28051CdA02 = C23A.A02(fbUserSessionImpl.A00, fbUserSessionImpl.A01);
        C24750yX.A0C(c28051CdA02);
        fbSharedPreferencesA0B.CmX((InterfaceC75403cz) this.A08.getValue(), c28051CdA02);
        A05(new C42271tO(A08(), "RED_WITH_TEXT"));
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A04);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        C28051Cd c28051CdA02 = C23A.A02(fbUserSessionImpl.A00, fbUserSessionImpl.A01);
        C24750yX.A0C(c28051CdA02);
        fbSharedPreferencesA0B.DH1((InterfaceC75403cz) this.A08.getValue(), c28051CdA02);
    }

    public final int A08() {
        String str;
        ImmutableList immutableList = this.A07;
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            int i = 0;
            while (c4ggA0e.hasNext()) {
                EnumC46595MHd enumC46595MHd = (EnumC46595MHd) c4ggA0e.next();
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A04);
                FbUserSession fbUserSession = this.A02;
                str = "fbUserSession";
                if (fbUserSession != null) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    C28051Cd c28051CdA03 = C23A.A03(fbUserSessionImpl.A00, fbUserSessionImpl.A01, enumC46595MHd.keyName);
                    C24750yX.A0C(c28051CdA03);
                    if (!fbSharedPreferencesA0B.Ac7(c28051CdA03, false)) {
                        i++;
                        if (!C24750yX.areEqual(enumC46595MHd.keyName, "auto_reply")) {
                            continue;
                        } else if (this.A02 != null) {
                            ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326412482927710L);
                        }
                    }
                }
            }
            this.A00 = i;
            return i;
        }
        str = "toolsTabItemFinderKeys";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
