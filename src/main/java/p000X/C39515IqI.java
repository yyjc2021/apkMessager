package p000X;

/* renamed from: X.IqI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39515IqI extends AbstractC40110J0z {
    public JYZ A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39515IqI) && C24750yX.areEqual(this.A00, ((C39515IqI) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FinishSuccess(imagineCreateResponse=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
