package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3kw */
/* loaded from: classes3.dex */
public abstract class AbstractC78583kw extends AbstractC878046y {
    public static final C2CI A00() {
        C2A3 c2a3 = C2A1.A00;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C4E1 c4e1 = (C4E1) C272118f.A01(32797);
        C2BC c2bc = (C2BC) C272118f.A01(32783);
        C2B6.A00 = new C2C6();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        C2C8.A0D = !mobileConfigUnsafeContext.Ac4(36310688617268478L);
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310688616875259L);
        if (!zAc4 && mobileConfigUnsafeContext.Ac4(36310688615040238L)) {
            synchronized (C2CI.class) {
                C2CI.A0G = true;
            }
        }
        C2CD.A0Q = mobileConfigUnsafeContext.Ac4(36310688612943074L);
        C2CD.A0R = mobileConfigUnsafeContext.Ac4(36310688613008611L);
        CallerContext.A07 = mobileConfigUnsafeContext.Ac4(36310688612812000L);
        mobileConfigUnsafeContext.Ac4(36310688612877537L);
        C2CF.A0E = true;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C2CG.A00 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339670313404902L);
        if (C2CI.A04()) {
            AbstractC17300kB.A07("ImagePipelineFactory", "Attempting to initialize ImagePipelineFactory but it has already been initialized, most likely via Fresco.initialize(). Fresco.initialize() should not be used in applications that also inject the ImagePipeline via DI.");
            if (!zAc4) {
                return C2CI.A00();
            }
        }
        if (mobileConfigUnsafeContext.Ac4(36310688608683219L)) {
            C2CJ.A0R.A00 = true;
        }
        mobileConfigUnsafeContext.Ac4(36310688617465087L);
        C2CW.A00 = new C2CU((C2CL) C272118f.A01(32814), (C2CO) C272118f.A01(32815));
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310688617006333L);
        synchronized (C2CI.class) {
            C2CI.A0H = zAc42;
        }
        if (mobileConfigUnsafeContext.Ac4(36310688616940796L)) {
            synchronized (C2CI.class) {
                C2CI.A0G = false;
            }
        }
        C2CI.A03(c2bc);
        if (zAc4 && mobileConfigUnsafeContext.Ac4(36310688615040238L)) {
            synchronized (C2CI.class) {
                C2CI.A0G = true;
            }
        }
        C2CI c2ciA00 = C2CI.A0F;
        if (c2ciA00 == null) {
            c2ciA00 = C2CI.A00();
        }
        if (!(c4e1 instanceof C2BB)) {
            return c2ciA00;
        }
        ((C2BB) c4e1).A00 = c2ciA00.A06();
        return c2ciA00;
    }
}
