package p000X;

/* renamed from: X.9uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208089uI {
    public final long A00;
    public final long A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C208089uI(C209199wy c209199wy) {
        this.A01 = AbstractC93754aD.A0A(c209199wy.A05);
        Long l = c209199wy.A04;
        this.A00 = l != null ? l.longValue() : 0L;
        Boolean boolA0K = AnonymousClass001.A0K();
        this.A05 = boolA0K.equals(c209199wy.A01);
        this.A06 = boolA0K.equals(c209199wy.A02);
        String str = c209199wy.A08;
        this.A04 = str == null ? "" : str;
        String str2 = c209199wy.A07;
        this.A03 = str2 == null ? "" : str2;
        Boolean bool = c209199wy.A03;
        this.A07 = bool != null ? bool.booleanValue() : false;
        this.A02 = c209199wy.A06;
    }
}
