package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G3O {
    public long A00;
    public Integer A01;
    public String A02;
    public String A03;

    public G3O(long j, String str, Integer num, String str2) {
        C18P.A1I(str, num);
        this.A03 = str;
        this.A01 = num;
        this.A02 = str2;
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
