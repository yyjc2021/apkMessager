package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6B9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6B9 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final InterfaceC36410HRk A06;
    public final FbUserSession A07;

    public C6B9(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A07 = fbUserSession;
        this.A05 = threadKey;
        C273418w c273418wA00 = C273318u.A00(69014);
        this.A03 = c273418wA00;
        this.A01 = C273518x.A00(66918);
        this.A04 = C273318u.A00(66060);
        c273418wA00.A00.get();
        this.A06 = new C112155Ng(threadKey);
        this.A02 = C273518x.A00(66919);
        this.A00 = C273318u.A00(68051);
    }

    public static final List A00(ImmutableList immutableList) {
        C09710Mg c09710Mg = new C09710Mg(immutableList.size() - 1, 0, -1);
        ArrayList arrayList = new ArrayList();
        Iterator it = c09710Mg.iterator();
        while (it.hasNext()) {
            String str = ((AbstractC187088rA) ((InterfaceC164647mX) immutableList.get(((AbstractC09700Me) it).A00()))).A0A;
            arrayList.add(Integer.valueOf((str == null || str.length() == 0) ? 0 : str.hashCode()));
        }
        return arrayList;
    }

    public static final void A01(C6B9 c6b9, String str, int i, int i2) {
        ((MessagingPerformanceLogger) c6b9.A01.A00.get()).A0S(i, str);
        ((C112185Nj) c6b9.A04.A00.get()).A01(i2, i, str);
        synchronized (c6b9.A02.A00.get()) {
        }
    }
}
