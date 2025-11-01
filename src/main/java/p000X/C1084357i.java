package p000X;

import java.lang.reflect.Method;

/* renamed from: X.57i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084357i {
    public static final Class[] A02 = new Class[0];
    public final String A00;
    public final Class[] A01;

    public C1084357i(Method method) {
        this(method.getName(), method.getParameterTypes().length > 0 ? method.getParameterTypes() : A02);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C1084357i c1084357i = (C1084357i) obj;
                if (this.A00.equals(c1084357i.A00)) {
                    Class[] clsArr = c1084357i.A01;
                    Class[] clsArr2 = this.A01;
                    int length = clsArr2.length;
                    if (clsArr.length == length) {
                        for (int i = 0; i < length; i++) {
                            if (clsArr[i] == clsArr2[i]) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode() + this.A01.length;
    }

    public String toString() {
        return AbstractC10760Rg.A0G(this.A01.length, this.A00, "(", "-args)");
    }

    public C1084357i(String str, Class[] clsArr) {
        this.A00 = str;
        this.A01 = clsArr == null ? A02 : clsArr;
    }
}
