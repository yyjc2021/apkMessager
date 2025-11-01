package com.facebook.messaging.notificationsound.plugins.customthreadsound.notification.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C35533Gtw;
import p000X.C40351pV;
import p000X.DFH;
import p000X.ECI;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GCM;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes7.dex */
public abstract class ThreadSettingsNotificationSoundRow {
    public static final C35533Gtw A00(Context context, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 1);
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        GCM gcm = new GCM(EnumC34141dR.A0U, null);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034434);
        gs9A00.A02 = FND.A1l;
        gs9A00.A00 = 1280034128L;
        gs9A00.A04 = gcm;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A14, null, null);
        return C35533Gtw.A00(new DFH(threadSummary, 62), gs9A00);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        AbstractC93754aD.A1K(capabilities, fbUserSession);
        if (threadSummary == null || !capabilities.A00(54)) {
            return false;
        }
        return ((((C40351pV) C272118f.A01(68117)).A03() && C18N.A1X(C1CO.A08(), 36313815344947037L)) || ECI.A0X(fbUserSession).A04(AbstractC22352AkD.A0b(threadSummary))) ? false : true;
    }
}
