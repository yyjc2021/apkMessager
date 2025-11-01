package p000X;

/* renamed from: X.Sku, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57307Sku {
    public TNE A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57307Sku) && C24750yX.areEqual(this.A00, ((C57307Sku) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        TNE tne = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MdsTextStyle(value=");
        return AnonymousClass001.A0a(tne, sbA0k);
    }
}
