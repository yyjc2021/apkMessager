package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.28L */
/* loaded from: classes2.dex */
public abstract class C28L {
    public static final C28M A00(CallerContext callerContext, EnumC28201Db enumC28201Db, int i, boolean z, boolean z2, boolean z3) {
        int iAxI = i;
        EnumC37101iw enumC37101iw = EnumC37101iw.A03;
        if (i <= 0) {
            iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011061401L);
        }
        return new C28M(callerContext, enumC28201Db, enumC37101iw, iAxI, z, z2, z3);
    }
}
