package p000X;

/* renamed from: X.SMu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56637SMu extends AbstractC56639SMw {
    public final String A00;

    public C56637SMu(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C56637SMu) && C24750yX.areEqual(this.A00, ((C56637SMu) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
