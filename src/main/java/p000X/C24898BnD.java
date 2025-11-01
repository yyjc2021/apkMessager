package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BnD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24898BnD extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("CustomThemeLoadingComponent");
    public MediaResource A00;
    public Function0 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53F c53f = (C53F) C2J4.A00(c479229a, C29375Drc.A00, AbstractC22352AkD.A1b(c479229a));
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
        c53eA0L.A2P(this.A00.A0G);
        c53eA0L.A2R(c53f);
        c53eA0L.A2O(r2.A04 / r2.A00);
        AbstractC22358AkJ.A1C(AbstractC22355AkG.A0G(c53eA0L, A02), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        c2h4A0V.A00(new C25262BtI());
        return AbstractC165607oQ.A0Y(new C24946Bnz(null, this.A01, null), c41681s6, c2h4A0V, c29xA00);
    }
}
