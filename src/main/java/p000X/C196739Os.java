package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.9Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196739Os extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A02;

    public C196739Os() {
        super("TopDetailComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C181488gO c181488gO = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        AbstractC93764aE.A0j(0, c41681s6, c181488gO, interfaceC187048r6);
        C5EU c5eu = (C5EU) AbstractC272018e.A05(67704);
        C201119gQ c201119gQ = (C201119gQ) C28231Dh.A01(C41681s6.A00(c41681s6), 69149);
        C2HE c2heA05 = C2H9.A05(c41681s6, C01942._name_removed__res_0x7f1f0219);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
        c2heA05.A2W();
        c2heA05.A2q(c5eu.getTransformation(C2VJ.A01((C2VJ) C273418w.A0D(((A15) C273418w.A0D(c201119gQ.A01)).A02), c181488gO.A03.A05, true), null));
        c2heA05.A2V();
        c2heA05.A2m(EnumC49722Gy.A03);
        c2heA05.A0G();
        c2heA05.A1s(AnonymousClass277.LEFT, 5.0f);
        c2heA05.A1s(AnonymousClass277.RIGHT, 5.0f);
        c2heA05.A0x(2.0f);
        return c2heA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }
}
