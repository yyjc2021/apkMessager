package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RB3 implements InterfaceC55544RkD {
    public QQX A00;
    public final Map A01;

    public RB3() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        QQX qqx = QQX.A01;
        C24750yX.A0G(qqx, 2);
        this.A01 = linkedHashMapA10;
        this.A00 = qqx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                RB3 rb3 = (RB3) obj;
                if (!C24750yX.areEqual(this.A01, rb3.A01) || !C24750yX.areEqual(this.A00, rb3.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FloatSetMediaEffectKeyFrame(keyframeEntries=");
        sbA0k.append(this.A01);
        sbA0k.append(", interpolationCurve=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
