package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvE */
/* loaded from: classes6.dex */
public final class C25352BvE extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Bundle A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LifecycleOwner A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ParcelableSecondaryData A07;

    public C25352BvE() {
        super("CommunityProfileComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String str;
        C1GB c25098BqR;
        C25549ByP c25549ByP = (C25549ByP) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        User user = this.A06;
        MigColorScheme migColorScheme = this.A04;
        ParcelableSecondaryData parcelableSecondaryData = this.A07;
        C0X0 c0x0 = this.A01;
        LifecycleOwner lifecycleOwner = this.A02;
        InterfaceC36401HRb interfaceC36401HRb = this.A05;
        CPK cpk = c25549ByP.A01;
        CPJ cpj = c25549ByP.A00;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A1V(user, migColorScheme, parcelableSecondaryData, c0x0, lifecycleOwner);
        AbstractC165637oT.A1O(interfaceC36401HRb, cpk);
        C24750yX.A0G(cpj, 10);
        boolean z = cpj instanceof C25659C0r;
        String str2 = null;
        if (z) {
            String str3 = ((C25659C0r) cpj).A00.A0C;
            C24750yX.A0C(str3);
            if (str3.length() != 0) {
                str2 = str3;
            }
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, zA1W);
        c93934aXA0X.A2V(interfaceC36401HRb);
        c93934aXA0X.A2a(zA1W);
        Context context = c41681s6.A0C;
        c93934aXA0X.A2X(context.getResources().getString(2132020516));
        c93934aXA0X.A2T(migColorScheme);
        AbstractC22355AkG.A1E(c26uA01, c93934aXA0X);
        if (cpk instanceof C25662C0u) {
            C26u c26uA012 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
            c26uA012.A0K();
            AbstractC22353AkE.A1G(c26uA012, migColorScheme);
            c25098BqR = AbstractC165607oQ.A0X(c26uA012, new C24981BoY(null, EnumC45781zm.A02, migColorScheme, EnumC49622Gn.CENTER, null));
        } else {
            ProfileSheet profileSheet = ((C25661C0t) cpk).A00;
            C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
            c22826AsKA05.A0J();
            C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, zA1W ? 1 : 0);
            if (str2 == null) {
                str = profileSheet.A05;
                C24750yX.A0C(str);
            } else {
                str = str2;
            }
            String str4 = profileSheet.A04;
            String str5 = profileSheet.A03;
            if (str5 == null) {
                str5 = profileSheet.A06;
                C24750yX.A0C(str5);
            }
            C1GB c25022BpD = null;
            C25005Bow c25005Bow = new C25005Bow();
            c25005Bow.A00 = fbUserSession;
            c25005Bow.A03 = str;
            c25005Bow.A01 = migColorScheme;
            c25005Bow.A02 = str4;
            c25005Bow.A04 = str5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA0Q.A2P(c25005Bow);
            if (z) {
                Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, Community.class, null);
                if (parcelableA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                Community community = (Community) parcelableA01;
                c25022BpD = new C25022BpD(fbUserSession, ((C25659C0r) cpj).A00, migColorScheme, community.A0U, community.A0T, "");
            }
            c26uA0Q.A2P(c25022BpD);
            CharSequence charSequence = profileSheet.A02;
            C2HE c2heA05 = C2H9.A05(c41681s6, zA1W ? 1 : 0);
            c2heA05.A0y(4.0f);
            c2heA05.A2g(2);
            c2heA05.A2q(charSequence);
            c2heA05.A2Z();
            C29V c29v = C29V.A0B;
            c2heA05.A2n(c29v);
            c2heA05.A2Q();
            c2heA05.A2p(migColorScheme);
            AbstractC165607oQ.A1L(c26uA0Q, c2heA05);
            Map map = C25058Bpn.A07;
            if (z) {
                String str6 = ((C25659C0r) cpj).A00.A0C;
                C24750yX.A0C(str6);
                if (str6.length() == 0) {
                    str6 = profileSheet.A05;
                    C24750yX.A0C(str6);
                }
                String strA00 = StringLocaleUtil.A00(AbstractC93744aC.A0k(context.getResources(), 2132020930), str6);
                Member member = z ? ((C25659C0r) cpj).A00 : null;
                C25058Bpn c25058Bpn = new C25058Bpn();
                c25058Bpn.A00 = fbUserSession;
                c25058Bpn.A06 = strA00;
                c25058Bpn.A01 = member;
                c25058Bpn.A03 = profileSheet;
                c25058Bpn.A02 = null;
                c25058Bpn.A04 = migColorScheme;
                c25058Bpn.A05 = str2;
                c22826AsKA05.A2R(AbstractC165617oR.A0G(c26uA0Q, c25058Bpn));
                c26uA01.A2P(c22826AsKA05.A2N());
                c26uA01.A2P(new C22721AqR(null, migColorScheme, zA1W ? 1 : 0));
                Community community2 = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData, Community.class, null);
                String str7 = community2 != null ? community2.A0W : null;
                Resources resources = context.getResources();
                String strA0k = AbstractC93744aC.A0k(resources, 2132020506);
                String strA0l = AbstractC93744aC.A0l(resources, str7, 2132020507);
                DS7 ds7 = new DS7(5, fbUserSession, parcelableSecondaryData, user);
                C29Y c29y = C29X.A02;
                c25098BqR = new C25098BqR(AbstractC22360AkL.A0U(AbstractC165637oT.A0R(null, C0RG.A01, 2, true), C0RG.A0C, 1), c29v, ds7, EnumC94054aj.A02, migColorScheme, strA0k, null, null, strA0l, true);
            }
        }
        return AbstractC165607oQ.A0X(c26uA01, c25098BqR);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25549ByP();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25549ByP c25549ByP = (C25549ByP) abstractC64162vT;
        FbUserSession fbUserSession = this.A03;
        User user = this.A06;
        ParcelableSecondaryData parcelableSecondaryData = this.A07;
        LifecycleOwner lifecycleOwner = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A0u(3, fbUserSession, user, parcelableSecondaryData, lifecycleOwner);
        C25662C0u c25662C0u = C25662C0u.A00;
        C25660C0s c25660C0s = C25660C0s.A00;
        AnonymousClass001.A09().post(new RunnableC28873DiA(lifecycleOwner, fbUserSession, c41681s6, user, parcelableSecondaryData));
        c25549ByP.A01 = c25662C0u;
        c25549ByP.A00 = c25660C0s;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A07, this.A03, this.A01, this.A02, this.A00, this.A05, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
