package com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.topbottommessagedecoration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC28041Cc;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C135426Wn;
import p000X.C181488gO;
import p000X.C182088hX;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C48c;
import p000X.GLG;

/* loaded from: classes5.dex */
public abstract class GroupProtectionsNuxDecoration {
    public static final boolean A00(Context context, FbUserSession fbUserSession, C181488gO c181488gO) {
        ThreadKey threadKey;
        String str;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c181488gO, 2);
        if (!((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, C0RG.A0Y)) {
            return false;
        }
        C135426Wn c135426Wn = (C135426Wn) C28231Dh.A01(context, 68369);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        GLG glg = (GLG) C273418w.A0D(c135426Wn.A01);
        if (!GLG.A00(glg, false)) {
            return false;
        }
        if (!C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(glg.A00), 36319179758386261L) || (threadKey = message.A0V) == null || (str = message.A1f) == null) {
            return false;
        }
        C0M4 c0m4 = c135426Wn.A02.A00;
        String strBGH = C18N.A0R(c0m4).BGH(C135426Wn.A00());
        if (strBGH == null) {
            strBGH = "";
        }
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        if (AbstractC18130li.A0V(strBGH, strA0z, false)) {
            return false;
        }
        String strA0M = AbstractC10760Rg.A0M(str, ',');
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A03.A06(AbstractC93724aA.A00(358)).A06("group_protections_messages_shown/"), AbstractC10760Rg.A0M(threadKey.A0z(), '/'));
        C28051Cd c28051CdA01 = C135426Wn.A01(threadKey);
        String strBGH2 = C18N.A0R(c0m4).BGH(c28051CdA0K);
        if (strBGH2 == null) {
            strBGH2 = "";
        }
        String strBGH3 = C18N.A0R(c0m4).BGH(c28051CdA01);
        String str2 = strBGH3 != null ? strBGH3 : "";
        if (AbstractC18130li.A0V(strBGH2, strA0M, false)) {
            return !AbstractC18130li.A0V(str2, strA0M, false);
        }
        int i = 0;
        for (int i2 = 0; i2 < strBGH2.length(); i2++) {
            if (strBGH2.charAt(i2) == ',') {
                i++;
            }
        }
        if (i >= 3) {
            return false;
        }
        String strA0Z = AbstractC10760Rg.A0Z(strBGH2, strA0M);
        C48c c48cA0U = C18P.A0U(c0m4);
        c48cA0U.CkH(c28051CdA0K, strA0Z);
        c48cA0U.commit();
        return true;
    }
}
