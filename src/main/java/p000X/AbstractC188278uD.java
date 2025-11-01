package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.8uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC188278uD {
    public static final List A00 = AbstractC16250gj.A1H(800829024905794L, 326665692871155L);

    @NeverInline
    public static final boolean A00(String str) {
        C24750yX.A0G(str, 0);
        Long lA0g = AbstractC18180ln.A0g(str);
        return lA0g != null ? A00.contains(lA0g) : str.equals("generated_sticker_pack");
    }
}
