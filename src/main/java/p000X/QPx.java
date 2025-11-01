package p000X;

import java.util.HashMap;

/* loaded from: classes10.dex */
public final class QPx {
    public int A00;
    public int A01;
    public InterfaceC56020RuQ A02;
    public HashMap A03;
    public boolean A04;
    public boolean A05;

    public static QPx A00(InterfaceC56020RuQ interfaceC56020RuQ, HashMap map, int i, int i2, boolean z) {
        QPx qPx = new QPx();
        qPx.A01 = i;
        qPx.A00 = i2;
        qPx.A02 = interfaceC56020RuQ;
        qPx.A03 = map;
        qPx.A05 = z;
        return qPx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                QPx qPx = (QPx) obj;
                if (this.A01 == qPx.A01 && this.A00 == qPx.A00 && this.A02 == qPx.A02) {
                    HashMap map = this.A03;
                    HashMap map2 = qPx.A03;
                    if (map != null ? !map.equals(map2) : map2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
