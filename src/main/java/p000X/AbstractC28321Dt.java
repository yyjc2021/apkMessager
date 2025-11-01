package p000X;

import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC28321Dt implements InterfaceC09450Kv {
    public C4EB A00;
    public final WeakReference A01;

    public AbstractC28321Dt(Object obj) {
        this.A01 = new WeakReference(obj);
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        boolean zIsEmpty;
        Set setA0w;
        int iA00 = C0D8.A00(-1982604086);
        Object obj = this.A01.get();
        if (obj == null) {
            C4EB c4eb = this.A00;
            if (c4eb != null) {
                String action = intent.getAction();
                C28301Dr c28301Dr = (C28301Dr) c4eb;
                C63012tB c63012tB = c28301Dr.A01;
                synchronized (c63012tB) {
                    C24750yX.A0G(action, 0);
                    C0SJ c0sj = ((C0ym) c63012tB).A01;
                    if (c0sj == null) {
                        C24750yX.A0O("actionMap");
                        throw C0RU.createAndThrow();
                    }
                    c0sj.remove(action);
                    Collection collectionA0t = ((C0ym) c63012tB).A02;
                    if (collectionA0t == null) {
                        collectionA0t = AnonymousClass001.A0t();
                        ((C0ym) c63012tB).A02 = collectionA0t;
                    }
                    if (!collectionA0t.contains(action)) {
                        Collection collection = ((C0ym) c63012tB).A02;
                        if (collection != null) {
                            Set setA13 = C18N.A13(action);
                            setA0w = AbstractC12100Xa.A0w(collection);
                            AbstractC11850Vz.A05(setA13, setA0w);
                        } else {
                            setA0w = null;
                        }
                        ((C0ym) c63012tB).A02 = setA0w;
                    }
                    ((C0ym) c63012tB).A00 = null;
                    zIsEmpty = c0sj.isEmpty();
                }
                if (zIsEmpty) {
                    c28301Dr.DGl();
                }
            }
            i = -971054156;
        } else {
            C36241hQ c36241hQ = (C36241hQ) obj;
            if (c36241hQ != null) {
                Iterator itA10 = AnonymousClass001.A10(c36241hQ.A01);
                while (itA10.hasNext()) {
                    if (!((EnumC36231hP) AnonymousClass001.A13(itA10).getKey()).retainMemoryInBackground) {
                        itA10.remove();
                    }
                }
            }
            i = -670257548;
        }
        C0D8.A01(i, iA00);
    }
}
