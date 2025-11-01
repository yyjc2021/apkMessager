package p000X;

import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;

/* loaded from: classes6.dex */
public final class BVQ extends C0JW implements E6Y {
    public UserAction A00;
    public Lce A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVQ) {
                BVQ bvq = (BVQ) obj;
                if (!C24750yX.areEqual(this.A00, bvq.A00) || !C24750yX.areEqual(this.A01, bvq.A01) || this.A02 != bvq.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, C18N.A06(this.A00)), this.A02);
    }
}
