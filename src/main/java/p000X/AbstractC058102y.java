package p000X;

import android.app.Service;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.02y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC058102y {
    public static final CopyOnWriteArraySet A00 = new CopyOnWriteArraySet();

    public static void A00(Service service) {
        Iterator it = A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC09750Ml) it.next()).C04(service);
        }
    }

    public static void A01(Service service) {
        Iterator it = A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC09750Ml) it.next()).DCB(service);
        }
    }
}
