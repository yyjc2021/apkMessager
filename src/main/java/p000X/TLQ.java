package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv1datahandler.ReactionsReactorsV1DataHandlerImplementation;
import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv2datahandler.ReactionsReactorsV2DataHandlerImplementation;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ArrayListMultimap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TLQ {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public ThreadKey A03;
    public ThreadCustomization A04;
    public ThreadSummary A05;
    public C1YE A06;
    public C58397TCz A07;
    public InterfaceC60072U6i A08;
    public ReactionsReactorsV1DataHandlerImplementation A09;
    public ReactionsReactorsV2DataHandlerImplementation A0A;
    public Capabilities A0B;
    public C4LH A0C;
    public String A0D;
    public boolean A0E;
    public Object A0F;
    public Object A0G;

    /* JADX WARN: Removed duplicated region for block: B:66:0x0068 A[Catch: Exception -> 0x00a9, all -> 0x00af, TryCatch #0 {Exception -> 0x00a9, blocks: (B:47:0x0016, B:49:0x001a, B:51:0x0020, B:57:0x0038, B:61:0x0057, B:62:0x005f, B:67:0x006b, B:68:0x00a6, B:66:0x0068, B:52:0x0025, B:54:0x002d, B:55:0x0032), top: B:80:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(TLQ tlq) {
        boolean zBooleanValue;
        Object obj;
        Boolean boolValueOf;
        Boolean boolBZU;
        if (tlq.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlq.A06;
            String strA00 = AbstractC165597oP.A00(35);
            c1ye.A02("messaging.reactions.reactions.reactionsreactorsv1datahandler.ReactionsReactorsV1DataHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = tlq.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = tlq.A01;
                        ThreadKey threadKey = tlq.A03;
                        ThreadSummary threadSummary = tlq.A05;
                        Capabilities capabilities = tlq.A0B;
                        int iA0A = AbstractC165627oS.A0A(fbUserSession, capabilities, 0);
                        boolean zA00 = capabilities.A00(18);
                        C272118f.A01(67853);
                        EnumC52332Tp enumC52332Tp = null;
                        if (threadSummary != null) {
                            boolValueOf = Boolean.valueOf(threadSummary.A2W);
                            enumC52332Tp = threadSummary.A0U;
                        } else {
                            boolValueOf = null;
                        }
                        boolean zA002 = C113245Sz.A00(enumC52332Tp, threadKey, capabilities, boolValueOf);
                        if (!zA00 || zA002) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = tlq.A00;
                            C58397TCz c58397TCz = tlq.A07;
                            ThreadCustomization threadCustomization = tlq.A04;
                            String str = tlq.A0D;
                            boolean z = tlq.A0E;
                            C24750yX.A0G(context, 1);
                            C24750yX.A0G(c58397TCz, iA0A);
                            C24750yX.A0G(str, 5);
                            ReactionsReactorsV1DataHandlerImplementation reactionsReactorsV1DataHandlerImplementation = new ReactionsReactorsV1DataHandlerImplementation();
                            reactionsReactorsV1DataHandlerImplementation.A00 = context;
                            reactionsReactorsV1DataHandlerImplementation.A03 = threadSummary;
                            reactionsReactorsV1DataHandlerImplementation.A04 = c58397TCz;
                            reactionsReactorsV1DataHandlerImplementation.A02 = threadCustomization;
                            reactionsReactorsV1DataHandlerImplementation.A07 = str;
                            reactionsReactorsV1DataHandlerImplementation.A08 = z;
                            reactionsReactorsV1DataHandlerImplementation.A01 = fbUserSession;
                            reactionsReactorsV1DataHandlerImplementation.A05 = C18N.A0c();
                            reactionsReactorsV1DataHandlerImplementation.A06 = new ArrayListMultimap();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tlq.A09 = reactionsReactorsV1DataHandlerImplementation;
                            obj = C1Y5.A02;
                        }
                        tlq.A0F = obj;
                    }
                } catch (Exception e) {
                    tlq.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tlq.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:42:0x0016, B:44:0x001a, B:46:0x0020, B:52:0x0038, B:54:0x0051, B:56:0x006e, B:58:0x0075, B:57:0x0073, B:47:0x0025, B:49:0x002d, B:50:0x0032), top: B:70:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(TLQ tlq) {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (tlq.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tlq.A06;
            String strA00 = AbstractC165597oP.A00(35);
            c1ye.A02("messaging.reactions.reactions.reactionsreactorsv2datahandler.ReactionsReactorsV2DataHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = tlq.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = tlq.A01;
                        ThreadSummary threadSummary = tlq.A05;
                        Capabilities capabilities = tlq.A0B;
                        C24750yX.A0G(capabilities, 2);
                        if (C177538Vm.A00((C177538Vm) C272118f.A01(67835), threadSummary, capabilities)) {
                            C58397TCz c58397TCz = tlq.A07;
                            String str = tlq.A0D;
                            AbstractC93764aE.A0k(1, fbUserSession, c58397TCz, str);
                            ReactionsReactorsV2DataHandlerImplementation reactionsReactorsV2DataHandlerImplementation = new ReactionsReactorsV2DataHandlerImplementation();
                            reactionsReactorsV2DataHandlerImplementation.A00 = fbUserSession;
                            reactionsReactorsV2DataHandlerImplementation.A01 = threadSummary;
                            reactionsReactorsV2DataHandlerImplementation.A02 = c58397TCz;
                            reactionsReactorsV2DataHandlerImplementation.A04 = str;
                            reactionsReactorsV2DataHandlerImplementation.A03 = C18N.A0c();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tlq.A0A = reactionsReactorsV2DataHandlerImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tlq.A0G = obj;
                    }
                } catch (Exception e) {
                    tlq.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tlq.A0G != C1Y5.A03;
    }
}
