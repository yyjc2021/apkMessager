package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.muteng.engine.logger.MutationEngineLoggerImpl;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.quicksnap.creation.mutation.QuicksnapGraphQLMutationEngineStepExecutor;
import com.facebook.messaging.quicksnap.creation.mutation.QuicksnapUploadMutationEngineStepExecutor;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.4x1 */
/* loaded from: classes4.dex */
public final class C105304x1 {
    public final C273418w A00;
    public final DefaultMutationEngineQueue A01;
    public final DefaultMutationEngineQueue A02;

    public C105304x1(DefaultMutationEngineQueue defaultMutationEngineQueue) {
        C24750yX.A0G(defaultMutationEngineQueue, 2);
        this.A01 = defaultMutationEngineQueue;
        this.A02 = defaultMutationEngineQueue;
        this.A00 = C273518x.A00(81937);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0163  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0126 -> B:69:0x012c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A00(C1519078v c1519078v, C105304x1 c105304x1, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C29000Dkq c29000Dkq;
        C47765Mnp c47765Mnp;
        Iterator it;
        C1519078v c1519078v2 = c1519078v;
        C105304x1 c105304x12 = c105304x1;
        if (C29000Dkq.A00(2, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(c105304x1, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c29000Dkq.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = c29000Dkq.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c47765Mnp = new C47765Mnp();
            String str = c1519078v.A06;
            c29000Dkq.A01 = c105304x1;
            c29000Dkq.A02 = c1519078v;
            c29000Dkq.A03 = c47765Mnp;
            c29000Dkq.A00 = 1;
            C5I4 c5i4 = c47765Mnp.A00;
            C47R c47rA02 = AbstractC53813Qbn.A02(AbstractC23840wB.A00(MsgrQuicksnapCreationInfo.class), C5I7.A00);
            C24750yX.A0K(c47rA02, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            objA00 = c5i4.A00(str, c47rA02);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else if (i2 == 1) {
            c47765Mnp = (C47765Mnp) c29000Dkq.A03;
            c1519078v2 = (C1519078v) c29000Dkq.A02;
            c105304x12 = (C105304x1) c29000Dkq.A01;
            C0AX.A01(objA00);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                c1519078v2 = (C1519078v) c29000Dkq.A01;
                C0AX.A01(objA00);
                return C1519078v.A00(c1519078v2, null, (String) objA00, 0, 1015);
            }
            InterfaceC163667kp interfaceC163667kp = (InterfaceC163667kp) c29000Dkq.A05;
            it = (Iterator) c29000Dkq.A04;
            c47765Mnp = (C47765Mnp) c29000Dkq.A03;
            c1519078v2 = (C1519078v) c29000Dkq.A02;
            c105304x12 = (C105304x1) c29000Dkq.A01;
            try {
                C0AX.A01(objA00);
                ((MutationEngineLoggerImpl) C273418w.A0D(c105304x12.A00)).A04(c1519078v2, interfaceC163667kp.BFc());
                if (it.hasNext()) {
                    interfaceC163667kp = (InterfaceC163667kp) it.next();
                    MutationEngineLoggerImpl mutationEngineLoggerImpl = (MutationEngineLoggerImpl) C273418w.A0D(c105304x12.A00);
                    EnumC25944CKq enumC25944CKqBFc = interfaceC163667kp.BFc();
                    AbstractC93754aD.A1N(c1519078v2, enumC25944CKqBFc, 1);
                    QuickPerformanceLogger quickPerformanceLoggerA00 = MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl);
                    int iHashCode = c1519078v2.A07.hashCode();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("step_");
                    sbA0k.append(C24750yX.A04(enumC25944CKqBFc.value));
                    sbA0k.append('_');
                    sbA0k.append(c1519078v2.A00);
                    quickPerformanceLoggerA00.markerPoint(935401723, iHashCode, AnonymousClass001.A0e("_start", sbA0k));
                    c29000Dkq.A01 = c105304x12;
                    c29000Dkq.A02 = c1519078v2;
                    c29000Dkq.A03 = c47765Mnp;
                    c29000Dkq.A04 = it;
                    c29000Dkq.A05 = interfaceC163667kp;
                    c29000Dkq.A00 = 2;
                    objA00 = interfaceC163667kp.ASf(objA00, c29000Dkq);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    ((MutationEngineLoggerImpl) C273418w.A0D(c105304x12.A00)).A04(c1519078v2, interfaceC163667kp.BFc());
                    if (it.hasNext()) {
                        c29000Dkq.A01 = c1519078v2;
                        c29000Dkq.A02 = null;
                        c29000Dkq.A03 = null;
                        c29000Dkq.A04 = null;
                        c29000Dkq.A05 = null;
                        c29000Dkq.A00 = 3;
                        C5I4 c5i42 = c47765Mnp.A00;
                        C47R c47rA022 = AbstractC53813Qbn.A02(AbstractC23840wB.A00(MsgrQuicksnapCreationInfo.class), C5I7.A00);
                        C24750yX.A0K(c47rA022, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                        objA00 = c5i42.A01(objA00, c47rA022);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        return C1519078v.A00(c1519078v2, null, (String) objA00, 0, 1015);
                    }
                }
            } catch (Exception e) {
                ((MutationEngineLoggerImpl) C273418w.A0D(c105304x12.A00)).A04(c1519078v2, interfaceC163667kp.BFc());
                throw e;
            }
        }
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C24750yX.A0G(fbUserSessionA0K, 1);
        QuicksnapUploadMutationEngineStepExecutor quicksnapUploadMutationEngineStepExecutor = new QuicksnapUploadMutationEngineStepExecutor();
        quicksnapUploadMutationEngineStepExecutor.A00 = fbUserSessionA0K;
        quicksnapUploadMutationEngineStepExecutor.A01 = EnumC25944CKq.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QuicksnapGraphQLMutationEngineStepExecutor quicksnapGraphQLMutationEngineStepExecutor = new QuicksnapGraphQLMutationEngineStepExecutor();
        quicksnapGraphQLMutationEngineStepExecutor.A00 = fbUserSessionA0K;
        quicksnapGraphQLMutationEngineStepExecutor.A02 = EnumC25944CKq.A02;
        quicksnapGraphQLMutationEngineStepExecutor.A01 = AbstractC29061Hl.A02(fbUserSessionA0K, 82733);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        it = AbstractC16250gj.A1H(quicksnapUploadMutationEngineStepExecutor, quicksnapGraphQLMutationEngineStepExecutor).iterator();
        if (it.hasNext()) {
        }
    }
}
