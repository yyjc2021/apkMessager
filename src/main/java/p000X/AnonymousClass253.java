package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.253 */
/* loaded from: classes2.dex */
public final class AnonymousClass253 {
    public boolean A00;
    public final C0M4 A01 = new C271818c(16717);
    public final C0M4 A04 = new C271818c(16715);
    public final Map A02 = new HashMap();
    public final Map A03 = new HashMap();

    public AnonymousClass253() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A00 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339670312225250L);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.253) */
    public static synchronized LinkedList A00(AnonymousClass253 anonymousClass253, String str) {
        LinkedList linkedList;
        synchronized (anonymousClass253) {
            linkedList = (LinkedList) anonymousClass253.A03.get(str);
        }
        return linkedList;
    }

    public static void A01(AnonymousClass253 anonymousClass253, C469424q c469424q) {
        ArrayList arrayList;
        boolean z = anonymousClass253.A00;
        String str = c469424q.A05;
        if (z) {
            LinkedList linkedListA00 = A00(anonymousClass253, str);
            if (linkedListA00 != null) {
                synchronized (linkedListA00) {
                    Iterator it = linkedListA00.iterator();
                    while (it.hasNext()) {
                        C469424q c469424q2 = (C469424q) it.next();
                        if (c469424q2.equals(c469424q)) {
                            break;
                        }
                        C470024w c470024w = (C470024w) ((C467223t) anonymousClass253.A04.get()).A06.get(Integer.valueOf(c469424q2.A00));
                        if (c470024w != null) {
                            c470024w.cancel(false);
                        }
                        it.remove();
                    }
                }
                return;
            }
            return;
        }
        synchronized (anonymousClass253) {
            arrayList = (ArrayList) anonymousClass253.A02.get(str);
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                C469424q c469424q3 = (C469424q) arrayList.get(i);
                if (c469424q3.equals(c469424q)) {
                    return;
                }
                C470024w c470024w2 = (C470024w) ((C467223t) anonymousClass253.A04.get()).A06.get(Integer.valueOf(c469424q3.A00));
                if (c470024w2 != null) {
                    c470024w2.cancel(false);
                }
            }
        }
    }
}
