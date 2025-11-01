package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.5hA */
/* loaded from: classes4.dex */
public final class C118175hA {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public InterfaceC60147UAr A0D;
    public C118725iW A0E;
    public C118735iX A0F;

    public static C118725iW A00(C118175hA c118175hA) {
        synchronized (c118175hA) {
            if (c118175hA.A0E == null) {
                c118175hA.A0E = ((HTL) c118175hA.A01.get()).A1A(c118175hA.A00, MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME);
            }
        }
        return c118175hA.A0E;
    }

    public static C118735iX A01(C118175hA c118175hA) {
        synchronized (c118175hA) {
            if (c118175hA.A0F == null) {
                c118175hA.A0F = ((HTL) c118175hA.A02.get()).A1B(c118175hA.A00, MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME);
            }
        }
        return c118175hA.A0F;
    }

    public static final C118175hA A02(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        final C118175hA c118175hA = new C118175hA();
        c118175hA.A07 = C271918d.A00(49720);
        c118175hA.A06 = C271918d.A00(115513);
        c118175hA.A0C = AbstractC93744aC.A0I(66264);
        c118175hA.A0A = C271918d.A00(98450);
        c118175hA.A05 = C271918d.A00(68938);
        c118175hA.A04 = C271918d.A00(68937);
        c118175hA.A03 = C271918d.A00(68936);
        c118175hA.A09 = C271918d.A00(68939);
        c118175hA.A01 = C271918d.A00(772);
        c118175hA.A02 = C271918d.A00(773);
        c118175hA.A0D = new InterfaceC60147UAr() { // from class: X.5hB
            @Override // p000X.InterfaceC60147UAr
            public void C5m(Throwable th) {
                C118725iW c118725iWA00 = C118175hA.A00(this.A00);
                if (th != null) {
                    c118725iWA00.A04(th);
                } else {
                    c118725iWA00.A01();
                }
            }

            @Override // p000X.InterfaceC60147UAr
            public void CWw(String str, boolean z, boolean z2) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                AbstractC93734aB.A1R(builderA0O, "device_idle", z);
                AbstractC93734aB.A1R(builderA0O, "has_external_power", z2);
                builderA0O.put("connectivity_type", str);
                C118175hA c118175hA2 = this.A00;
                C118175hA.A00(c118175hA2).A03("stop_state", builderA0O.build().toString());
                C18N.A0V(C118175hA.A00(c118175hA2).A01).markerPoint(188224997, "JOB_STOPPED");
            }

            @Override // p000X.InterfaceC60147UAr
            public void onDestroy() {
                C118175hA c118175hA2 = this.A00;
                C18N.A0V(C118175hA.A00(c118175hA2).A01).markerPoint(188224997, "JOB_DESTROYED");
                C118725iW c118725iWA00 = C118175hA.A00(c118175hA2);
                synchronized (c118725iWA00) {
                    C118725iW.A00(c118725iWA00);
                    C18N.A0V(c118725iWA00.A01).markerEnd(188224997, (short) 113);
                }
            }

            @Override // p000X.InterfaceC60147UAr
            public void onLog(String str) {
                C118735iX c118735iXA01 = C118175hA.A01(this.A00);
                c118735iXA01.log(-1L, C18P.A0D(c118735iXA01.A01), -1L, -1, "", -1, str);
            }

            @Override // p000X.InterfaceC60147UAr
            public void onStart() {
                C118175hA.A00(this.A00).A02();
            }
        };
        c118175hA.A0E = null;
        c118175hA.A0F = null;
        c118175hA.A00 = fbUserSession;
        c118175hA.A0B = AbstractC93734aB.A0L(fbUserSession, 115514);
        c118175hA.A08 = new C29931Lm(fbUserSession, 115515);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c118175hA;
    }

    public ImmutableList A03() {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new InterfaceC164607mT[]{(InterfaceC164607mT) this.A05.get(), (InterfaceC164607mT) this.A04.get(), (InterfaceC164607mT) this.A03.get(), (InterfaceC164607mT) this.A09.get()});
        return builder.build();
    }
}
