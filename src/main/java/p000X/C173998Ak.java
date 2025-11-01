package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C173998Ak {
    public ThreadKey A00;
    public C82c A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC76223ei A05;
    public final ConcurrentHashMap A06;
    public final ConcurrentHashMap A07;
    public final AtomicBoolean A08;
    public final Context A09;
    public final FbUserSession A0A;

    public C173998Ak(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0A = fbUserSession;
        Context contextA0D = C18N.A0D();
        this.A09 = contextA0D;
        this.A05 = new C187388rh(this, 3);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65698);
        this.A06 = new ConcurrentHashMap();
        this.A07 = new ConcurrentHashMap();
        this.A08 = AbstractC93744aC.A10();
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A02 = C273318u.A01(contextA0D, 66203);
    }

    public static final void A00(C173998Ak c173998Ak) {
        HashMap map = new HashMap();
        ThreadKey threadKey = c173998Ak.A00;
        if (threadKey != null) {
            C23O c23o = (C23O) c173998Ak.A04.A00.get();
            Long lValueOf = Long.valueOf(threadKey.A0x());
            long j = Long.parseLong(((FbUserSessionImpl) c173998Ak.A0A).A00);
            c23o.A01(new C187738sR(threadKey, c173998Ak, 2), lValueOf, AbstractC16250gj.A1H(1, 8, 17, 14), map, j);
        }
    }

    public final void A01(int i) {
        ConcurrentHashMap concurrentHashMap = this.A06;
        concurrentHashMap.remove(Integer.valueOf(i));
        synchronized (this) {
            if (concurrentHashMap.isEmpty()) {
                this.A00 = null;
                AbstractC45281yp.A01(this.A05, (C4GJ) this.A03.A00.get());
                this.A08.set(false);
                concurrentHashMap.clear();
                this.A07.clear();
            }
        }
    }

    public final void A02(ThreadKey threadKey, Function1 function1, int i) {
        ConcurrentHashMap concurrentHashMap;
        C24750yX.A0H(threadKey, 0, function1);
        this.A00 = threadKey;
        synchronized (this) {
            concurrentHashMap = this.A06;
            if (concurrentHashMap.isEmpty()) {
                AbstractC45281yp.A00(this.A05, (C4GJ) C273418w.A0D(this.A03));
            }
        }
        this.A01 = new C82c((C82a) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_banner_dismissbutton_ThreadViewBannerDismissButtonClickListenerInterfaceSpec", "All", new Object[]{this.A09, this.A0A}));
        Integer numValueOf = Integer.valueOf(i);
        concurrentHashMap.put(numValueOf, function1);
        if (this.A08.compareAndSet(false, true)) {
            A00(this);
            return;
        }
        Object obj = this.A07.get(numValueOf);
        if (obj != null) {
            function1.invoke(obj);
        }
    }
}
