package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;

/* renamed from: X.1mM */
/* loaded from: classes2.dex */
public final class C38981mM implements Serializable {
    public static final long serialVersionUID = 1;
    public AnonymousClass447 _encodedSimple;
    public final String _namespace;
    public final String _simpleName;
    public static final C38981mM A01 = new C38981mM("", null);
    public static final C38981mM A00 = new C38981mM(new String(""), null);

    public C38981mM(String str, String str2) {
        C39001mO[] c39001mOArr = C38991mN.A01;
        this._simpleName = str == null ? "" : str;
        this._namespace = str2;
    }

    public static C38981mM A00(String str) {
        return (str == null || str.isEmpty()) ? A01 : new C38981mM(C39471nj.A00.A00(str), null);
    }

    public static C38981mM A01(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.isEmpty()) ? A01 : new C38981mM(C39471nj.A00.A00(str), str2);
    }

    @NeverInline
    public boolean A02() {
        return this._namespace == null && this._simpleName.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            C38981mM c38981mM = (C38981mM) obj;
            String str = this._simpleName;
            String str2 = c38981mM._simpleName;
            if (str == null) {
                if (str2 == null) {
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this._namespace;
            String str4 = c38981mM._namespace;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (C18P.A05(this._simpleName) * 31) + C18P.A05(this._namespace);
    }

    public Object readResolve() {
        String str;
        return (this._namespace == null && ((str = this._simpleName) == null || "".equals(str))) ? A01 : this;
    }

    public String toString() {
        String str = this._namespace;
        return str == null ? this._simpleName : AbstractC10760Rg.A0x("{", str, "}", this._simpleName);
    }
}
