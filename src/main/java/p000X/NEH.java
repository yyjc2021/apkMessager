package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class NEH {
    public static final C48611NCf A00(String str, Object... objArr) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, Arrays.copyOf(objArr, objArr.length));
        C24750yX.A0F(strLocaleSafe);
        return new C48611NCf("ProtocolError", strLocaleSafe);
    }

    public final C48611NCf A01(Class cls, Object obj, String str) {
        Object[] objArr;
        String str2;
        C24750yX.A0G(cls, 1);
        if (obj == null) {
            objArr = new Object[]{str};
            str2 = "Expected non-null '%s' extra, actual value was null.";
        } else {
            objArr = new Object[]{str, cls.getSimpleName(), AnonymousClass001.A0X(obj)};
            str2 = "Expected '%s' extra to be type '%s', actual value was type '%s'.";
        }
        return A00(str2, objArr);
    }
}
