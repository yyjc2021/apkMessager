package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ged */
/* loaded from: classes7.dex */
public final class C34746Ged implements InterfaceC36331HOg {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C1YE A03;
    public EnumC32463FLf A04;
    public InterfaceC36313HNo A05;
    public InterfaceC36404HRe A06;
    public GC2 A07;
    public BroadcastFlowHoistedThreadsSectionLoader A08;
    public ImmutableList.Builder A09;
    public ImmutableList.Builder A0A;
    public ListenableFuture A0B;
    public ListenableFuture A0C;
    public ListenableFuture A0D;
    public Object A0E;
    public String A0F;
    public Set A0G;

    /* JADX WARN: Removed duplicated region for block: B:87:0x007e A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #2 {all -> 0x00a5, blocks: (B:58:0x000d, B:60:0x0011, B:84:0x0075, B:81:0x0069, B:96:0x009d, B:97:0x00a0, B:85:0x0078, B:87:0x007e, B:89:0x008b, B:93:0x0092, B:88:0x0086, B:91:0x0090, B:61:0x001d, B:63:0x0021, B:65:0x0027, B:75:0x0045, B:76:0x005f, B:74:0x0042, B:66:0x002c, B:68:0x0032, B:70:0x0036, B:71:0x003b, B:78:0x0063, B:79:0x0067), top: B:105:0x000d, inners: #0, #3 }] */
    @Override // p000X.InterfaceC36331HOg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7W() {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.sharing.broadcastflow.mutation.loader.sectionsloader.BroadcastFlowSectionsLoaderInterfaceSpec", "addSectionModel");
        try {
            if (this.A0E != null) {
                if (this.A0E != C1Y5.A03) {
                }
                return;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = this.A03;
            c1ye2.A02("messaging.sharing.broadcastflow.mutation.loader.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.SharingBroadcastflowMutationLoaderSectionsKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        zA00 = (FsT.A00 != i2 || (bool = FsT.A01) == null) ? FsT.A00(c1ye2, atomicIntegerA15, i2) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A08 = AbstractC33363FoI.A00(this.A00, this.A01, this.A04, this.A05, this.A06, this.A07, this.A0A, this.A0F, this.A0G);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0E = obj;
                    C18P.A17(c1ye2);
                    if (this.A0E != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader", "addSectionModel");
                        try {
                            try {
                                this.A08.A01();
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    return;
                } catch (Exception e2) {
                    this.A0E = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36331HOg
    public void DCO() {
        C18N.A19();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.sharing.broadcastflow.mutation.loader.sectionsloader.BroadcastFlowSectionsLoaderInterfaceSpec", "startLoadMore");
        c1ye.A00();
    }
}
