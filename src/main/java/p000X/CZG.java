package p000X;

import java.util.Arrays;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CZG {
    public int A00;
    public String A01;
    public String A02;
    public Map A03;
    public Map A04;
    public Map A05;
    public byte[] A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZG) {
                CZG czg = (CZG) obj;
                if (!C24750yX.areEqual(this.A01, czg.A01) || !C24750yX.areEqual(this.A03, czg.A03) || !C24750yX.areEqual(this.A02, czg.A02) || !C24750yX.areEqual(this.A05, czg.A05) || !C24750yX.areEqual(this.A06, czg.A06) || this.A00 != czg.A00 || !C24750yX.areEqual(this.A04, czg.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A03, AbstractC93734aB.A03(this.A01)))) + Arrays.hashCode(this.A06)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FetchVirtualDeviceInfoResponse(epochId=");
        sbA0k.append(this.A01);
        sbA0k.append(", encryptedSecretValues=");
        sbA0k.append(this.A03);
        sbA0k.append(", lastEpochId=");
        sbA0k.append(this.A02);
        sbA0k.append(", syncEpochs=");
        sbA0k.append(this.A05);
        sbA0k.append(", epochStoragePublicKey=");
        sbA0k.append(Arrays.toString(this.A06));
        sbA0k.append(", backupTenancy=");
        sbA0k.append(this.A00);
        sbA0k.append(", minosEpoch=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
