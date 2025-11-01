package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.016 */
/* loaded from: classes.dex */
public abstract class AnonymousClass016 {
    public static final C0K4 A00(Integer num, Function0 function0) {
        Object c03b;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(function0, 1);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            c03b = new C03b(function0);
        } else if (iIntValue != 1) {
            AnonymousClass017 anonymousClass017 = new AnonymousClass017();
            anonymousClass017.initializer = function0;
            anonymousClass017._value = AnonymousClass018.A00;
            c03b = anonymousClass017;
        } else {
            c03b = new C03U(function0);
        }
        return (C0K4) c03b;
    }

    public static final C03b A01(Function0 function0) {
        C24750yX.A0G(function0, 0);
        return new C03b(function0);
    }
}
