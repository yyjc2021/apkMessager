package p000X;

import android.view.animation.DecelerateInterpolator;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILn */
/* loaded from: classes8.dex */
public final class C38442ILn extends C1H4 {
    public C29X A00;
    public C39508IqB A01;
    public Function1 A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C38527IOu c38527IOu;
        C39505Iq8 c39505Iq8;
        ImagineSuggestion imagineSuggestion;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43606KiC.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43605KiB.A00);
        InterfaceC44182KsQ interfaceC44182KsQ = this.A01.A00;
        List list = (List) C2J4.A00(c479229a, C43764Kkm.A00(c479229a, interfaceC44182KsQ, this, 15), new Object[]{interfaceC44182KsQ});
        boolean z = interfaceC44182KsQ instanceof KO0;
        boolean z2 = !z;
        int size = list.size();
        String strA0V = AbstractC10760Rg.A0V("suggestion_transition_key", AbstractC165627oS.A08(c2jgA00));
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(AbstractC51872Rq.A04, strA0V, size > 0 ? AbstractC10760Rg.A0V("suggestion_transition_key", (AbstractC165627oS.A08(c2jgA00) + 1) % size) : null);
        AbstractC22352AkD.A1L(c51932RwA01);
        AbstractC22358AkJ.A1J(c51932RwA01);
        AbstractC22358AkJ.A14(new DecelerateInterpolator(), c479229a, c51932RwA01, 750);
        C2JI.A00(c479229a, new C29117DnQ(c2jgA00, list, c1075453gA00, size, 0, z2), AnonymousClass001.A1a(Boolean.valueOf(z2), size));
        C29X c29x = this.A00;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0f = AbstractC22355AkG.A0f(num, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0f);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(c29xA0d, num2, 1.0f, 1), num2, C43990Kol.A01(c1075453gA00, 18));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        if (!z) {
            if (iA08 >= 0 && iA08 <= size - 1 && (c39505Iq8 = (C39505Iq8) list.get(iA08)) != null && (imagineSuggestion = c39505Iq8.A01) != null) {
                C29X c29xA0X = AbstractC165627oS.A0X(c2h4A0V.A00, null, EnumC51922Rv.LOCAL, strA0V);
                int i = ((JWN) c39505Iq8).A00;
                Function1 function1 = this.A02;
                C24750yX.A0G(function1, 3);
                IMP imp = new IMP();
                imp.A02 = imagineSuggestion;
                imp.A00 = i;
                imp.A03 = function1;
                imp.A01 = c29xA0X;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38527IOu = imp;
            }
            return C2H5.A0B(c41681s6, c2h4A0V, c29xA0Y);
        }
        c38527IOu = new C38527IOu(C61672qw.A00(C61672qw.A00(null, num, 40.0f, 0), C0RG.A0Y, 1.0f, 1), KP9.A00, interfaceC44182KsQ instanceof C42854KNz);
        c2h4A0V.A00(c38527IOu);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0Y);
    }
}
