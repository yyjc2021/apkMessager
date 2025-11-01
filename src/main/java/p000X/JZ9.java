package p000X;

/* loaded from: classes8.dex */
public final class JZ9 {
    public AbstractC40245J6i A00;
    public Object A01;
    public String A02;
    public boolean A03;

    public static Object A00(JZ9 jz9) {
        return jz9.A00.A00(jz9.A01);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JZ9 jz9 = (JZ9) obj;
        if (this.A03 != jz9.A03) {
            return false;
        }
        String str = this.A02;
        String str2 = jz9.A02;
        if (str != null) {
            if (!str.equals(str2)) {
                return false;
            }
        } else if (str2 != null) {
            return false;
        }
        return this.A01.equals(jz9.A01);
    }

    public int hashCode() {
        return C18N.A07(this.A01, (((this.A03 ? 1 : 0) * 31) + C18P.A06(this.A02)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ViewModelHolder{mValue=");
        sbA0k.append(this.A01);
        sbA0k.append(", mLoading=");
        sbA0k.append(this.A03);
        sbA0k.append(", mErrorMessage='");
        sbA0k.append(this.A02);
        sbA0k.append('\'');
        return AnonymousClass001.A0f(sbA0k);
    }
}
