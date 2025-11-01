package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6mG */
/* loaded from: classes4.dex */
public final class C142916mG {
    public final Context A00;
    public final C273418w A01;
    public final C2BJ A02;
    public final C41321rL A03;
    public final FbUserSession A04;
    public final C2B3 A05;

    public C142916mG() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(16710);
        this.A03 = (C41321rL) C272118f.A01(66086);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        this.A04 = fbUserSessionA02;
        this.A05 = (C2B3) AbstractC272018e.A05(67335);
        this.A02 = C2B3.A00(contextA00, fbUserSessionA02, C2B8.A0O);
    }

    public final C114015Wm A00(EnumC168497uK enumC168497uK, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, EA0 ea0, boolean z) throws Resources.NotFoundException {
        Resources resources;
        int i;
        String string;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(migColorScheme, 3);
        int i2 = AbstractC93944aY.A00;
        if (ThreadKey.A0h(threadKey)) {
            string = AbstractC93744aC.A0k(this.A00.getResources(), 2132035507);
        } else {
            if (!z || enumC168497uK == EnumC168497uK.CALL_REQUEST_BUTTON) {
                resources = this.A00.getResources();
                i = 2132035505;
            } else {
                resources = this.A00.getResources();
                i = 2132035506;
            }
            string = resources.getString(i);
            if (string == null) {
                C24750yX.A0F(string);
            }
        }
        C141436jZ c141436jZ = new C141436jZ(string);
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A04 = new C187618sE(1, fbUserSession, this, ea0);
        c141436jZ.A00 = ((C45761zk) this.A01.A00.get()).A05(EnumC34131dQ.A5X, EnumC45771zl.SIZE_32);
        String str = "audio_call_button";
        if (z) {
            if (enumC168497uK == EnumC168497uK.CALL_REQUEST_GREEN_DOT_ICON) {
                c141436jZ.A03 = new C42271tO(1, C18M.A00(123));
                str = "audio_call_button_green_dot";
            } else if (enumC168497uK == EnumC168497uK.CALL_REQUEST_GREEN_ICON) {
                str = "audio_call_button_green_icon_and_subheader";
            }
        }
        c141436jZ.A08 = str;
        return new C114015Wm(c141436jZ);
    }
}
