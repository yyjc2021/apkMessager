package p000X;

import com.facebook.messaging.leadgen.plugins.xmactas.filledinthreadformssuccess.C0149xee093999;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable
/* renamed from: X.9Hf */
/* loaded from: classes5.dex */
public final class C194909Hf extends C0JW {
    public static final C0149xee093999 Companion = new C0149xee093999();
    public String A00 = null;
    public String A01 = null;
    public String A02 = null;

    public C194909Hf() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C194909Hf) {
                C194909Hf c194909Hf = (C194909Hf) obj;
                if (!C24750yX.areEqual(this.A00, c194909Hf.A00) || !C24750yX.areEqual(this.A01, c194909Hf.A01) || !C24750yX.areEqual(this.A02, c194909Hf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }
}
