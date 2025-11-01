package p000X;

/* loaded from: classes8.dex */
public final class JAP {
    public int A00;
    public AbstractC40245J6i A01;
    public Object A02;
    public Throwable A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JAP jap = (JAP) obj;
        if (this.A04 == jap.A04 && this.A00 == jap.A00) {
            return this.A02.equals(jap.A02);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (((this.A04 ? 1 : 0) * 31) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PresenterStateHolder{mValue=");
        sbA0k.append(this.A02);
        sbA0k.append(", mLoading=");
        sbA0k.append(this.A04);
        sbA0k.append(", mError=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}
