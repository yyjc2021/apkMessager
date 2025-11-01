package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1pA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40171pA {
    public final FbUserSession A00;
    public final C4FL A01;
    public final C40151p8 A02;
    public final C34851ep A03;
    public final C34551e9 A04;
    public final List A05;
    public final Context A06;
    public final C40161p9 A07;

    public C40171pA(Context context, FbUserSession fbUserSession, final C40161p9 c40161p9, C40151p8 c40151p8, C34851ep c34851ep, C34551e9 c34551e9) {
        C24750yX.A0G(c40151p8, 2);
        C24750yX.A0G(fbUserSession, 6);
        this.A03 = c34851ep;
        this.A02 = c40151p8;
        this.A07 = c40161p9;
        this.A04 = c34551e9;
        this.A06 = context;
        this.A00 = fbUserSession;
        this.A05 = AbstractC061004r.A0D(c34551e9.A02());
        this.A01 = new C4FL(c40161p9) { // from class: X.1pB
            public final WeakReference A00;

            {
                this.A00 = new WeakReference(c40161p9);
            }

            @Override // p000X.C4FL
            public void Br1() {
                C40161p9 c40161p92 = (C40161p9) this.A00.get();
                if (c40161p92 != null) {
                    C33891cx c33891cx = c40161p92.A00;
                    if (c33891cx.A0B != null) {
                        C33891cx.A0F(c33891cx);
                        C33891cx.A0H(c33891cx, 0);
                    }
                }
            }
        };
    }

    @NeverInline
    public static C4C0 A00(C40171pA c40171pA, Iterator it) {
        EnumC34711eb enumC34711eb = (EnumC34711eb) it.next();
        if (c40171pA.A05.contains(enumC34711eb.tabFinderKey)) {
            return c40171pA.A04.A00(enumC34711eb.tabFinderKey);
        }
        c40171pA.A02.A00(enumC34711eb);
        C4C0 c4c0 = AnonymousClass200.A00;
        C24750yX.A0D(c4c0);
        return c4c0;
    }
}
