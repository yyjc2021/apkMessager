package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104894vt {
    public final C02R A00;

    @NeverInline
    public C104894vt() {
        Object objA05 = AbstractC272018e.A05(131143);
        if (objA05 != null) {
            this.A00 = (C02R) objA05;
        } else {
            C0CO.A02(objA05);
            throw C0RU.createAndThrow();
        }
    }

    public static String A00(String str) {
        C104904vu c104904vu = C104904vu.A01;
        if (c104904vu == null) {
            c104904vu = new C104904vu();
            c104904vu.A00 = (C104894vt) C272118f.A01(49204);
            C104904vu.A01 = c104904vu;
        }
        return c104904vu.A00.A01(str);
    }

    public String A01(String str) {
        return StringFormatUtil.formatStrLocaleSafe("com.facebook.intent.action.%s.%s", this.A00.name().toLowerCase(), str);
    }
}
