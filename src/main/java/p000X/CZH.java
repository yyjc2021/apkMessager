package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes6.dex */
public final class CZH {
    public CLS A00;
    public Integer A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZH) {
                CZH czh = (CZH) obj;
                if (!C24750yX.areEqual(this.A02, czh.A02) || !C24750yX.areEqual(this.A05, czh.A05) || !C24750yX.areEqual(this.A04, czh.A04) || this.A00 != czh.A00 || !C24750yX.areEqual(this.A03, czh.A03) || this.A01 != czh.A01 || !C24750yX.areEqual(this.A06, czh.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A00, (AnonymousClass001.A04(this.A05, AnonymousClass001.A00(this.A02) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A03)) * 31;
        Integer num = this.A01;
        return ((iA03 + C18Q.A03(num, AbstractC26223CZf.A00(num))) * 31) + AbstractC93734aB.A04(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VirtualDeviceMetadata(creationTimeSeconds=");
        sbA0k.append(this.A02);
        sbA0k.append(", id=");
        sbA0k.append(this.A05);
        sbA0k.append(", createdOn=");
        sbA0k.append(this.A04);
        sbA0k.append(", type=");
        sbA0k.append(this.A00);
        sbA0k.append(", cloudAccount=");
        sbA0k.append(this.A03);
        sbA0k.append(", migrationStatus=");
        Integer num = this.A01;
        sbA0k.append(num != null ? AbstractC26223CZf.A00(num) : StrictModeDI.empty);
        sbA0k.append(", recoveryCode=");
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }
}
