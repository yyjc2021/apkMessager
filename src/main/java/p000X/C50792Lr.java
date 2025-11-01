package p000X;

/* renamed from: X.2Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50792Lr {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public final /* synthetic */ C2JT A0G;

    public C50792Lr(C2JT c2jt, int i) {
        this.A0G = c2jt;
        this.A0A = c2jt.mResultSet.getString(i, 0);
        this.A0E = c2jt.mResultSet.getString(i, 1);
        this.A08 = c2jt.mResultSet.getNullableInteger(i, 2);
        this.A0C = c2jt.mResultSet.getString(i, 3);
        c2jt.mResultSet.getNullableBoolean(i, 4);
        this.A0D = c2jt.mResultSet.getString(i, 5);
        this.A04 = c2jt.mResultSet.getLong(i, 6);
        this.A03 = c2jt.mResultSet.getLong(i, 7);
        this.A02 = c2jt.mResultSet.getLong(i, 8);
        this.A00 = c2jt.mResultSet.getInteger(i, 9);
        this.A0F = c2jt.mResultSet.getBoolean(i, 10);
        this.A01 = c2jt.mResultSet.getInteger(i, 11);
        this.A05 = c2jt.mResultSet.getNullableInteger(i, 12);
        this.A0B = c2jt.mResultSet.getString(i, 13);
        this.A06 = c2jt.mResultSet.getNullableInteger(i, 14);
        this.A09 = c2jt.mResultSet.getNullableLong(i, 15);
        this.A07 = c2jt.mResultSet.getNullableInteger(i, 16);
    }
}
