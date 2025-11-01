package p000X;

/* renamed from: X.3LL */
/* loaded from: classes2.dex */
public final class C3LL {
    public static final C3LL A05 = new C3LL(C38981mM.A00, Object.class, null, null, false);
    public final C38981mM A00;
    public final Class A01;
    public final Class A02;
    public final Class A03;
    public final boolean A04;

    public C3LL(C38981mM c38981mM, Class cls, Class cls2, Class cls3, boolean z) {
        this.A00 = c38981mM;
        this.A03 = cls;
        this.A01 = cls2;
        this.A04 = z;
        this.A02 = cls3 == null ? RDD.class : cls3;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ObjectIdInfo: propName=");
        sbA0k.append(this.A00);
        sbA0k.append(", scope=");
        sbA0k.append(C38991mN.A06(this.A03));
        sbA0k.append(", generatorType=");
        sbA0k.append(C38991mN.A06(this.A01));
        sbA0k.append(", alwaysAsId=");
        sbA0k.append(this.A04);
        return sbA0k.toString();
    }
}
