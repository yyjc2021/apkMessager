package p000X;

import java.util.Calendar;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mu5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48120Mu5 {
    public int A00;
    public long A01;
    public Integer A02;
    public String A03;

    public C48120Mu5(int i, String str, long j) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis() + (j * 1000);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 4);
        this.A00 = i;
        this.A03 = str;
        this.A01 = timeInMillis;
        this.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
