package p000X;

import com.facebook.location.platform.api.Location;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Qax */
/* loaded from: classes10.dex */
public final class C53778Qax {
    public final long A00;
    public final PfR A01;
    public final String A02;
    public final LinkedHashMap A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;

    public C53778Qax(C53936QjG c53936QjG) {
        this.A02 = c53936QjG.A02;
        this.A04 = c53936QjG.A04;
        this.A01 = c53936QjG.A01;
        this.A07 = c53936QjG.A05;
        this.A00 = c53936QjG.A00;
        this.A03 = c53936QjG.A03;
        this.A05 = AbstractC12100Xa.A0s(c53936QjG.A06, RX3.A00);
        this.A06 = AbstractC12100Xa.A0s(c53936QjG.A07, RX4.A00);
    }

    public static Iterator A00(C53778Qax c53778Qax) {
        return new ArrayList(c53778Qax.A04).iterator();
    }

    public final C53936QjG A01() {
        C53936QjG c53936QjG = new C53936QjG(this.A01, this.A02, this.A00);
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            c53936QjG.A03(AbstractC50863Ofy.A0W(it));
        }
        for (C52850PuV c52850PuV : this.A06) {
            c53936QjG.A02(c52850PuV.A01, c52850PuV.A00);
        }
        for (Object obj : this.A05) {
            C24750yX.A0G(obj, 0);
            c53936QjG.A06.add(obj);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(this.A03);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            mapA0w.put(entryA13.getValue(), entryA13.getKey());
        }
        for (C53906QiN c53906QiN : this.A07) {
            if (mapA0w.containsKey(c53906QiN)) {
                String strA0e = (String) mapA0w.get(c53906QiN);
                C24750yX.A0G(c53906QiN, 0);
                if (strA0e == null) {
                    strA0e = C18O.A0e();
                    C24750yX.A0C(strA0e);
                }
                C53936QjG.A00(c53936QjG, c53906QiN, strA0e);
            } else {
                c53936QjG.A04(c53906QiN);
            }
        }
        return c53936QjG;
    }

    public final JSONObject A02() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("mName", this.A02);
        jSONObjectA15.put("startAtTimeUs", this.A00);
        jSONObjectA15.put("trackType", this.A01.value);
        List list = this.A04;
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArrayA12.put(AbstractC50863Ofy.A0W(it).A01());
        }
        jSONObjectA15.put("segments", jSONArrayA12);
        List<C52850PuV> list2 = this.A06;
        JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
        for (C52850PuV c52850PuV : list2) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("targetTimeRange", c52850PuV.A01.A03());
            jSONObjectA152.put(Location.SPEED, c52850PuV.A00);
            jSONArrayA122.put(jSONObjectA152);
        }
        jSONObjectA15.put("timelineSpeedList", jSONArrayA122);
        List list3 = this.A05;
        JSONArray jSONArrayA123 = AbstractC44810L6p.A12();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            jSONArrayA123.put(((InterfaceC55941Rss) it2.next()).DF8());
        }
        jSONObjectA15.put("timelinePtsMutatorList", jSONArrayA123);
        List list4 = this.A07;
        JSONArray jSONArrayA124 = AbstractC44810L6p.A12();
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            C53906QiN.A01(it3, jSONArrayA124);
        }
        jSONObjectA15.put("timelineEffects", jSONArrayA124);
        return jSONObjectA15;
    }

    public final boolean A03(C51764P1g c51764P1g, MediaEffect mediaEffect, String str) {
        if ((c51764P1g != null || mediaEffect != null) && str != null) {
            LinkedHashMap linkedHashMap = this.A03;
            if (linkedHashMap.containsKey(str)) {
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MediaEffect mediaEffect2 = ((C53906QiN) obj).A01;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C51764P1g c51764P1g2 = ((C53906QiN) obj2).A00;
                if (c51764P1g != null) {
                    mediaEffect2.A03(c51764P1g);
                    if (!c51764P1g2.equals(c51764P1g)) {
                        c51764P1g2.A01 = c51764P1g.A01;
                        c51764P1g2.A00 = c51764P1g.A00;
                        c51764P1g2.A02 = c51764P1g.A02;
                    }
                }
                if (mediaEffect == null || mediaEffect2.equals(mediaEffect) || !mediaEffect2.A07(mediaEffect)) {
                    return true;
                }
                MediaEffect.A00(mediaEffect2, mediaEffect2);
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C53778Qax c53778Qax = (C53778Qax) obj;
                if (!C24750yX.areEqual(this.A02, c53778Qax.A02) || this.A00 != c53778Qax.A00 || !C24750yX.areEqual(this.A04, c53778Qax.A04) || this.A01 != c53778Qax.A01 || !C24750yX.areEqual(this.A06, c53778Qax.A06) || !C24750yX.areEqual(this.A07, c53778Qax.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A04, this.A01, this.A06, this.A07, Long.valueOf(this.A00)});
    }

    public String toString() {
        try {
            String string = A02().toString();
            C24750yX.A0F(string);
            return string;
        } catch (JSONException unused) {
            return "";
        }
    }
}
