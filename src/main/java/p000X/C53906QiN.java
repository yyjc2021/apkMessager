package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.QiN */
/* loaded from: classes10.dex */
public final class C53906QiN {
    public final C51764P1g A00;
    public final MediaEffect A01;

    public C53906QiN(C51764P1g c51764P1g, MediaEffect mediaEffect) {
        C24750yX.A0G(c51764P1g, 1);
        long j = c51764P1g.A01;
        long j2 = c51764P1g.A00;
        TimeUnit timeUnit = c51764P1g.A02;
        C24750yX.A0G(timeUnit, 2);
        C51764P1g c51764P1g2 = new C51764P1g(timeUnit, j, j2);
        this.A00 = c51764P1g2;
        mediaEffect.A03(c51764P1g2);
        this.A01 = mediaEffect;
    }

    public static MediaEffect A00(Iterator it) {
        return ((C53906QiN) it.next()).A01;
    }

    public static void A01(Iterator it, JSONArray jSONArray) {
        C53906QiN c53906QiN = (C53906QiN) it.next();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("targetTimeRange", c53906QiN.A00.A03());
        jSONObject.put("mediaEffect", c53906QiN.A01.A02());
        jSONArray.put(jSONObject);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C53906QiN c53906QiN = (C53906QiN) obj;
                if (!C24750yX.areEqual(this.A00, c53906QiN.A00) || !C24750yX.areEqual(this.A01, c53906QiN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }
}
