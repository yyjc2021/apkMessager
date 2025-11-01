package p000X;

import com.facebook.privacy.zone.api.ZonedValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48442Bl {
    public ZonedValue A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Map A06;
    public Map A07;

    public C48442Bl A00() {
        String str = this.A05;
        String str2 = this.A04;
        String str3 = this.A03;
        String str4 = this.A02;
        Long l = this.A01;
        Map mapA05 = A05();
        Map map = this.A07;
        Map mapUnmodifiableMap = map != null ? Collections.unmodifiableMap(new HashMap(map)) : null;
        ZonedValue zonedValue = this.A00;
        C48442Bl c48442Bl = new C48442Bl();
        c48442Bl.A05 = str;
        c48442Bl.A04 = str2;
        c48442Bl.A03 = str3;
        c48442Bl.A02 = str4;
        c48442Bl.A01 = l;
        c48442Bl.A06 = mapA05;
        c48442Bl.A07 = mapUnmodifiableMap;
        c48442Bl.A00 = zonedValue;
        return c48442Bl;
    }

    public ZonedValue A01() {
        return this.A00;
    }

    public Object A02(String str) {
        Map map = this.A06;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public String A03() {
        return this.A02;
    }

    public String A04() {
        return this.A03;
    }

    public Map A05() {
        Map map = this.A06;
        if (map != null) {
            return Collections.unmodifiableMap(new HashMap(map));
        }
        return null;
    }

    public void A06(Object obj, String str) {
        Map map = this.A06;
        if (map == null) {
            map = new HashMap();
            this.A06 = map;
        }
        map.put(str, obj);
    }

    public void A07(Object obj, String str) {
        Map map = this.A07;
        if (map == null) {
            map = new HashMap();
            this.A07 = map;
        }
        if (map.get(str) == null) {
            Map map2 = this.A07;
            C58522jm c58522jm = new C58522jm();
            c58522jm.A01 = obj;
            c58522jm.A00 = System.currentTimeMillis();
            map2.put(str, c58522jm);
        }
    }

    public void A08(Map map) {
        if (map != null) {
            if (this.A06 == null) {
                this.A06 = AnonymousClass001.A0w();
            }
            for (Map.Entry entry : map.entrySet()) {
                if (this.A06.get(entry.getKey()) == null) {
                    this.A06.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
