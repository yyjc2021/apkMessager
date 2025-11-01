package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25353BvF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26778CjP A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25353BvF() {
        super("BlockMemberOptionsLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C22945AuI c22945AuIA0A;
        C25519Bxv c25519Bxv = (C25519Bxv) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A07;
        MigColorScheme migColorScheme = this.A02;
        User user = this.A03;
        C26778CjP c26778CjP = this.A01;
        boolean z2 = this.A08;
        String str = this.A05;
        String str2 = this.A04;
        String str3 = this.A06;
        C194979Hm c194979Hm = c25519Bxv.A00;
        C18O.A1L(fbUserSession, 1, migColorScheme);
        AbstractC93754aD.A1M(user, c26778CjP);
        AbstractC165637oT.A1O(str, str2);
        AbstractC165617oR.A1V(str3, 10, c194979Hm);
        DBB dbb = new DBB(c41681s6, AbstractC22358AkJ.A0k(), migColorScheme);
        if (z2 || !z) {
            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
            c1083656wA0W.A04(EnumC1083756x.MEDIUM);
            Context context = c41681s6.A0C;
            c1083656wA0W.A08(context.getResources().getString(2132018053));
            DBB.A08(dbb, AbstractC22353AkE.A0W(c1083656wA0W));
            if (z2) {
                Resources resources = context.getResources();
                DBB.A02(null, dbb, DRS.A00(c41681s6, 32), AbstractC22359AkK.A11(resources, user.A0a.firstName, z ? 2132019497 : 2132019499), AbstractC93744aC.A0k(resources, z ? 2132019498 : 2132019500), 1L, true, c194979Hm.A01);
            }
            if (!z) {
                Resources resources2 = context.getResources();
                Name name = user.A0a;
                DBB.A02(null, dbb, DRS.A00(c41681s6, 33), AbstractC22359AkK.A11(resources2, name.firstName, 2132019279), AbstractC22359AkK.A11(resources2, name.firstName, 2132019278), 1L, true, c194979Hm.A00);
            }
            C2SW c2sw = new C2SW();
            c2sw.A01 = 1;
            c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
            dbb.A00 = c2sw.ACS();
            c22945AuIA0A = dbb.A0A();
        } else {
            c22945AuIA0A = null;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1l(z2 ? AbstractC165607oQ.A0b(new C29719DxC(fbUserSession, c41681s6, str2, str, str3)) : null);
        UserKey userKeyA0a = C18N.A0a(user.A17);
        Context context2 = c41681s6.A0C;
        Resources resources3 = context2.getResources();
        BTO bto = new BTO(userKeyA0a, AbstractC22359AkK.A11(resources3, AbstractC22353AkE.A0z(user), 2132019281), AbstractC93744aC.A0k(resources3, z ? 2132019236 : 2132019280));
        C24184Bbh c24184Bbh = new C24184Bbh();
        c24184Bbh.A00 = fbUserSession;
        c24184Bbh.A02 = migColorScheme;
        c24184Bbh.A01 = bto;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA01.A2P(c24184Bbh);
        c26uA01.A2P(c22945AuIA0A);
        String strA0k = AbstractC93744aC.A0k(context2.getResources(), z ? 2132019235 : 2132019277);
        DS3 ds3 = new DS3(c194979Hm, c26778CjP, 12);
        C29Y c29y = C29X.A02;
        return AbstractC165607oQ.A0X(c26uA01, new C25098BqR(AbstractC165637oT.A0T(null, C0RG.A0D, "block_button"), C29V.A0B, ds3, EnumC94054aj.A02, migColorScheme, strA0k, "", null, null, true));
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25519Bxv();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25519Bxv) abstractC64162vT).A00 = new C194979Hm(false, false, 2);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A04, this.A00, this.A05, Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), this.A06, null, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
