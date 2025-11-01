package p000X;

import android.net.Uri;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5u9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC124795u9 {
    public static final boolean A00(C124785u8 c124785u8, C121225nQ c121225nQ, Integer num, long j, long j2) {
        C24750yX.A0G(num, 0);
        if (j2 != 0) {
            int iIntValue = num.intValue();
            Integer num2 = iIntValue != 0 ? C0RG.A01 : C0RG.A00;
            C24750yX.A0G(num2, 0);
            int iIntValue2 = num2.intValue();
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c121225nQ.A02.A00.get();
            C4JC c4jcA06 = (iIntValue2 != 0 ? AbstractC121185nL.A05 : AbstractC121185nL.A04).A06(Uri.encode(c121225nQ.A03));
            C24750yX.A0C(c4jcA06);
            long jAxM = fbSharedPreferences.AxM((C28051Cd) c4jcA06, 0L);
            long j3 = j2 + jAxM;
            if (c124785u8 != null) {
                Long lValueOf = Long.valueOf(jAxM);
                if (iIntValue != 0) {
                    c124785u8.A02 = lValueOf;
                    c124785u8.A03 = Long.valueOf(j3);
                } else {
                    c124785u8.A01 = lValueOf;
                    c124785u8.A00 = Long.valueOf(j3);
                }
            }
            if (j < j3) {
                return false;
            }
        }
        return true;
    }
}
