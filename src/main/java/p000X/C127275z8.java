package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.5z8 */
/* loaded from: classes4.dex */
public final class C127275z8 {
    public static final C127275z8 A02 = new C127275z8("COMPOSITION");
    public InterfaceC163447kT A00;
    public final List A01;

    public C127275z8(C127275z8 c127275z8) {
        this.A01 = new ArrayList(c127275z8.A01);
        this.A00 = c127275z8.A00;
    }

    public int A00(String str, int i) {
        if (!"__container".equals(str)) {
            List list = this.A01;
            if (!((String) list.get(i)).equals("**")) {
                return 1;
            }
            if (i != list.size() - 1 && ((String) list.get(i + 1)).equals(str)) {
                return 2;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(String str, int i) {
        boolean zEquals;
        List list = this.A01;
        if (i < list.size()) {
            boolean z = i == list.size() - 1;
            String str2 = (String) list.get(i);
            if (str2.equals("**")) {
                if (!z) {
                    int i2 = i + 1;
                    if (((String) list.get(i2)).equals(str)) {
                        if (i != list.size() - 2) {
                            if (i == list.size() - 3) {
                                zEquals = C18N.A0w(list, AnonymousClass001.A05(list)).equals("**");
                                if (zEquals) {
                                }
                            }
                        }
                    } else if (i2 >= list.size() - 1) {
                        return ((String) list.get(i2)).equals(str);
                    }
                }
                return true;
            }
            if (!str2.equals(str)) {
                zEquals = false;
                if (str2.equals("*")) {
                }
                if (!z || (i == list.size() - 2 && C18N.A0w(list, AnonymousClass001.A05(list)).equals("**"))) {
                    if (zEquals) {
                        return true;
                    }
                }
            }
            zEquals = true;
            if (!z) {
            }
            if (zEquals) {
            }
        }
        return false;
    }

    public boolean A02(String str, int i) {
        if (!"__container".equals(str)) {
            List list = this.A01;
            if (i >= list.size() || (!((String) list.get(i)).equals(str) && !((String) list.get(i)).equals("**") && !C18N.A0w(list, i).equals("*"))) {
                return false;
            }
        }
        return true;
    }

    public boolean A03(String str, int i) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.A01;
        return i < list.size() - 1 || C18N.A0w(list, i).equals("**");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C127275z8 c127275z8 = (C127275z8) obj;
            if (!this.A01.equals(c127275z8.A01)) {
                return false;
            }
            InterfaceC163447kT interfaceC163447kT = this.A00;
            InterfaceC163447kT interfaceC163447kT2 = c127275z8.A00;
            if (interfaceC163447kT != null) {
                return interfaceC163447kT.equals(interfaceC163447kT2);
            }
            if (interfaceC163447kT2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + AnonymousClass001.A03(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("KeyPath{keys=");
        sbA0k.append(this.A01);
        sbA0k.append(",resolved=");
        sbA0k.append(AnonymousClass001.A1S(this.A00));
        return AnonymousClass001.A0f(sbA0k);
    }

    public C127275z8(String... strArr) {
        this.A01 = Arrays.asList(strArr);
    }
}
