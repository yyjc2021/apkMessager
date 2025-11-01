package p000X;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.14o */
/* loaded from: classes.dex */
public final class C262914o extends AbstractC263114q {
    public final /* synthetic */ C11V A00;

    public C262914o(C11V c11v) {
        this.A00 = c11v;
    }

    @Override // p000X.AbstractC263114q
    public void A00(File file) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator it = this.A00.A01.iterator();
        while (it.hasNext()) {
            C23800vx c23800vx = (C23800vx) it.next();
            C23880wW c23880wW = new C23880wW(c23800vx, c23800vx);
            try {
                c23880wW.A00(file);
                c23880wW.close();
            } catch (Throwable th) {
                try {
                    c23880wW.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
    }

    @Override // p000X.AbstractC263114q
    public C24190xA[] A01() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A00.A01.iterator();
        while (it.hasNext()) {
            C23800vx c23800vx = (C23800vx) it.next();
            C23880wW c23880wW = new C23880wW(c23800vx, c23800vx);
            try {
                arrayListA0t.addAll(Arrays.asList(c23880wW.A01()));
                c23880wW.close();
            } catch (Throwable th) {
                try {
                    c23880wW.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        return (C24190xA[]) arrayListA0t.toArray(new C24190xA[arrayListA0t.size()]);
    }
}
