package p000X;

import com.google.android.gms.common.data.DataHolder;

/* loaded from: classes9.dex */
public abstract class N33 {
    public int A00;
    public int A01;
    public final DataHolder A02;

    public N33(DataHolder dataHolder, int i) {
        C1ZW.A02(dataHolder);
        this.A02 = dataHolder;
        if (i < 0 || i >= dataHolder.A00) {
            throw new IllegalStateException();
        }
        this.A00 = i;
        this.A01 = dataHolder.A01(i);
    }

    public String A00(String str) {
        int i = this.A00;
        int i2 = this.A01;
        DataHolder dataHolder = this.A02;
        DataHolder.A00(dataHolder, str, i);
        return dataHolder.A07[i2].getString(i, dataHolder.A01.getInt(str));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof N33)) {
            return false;
        }
        N33 n33 = (N33) obj;
        return AbstractC94814cG.A01(Integer.valueOf(n33.A00), Integer.valueOf(this.A00)) && AbstractC94814cG.A01(Integer.valueOf(n33.A01), Integer.valueOf(this.A01)) && n33.A02 == this.A02;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02);
    }
}
