package p000X;

import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;

/* renamed from: X.Mxr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48246Mxr {
    public final Map A00;

    public C48246Mxr() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new OL8(2));
        C24750yX.A0C(mapSynchronizedMap);
        this.A00 = mapSynchronizedMap;
    }

    public final Integer A00(String str) {
        String strGroup;
        C24750yX.A0G(str, 0);
        Matcher matcher = AbstractC47621MlQ.A00.matcher(str);
        C24750yX.A0C(matcher);
        String strA0Y = (!matcher.find() || (strGroup = matcher.group(1)) == null) ? "EMPTY" : AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strGroup, "\\\\", "\\"), "AI\\u0040", "AI@");
        if (C24750yX.areEqual(strA0Y, "EMPTY")) {
            strA0Y = null;
        }
        IFJ ifj = (IFJ) this.A00.get(strA0Y);
        if (ifj != null) {
            return Integer.valueOf(ifj.A00);
        }
        return null;
    }
}
