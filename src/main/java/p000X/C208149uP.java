package p000X;

/* renamed from: X.9uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208149uP {
    public int A00;
    public int A01;
    public QZg A02;
    public C51047Oj9 A03;
    public boolean A04;
    public final int A05;
    public final int A06;
    public final C8DC A07;
    public final InterfaceC55907Rs9 A08;
    public final boolean A09;

    public C208149uP(InterfaceC55907Rs9 interfaceC55907Rs9, int i, int i2, boolean z) {
        this.A08 = interfaceC55907Rs9;
        this.A06 = i;
        this.A05 = i2;
        this.A09 = z;
        this.A03 = interfaceC55907Rs9.AIx(i, i2, this.A04);
        C8DB c8db = new C8DB(4);
        c8db.A00 = 5;
        c8db.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        c8db.A00(new C8DA(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}), "aTextureCoord");
        this.A07 = new C8DC(c8db);
    }
}
