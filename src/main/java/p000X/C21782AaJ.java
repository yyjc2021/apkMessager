package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.AaJ, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21782AaJ extends C0RQ implements Function1 {
    public static final C21782AaJ A00 = new C21782AaJ();

    public C21782AaJ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C1925195w c1925195w = (C1925195w) obj;
        C24750yX.A0G(c1925195w, 0);
        int i = c1925195w.A00 + 1;
        EnumC177648We enumC177648We = c1925195w.A01;
        String str = c1925195w.A02;
        C18P.A1I(enumC177648We, str);
        return new C1925195w(enumC177648We, str, i);
    }
}
