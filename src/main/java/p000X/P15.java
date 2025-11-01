package p000X;

import com.facebook.odin.model.Feature$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = C55072RZl.class)
/* loaded from: classes10.dex */
public final class P15 extends C0JW {
    public static final Feature$Companion Companion = new Feature$Companion();
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P15) {
                P15 p15 = (P15) obj;
                if (!C24750yX.areEqual(this.A01, p15.A01) || this.A00 != p15.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + this.A00;
    }
}
