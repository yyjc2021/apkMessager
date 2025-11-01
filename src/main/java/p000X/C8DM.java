package p000X;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8DM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DM {
    public static final List A00 = new ArrayList();

    public static synchronized C8DN A00() {
        Iterator it = A00.iterator();
        while (it.hasNext()) {
            C8DN c8dn = (C8DN) ((WeakReference) it.next()).get();
            if (c8dn == null) {
                it.remove();
            } else {
                EGLContext eGLContext = c8dn.A03;
                if (eGLContext != EGL14.EGL_NO_CONTEXT && eGLContext.equals(EGL14.eglGetCurrentContext())) {
                    return c8dn;
                }
            }
        }
        return null;
    }

    public static synchronized C8DN A01(int i) {
        return A02(null, i);
    }

    public static synchronized C8DN A02(Object obj, int i) {
        C8DN c8dn;
        c8dn = new C8DN(obj, i);
        A00.add(new WeakReference(c8dn));
        return c8dn;
    }
}
