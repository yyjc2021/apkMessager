package p000X;

import java.util.Map;

/* renamed from: X.2Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53002Ya {
    public static final C52292Tj A00(C52292Tj c52292Tj, C52292Tj c52292Tj2, C2CD c2cd, Map map) {
        String str;
        C24750yX.A0G(c2cd, 0);
        EnumC49252Fb enumC49252Fb = c2cd.A0D;
        if (enumC49252Fb == EnumC49252Fb.SMALL) {
            return c52292Tj;
        }
        if (enumC49252Fb == EnumC49252Fb.DEFAULT) {
            return c52292Tj2;
        }
        if (enumC49252Fb != EnumC49252Fb.DYNAMIC || map == null || (str = c2cd.A0J) == null) {
            return null;
        }
        return (C52292Tj) map.get(str);
    }
}
