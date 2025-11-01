package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class BUv extends C0JW implements E6E {
    public ThreadKey A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BUv) {
                BUv bUv = (BUv) obj;
                if (!C24750yX.areEqual(this.A00, bUv.A00) || this.A01 != bUv.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }
}
