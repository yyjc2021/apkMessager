package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25087BqG extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public C29X A03;
    public InterfaceC77103i2 A04;
    public Emoji A05;
    public Integer A06;
    public Function0 A07;
    public boolean A08;

    public static final boolean A05(FbUserSession fbUserSession, C57162hE c57162hE, InterfaceC881248q interfaceC881248q, InterfaceC77103i2 interfaceC77103i2, Emoji emoji, C25087BqG c25087BqG, Integer num, Function0 function0, int i, boolean z) {
        C89744Gn c89744Gn = c25087BqG.A02;
        List listAlf = interfaceC77103i2.Alf(emoji);
        C24750yX.A0G(fbUserSession, 1);
        C9M3 c9m3 = new C9M3();
        c9m3.A01 = fbUserSession;
        c9m3.A03 = interfaceC77103i2;
        c9m3.A05 = listAlf;
        c9m3.A06 = z;
        c9m3.A00 = i;
        c9m3.A04 = num;
        c9m3.A02 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c9m3, c41681s6AgU);
        anonymousClass209A01.A01(false);
        ComponentTree componentTreeA00 = anonymousClass209A01.A00();
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(AbstractC480329m.A00(interfaceC881248q));
        lithoViewA0N.A12(componentTreeA00);
        I04 i04 = new I04(AbstractC480329m.A00(interfaceC881248q));
        i04.A0B(lithoViewA0N);
        i04.A0G(C0RG.A00);
        i04.A03 = -1;
        C3K9.A00(c41681s6AgU, c57162hE, new DJD(i04));
        if (function0 != null) {
            function0.invoke();
        }
        return true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29584Dv1.A00, AbstractC22355AkG.A1b(c479229a));
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        Emoji emoji = this.A05;
        String strA00 = emoji.A00();
        Drawable drawableAlb = ((C2IP) this.A04).Alb(emoji, AbstractC143086mX.A01);
        Integer num = this.A06;
        C29Y c29y = C29X.A02;
        C9N5 c9n5 = new C9N5(drawableAlb, C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A1G, new C22393Akt(9, c479229a, this), 2)), C0RG.A03, new C22394Aku(17, c57162hE, this, c479229a), 2).A00(this.A03), num, strA00);
        if (c57162hE != null) {
            AbstractC138016dJ.A00(c9n5, c57162hE);
        }
        return AbstractC22352AkD.A0V(c9n5, null, c03rArrA1R);
    }
}
