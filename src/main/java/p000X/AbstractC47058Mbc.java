package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.Mbc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47058Mbc {
    public static final String A00(NG9 ng9, String str) {
        C24750yX.A0G(ng9, 1);
        if (str != null) {
            AbstractC30205ECy abstractC30205ECy = (AbstractC30205ECy) AbstractC29061Hl.A06(C95914eP.A05().A01, 99083);
            CallerContext.A0B(str);
            if (abstractC30205ECy.A01) {
                String strBGU = ((MobileConfigUnsafeContext) ng9.A0D.A00).BGU(C1DO.A0A, 1189809243546584834L);
                C24750yX.A0F(strBGU);
                if (!AbstractC18130li.A0Q(strBGU)) {
                    return strBGU;
                }
            }
        }
        return null;
    }
}
