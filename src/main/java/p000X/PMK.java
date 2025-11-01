package p000X;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class PMK extends AbstractC54595RDc {
    public static final Map zzb = AbstractC50863Ofy.A15();
    public int zzd = -1;
    public C53993Qkp zzc = C53993Qkp.A04;

    public static Object A00(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw C18N.A0r("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof RuntimeException) || (cause instanceof Error)) {
                throw cause;
            }
            throw C18N.A0r("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null || (cls = getClass()) != obj.getClass()) {
            return false;
        }
        return QYT.A02.A00(cls).DOT(this, obj);
    }

    public final int hashCode() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return QYT.A02.A00(getClass()).DNT(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iDNT = QYT.A02.A00(getClass()).DNT(this);
        this.zza = iDNT;
        return iDNT;
    }

    public final String toString() throws SecurityException {
        String string = super.toString();
        char[] cArr = AbstractC53822Qgl.A00;
        StringBuilder sbA0q = AbstractC50866Og1.A0q(string);
        AbstractC53822Qgl.A00(this, sbA0q, 0);
        return sbA0q.toString();
    }
}
