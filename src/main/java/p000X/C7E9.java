package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* renamed from: X.7E9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7E9 extends C44n {
    public final List A00 = AnonymousClass001.A0t();

    @Override // p000X.C44n
    public Iterable A00() {
        return AbstractC88604Ay.A00(AbstractC53412Zr.A01(new C187268rU(this, 1), this.A00));
    }

    @Override // p000X.C44n
    public String A01() {
        List<C44n> list = this.A00;
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        boolean z = true;
        for (C44n c44n : list) {
            if (!z) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(c44n.A01());
            z = false;
        }
        return sbA0k.toString();
    }

    @Override // p000X.C44n
    public String[] A02() {
        throw C0RU.createAndThrow();
    }
}
