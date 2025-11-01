package p000X;

import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.2f2 */
/* loaded from: classes2.dex */
public final class C56152f2 {
    public final C56142f1 A00;
    public final C1GO A01;

    public C56152f2(C56142f1 c56142f1, C1GO c1go) {
        C24750yX.A0G(c1go, 1);
        this.A01 = c1go;
        this.A00 = c56142f1;
    }

    public QIX A00() {
        List<Fragment> listUnmodifiableList;
        List listUnmodifiableList2;
        InterfaceC83863v3 interfaceC83863v3;
        Object baseContext;
        Object objA0D = this.A01.A0D();
        if (objA0D != null) {
            C56142f1 c56142f1 = this.A00;
            List list = c56142f1.A00;
            C3MQ c3mq = C3MQ.A00;
            boolean z = objA0D instanceof FragmentActivity;
            if (z) {
                C0X0 c0x0BH4 = ((FragmentActivity) objA0D).BH4();
                C24750yX.A0C(c0x0BH4);
                LinkedList linkedListA11 = C18N.A11();
                C3MQ.A00(c0x0BH4, c3mq, linkedListA11);
                listUnmodifiableList = Collections.unmodifiableList(linkedListA11);
                C24750yX.A0C(listUnmodifiableList);
            } else {
                listUnmodifiableList = C17700kr.A00;
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            for (Fragment fragment : listUnmodifiableList) {
                String str = fragment.mTag;
                if (str != null) {
                    mapA0w.put(str, fragment);
                }
            }
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (mapA0w.containsKey(next)) {
                        LifecycleOwner lifecycleOwner = (Fragment) mapA0w.get(next);
                        if (lifecycleOwner instanceof InterfaceC83863v3) {
                            interfaceC83863v3 = (InterfaceC83863v3) lifecycleOwner;
                            break;
                        }
                    }
                } else {
                    Object obj = objA0D;
                    while ((obj instanceof ContextWrapper) && obj != (baseContext = ((ContextWrapper) obj).getBaseContext())) {
                        obj = baseContext;
                    }
                    List list2 = c56142f1.A01;
                    if (z) {
                        C0X0 c0x0BH42 = ((FragmentActivity) objA0D).BH4();
                        C24750yX.A0C(c0x0BH42);
                        LinkedList linkedListA112 = C18N.A11();
                        C3MQ.A00(c0x0BH42, c3mq, linkedListA112);
                        listUnmodifiableList2 = Collections.unmodifiableList(linkedListA112);
                        C24750yX.A0C(listUnmodifiableList2);
                    } else {
                        listUnmodifiableList2 = C17700kr.A00;
                    }
                    if (!listUnmodifiableList2.isEmpty()) {
                        int size = listUnmodifiableList2.size();
                        while (true) {
                            size--;
                            if (-1 >= size) {
                                break;
                            }
                            LifecycleOwner lifecycleOwner2 = (Fragment) listUnmodifiableList2.get(size);
                            if (lifecycleOwner2 instanceof InterfaceC83863v3) {
                                interfaceC83863v3 = (InterfaceC83863v3) lifecycleOwner2;
                                if (!list2.contains(interfaceC83863v3.AYw())) {
                                    break;
                                }
                            }
                        }
                    }
                    if (objA0D instanceof InterfaceC83863v3) {
                        interfaceC83863v3 = (InterfaceC83863v3) objA0D;
                    }
                }
            }
            return C3K6.A00(interfaceC83863v3);
        }
        return null;
    }
}
