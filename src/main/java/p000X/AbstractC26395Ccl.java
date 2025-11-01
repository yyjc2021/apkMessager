package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ccl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26395Ccl {
    public static final C23223AzH A00(UserFlowLogger userFlowLogger, int i) {
        C43332KdZ c43332KdZ = new C43332KdZ(userFlowLogger, (InterfaceC09350Kg) null, i);
        C23223AzH c23223AzH = new C23223AzH();
        c23223AzH.A00 = c43332KdZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23223AzH;
    }
}
