package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3tf */
/* loaded from: classes3.dex */
public final class C83313tf {
    public final FbUserSession A00;
    public final C273418w A01;
    public final List A02;

    public C83313tf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(67235);
        this.A02 = new ArrayList();
    }

    public static final C83323tg A00(ThreadKey threadKey, C83313tf c83313tf) {
        Object next;
        Iterator it = c83313tf.A02.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((C83323tg) next).A0J, threadKey)) {
                break;
            }
        }
        return (C83323tg) next;
    }

    public static final C83323tg A01(C83313tf c83313tf, Integer num) {
        Object next;
        boolean zIsEmpty;
        Object obj = null;
        Iterator it = c83313tf.A02.iterator();
        if (num == null) {
            while (it.hasNext()) {
                next = it.next();
                C83323tg c83323tg = (C83323tg) next;
                synchronized (c83323tg) {
                    zIsEmpty = c83323tg.A0N.isEmpty();
                }
                if (zIsEmpty) {
                    obj = next;
                    break;
                }
            }
        } else {
            while (it.hasNext()) {
                next = it.next();
                if (((C83323tg) next).A07(num) != null) {
                    obj = next;
                    break;
                }
            }
        }
        return (C83323tg) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x005c, code lost:
    
        throw r0;
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.3tf) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A02(C9HL c9hl, C83323tg c83323tg, C83313tf c83313tf, boolean z) {
        List list;
        boolean zIsEmpty;
        C83323tg c83323tgA01;
        synchronized (c83313tf) {
            if (z) {
                if ((c9hl != null ? c9hl.A01 : null) == C0RG.A01 && (c83323tgA01 = A01(c83313tf, C0RG.A00)) != null && !c83323tgA01.equals(c83323tg)) {
                    synchronized (c83323tgA01) {
                        try {
                            C5OS c5os = (C5OS) c83323tgA01.A0R.get();
                            if (c5os != null) {
                                c5os.A03(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                            }
                        } finally {
                        }
                    }
                }
            }
            synchronized (c83323tg) {
                try {
                    if (c9hl != null) {
                        c83323tg.A0N.remove(c9hl);
                    }
                    list = c83323tg.A0N;
                    if (list.isEmpty()) {
                        C83323tg.A02(c83323tg);
                    }
                }
            }
            synchronized (c83323tg) {
                try {
                    zIsEmpty = list.isEmpty();
                } finally {
                }
            }
            if (zIsEmpty) {
                c83313tf.A02.remove(c83323tg);
            }
        }
    }

    public final synchronized void A03(Message message) {
        for (C83323tg c83323tg : this.A02) {
            if (C24750yX.areEqual(c83323tg.A0J, message.A0V)) {
                synchronized (c83323tg) {
                    c83323tg.A0M.add(0, message);
                }
            }
        }
    }
}
