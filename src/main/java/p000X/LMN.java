package p000X;

import android.os.Parcel;
import android.util.SparseIntArray;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LMN extends AbstractC48414N3x {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Parcel A05;
    public SparseIntArray A06;
    public String A07;

    public LMN(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int iDataSize = parcel.dataSize();
        C0SJ c0sj = new C0SJ(0);
        C0SJ c0sj2 = new C0SJ(0);
        C0SJ c0sj3 = new C0SJ(0);
        super.A01 = c0sj;
        super.A02 = c0sj2;
        super.A00 = c0sj3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = new SparseIntArray();
        this.A00 = -1;
        this.A02 = -1;
        this.A05 = parcel;
        this.A04 = iDataPosition;
        this.A01 = iDataSize;
        this.A03 = iDataPosition;
        this.A07 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
