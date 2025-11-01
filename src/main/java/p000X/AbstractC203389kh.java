package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203389kh {
    @NeverInline
    public static final EnumC179148bW A00(EnumC179148bW enumC179148bW, String str) {
        for (EnumC179148bW enumC179148bW2 : EnumC179148bW.values()) {
            String strName = enumC179148bW2.name();
            if (strName != null && strName.equalsIgnoreCase(str)) {
                return enumC179148bW2;
            }
        }
        return enumC179148bW;
    }
}
