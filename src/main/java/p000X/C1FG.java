package p000X;

import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1FG */
/* loaded from: classes2.dex */
public final class C1FG {
    public final AtomicReference A00;
    public final C1D5 A01;

    public C1FG(C1D5 c1d5) {
        C24750yX.A0G(c1d5, 1);
        this.A01 = c1d5;
        this.A00 = new AtomicReference(false);
    }

    public static final boolean A00(C1FG c1fg, Integer num, Locale locale) {
        Object obj;
        C1D5 c1d5 = c1fg.A01;
        C24750yX.A0G(num, 0);
        if (num.intValue() != 0) {
            obj = c1d5.A02.get();
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            obj = c1d5.A01.get();
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return ((Set) obj).contains(locale.toString());
    }

    public final boolean A01(Locale locale) {
        C24750yX.A0G(locale, 0);
        if (!A00(this, C0RG.A01, locale)) {
            return false;
        }
        Object obj = this.A00.get();
        if (obj != null) {
            return !((Boolean) obj).booleanValue();
        }
        throw AnonymousClass001.A0O();
    }
}
