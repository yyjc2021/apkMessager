package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bh6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24519Bh6 extends C1H4 {
    public FbUserSession A00;
    public IFB A01;
    public C23889BPq A02;
    public MigColorScheme A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Integer num = C0RG.A00;
        C4EY c4eyA00 = C41051qp.A00(num);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(0);
        C23889BPq c23889BPq = this.A02;
        c62oA0T.setCornerRadius(AbstractC22358AkJ.A01(c479229a, c23889BPq.A03));
        c62oA0T.setColor(c23889BPq.A01);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, num, c62oA0T, 2), C0RG.A0C, 0, c23889BPq.A04);
        long j = c23889BPq.A05;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0Y(c29xA00, AbstractC22353AkE.A0n(0, j), 0, j), C0RG.A08, "add_yours_button", 2);
        Integer num2 = C0RG.A01;
        C29X c29xA012 = C61692qy.A01(c29xA01, num2, "android.widget.Button", 0);
        IFB ifb = this.A01;
        if (!ifb.A07 && !ifb.A08) {
            c29xA012 = AbstractC22360AkL.A0W(c29xA012, this.A04, 2);
        }
        C29X c29xA002 = C61672qw.A00(c29xA012, num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (c23889BPq.A0F) {
            C51542Pz c51542PzA05 = C51532Py.A05(c2h4A0V.A00);
            c51542PzA05.A2Q(c4eyA00.AGq(EnumC41031qn.A0B).A01);
            c51542PzA05.A2P(0.5f);
            c51542PzA05.A2R(0);
            c2h4A0V.A00(c51542PzA05.A2N());
        }
        C28u c28u = C28u.CENTER;
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num, c28u, 1), num2, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA003 = C61682qx.A00(null, C0RG.A02, 0, AbstractC165617oR.A03());
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1c;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_16;
        boolean z = ifb.A08;
        AbstractC22363AkO.A0w(c45761zkA0O.A0B(enumC34131dQ, enumC45771zl, z ? c4eyA00.AGq(EnumC41031qn.A1s).A01 : c4eyA00.AGq(EnumC41031qn.A2O).A01), c2h4A0V2.A00, c2h4A0V2, c29xA003, 0);
        C29T c29t = c23889BPq.A0E;
        C29V c29v = z ? C29V.A05 : C29V.A07;
        MigColorScheme migColorScheme = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132024252);
        AbstractC22358AkJ.A1D(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(null, num, c28u, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0M);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA002);
    }
}
