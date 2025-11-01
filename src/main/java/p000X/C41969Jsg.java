package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jsg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41969Jsg {
    public Context A00;
    public InterfaceC88454Ae A01;
    public AnonymousClass473 A02;
    public KP3 A03;
    public String A04;
    public Function0 A05;
    public Function1 A06;
    public Function1 A07;
    public C0WF A08;

    public static Fragment A00(AbstractC41978Jt9 abstractC41978Jt9) {
        return A01(abstractC41978Jt9.A09()).A00.A01();
    }

    public static final KP3 A01(C41969Jsg c41969Jsg) {
        KP3 kp3 = c41969Jsg.A03;
        if (kp3 == null || kp3.A00 == null) {
            throw AnonymousClass001.A0P("Bottom sheet container is null. Please call show() first");
        }
        return kp3;
    }

    public static boolean A02(AbstractC41978Jt9 abstractC41978Jt9) {
        return C24750yX.areEqual(abstractC41978Jt9.A09().A05(), "MetaAINuxScreen");
    }

    public static boolean A03(AbstractC41978Jt9 abstractC41978Jt9) {
        KP3 kp3 = abstractC41978Jt9.A09().A03;
        return (kp3 == null || kp3.A00 == null) ? false : true;
    }

    public final Fragment A04() {
        Fragment fragment = A01(this).A00.A00;
        if (fragment != null) {
            return fragment;
        }
        throw AnonymousClass001.A0P("Not attached to a fragment!");
    }

    public final String A05() {
        C40323J9s c40323J9s;
        KP3 kp3 = this.A03;
        if (kp3 == null || (c40323J9s = (C40323J9s) kp3.A03.A0S()) == null) {
            return null;
        }
        return c40323J9s.A02;
    }
}
