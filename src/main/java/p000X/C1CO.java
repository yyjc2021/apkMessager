package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.1CO */
/* loaded from: classes2.dex */
public abstract class C1CO {
    @Deprecated(message = "This method is deprecated. Use the FbUserSession based one.", replaceWith = @ReplaceWith(expression = "actingAccount(fbUserSession)", imports = {}))
    public static final C273418w A00() {
        return C273518x.A00(131089);
    }

    @Deprecated(message = "This method is deprecated. Use the FbUserSession based one.", replaceWith = @ReplaceWith(expression = "user(fbUserSession)", imports = {}))
    public static final C273418w A01() {
        return C273518x.A00(131091);
    }

    public static final C4A5 A02() {
        return A03();
    }

    @Deprecated(message = "This method is deprecated. Use the FbUserSession based one.", replaceWith = @ReplaceWith(expression = "actingAccount(fbUserSession)", imports = {}))
    public static final C4A5 A03() {
        return (C4A5) C272118f.A01(131089);
    }

    @NeverInline
    public static C4A5 A04(C0M4 c0m4) {
        c0m4.get();
        return A03();
    }

    public static C4A5 A05(Object obj) {
        C24750yX.A0G(obj, 0);
        return A03();
    }

    public static final C1Ed A06() {
        return (C1Ed) C272118f.A01(131090);
    }

    public static final InterfaceC90164Io A07() {
        return A08();
    }

    @Deprecated(message = "This method is deprecated. Use the FbUserSession based one.", replaceWith = @ReplaceWith(expression = "user(fbUserSession)", imports = {}))
    public static final InterfaceC90164Io A08() {
        return (InterfaceC90164Io) C272118f.A01(131091);
    }

    @NeverInline
    public static InterfaceC90164Io A09(C0M4 c0m4) {
        c0m4.get();
        return A08();
    }

    public static InterfaceC90164Io A0A(Object obj) {
        C24750yX.A0G(obj, 0);
        return A08();
    }

    public static InterfaceC90164Io A0B(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return A08();
    }

    @NeverInline
    public static boolean A0C(long j) {
        return ((MobileConfigUnsafeContext) A08()).Ac4(j);
    }
}
