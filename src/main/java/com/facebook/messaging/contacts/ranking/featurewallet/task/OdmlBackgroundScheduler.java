package com.facebook.messaging.contacts.ranking.featurewallet.task;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.text.DateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93724aA;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C101784pC;
import p000X.C101824pG;
import p000X.C101854pJ;
import p000X.C101864pK;
import p000X.C101884pM;
import p000X.C101894pN;
import p000X.C101914pP;
import p000X.C104234uA;
import p000X.C118465hl;
import p000X.C123915sQ;
import p000X.C18M;
import p000X.C18N;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44L;
import p000X.C5XT;
import p000X.C5XU;
import p000X.ECE;
import p000X.EnumC101844pI;

/* loaded from: classes9.dex */
public final class OdmlBackgroundScheduler {
    public final C273418w A02 = C273318u.A00(99879);
    public final C273418w A01 = C273318u.A00(99478);
    public final Context A00 = C18N.A0D();

    public final void A00() {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA03;
        if (fbUserSessionImpl.A04) {
            C5XT.A01(C5XU.CONTACT_RANKING_SCHEDULED, (C5XT) C273418w.A0D(this.A01), "Not scheduling odml_background_task, user is logged out");
        }
        C101914pP c101914pPA00 = C44L.A00(this.A00);
        String strA00 = ECE.A00(629);
        List list = (List) c101914pPA00.A04(strA00).get();
        C24750yX.A0F(list);
        if (!list.isEmpty() && ((C123915sQ) list.get(0)).A09 == EnumC101844pI.ENQUEUED) {
            String strA0Z = AbstractC10760Rg.A0Z("odml_background_task is already scheduled to run on ", DateFormat.getDateTimeInstance(3, 3, Locale.US).format(Long.valueOf(((C123915sQ) list.get(0)).A04)));
            C5XT c5xt = (C5XT) C273418w.A0D(this.A01);
            C24750yX.A0G(strA0Z, 1);
            C5XT.A01(C5XU.CONTACT_RANKING_SCHEDULED, c5xt, strA0Z);
            return;
        }
        C101784pC c101784pC = new C101784pC();
        Integer num = C0RG.A01;
        c101784pC.A02(num);
        C101884pM c101884pMA00 = c101784pC.A00();
        C101864pK c101864pK = new C101864pK();
        String strA002 = C18M.A00(567);
        String strA003 = AbstractC93724aA.A00(607);
        Map map = c101864pK.A00;
        map.put(strA002, strA003);
        String str = fbUserSessionImpl.A00;
        map.put("user_id", str);
        map.put("viewer_id", str);
        C0M4 c0m4 = this.A02.A00;
        C18N.A1N(ECE.A00(66), map, ((C104234uA) c0m4.get()).A03);
        C101854pJ c101854pJA00 = c101864pK.A00();
        long j = ((C104234uA) c0m4.get()).A0B;
        C101894pN c101894pN = new C101894pN(OdmlBackgroundWorker.class);
        c101894pN.A01(j, TimeUnit.DAYS);
        C101824pG c101824pG = c101894pN.A00;
        c101824pG.A0B = c101884pMA00;
        c101824pG.A0C = c101854pJA00;
        C118465hl c118465hl = (C118465hl) c101894pN.A00();
        ((C5XT) C273418w.A0D(this.A01)).A02(fbUserSessionA03);
        c101914pPA00.A02(c118465hl, num, strA00);
    }
}
