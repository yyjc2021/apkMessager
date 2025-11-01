package p000X;

/* renamed from: X.4UM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4UM {
    public float A00;
    public int A01;
    public int A02;
    public Integer A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public static void A00(C4UM c4um, Object obj) {
        switch (c4um.A03.intValue()) {
            case 0:
            case 7:
                c4um.A02 = AnonymousClass001.A01(obj);
                break;
            case 1:
            case 6:
                c4um.A00 = ((Number) obj).floatValue();
                break;
            case 2:
            case 3:
                c4um.A01 = AnonymousClass001.A01(obj);
                break;
            case 4:
                c4um.A05 = (String) obj;
                break;
            case 5:
                c4um.A06 = AnonymousClass001.A1U(obj);
                break;
        }
    }
}
