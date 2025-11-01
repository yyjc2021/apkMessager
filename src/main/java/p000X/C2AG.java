package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.resourcemonitor.ResourceManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.MapMakerInternalMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2AG */
/* loaded from: classes2.dex */
public final class C2AG implements AnonymousClass456, C45X {
    public boolean A00;
    public final C273418w A01 = C273518x.A00(65725);
    public final C273418w A02 = C273518x.A00(16414);
    public final C273418w A03 = C273518x.A00(49574);
    public final Map A04;
    public final Set A05;
    public final AtomicBoolean A06;
    public final Context A07;

    public C2AG() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A07 = contextA00;
        C41431rY c41431rY = new C41431rY();
        c41431rY.A01(MapMakerInternalMap.Strength.A01);
        this.A04 = c41431rY.A00();
        this.A05 = new HashSet();
        this.A06 = new AtomicBoolean(false);
    }

    public static final void A00(final FbUserSession fbUserSession, final C2AG c2ag, int i) {
        final C4K0 c4k0;
        if (i == 20) {
            c4k0 = C4K0.A02;
        } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311577666850229L) && (i == 5 || i == 60)) {
            c4k0 = C4K0.A0B;
        } else {
            C24750yX.areEqual(c2ag.A07.getPackageName(), "com.oculus.twilight");
            c4k0 = ((C1GO) c2ag.A01.A00.get()).A0I() ? C4K0.A06 : C4K0.A07;
        }
        ((Executor) c2ag.A02.A00.get()).execute(new Runnable() { // from class: X.4GM
            public static final String __redex_internal_original_name = "MemoryManager$trimMemoryOnNonUiThread$1";

            @Override // java.lang.Runnable
            public final void run() {
                C2AG c2ag2 = c2ag;
                FbUserSession fbUserSession2 = fbUserSession;
                C4K0 c4k02 = c4k0;
                synchronized (c2ag2) {
                    C24750yX.A0G(fbUserSession2, 0);
                    C24750yX.A0G(c4k02, 1);
                    ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593052643034289L);
                    try {
                        Iterator it = c2ag2.A04.keySet().iterator();
                        while (it.hasNext()) {
                            ((C4EC) it.next()).DG0(c4k02);
                        }
                    } finally {
                        c2ag2.A06.set(false);
                    }
                }
            }
        });
    }

    @Override // p000X.C45X
    public String BEC() {
        return "MemoryManager";
    }

    @Override // p000X.AnonymousClass456
    public synchronized void CmS(C4EC c4ec) {
        C24750yX.A0G(c4ec, 0);
        this.A04.put(c4ec, true);
    }

    @Override // p000X.AnonymousClass456
    public void DGz(C4EC c4ec) {
        this.A04.remove(c4ec);
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(-791265931);
        if (!this.A00) {
            final FbUserSession fbUserSessionA03 = C1BN.A03();
            C18N.A1N(new Object() { // from class: X.4gA
            }, ((ResourceManager) C273418w.A0D(this.A03)).A07, 1);
            this.A00 = true;
        }
        C0DX.A09(-1078927986, iA03);
    }
}
