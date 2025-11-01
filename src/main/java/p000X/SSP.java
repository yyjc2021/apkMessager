package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class SSP extends C3Jf {
    @Override // p000X.C3Jf
    public /* bridge */ /* synthetic */ Object A01(Object obj) {
        String str = (String) obj;
        String strLocaleSafe = (String) T9P.A02.get(str);
        if (strLocaleSafe == null) {
            strLocaleSafe = ".*";
        } else {
            String str2 = (String) T9P.A01.get(str);
            if (str2 != null && str2.startsWith("CC")) {
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s%s", str2.replace("CC", str), strLocaleSafe);
            }
        }
        return Pattern.compile(strLocaleSafe);
    }
}
