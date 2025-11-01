package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.20B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20B {
    public final Map A00 = new HashMap();

    @NeverInline
    public final boolean A00(String str, String str2) {
        Number number = (Number) this.A00.get(AbstractC10760Rg.A0b(str, str2, '-'));
        return number != null && number.intValue() == 1;
    }
}
