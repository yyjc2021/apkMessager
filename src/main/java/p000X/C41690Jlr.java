package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.gson.Gson;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Jlr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41690Jlr {
    public long A00;
    public Map A01;
    public Set A02;
    public final C273418w A03 = AbstractC93734aB.A0d();
    public final C273418w A04 = AbstractC165607oQ.A0O();
    public final C273418w A05 = C273518x.A00(100655);

    public static final void A00(C41690Jlr c41690Jlr, Map map) {
        c41690Jlr.A01 = map;
        String strA08 = new Gson().A08(map);
        C868642i c868642i = (C868642i) C273418w.A0D(c41690Jlr.A05);
        AbstractC93754aD.A1J(strA08);
        C48c c48cEdit = C868642i.A00(c868642i).edit();
        c48cEdit.CkF(C57782iL.A0E, strA08);
        c48cEdit.commit();
    }

    public final boolean A01(FbUserSession fbUserSession, EffectItem effectItem) {
        long jLongValue;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, effectItem);
        if (effectItem.A0p) {
            Map map = this.A01;
            if (map == null) {
                jLongValue = -1;
            } else {
                Number numberA0m = C18N.A0m(Long.valueOf(effectItem.A01()), map);
                if (numberA0m == null) {
                    C273418w.A06(this.A04).DBI("MontageEffectBadgeHelper", AbstractC10760Rg.A0W("Can't find badge time for effectID: ", effectItem.A01()));
                    jLongValue = 0;
                } else {
                    jLongValue = numberA0m.longValue();
                }
            }
            if ((this.A00 - jLongValue) / 86400000 <= 1) {
                return zA0Q;
            }
        }
        return false;
    }
}
