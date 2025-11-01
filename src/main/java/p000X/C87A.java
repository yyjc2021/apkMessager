package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.zone.policy.ZonePolicy;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.87A */
/* loaded from: classes5.dex */
public final class C87A implements InterfaceC22152Agc {
    public static final C87A A06 = new C87A(null, null, false);
    public final AnonymousClass709 A00;
    public final C0K4 A01;
    public final Function1 A02;
    public final C167757t6 A03;
    public final AbstractC187958sr A04;
    public final boolean A05;

    @NeverInline
    public C87A(AbstractC187958sr abstractC187958sr, Function1 function1, boolean z) {
        this.A04 = abstractC187958sr;
        this.A05 = z;
        this.A02 = function1;
        this.A03 = new C167757t6();
        this.A01 = AnonymousClass016.A00(C0RG.A01, C87B.A00);
        this.A00 = AnonymousClass709.A0A;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        Object objA00;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C5W2 c5w2 = (C5W2) c131016Ek.A00;
        if (!c5w2.A04) {
            return null;
        }
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (c5w2.A00 != 0) {
            objA00 = C6E1.A00(AbstractC130916Dv.A00(new C188028sy(1, fbUserSessionA06, c6ba, c5w2, this), ZonePolicy.A0F), C0RG.A0H);
        } else {
            objA00 = C169337vm.A00(fbUserSessionA06, c44101wk, c6ba, null, c131016Ek.A01.A00, c5w2, (C169337vm) this.A01.getValue(), this.A04, AnonymousClass277.VERTICAL, null, null, null, null, null, null, Integer.MAX_VALUE, -16777216, true, this.A05, false, false, false, false, false, false, false);
        }
        return (C1GB) objA00;
    }

    public C87A() {
        this(null, null, false);
    }
}
