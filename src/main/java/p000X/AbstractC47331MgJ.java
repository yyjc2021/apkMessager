package p000X;

import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.google.common.base.Preconditions;
import java.util.regex.Pattern;

/* renamed from: X.MgJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47331MgJ {
    public static boolean A00(Country country, String str) {
        if (AbstractC29281Ij.A0A(str) || str.length() < 3) {
            return false;
        }
        Preconditions.checkNotNull(country);
        Object objBLi = T9P.A00.BLi(LocaleMember.A01(country));
        Preconditions.checkNotNull(objBLi);
        return C18O.A1V(str, (Pattern) objBLi);
    }
}
