package p000X;

import androidx.media3.common.Timeline;

/* renamed from: X.6NN */
/* loaded from: classes4.dex */
public final class C6NN {
    public int A00;
    public long A01;
    public C132726Lz A02;
    public boolean A03;
    public boolean A04;
    public final String A05;
    public final /* synthetic */ C6N9 A06;

    public C6NN(C6N9 c6n9, C132726Lz c132726Lz, String str, int i) {
        this.A06 = c6n9;
        this.A05 = str;
        this.A00 = i;
        this.A01 = c132726Lz == null ? -1L : c132726Lz.A03;
        if (c132726Lz == null || !c132726Lz.A00()) {
            return;
        }
        this.A02 = c132726Lz;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C132726Lz c132726Lz, int i) {
        long j;
        if (this.A01 == -1 && i == this.A00 && c132726Lz != null) {
            long j2 = c132726Lz.A03;
            C6N9 c6n9 = this.A06;
            C6NN c6nn = (C6NN) c6n9.A07.get(c6n9.A03);
            if (c6nn != null) {
                j = c6nn.A01;
                if (j == -1) {
                    j = c6n9.A00 + 1;
                }
            }
            if (j2 >= j) {
                this.A01 = j2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(C6NK c6nk) {
        int i;
        int i2;
        C132726Lz c132726Lz = c6nk.A09;
        if (c132726Lz == null) {
            return this.A00 != c6nk.A01;
        }
        long j = this.A01;
        if (j != -1) {
            long j2 = c132726Lz.A03;
            if (j2 <= j) {
                C132726Lz c132726Lz2 = this.A02;
                if (c132726Lz2 != null) {
                    Timeline timeline = c6nk.A07;
                    int iA06 = timeline.A06(c132726Lz.A04);
                    int iA062 = timeline.A06(c132726Lz2.A04);
                    if (j2 >= c132726Lz2.A03 && iA06 >= iA062) {
                        if (iA06 <= iA062) {
                            if (c132726Lz.A00()) {
                                int i3 = c132726Lz.A00;
                                i = c132726Lz.A01;
                                int i4 = c132726Lz2.A00;
                                if (i3 <= i4) {
                                    if (i3 == i4) {
                                        i2 = c132726Lz2.A01;
                                        if (i <= i2) {
                                            return true;
                                        }
                                    }
                                }
                            } else {
                                i = c132726Lz.A02;
                                if (i != -1) {
                                    i2 = c132726Lz2.A00;
                                    if (i <= i2) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean A02(C132726Lz c132726Lz, int i) {
        int i2;
        if (c132726Lz == null) {
            i2 = this.A00;
        } else {
            C132726Lz c132726Lz2 = this.A02;
            if (c132726Lz2 == null) {
                return !c132726Lz.A00() && c132726Lz.A03 == this.A01;
            }
            if (c132726Lz.A03 != c132726Lz2.A03 || c132726Lz.A00 != c132726Lz2.A00) {
                return false;
            }
            i = c132726Lz.A01;
            i2 = c132726Lz2.A01;
        }
        return i == i2;
    }
}
