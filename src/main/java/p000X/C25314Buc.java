package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Buc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25314Buc extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C28064DKj A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27222Cqr A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25314Buc() {
        super("LandingPageIcebreakerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String strValueOf;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C25314Buc c25314Buc = (C25314Buc) c89744Gn.A00.A01;
            C28064DKj c28064DKj = c25314Buc.A01;
            C27222Cqr c27222Cqr = c25314Buc.A02;
            C18P.A1I(c28064DKj, c27222Cqr);
            C27302CsH c27302CsH = c27222Cqr.A01;
            FbUserSession fbUserSession = c27222Cqr.A00;
            C6ZG c6zg = c27222Cqr.A02;
            C181718gu c181718gu = c28064DKj.A02;
            NavigationTrigger navigationTrigger = c181718gu.A05;
            if (navigationTrigger != null) {
                ThreadKey threadKey = c181718gu.A03;
                C24750yX.A0G(C0RG.A0Y, 0);
                C26139CTn c26139CTn = (C26139CTn) C273418w.A0D(c27302CsH.A02);
                String str = c28064DKj.A03;
                int i2 = c28064DKj.A00;
                String str2 = c28064DKj.A04;
                CallToAction callToAction = c28064DKj.A01;
                C18O.A1L(str, 1, str2);
                InterfaceC76673fl interfaceC76673fl = c26139CTn.A01.A00.A00;
                C273418w c273418wA00 = C27791Ba.A00((Context) AbstractC272018e.A09(interfaceC76673fl, 66026), 101205);
                C27801D4z c27801D4z = (C27801D4z) C273418w.A0D(c26139CTn.A02);
                long j = threadKey.A02;
                if (callToAction == null) {
                    c27801D4z.A00(j, i2, false, str2);
                    C27801D4z c27801D4z2 = (C27801D4z) C273418w.A0D(c26139CTn.A02);
                    strValueOf = String.valueOf(j);
                    c27801D4z2.A01(strValueOf, str, str2);
                    ((C5QQ) C1C7.A03(interfaceC76673fl, fbUserSession, 49653)).A0O(C5QV.A1S, ((A6P) C273418w.A0D(c26139CTn.A03)).A0J(fbUserSession, threadKey, str), navigationTrigger, "OneClickMessageClickHandler");
                } else {
                    c27801D4z.A00(j, i2, true, str2);
                    C27801D4z c27801D4z3 = (C27801D4z) C273418w.A0D(c26139CTn.A02);
                    strValueOf = String.valueOf(j);
                    c27801D4z3.A01(strValueOf, str, str2);
                    GJL gjl = new GJL();
                    gjl.A06 = threadKey;
                    gjl.A08 = navigationTrigger;
                    gjl.A03 = EnumC32459FLb.A0V;
                    ((C34411GQb) C273418w.A0D(c273418wA00)).A03(fbUserSession, new CallToActionContextParams(gjl), callToAction);
                }
                C273418w.A0G(c27302CsH.A04);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC165597oP.A00(593));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22363AkO.A1C(new C9B0(), c62112rgA0A, strValueOf);
                    C9B1 c9b1 = new C9B1();
                    c9b1.A07("id", str2);
                    AbstractC165607oQ.A1I(c9b1, "type", 76);
                    c62112rgA0A.A7h(c9b1, "quick_reply");
                    c62112rgA0A.Beo();
                }
                C6SR c6sr = c6zg.A00;
                C6SR.A0Z(c6sr);
                c6sr.A1c();
                c6sr.A0a.A1h();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C28064DKj c28064DKj = this.A01;
        MigColorScheme migColorScheme = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, c28064DKj, migColorScheme);
        AbstractC272018e.A05(82451);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        AbstractC93744aC.A1D(anonymousClass273A0S, EnumC45451zD.A06);
        anonymousClass273A0S.A11(4.0f);
        anonymousClass273A0S.A2U();
        anonymousClass273A0S.A0g(56.0f);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        AbstractC22358AkJ.A1R(c2heA0o, AbstractC93744aC.A0l(AbstractC165607oQ.A09(c41681s6), c28064DKj.A03, 2132029548));
        c2heA0o.A01.A00 = 1.0f;
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A0Y(1.0f);
        AbstractC22355AkG.A1O(anonymousClass273A0S, c2heA0o);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        c22765ArHA05.A2P(2132029547);
        c22765ArHA05.A2L("");
        c22765ArHA05.A1s(AnonymousClass277.LEFT, 16.0f);
        c22765ArHA05.A2R(migColorScheme);
        AbstractC165607oQ.A1N(c22765ArHA05, c41681s6, C25314Buc.class, "LandingPageIcebreakerComponent");
        return AbstractC22352AkD.A0S(c22765ArHA05.A2N(), anonymousClass273A0S);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A02, this.A01};
    }
}
