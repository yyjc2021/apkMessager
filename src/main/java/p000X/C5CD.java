package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;

/* renamed from: X.5CD */
/* loaded from: classes4.dex */
public final class C5CD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass574 A01;

    public C5CD() {
        super("MigMediumListItemLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5CF c5cfA02;
        AnonymousClass574 anonymousClass574 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(anonymousClass574, 2);
        C58H c58hA05 = C58G.A05(c41681s6);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        ImmutableList.Builder builder = ImmutableList.builder();
        C5CF c5cf = C5CF.A0A;
        LinkedList linkedList = new LinkedList();
        long j = anonymousClass574.A00;
        E7D e7d = anonymousClass574.A03;
        InterfaceC162287iU interfaceC162287iU = anonymousClass574.A01;
        InterfaceC162297iV interfaceC162297iV = anonymousClass574.A02;
        builder.addAll(anonymousClass574.A06);
        CharSequence charSequence = anonymousClass574.A07;
        Integer num = anonymousClass574.A08;
        if (num != null) {
            C79793nF c79793nF = C5CI.A00;
            boolean z = anonymousClass574.A09;
            MigColorScheme migColorScheme = anonymousClass574.A05;
            EnumC1083756x enumC1083756x = anonymousClass574.A04;
            C79793nF c79793nF2 = C79793nF.A02;
            int iA00 = EnumC45451zD.A03.A00();
            int iA002 = EnumC45451zD.A05.A00();
            c5cfA02 = new C5CF(C5CI.A00(context, enumC1083756x, z ? enumC1083756x == EnumC1083756x.DESTRUCTIVE ? migColorScheme.Amk() : migColorScheme.B7S() : migColorScheme.Ak8()), C5CI.A01(context, migColorScheme, z), C5CI.A00, 56, iA00, iA00, iA002, iA002, 16, num.intValue());
        } else {
            c5cfA02 = C5CI.A02(context, anonymousClass574.A04, anonymousClass574.A05, anonymousClass574.A09);
        }
        c58hA05.A2P(C5CK.A00(interfaceC162287iU, interfaceC162297iV, e7d, c5cfA02, builder, charSequence, linkedList, j));
        return c58hA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
