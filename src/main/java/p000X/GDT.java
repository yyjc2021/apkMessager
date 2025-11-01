package p000X;

import com.meta.metaai.shared.nux.data.MAITextWithEntitiesModel$Entity$Companion;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes7.dex */
public final class GDT {
    public static final MAITextWithEntitiesModel$Entity$Companion Companion = new MAITextWithEntitiesModel$Entity$Companion();
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GDT) {
                GDT gdt = (GDT) obj;
                if (this.A01 != gdt.A01 || this.A00 != gdt.A00 || !C24750yX.areEqual(this.A02, gdt.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A01 * 31) + this.A00) * 31) + C18P.A05(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Entity(offset=");
        sbA0k.append(this.A01);
        sbA0k.append(", length=");
        sbA0k.append(this.A00);
        sbA0k.append(", url=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
