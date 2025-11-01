package com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC113405Tq;
import p000X.AbstractC158037b7;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC34385GLa;
import p000X.AbstractC44809L6o;
import p000X.C0RG;
import p000X.C113325Ti;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.C33901cz;
import p000X.C33965Fyy;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC113315Th;
import p000X.EnumC113335Tj;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.InterfaceC90234Iy;

/* loaded from: classes7.dex */
public final class ThreadSettingsFeedbackAndReportingRow {
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;

    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, Capabilities capabilities, C33901cz c33901cz) {
        C24750yX.A0G(context, 0);
        AbstractC22361AkM.A0y(1, capabilities, c33901cz, fbUserSession);
        if (!AbstractC158037b7.A00(fbUserSession, threadSummary, C0RG.A01, EnumC113315Th.A0M.serverEntryPoint) || !capabilities.A00(88)) {
            boolean zA1O = C18P.A1O();
            C271918d c271918dA00 = C271918d.A00(67131);
            boolean z = !AbstractC34385GLa.A01(c33901cz) && (capabilities.A00(17) || (capabilities.A00(30) && (user == null || !user.A0C())));
            if (!zA1O) {
                return z;
            }
            if (z && C18N.A1X(ECG.A0e(c271918dA00), 36316628547284251L)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C31788EtO A01() {
        Context context;
        int i;
        String strA0v;
        C33965Fyy c33965Fyy = (C33965Fyy) AbstractC272018e.A05(100152);
        C2ZU c2zu = new C2ZU(EnumC34131dQ.A1h);
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A02;
        C24750yX.A0G(fbUserSession, 0);
        C113325Ti c113325Ti = (C113325Ti) AbstractC272018e.A05(67969);
        Integer num = C0RG.A01;
        EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, num);
        if (enumC113335TjA00 == null) {
            context = c33965Fyy.A00;
            strA0v = C18N.A0t(context, 2132034363);
        } else if (AbstractC113405Tq.A00(threadSummary)) {
            context = c33965Fyy.A00;
            i = 2132034363;
            strA0v = AbstractC22353AkE.A0v(context, i);
        } else {
            if (EnumC113335Tj.A04 != enumC113335TjA00) {
                C271918d c271918dA0J = AbstractC22352AkD.A0J(C18N.A0D(), 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918dA0J.get());
                String str = enumC113335TjA00.serverLocation;
                EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
                if (!AbstractC158037b7.A01(fbUserSessionA06, str, enumC113315Th.serverEntryPoint) || AbstractC158037b7.A02(enumC113335TjA00.serverLocation)) {
                    C272118f.A01(67132);
                    if (AbstractC158037b7.A00(fbUserSession, threadSummary, num, enumC113315Th.serverEntryPoint) || AbstractC158037b7.A01(fbUserSession, enumC113335TjA00.serverLocation, enumC113315Th.serverEntryPoint)) {
                    }
                    strA0v = AbstractC22353AkE.A0v(context, i);
                }
            }
            context = c33965Fyy.A00;
            i = 2132034364;
            strA0v = AbstractC22353AkE.A0v(context, i);
        }
        String strA0v2 = AbstractC22353AkE.A0v(context, AbstractC113405Tq.A00(threadSummary) ? 2132034362 : 2132034361);
        return new C31788EtO(FND.A13, c2zu, ECF.A12(), C0RG.A00, AbstractC44809L6o.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), strA0v, strA0v2, null, false);
    }
}
