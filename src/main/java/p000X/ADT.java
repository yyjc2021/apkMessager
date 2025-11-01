package p000X;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class ADT implements InterfaceC21880Abz {
    public EffectAttribution A00;
    public EffectItem A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADT) {
                ADT adt = (ADT) obj;
                if (!C24750yX.areEqual(this.A00, adt.A00) || !C24750yX.areEqual(this.A01, adt.A01) || this.A02 != adt.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A02);
    }
}
