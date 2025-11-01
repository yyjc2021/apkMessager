package p000X;

import android.util.LongSparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AUG implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$recordEffectTappedEvent$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EffectItem A01;
    public final /* synthetic */ C9AM A02;

    public AUG(FbUserSession fbUserSession, EffectItem effectItem, C9AM c9am) {
        this.A00 = fbUserSession;
        this.A02 = c9am;
        this.A01 = effectItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iHashCode;
        FbUserSession fbUserSession = this.A00;
        C9AM c9am = this.A02;
        C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A04(c9am.A01, fbUserSession, 67691);
        C1918191y c1918191y = (C1918191y) C273418w.A0D(c9am.A0B);
        EffectItem effectItem = this.A01;
        long jA01 = effectItem.A01();
        boolean zA0C = c175488Hc.A0C(effectItem);
        C24750yX.A0G(fbUserSession, 0);
        if (AbstractC165637oT.A1a(fbUserSession)) {
            return;
        }
        LongSparseArray longSparseArray = c1918191y.A00;
        Number number = (Number) longSparseArray.get(jA01);
        if (number != null) {
            iHashCode = number.intValue();
        } else {
            iHashCode = Long.valueOf(jA01).hashCode();
            longSparseArray.put(jA01, Integer.valueOf(iHashCode));
        }
        C1918191y.A00(c1918191y, 51970050, iHashCode, jA01);
        C1918191y.A00(c1918191y, zA0C ? 51970054 : 51970055, iHashCode, jA01);
    }
}
