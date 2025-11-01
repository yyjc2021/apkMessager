package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: X.4CJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4CJ {
    public static C4CJ A04;
    public Field A00;
    public Method A01;
    public Method A02;
    public Method A03;

    public static final void A00(Context context, Resources resources, Resources resources2, C4CJ c4cj) throws ReflectiveOperationException, IllegalArgumentException {
        c4cj.A03.invoke(resources2, c4cj.A02.invoke(resources, null));
        Object obj = c4cj.A00.get(c4cj.A01.invoke(null, null));
        if (obj == null) {
            throw new ReflectiveOperationException("Unexpected null value for mResourceReferences");
        }
        if (!obj.getClass().isAssignableFrom(ArrayList.class)) {
            throw new ReflectiveOperationException("Unexpected type for mResourceReferences");
        }
        A01(context, resources2, c4cj, (ArrayList) obj);
    }

    public static final void A01(final Context context, final Resources resources, final C4CJ c4cj, final ArrayList arrayList) {
        try {
            Iterator it = arrayList.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0C(next);
                if (((Reference) next).get() == resources) {
                    return;
                }
            }
            arrayList.add(new WeakReference(resources));
        } catch (ConcurrentModificationException unused) {
            AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.4Y1
                public static final String __redex_internal_original_name = "ResourcesImplSynchronizer$tryToUpdateResourceReferences$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C4CJ c4cj2 = c4cj;
                    C4CJ.A01(context, resources, c4cj2, arrayList);
                }
            }, 0L);
        }
    }
}
