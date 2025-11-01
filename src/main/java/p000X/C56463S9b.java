package p000X;

/* renamed from: X.S9b */
/* loaded from: classes11.dex */
public final class C56463S9b extends AbstractC56470S9i {
    public static final Integer A01 = C0RG.A0u;
    public SUZ A00;

    public boolean equals(Object obj) {
        return (obj instanceof C56463S9b) && this.A00 == ((C56463S9b) obj).A00;
    }

    public int hashCode() {
        return ECK.A04(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FloatingPoint(");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
