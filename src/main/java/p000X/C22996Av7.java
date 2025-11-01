package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Av7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22996Av7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C52052Sj A02;
    public C52052Sj A03;
    public C52052Sj A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C50932Nd A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44811xz A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27155Cpm A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C26961CmP A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public DrawerFolderKey A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30085E7w A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30086E7x A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30087E7y A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0E;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0F;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0G;

    public C22996Av7() {
        super("AllChatsDrawerLayout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C24792BlV c24792BlV;
        C25567Byh c25567Byh = (C25567Byh) AbstractC165617oR.A0K(c41681s6);
        C27155Cpm c27155Cpm = this.A08;
        MigColorScheme migColorScheme = this.A0E;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A0G;
        C0X0 c0x0 = this.A00;
        C50932Nd c50932Nd = this.A06;
        InterfaceC30085E7w interfaceC30085E7w = this.A0B;
        List list = this.A0F;
        DrawerFolderKey drawerFolderKey = this.A0A;
        C44811xz c44811xz = this.A07;
        C52082Sn c52082Sn = this.A05;
        C26961CmP c26961CmP = this.A09;
        InterfaceC30086E7x interfaceC30086E7x = c25567Byh.A01;
        InterfaceC30087E7y interfaceC30087E7y = c25567Byh.A02;
        C45441zC c45441zC = c25567Byh.A00;
        C18Q.A0W(c27155Cpm, migColorScheme, fbUserSession);
        C24750yX.A0G(c50932Nd, 6);
        AbstractC165637oT.A1O(list, drawerFolderKey);
        C24750yX.A0G(c44811xz, 10);
        AbstractC165617oR.A1X(interfaceC30086E7x, 13, c45441zC);
        if (AbstractC22358AkJ.A1Y()) {
            C24816Blt c24816Blt = new C24816Blt();
            c24816Blt.A08 = migColorScheme;
            c24816Blt.A01 = fbUserSession;
            c24816Blt.A05 = c27155Cpm;
            c24816Blt.A07 = interfaceC30085E7w;
            c24816Blt.A09 = list;
            c24816Blt.A04 = c44811xz;
            c24816Blt.A0A = z;
            c24816Blt.A00 = c0x0;
            c24816Blt.A03 = c50932Nd;
            c24816Blt.A06 = c26961CmP;
            c24816Blt.A02 = c52082Sn;
            c24792BlV = c24816Blt;
        } else {
            C24792BlV c24792BlV2 = new C24792BlV();
            c24792BlV2.A01 = c45441zC;
            c24792BlV2.A06 = interfaceC30086E7x;
            c24792BlV2.A07 = interfaceC30087E7y;
            c24792BlV2.A08 = migColorScheme;
            c24792BlV2.A00 = fbUserSession;
            c24792BlV2.A03 = c27155Cpm;
            c24792BlV2.A05 = interfaceC30085E7w;
            c24792BlV2.A09 = list;
            c24792BlV2.A04 = drawerFolderKey;
            c24792BlV2.A02 = c44811xz;
            c24792BlV = c24792BlV2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24792BlV;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25567Byh();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == 750631449) {
            C45441zC c45441zC = ((C25567Byh) AbstractC165617oR.A0K(c52052Sj.A00)).A00;
            C24750yX.A0G(c45441zC, 1);
            return Float.valueOf(C18N.A00(c45441zC.A00));
        }
        if (i == 1699150002) {
            C27156Cpn c27156Cpn = (C27156Cpn) obj;
            C41681s6 c41681s6 = c52052Sj.A00;
            InterfaceC30086E7x interfaceC30086E7x = c27156Cpn.A00;
            InterfaceC30087E7y interfaceC30087E7y = c27156Cpn.A01;
            C18O.A1K(c41681s6, 0, interfaceC30086E7x);
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22352AkD.A0U(new Object[]{interfaceC30086E7x, interfaceC30087E7y}, 0), "updateState:AllChatsDrawerLayout.setNewSwipeState");
                return null;
            }
        } else if (i == 2028944979) {
            C41681s6 c41681s62 = c52052Sj.A00;
            C4BA c4ba = c52052Sj.A01;
            float f = ((C58341TAp) obj).A00;
            C27155Cpm c27155Cpm = ((C22996Av7) c4ba).A08;
            C45441zC c45441zC2 = ((C25567Byh) AbstractC165617oR.A0K(c41681s62)).A00;
            C18P.A1J(c27155Cpm, c45441zC2);
            AbstractC22354AkF.A1M(c45441zC2, f);
            c27155Cpm.A01.A1X().Bmq();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A04, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A02, this, c44501xT);
        C52052Sj c52052Sj = this.A03;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25567Byh c25567Byh = (C25567Byh) abstractC64162vT;
        InterfaceC30086E7x interfaceC30086E7x = this.A0C;
        InterfaceC30087E7y interfaceC30087E7y = this.A0D;
        C24750yX.A0G(interfaceC30086E7x, 4);
        C45441zC c45441zC = new C45441zC(AbstractC22355AkG.A0o());
        c25567Byh.A01 = interfaceC30086E7x;
        c25567Byh.A02 = interfaceC30087E7y;
        c25567Byh.A00 = c45441zC;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0G), this.A08, this.A0E, this.A01, this.A00, this.A0B, this.A07, this.A0D, this.A0C, this.A06, this.A09, this.A05, this.A0F, this.A0A};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
