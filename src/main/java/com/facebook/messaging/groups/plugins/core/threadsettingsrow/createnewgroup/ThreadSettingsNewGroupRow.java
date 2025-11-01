package com.facebook.messaging.groups.plugins.core.threadsettingsrow.createnewgroup;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.HashSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33248FmO;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C2P5;
import p000X.C31745Erk;
import p000X.C35533Gtw;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C41321rL;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FLD;
import p000X.FND;
import p000X.GCM;
import p000X.GL2;
import p000X.GLM;
import p000X.GRU;
import p000X.GS9;
import p000X.ViewOnClickListenerC34488GaM;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ThreadSettingsNewGroupRow {
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, User user) {
        M4OmnipickerParam m4OmnipickerParamA03;
        AbstractC93764aE.A0j(0, context, threadKey, fbUserSession);
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w c273418wA00 = C273318u.A00(99865);
        GRU gru = (GRU) AbstractC272018e.A05(99862);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 99855);
        String str = user.A0C() ? user.A0a.displayName : user.A0a.firstName;
        String string = (str == null || str.length() == 0) ? context.getString(2132034331) : C18O.A0f(context, str, 2132034332);
        C24750yX.A0C(string);
        EnumC34141dR enumC34141dRA00 = AbstractC33248FmO.A00();
        C2N6.A07(enumC34141dRA00, "migButtonIconName");
        GCM gcm = new GCM(enumC34141dRA00, null);
        if (threadKey.A12()) {
            GLM glmA01 = GRU.A01(FLD.A0F);
            glmA01.A0L = true;
            glmA01.A0O = true;
            m4OmnipickerParamA03 = new M4OmnipickerParam(glmA01);
        } else {
            m4OmnipickerParamA03 = threadKey.A13() ? gru.A03() : gru.A02;
        }
        GS9 gs9A00 = GS9.A00();
        gs9A00.A05(string);
        gs9A00.A02 = FND.A1B;
        GS9.A03(gs9A00, ThreadSettingsNewGroupRow.class);
        gs9A00.A04 = gcm;
        gs9A00.A05 = new GL2(null, null, C18N.A1X(AbstractC165637oT.A0d(), 36318990781856553L) ? EnumC34131dQ.A3e : EnumC34131dQ.A47, null, null);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        AnonymousClass289 anonymousClass289 = C31745Erk.A01;
        FLD fld = m4OmnipickerParamA03.A01;
        C24750yX.A0C(fld);
        C31745Erk c31745Erk = new C31745Erk();
        c31745Erk.A00 = fld;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c35821ggA00.A01(anonymousClass289, c31745Erk);
        HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
        gs9A00.A0A = heterogeneousMapA00;
        C2N6.A07(heterogeneousMapA00, "metadataMap");
        if (!gs9A00.A0F.contains("metadataMap")) {
            HashSet hashSetA0y = C18N.A0y(gs9A00.A0F);
            gs9A00.A0F = hashSetA0y;
            hashSetA0y.add("metadataMap");
        }
        return C35533Gtw.A00(new ViewOnClickListenerC34488GaM(0, context, c273418wA00, c273418wA02, threadKey, m4OmnipickerParamA03, user), gs9A00);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        AbstractC22360AkL.A1N(threadKey, fbUserSession);
        if (threadSummary == null || !C2P5.A0G(threadSummary)) {
            if (!threadKey.A12()) {
                if (threadKey.A13()) {
                    C272118f.A01(67762);
                    if (!C18N.A1X(C1CO.A03(), 72343329622206319L)) {
                        return false;
                    }
                }
                return capabilities.A00(35);
            }
            if (!ECJ.A1J()) {
                if (user == null || !user.A07) {
                    return C18N.A1X(AbstractC165617oR.A0Q(((C41321rL) C272118f.A01(66086)).A02), 72341027519732078L);
                }
                return false;
            }
        }
        return false;
    }
}
