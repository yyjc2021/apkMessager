package p000X;

import com.facebook.messaging.leadgen.plugins.xmactas.fillinthreadforms.C0150x96e8bf21;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable
/* renamed from: X.9He */
/* loaded from: classes5.dex */
public final class C194899He extends C0JW {
    public static final C0150x96e8bf21 Companion = new C0150x96e8bf21();
    public String A00 = null;
    public String A01 = null;

    public C194899He() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C194899He) {
                C194899He c194899He = (C194899He) obj;
                if (!C24750yX.areEqual(this.A00, c194899He.A00) || !C24750yX.areEqual(this.A01, c194899He.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }
}
