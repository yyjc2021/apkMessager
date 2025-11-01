package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.25Q, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C25Q {
    public final C273418w A00 = C273518x.A00(147528);
    public final C273418w A01 = C273518x.A00(67028);
    public final C273418w A02 = C273518x.A00(16424);
    public final Map A03 = new HashMap();
    public final FbUserSession A04;

    public C25Q(FbUserSession fbUserSession) {
        this.A04 = fbUserSession;
    }

    public static final void A00(final C25R c25r, final C25Q c25q, final int i) {
        ListenableFuture listenableFutureDDo;
        String str = c25r.A00;
        Map map = c25q.A03;
        if (map.containsKey(str) || i >= c25r.A01.length) {
            return;
        }
        String strA0P = AbstractC10760Rg.A0P(str, '_', i);
        Runnable runnable = new Runnable() { // from class: X.25S
            public static final String __redex_internal_original_name = "SurfacePreloadChoreographer$scheduleTask$future$1";

            @Override // java.lang.Runnable
            public final void run() {
                C25R c25r2 = c25r;
                int i2 = i;
                c25r2.A01[i2].run();
                C25Q c25q2 = c25q;
                c25q2.A03.remove(c25r2.A00);
                C25Q.A00(c25r2, c25q2, i2 + 1);
            }
        };
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326013050837908L)) {
            C1IT c1it = (C1IT) C273418w.A0D(c25q.A01);
            C1I7 c1i7 = new C1I7();
            c1i7.A03(strA0P);
            c1i7.A01 = runnable;
            c1i7.A02("UiIdle");
            listenableFutureDDo = c1it.A03(c1i7.A01(), "None");
        } else {
            listenableFutureDDo = ((InterfaceC88614Az) c25q.A00.A00.get()).DDo(C0RG.A0C, C0RG.A00, runnable, strA0P);
            if (listenableFutureDDo == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        C1E6.A0E(new C45I() { // from class: X.25T
            @Override // p000X.C45I
            public void A02(Object obj) {
            }

            @Override // p000X.C45I
            public void A03(Throwable th) throws Throwable {
                C24750yX.A0G(th, 0);
                Throwables.throwIfUnchecked(th);
            }
        }, listenableFutureDDo, C1E5.A01);
        map.put(str, listenableFutureDDo);
    }

    public final void A01(String str, Runnable... runnableArr) {
        C24750yX.A0G(runnableArr, 1);
        ((C1CI) this.A02.A00.get()).A01();
        A00(new C25R(str, (Runnable[]) Arrays.copyOf(runnableArr, runnableArr.length)), this, 0);
    }
}
