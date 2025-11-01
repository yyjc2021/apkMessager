package p000X;

import android.text.TextUtils;
import java.util.Set;

/* renamed from: X.Mbb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47057Mbb {
    public static final String A00(Set set) {
        if (set == null) {
            return "";
        }
        Set setA0w = AbstractC12100Xa.A0w(AbstractC12100Xa.A0l(AbstractC12100Xa.A0m(set)));
        setA0w.removeAll(AbstractC12100Xa.A0x(Mb7.A00()));
        String strJoin = TextUtils.join(", ", setA0w);
        C24750yX.A0C(strJoin);
        return strJoin;
    }
}
