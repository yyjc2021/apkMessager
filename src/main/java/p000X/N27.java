package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N27 {
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final Context A00 = FbInjector.A00();

    public ArrayList A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (MJG mjg : MJG.values()) {
            Date date = new Date(C18P.A0D(this.A01));
            if (!date.before(mjg.startDate) && !date.after(mjg.endDate)) {
                arrayListA0t.add(mjg);
            }
        }
        return arrayListA0t;
    }

    public void A01(MJG mjg, int i) {
        int i2;
        int iA01;
        String str;
        MI6 mi6;
        Context context = this.A00;
        AbstractC93744aC.A17(context);
        Set stringSet = AbstractC44815L6u.A0C(context).A00("OfflineExperimentUniverse").getStringSet(LEY.A00(mjg.name), AnonymousClass001.A0x());
        if (stringSet.isEmpty() || (mi6 = mjg.universe) == null || mi6.name == null) {
            if (i == 0) {
                iA01 = 0;
            } else {
                if (i != -1) {
                    i2 = mjg.groupSize;
                } else {
                    i = mjg.groupSize;
                    i2 = mjg.groupCount;
                }
                iA01 = i * i2;
            }
            str = mjg.name;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = stringSet.iterator();
            while (it.hasNext()) {
                AnonymousClass001.A1J(arrayListA0t, Integer.parseInt(AnonymousClass001.A0h(it)));
            }
            Collections.sort(arrayListA0t);
            iA01 = i != -1 ? AnonymousClass001.A01(arrayListA0t.get(i * mjg.groupSize)) : HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            MI6 mi62 = mjg.universe;
            str = mi62 != null ? mi62.name : null;
        }
        C28051Cd c28051CdA0S = C18N.A0S(LEY.A01, str);
        C48c c48cA0V = C18P.A0V(this.A02);
        c48cA0V.Ck8(c28051CdA0S, iA01);
        c48cA0V.commit();
    }
}
