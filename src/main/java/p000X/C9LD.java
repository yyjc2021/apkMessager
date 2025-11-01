package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;

/* renamed from: X.9LD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LD extends C1H4 {
    public Drawable A00;
    public C29X A01;
    public MigColorScheme A02;
    public Function2 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA01 = C272118f.A01(65750);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AXX.A00);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C79083lw c79083lwA05 = C79073lv.A05(c2h4A0V.A00);
        c79083lwA05.A2T(this.A02);
        AbstractC165617oR.A1O(c79083lwA05, C0RG.A0N);
        c79083lwA05.A2S(this.A00);
        boolean z = this.A04;
        c79083lwA05.A2Q(z ? 2132023268 : 2132019060);
        AbstractC165617oR.A1L(c79083lwA05, new C29979E3u(13, c1075453gA00, objA01, this, c2h4A0V));
        c79083lwA05.A29(z ? "good_feedback_button" : "bad_feedback_button");
        c79083lwA05.A2A(z ? "good_feedback_button" : "bad_feedback_button");
        return AbstractC165617oR.A0J(c79083lwA05.A2O(), c41681s6, c2h4A0V, c29x);
    }
}
