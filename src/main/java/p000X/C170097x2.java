package p000X;

import java.util.Arrays;

/* renamed from: X.7x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170097x2 {
    public final C5W0 A00;

    public C170097x2(C5W0 c5w0) {
        C24750yX.A0G(c5w0, 1);
        this.A00 = c5w0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C170097x2)) {
                C5W0 c5w0 = this.A00;
                String str = c5w0.A06;
                C5W0 c5w02 = ((C170097x2) obj).A00;
                if (!C24750yX.areEqual(str, c5w02.A06) || !C24750yX.areEqual(c5w0.A07, c5w02.A07) || !C24750yX.areEqual(c5w0.A09, c5w02.A09) || !C24750yX.areEqual(c5w0.A03, c5w02.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        C5W0 c5w0 = this.A00;
        return Arrays.hashCode(new Object[]{c5w0.A06, c5w0.A07, c5w0.A09, c5w0.A03});
    }
}
