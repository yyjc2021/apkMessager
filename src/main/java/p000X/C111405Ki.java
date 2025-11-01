package p000X;

/* renamed from: X.5Ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111405Ki extends MWH {
    public final C101854pJ A00;

    public C111405Ki(C101854pJ outputData) {
        this.A00 = outputData;
    }

    @Override // p000X.MWH
    public C101854pJ A00() {
        return this.A00;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return this.A00.equals(((C111405Ki) o).A00);
    }

    public int hashCode() {
        return C18N.A07(this.A00, -1876823561);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success {mOutputData=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C111405Ki() {
        this(C101854pJ.A01);
    }
}
