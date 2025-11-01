package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6mF */
/* loaded from: classes4.dex */
public final class C142906mF {
    public C33901cz A00;
    public final Context A01;
    public final C1Ae A02;
    public final C273418w A03;
    public final C273418w A04;
    public final FbUserSession A05;

    public C142906mF(C1Ae c1Ae) {
        this.A02 = c1Ae;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A04 = C273518x.A00(16710);
        this.A03 = C273318u.A03(c1Ae.A00.A00, 67038);
        this.A05 = ((C19p) C272118f.A01(66011)).A02();
    }

    public final C114015Wm A00(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, EA0 ea0) throws Resources.NotFoundException {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(migColorScheme, 3);
        C168517uM c168517uM = (C168517uM) this.A03.A00.get();
        Context context = this.A01;
        C33901cz c33901cz = this.A00;
        c168517uM.A00.A00.get();
        if (C120015lE.A02() && !((FbSharedPreferences) c168517uM.A02.A00.get()).Ac7(C168517uM.A04, false) && ((C125315v5) c168517uM.A01.A00.get()).A01(fbUserSession, threadKey) && c33901cz != null && c33901cz.A01(C179818cm.class) != null) {
            c33901cz.A01(C179818cm.class);
        }
        Object objA01 = C272118f.A01(66086);
        Object objA03 = C1C7.A03(this.A02.A00.A00, fbUserSession, 49281);
        int i = AbstractC93944aY.A00;
        String string = context.getResources().getString(ThreadKey.A0h(threadKey) ? 2132035508 : 2132035509);
        C24750yX.A0C(string);
        C141436jZ c141436jZ = new C141436jZ(string);
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A04 = new C187638sG(0, fbUserSession, objA03, this, objA01, ea0);
        c141436jZ.A05 = new DS0(ea0, 3);
        c141436jZ.A08 = "video_call_button";
        c141436jZ.A07 = "video_call_button";
        c141436jZ.A00 = ((C45761zk) this.A04.A00.get()).A05(EnumC34131dQ.A1U, EnumC45771zl.SIZE_32);
        return new C114015Wm(c141436jZ);
    }
}
