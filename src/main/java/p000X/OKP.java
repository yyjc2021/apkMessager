package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes9.dex */
public final class OKP extends RuntimeException {
    @Override // java.lang.Throwable
    /* renamed from: A00 */
    public final synchronized Exception getCause() {
        Throwable cause;
        cause = super.getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public final Exception A01() {
        int iIndexOf;
        String strA00;
        int i = 0;
        Class[] clsArr = {M81.class};
        for (char c = 0; c <= 0; c = 1) {
            Class cls = clsArr[c];
            if (RuntimeException.class.isAssignableFrom(cls)) {
                Object[] objArr = {"getCause", cls};
                for (int i2 = 0; i2 < 2; i2++) {
                    Object obj = objArr[i2];
                    if (obj == null) {
                        strA00 = StrictModeDI.empty;
                    } else {
                        try {
                            strA00 = obj.toString();
                        } catch (Exception e) {
                            strA00 = L6v.A00(obj, e);
                        }
                    }
                    objArr[i2] = strA00;
                }
                StringBuilder sbA0l = AnonymousClass001.A0l(118);
                int i3 = 0;
                while (i < 2 && (iIndexOf = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", i3)) != -1) {
                    sbA0l.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i3, iIndexOf);
                    sbA0l.append(objArr[i]);
                    i3 = iIndexOf + 2;
                    i++;
                }
                sbA0l.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i3, 86);
                if (i < 2) {
                    for (int iA04 = AbstractC44814L6t.A04(" [", sbA0l, objArr, i); iA04 < 2; iA04 = AbstractC44814L6t.A04(", ", sbA0l, objArr, iA04)) {
                    }
                    sbA0l.append(']');
                }
                throw C18O.A0R(sbA0l);
            }
        }
        if (M81.class.isInstance(getCause())) {
            return (Exception) M81.class.cast(getCause());
        }
        Exception cause = getCause();
        ClassCastException classCastException = new ClassCastException(String.format("getCause(%s) doesn't match underlying exception", M81.class));
        classCastException.initCause(cause);
        throw classCastException;
    }
}
