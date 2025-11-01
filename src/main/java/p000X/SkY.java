package p000X;

import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class SkY {
    public String A00;
    public Map A01;
    public byte[] A02;
    public TGa[] A03;

    public void A00(SUH suh, Object obj) {
        Map enumMap = this.A01;
        if (enumMap == null) {
            enumMap = new EnumMap(SUH.class);
            this.A01 = enumMap;
        }
        enumMap.put(suh, obj);
    }

    public String toString() {
        return this.A00;
    }
}
