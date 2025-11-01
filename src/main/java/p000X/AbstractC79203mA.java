package p000X;

/* renamed from: X.3mA */
/* loaded from: classes3.dex */
public abstract class AbstractC79203mA extends C4S8 {
    public static final long serialVersionUID = 123;
    public C83703uc _location;

    @Override // p000X.C4S8
    public String A05() {
        return super.getMessage();
    }

    public String A07() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        C83703uc c83703uc = this._location;
        String strA07 = A07();
        if (c83703uc == null && strA07 == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(100);
        sb.append(message);
        if (strA07 != null) {
            sb.append(strA07);
        }
        if (c83703uc != null) {
            sb.append('\n');
            sb.append(" at ");
            sb.append(c83703uc.toString());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return AbstractC10760Rg.A0k(AnonymousClass001.A0Y(this), ": ", getMessage());
    }
}
