package p000X;

import com.facebook.rtc.views.omnigrid.GridItemType;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.8xK */
/* loaded from: classes5.dex */
public final class C190058xK extends C0JW {
    public final int A00;
    public final long A01;
    public final GridItemType A02;
    public final Integer A03;

    public C190058xK(GridItemType gridItemType, Integer num, int i, long j) {
        C24750yX.A0G(num, 3);
        this.A01 = j;
        this.A02 = gridItemType;
        this.A03 = num;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C190058xK) {
                C190058xK c190058xK = (C190058xK) obj;
                if (this.A01 != c190058xK.A01 || this.A02 != c190058xK.A02 || this.A03 != c190058xK.A03 || this.A00 != c190058xK.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A02, C18O.A00(this.A01) * 31);
        int iIntValue = this.A03.intValue();
        return (AbstractC93754aD.A05(1 != iIntValue ? "NONE" : "CAMERA", iIntValue, iA03) + this.A00) * 31 * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RtcItemViewModel(id=");
        sbA0k.append(this.A01);
        sbA0k.append(", itemType=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC93724aA.A00(107));
        Integer num = this.A03;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "NONE" : "CAMERA" : StrictModeDI.empty);
        sbA0k.append(", viewType=");
        sbA0k.append(this.A00);
        sbA0k.append(", priority=");
        sbA0k.append(0);
        sbA0k.append(", extras=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
