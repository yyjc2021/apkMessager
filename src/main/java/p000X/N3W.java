package p000X;

import com.google.android.gms.auth.blockstore.StoreBytesData;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N3W {
    public String A00 = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
    public boolean A01;
    public byte[] A02;

    public StoreBytesData A00() {
        byte[] bArr = this.A02;
        boolean z = this.A01;
        String str = this.A00;
        StoreBytesData storeBytesData = new StoreBytesData();
        storeBytesData.A02 = bArr;
        storeBytesData.A01 = z;
        storeBytesData.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return storeBytesData;
    }

    public void A01(String str) {
        C1ZW.A06(str, "key cannot be null or empty");
        this.A00 = str;
    }

    public void A02(boolean z) {
        this.A01 = z;
    }

    public void A03(byte[] bArr) {
        this.A02 = bArr;
    }
}
