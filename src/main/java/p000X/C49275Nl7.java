package p000X;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nl7 */
/* loaded from: classes9.dex */
public final class C49275Nl7 implements C4EC {
    public MWX A00;
    public C46864MTo A01;

    public static final C46107LqW A00(C49275Nl7 c49275Nl7, Object obj, Function2 function2) {
        C46107LqW c46107LqWA0P;
        C46107LqW c46107LqWA0H;
        Object obj2;
        Object obj3;
        C46864MTo c46864MTo = c49275Nl7.A01;
        if (!c46864MTo.A02.Ba9()) {
            return AbstractC44810L6p.A0P(obj, "Prediction is not enabled", false);
        }
        C5GU c5gu = new C5GU(c46864MTo.A03, 723648513);
        c5gu.A00();
        try {
            c5gu.A01("predictor_initialize_start");
            synchronized (c49275Nl7) {
                C46864MTo c46864MTo2 = c49275Nl7.A01;
                if (c46864MTo2.A02.Ba9()) {
                    C5GU c5gu2 = new C5GU(c46864MTo2.A03, 723648514);
                    c5gu2.A00();
                    c5gu2.A01("memory_check_start");
                    Context context = c46864MTo2.A00;
                    C24750yX.A0G(context, 0);
                    ActivityManager activityManagerA0C = AbstractC165637oT.A0C(context);
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManagerA0C.getMemoryInfo(memoryInfo);
                    long j = memoryInfo.availMem / 1048576;
                    c5gu2.A02("available_memory", j);
                    c5gu2.A02("total_memory", memoryInfo.totalMem / 1048576);
                    c5gu2.A01("memory_check_end");
                    if (j < C18N.A0B(C1CO.A08(), 36607140136558673L)) {
                        c5gu2.A04(false, "not_enough_memory");
                        c46107LqWA0H = AbstractC44810L6p.A0P(C0Es.A00, "not_enough_memory", false);
                    } else if (c49275Nl7.A00 != null) {
                        c46107LqWA0H = AbstractC44811L6q.A0I(C0Es.A00, "predictor_already_initialized");
                    } else {
                        C46107LqW c46107LqWA00 = Mf4.A00(c46864MTo2.A01, new C29978E3t(6, c5gu2, c46864MTo2));
                        if (!c46107LqWA00.A02 || (obj2 = c46107LqWA00.A00) == null) {
                            c46107LqWA0P = AbstractC44810L6p.A0P(null, c46107LqWA00.A01, false);
                        } else {
                            C46948MXp c46948MXp = (C46948MXp) obj2;
                            C24750yX.A0G(c46948MXp, 1);
                            MWX mwx = new MWX();
                            mwx.A00 = c46948MXp;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c46107LqWA0P = AbstractC44810L6p.A0P(mwx, null, true);
                        }
                        boolean z = c46107LqWA0P.A02;
                        if (z) {
                            Object obj4 = c46107LqWA0P.A00;
                            if (obj4 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c49275Nl7.A00 = (MWX) obj4;
                        }
                        c5gu2.A04(z, c46107LqWA0P.A01);
                        c46107LqWA0H = AbstractC44811L6q.A0H(c46107LqWA0P, C0Es.A00, c46107LqWA0P.A02);
                    }
                } else {
                    c46107LqWA0H = AbstractC44810L6p.A0P(C0Es.A00, "Prediction is not enabled", false);
                }
            }
            c5gu.A01("predictor_initialize_end");
            if (!c46107LqWA0H.A02 || (obj3 = c49275Nl7.A00) == null) {
                String str = c46107LqWA0H.A01;
                c5gu.A04(false, str);
                return AbstractC44810L6p.A0P(obj, str, false);
            }
            C46107LqW c46107LqW = (C46107LqW) function2.invoke(obj3, c5gu);
            c5gu.A04(c46107LqW.A02, c46107LqW.A01);
            return c46107LqW;
        } catch (Throwable th) {
            c5gu.A04(false, th.getMessage());
            return AbstractC44812L6r.A0f(obj, th);
        }
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
    }
}
