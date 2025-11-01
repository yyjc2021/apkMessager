package com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.HashSet;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93764aE;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C31761EsB;
import p000X.C33901cz;
import p000X.C35533Gtw;
import p000X.C46083Lpk;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.FOX;
import p000X.GCM;
import p000X.GL2;
import p000X.GLK;
import p000X.GS9;
import p000X.ViewOnClickListenerC34491GaP;

/* loaded from: classes7.dex */
public abstract class RestrictThreadSettingsRow {
    /* JADX WARN: Removed duplicated region for block: B:11:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, C33901cz c33901cz) {
        boolean z;
        int i;
        GS9 gs9A00;
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, threadKey, c33901cz, fbUserSession);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 100639);
        C46083Lpk c46083Lpk = (C46083Lpk) c33901cz.A02(null, C46083Lpk.class);
        boolean z2 = false;
        if (c46083Lpk != null) {
            z = c46083Lpk.A01;
            z2 = c46083Lpk.A00;
            if (z) {
                i = 2132034490;
                if (z2) {
                    i = 2132034491;
                }
            } else {
                i = 2132034460;
                if (!z2) {
                }
            }
            String strA0t = C18N.A0t(context, i);
            GCM gcm = new GCM(EnumC34141dR.A2I, null);
            gs9A00 = GS9.A00();
            gs9A00.A05(strA0t);
            gs9A00.A02 = FND.A2G;
            gs9A00.A00 = 1038119633L;
            gs9A00.A04 = gcm;
            gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A51, null, null);
            gs9A00.A0B = AbstractC22353AkE.A0q(z2);
            if (!gs9A00.A0F.contains("isEnabled")) {
                HashSet hashSetA0y = C18N.A0y(gs9A00.A0F);
                gs9A00.A0F = hashSetA0y;
                hashSetA0y.add("isEnabled");
            }
            return C35533Gtw.A00(new ViewOnClickListenerC34491GaP(3, context, fbUserSession, c273418wA02, threadKey, threadSummary, user, z), gs9A00);
        }
        z = false;
        i = 2132034459;
        String strA0t2 = C18N.A0t(context, i);
        GCM gcm2 = new GCM(EnumC34141dR.A2I, null);
        gs9A00 = GS9.A00();
        gs9A00.A05(strA0t2);
        gs9A00.A02 = FND.A2G;
        gs9A00.A00 = 1038119633L;
        gs9A00.A04 = gcm2;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A51, null, null);
        gs9A00.A0B = AbstractC22353AkE.A0q(z2);
        if (!gs9A00.A0F.contains("isEnabled")) {
        }
        return C35533Gtw.A00(new ViewOnClickListenerC34491GaP(3, context, fbUserSession, c273418wA02, threadKey, threadSummary, user, z), gs9A00);
    }

    public static final void A01(ThreadKey threadKey, ThreadSummary threadSummary, GLK glk, User user, boolean z) {
        FOX fox = FOX.A0c;
        long jA0B = AbstractC22358AkJ.A0B(user);
        C31761EsB c31761EsB = new C31761EsB(fox, null, threadKey, threadSummary != null ? threadSummary.A1Y : null, AbstractC22353AkE.A0z(user), 48, jA0B);
        if (z) {
            glk.A03(c31761EsB);
        } else {
            glk.A02(c31761EsB);
        }
    }

    public static final boolean A02(Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        if (ECJ.A1J()) {
            return false;
        }
        return capabilities.A00(85);
    }
}
