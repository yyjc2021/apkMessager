package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* renamed from: X.AuI */
/* loaded from: classes6.dex */
public final class C22945AuI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A02;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "items")
    public List A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C22945AuI() {
        super("MigListItemRecycler");
        this.A04 = true;
        this.A03 = Collections.emptyList();
    }

    public static C22957AuU A05(C41681s6 c41681s6) {
        C22945AuI c22945AuI = new C22945AuI();
        C22957AuU c22957AuU = new C22957AuU(c22945AuI, c41681s6, 0, 0);
        c22957AuU.A01 = c22945AuI;
        c22957AuU.A00 = c41681s6;
        return c22957AuU;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        List list = this.A03;
        AbstractC89334Eq abstractC89334Eq = this.A00;
        InterfaceC44603KzN interfaceC44603KzN = this.A02;
        boolean z = this.A04;
        C52082Sn c52082Sn = this.A01;
        boolean zA0V = C24750yX.A0V(c41681s6, list);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C22600AoJ c22600AoJ = new C22600AoJ();
        c22600AoJ.A00 = fbUserSessionA09;
        if (c22600AoJ.A01.isEmpty()) {
            c22600AoJ.A01 = list;
        } else {
            c22600AoJ.A01.addAll(list);
        }
        c2SdA05.A2W(c22600AoJ);
        c2SdA05.A2a(zA0V);
        c2SdA05.A2R(abstractC89334Eq);
        c2SdA05.A2P(null);
        c2SdA05.A01.A0d = z;
        c2SdA05.A2X(c52082Sn);
        c2SdA05.A2A("mig_list");
        if (interfaceC44603KzN != null) {
            c2SdA05.A2Y(interfaceC44603KzN);
        }
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{AbstractC93734aB.A10(), null, Boolean.valueOf(this.A04), this.A00, this.A01, this.A02, this.A03};
    }
}
