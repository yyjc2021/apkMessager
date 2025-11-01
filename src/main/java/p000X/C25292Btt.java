package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;

/* renamed from: X.Btt */
/* loaded from: classes6.dex */
public final class C25292Btt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1086658n A01;

    public C25292Btt() {
        super("MigSmallListItemLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1086658n c1086658n = this.A01;
        C58H c58hA05 = C58G.A05(c41681s6);
        ImmutableList.Builder builder = ImmutableList.builder();
        C5CF c5cf = C5CF.A0A;
        LinkedList linkedList = new LinkedList();
        long j = c1086658n.A00;
        InterfaceC162287iU interfaceC162287iU = c1086658n.A01;
        InterfaceC162297iV interfaceC162297iV = c1086658n.A02;
        E7D e7d = c1086658n.A03;
        Context context = c41681s6.A0C;
        C53612aB c53612aB = C79793nF.A03;
        int iA01 = AbstractC22353AkE.A01();
        int iA00 = interfaceC162297iV == null ? 0 : AbstractC22353AkE.A00();
        MigColorScheme migColorScheme = c1086658n.A06;
        C53612aB c53612aB2 = C53612aB.A0C;
        C53622aC c53622aC = new C53622aC();
        c53622aC.A01(C5CJ.A00);
        c53622aC.A00 = migColorScheme.BHB();
        C79793nF c79793nF = new C79793nF(new C53612aB(c53622aC), 32);
        boolean z = c1086658n.A09;
        Integer num = c1086658n.A08;
        int i = C2IH.A04.textSizeSp;
        int iAmk = z ? num == C0RG.A01 ? migColorScheme.Amk() : migColorScheme.BCT() : migColorScheme.Ak8();
        C2I4 c2i4 = C2I4.A04;
        C5CH c5ch = new C5CH(c2i4.A00(context), i, iAmk, true, false);
        CJ8 cj8 = c1086658n.A05;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        int iAmk2 = z ? cj8 == CJ8.DESTRUCTIVE ? migColorScheme.Amk() : migColorScheme.B7S() : migColorScheme.Ak8();
        int i2 = C2IH.A07.textSizeSp;
        if (cj8 != CJ8.REGULAR && cj8 != CJ8.DESTRUCTIVE) {
            c2i4 = C2I4.A03;
        }
        C5CF c5cf2 = new C5CF(new C5CG(c2i4.A00(context), alignment, i2, iAmk2, 1, true), c5ch, c79793nF, 56, iA01, iA01, iA00, iA00, 16, 0);
        InterfaceC165347no interfaceC165347no = c1086658n.A04;
        if (interfaceC165347no != null) {
            builder.add((Object) interfaceC165347no);
        }
        c58hA05.A2P(C5CK.A00(interfaceC162287iU, interfaceC162297iV, e7d, c5cf2, builder, null, linkedList, j));
        return c58hA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
