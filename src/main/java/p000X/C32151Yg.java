package p000X;

import java.util.Set;

/* renamed from: X.1Yg */
/* loaded from: classes2.dex */
public final class C32151Yg {
    public final Set A00 = C272118f.A02(72);

    public synchronized C4G1 A00(EnumC32161Yh enumC32161Yh) {
        for (C4G1 c4g1 : this.A00) {
            if (c4g1.A0G == enumC32161Yh) {
            }
        }
        throw C18P.A0d(enumC32161Yh, "Unknown push service type: ", AnonymousClass001.A0k());
        return c4g1;
    }
}
