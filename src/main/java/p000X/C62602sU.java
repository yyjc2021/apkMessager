package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionError;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.2sU */
/* loaded from: classes2.dex */
public final class C62602sU implements C4LW {

    /* renamed from: $t */
    public final int f180$t;
    public final Object A00;

    public C62602sU(Object obj, int i) {
        this.f180$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f180$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C1ON.A00().Cjl(CloseConnectionError.A01.A00(new Exception("startLoadForCloseConnectionsCallback failure")));
                C36051h5 c36051h5 = (C36051h5) this.A00;
                C4G2 c4g2 = c36051h5.A01;
                if (c4g2 != null) {
                    c4g2.CCM(null, th);
                }
                c36051h5.isLoading.set(false);
                return;
            case 1:
            case 2:
            default:
                return;
            case 3:
                throw AnonymousClass001.A0P("should not reached");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0069  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        Object c672432v;
        switch (this.f180$t) {
            case 0:
                C36061h6 c36061h6 = (C36061h6) obj;
                C36051h5 c36051h5 = (C36051h5) this.A00;
                if (c36061h6 == null) {
                    c36061h6 = C36061h6.A0F;
                }
                c36051h5.A03 = c36061h6;
                C4G2 c4g2 = c36051h5.A01;
                if (c4g2 != null) {
                    if (c36061h6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c4g2.CHR(null, c36061h6);
                    C36061h6 c36061h62 = c36051h5.A03;
                    if (c36061h62 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c4g2.CCl(null, c36061h62);
                    c36051h5.isLoading.set(false);
                    return;
                }
                return;
            case 1:
                if (AnonymousClass001.A0K().equals(obj)) {
                    C40311pR.A0F((C40311pR) this.A00);
                    return;
                }
                return;
            case 2:
                C03R c03r = (C03R) obj;
                C24750yX.A0G(c03r, 0);
                if (System.currentTimeMillis() - AnonymousClass001.A07(c03r.second) < 15000) {
                    ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
                    StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
                    if (threadListItemSupplierImplementation.A0a.compareAndSet(false, true)) {
                        threadListItemSupplierImplementation.A0X = ImmutableList.copyOf((Collection) c03r.first);
                        threadListItemSupplierImplementation.A0M.A00("MSYS_THREAD_LIST", AbstractC65732yL.A00(C0RG.A00));
                        ((List) c03r.first).size();
                        return;
                    }
                }
                ThreadListItemSupplierImplementation.A05((ThreadListItemSupplierImplementation) this.A00);
                return;
            default:
                Number number = (Number) obj;
                C470825f c470825f = (C470825f) this.A00;
                boolean zA1O = C18P.A1O();
                C273418w c273418w = c470825f.A03;
                boolean zA02 = ((C40321pS) ((C40301pQ) ((C4HN) c273418w.A00.get())).A02.get()).A00().A02();
                C0M4 c0m4 = c470825f.A04.A00;
                if (((FbSharedPreferences) ((C51032No) c0m4.get()).A00.A00.get()).Ac7(C1DM.A3E, true) || ((C51032No) c0m4.get()).A01()) {
                    z = false;
                } else {
                    z = true;
                    if (C273418w.A0B(((C51032No) c0m4.get()).A00).Ac7(C1DM.A0I, true)) {
                    }
                }
                if (zA02 && z) {
                    zA02 = false;
                }
                boolean z2 = !zA02;
                if (zA1O) {
                    boolean z3 = !((C40311pR) C18N.A0q(c470825f.A08)).A12();
                    if ((!z2 && !z3) || C18N.A1X(C1CO.A08(), 36317685109240586L)) {
                        long j = ((C40321pS) ((C40301pQ) ((C4HN) C273418w.A0D(c273418w))).A02.get()).A00().A00;
                        if (z2) {
                            if (z3) {
                                c672432v = new C672532w(j, number != null ? number.longValue() : -1L);
                            } else {
                                c672432v = new C3S5(j);
                            }
                        } else if (z3) {
                            c672432v = new C672432v(number != null ? number.longValue() : -1L);
                        }
                    }
                } else {
                    c672432v = z2 ? new C3S4(((C40321pS) ((C40301pQ) ((C4HN) C273418w.A0D(c273418w))).A02.get()).A00().A00) : C40291pP.A00;
                }
                if (C24750yX.areEqual(c672432v, C40291pP.A00)) {
                    ((C470925g) C273418w.A0D(c470825f.A05)).A00();
                } else {
                    SettableFuture settableFutureA0f = C18N.A0f();
                    C40311pR c40311pR = (C40311pR) C18N.A0q(c470825f.A08);
                    SettableFuture settableFutureA0f2 = C18N.A0f();
                    C273418w.A0J(c40311pR.A0e, new ED8(c40311pR, settableFutureA0f2, 34), c40311pR.A0u());
                    ED8 ed8 = new ED8(c470825f, settableFutureA0f, 50);
                    C0M4 c0m42 = c470825f.A06.A00;
                    C1E6.A0E(ed8, settableFutureA0f2, (Executor) c0m42.get());
                    C1E6.A0E(new EDM(c470825f, 55), settableFutureA0f, (Executor) c0m42.get());
                }
                C0WC c0wc = c470825f.A09;
                while (!c0wc.AH4(c0wc.getValue(), c672432v)) {
                }
                return;
        }
    }
}
