package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0nH */
/* loaded from: classes.dex */
public final class C18960nH {
    public static volatile InterfaceC17310kC A01 = C18980nJ.A01;
    public static final List A00 = AnonymousClass001.A0t();

    static {
        A01.D1O(5);
        AbstractC17300kB.A00 = A01;
    }

    public static synchronized void A00(int i) {
        A01.D1O(i);
        Iterator it = A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC18970nI) it.next()).CDF(i);
        }
    }

    public static void A01(int i, String str, String str2) {
        if (A01.BYv(i)) {
            A01.Bep(i, str, str2);
        }
    }

    @NeverInline
    public static void A03(Class cls, String str) {
        if (A01.BYv(5)) {
            A01.mo4w(cls.getSimpleName(), str);
        }
    }

    @NeverInline
    public static void A06(Class cls, String str, Throwable th) {
        if (A01.BYv(5)) {
            A01.mo5w(cls.getSimpleName(), str, th);
        }
    }

    @NeverInline
    public static void A09(Class cls, String str, Throwable th, Object... objArr) {
        if (A01.BYv(5)) {
            A0I(cls.getSimpleName(), StringFormatUtil.formatStrLocaleSafe(str, objArr), th);
        }
    }

    public static void A0C(Class cls, String str, Object... objArr) {
        if (A01.BYv(5)) {
            A0F(cls.getSimpleName(), StringFormatUtil.formatStrLocaleSafe(str, objArr));
        }
    }

    public static void A0E(String str, String str2) {
        if (A01.BYv(6)) {
            A01.mo1e(str, str2);
        }
    }

    public static void A0F(String str, String str2) {
        if (A01.BYv(5)) {
            A01.mo4w(str, str2);
        }
    }

    public static void A0I(String str, String str2, Throwable th) {
        if (A01.BYv(5)) {
            InterfaceC17310kC interfaceC17310kC = A01;
            if (th == null) {
                interfaceC17310kC.mo4w(str, str2);
            } else {
                interfaceC17310kC.mo5w(str, str2, th);
            }
        }
    }

    @NeverInline
    public static void A0L(String str, String str2, Throwable th, Object... objArr) {
        if (A01.BYv(5)) {
            A0I(str, StringFormatUtil.formatStrLocaleSafe(str2, objArr), th);
        }
    }

    public static void A0N(String str, String str2, Object... objArr) {
        if (A01.BYv(6)) {
            A0E(str, StringFormatUtil.formatStrLocaleSafe(str2, objArr));
        }
    }

    public static void A0O(String str, String str2, Object... objArr) {
        if (A01.BYv(5)) {
            A0F(str, StringFormatUtil.formatStrLocaleSafe(str2, objArr));
        }
    }

    @NeverInline
    public static void A0R(String str, Throwable th, String str2) {
        if (A01.BYv(5)) {
            A01.mo5w(str, str2, th);
        }
    }

    public static boolean A0T() {
        return A01.BYv(6);
    }

    @NeverInline
    public static void A02(Class cls, String str) {
        if (A0T()) {
            A01.mo1e(cls.getSimpleName(), str);
        }
    }

    @NeverInline
    public static void A04(Class cls, String str) {
        if (A0T()) {
            A01.DMl(cls.getSimpleName(), str);
        }
    }

    @NeverInline
    public static void A05(Class cls, String str, Throwable th) {
        if (A0T()) {
            A01.mo2e(cls.getSimpleName(), str, th);
        }
    }

    @NeverInline
    public static void A07(Class cls, String str, Throwable th) {
        if (A0T()) {
            A01.DMm(cls.getSimpleName(), str, th);
        }
    }

    @NeverInline
    public static void A08(Class cls, String str, Throwable th, Object... objArr) {
        if (A0T()) {
            A0H(cls.getSimpleName(), StringFormatUtil.formatStrLocaleSafe(str, objArr), th);
        }
    }

    public static void A0A(Class cls, String str, Throwable th, Object... objArr) {
        if (A0T()) {
            A0J(cls.getSimpleName(), StringFormatUtil.formatStrLocaleSafe(str, objArr), th);
        }
    }

    @NeverInline
    public static void A0B(Class cls, String str, Object... objArr) {
        if (A0T()) {
            A0E(cls.getSimpleName(), StringFormatUtil.formatStrLocaleSafe(str, objArr));
        }
    }

    @NeverInline
    public static void A0D(Class cls, String str, Object... objArr) {
        if (A0T()) {
            A0G(cls.getSimpleName(), StringFormatUtil.formatStrLocaleSafe(str, objArr));
        }
    }

    public static void A0G(String str, String str2) {
        if (A0T()) {
            A01.DMl(str, str2);
        }
    }

    public static void A0H(String str, String str2, Throwable th) {
        if (A0T()) {
            A01.mo2e(str, str2, th);
        }
    }

    @NeverInline
    public static void A0J(String str, String str2, Throwable th) {
        if (A0T()) {
            A01.DMm(str, str2, th);
        }
    }

    @NeverInline
    public static void A0K(String str, String str2, Throwable th, Object... objArr) {
        if (A0T()) {
            A0H(str, StringFormatUtil.formatStrLocaleSafe(str2, objArr), th);
        }
    }

    @NeverInline
    public static void A0M(String str, String str2, Throwable th, Object... objArr) {
        if (A0T()) {
            A0J(str, StringFormatUtil.formatStrLocaleSafe(str2, objArr), th);
        }
    }

    @NeverInline
    public static void A0P(String str, String str2, Object... objArr) {
        if (A0T()) {
            A0G(str, StringFormatUtil.formatStrLocaleSafe(str2, objArr));
        }
    }

    @NeverInline
    public static void A0Q(String str, Throwable th, String str2) {
        if (A0T()) {
            A01.mo2e(str, str2, th);
        }
    }

    @NeverInline
    public static void A0S(String str, Throwable th, String str2) {
        if (A0T()) {
            A01.DMm(str, str2, th);
        }
    }
}
