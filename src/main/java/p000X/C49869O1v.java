package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.user.model.User;
import com.facebookpay.form.model.FormCountry;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.O1v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49869O1v implements OXD {
    public final C49871O1x A00;
    public final ArrayList A01;

    public C49869O1v(FbUserSession fbUserSession, C48629NDd c48629NDd, String str, String str2) {
        List listA04 = AbstractC29301Ir.A04(new L7T(Country.A02, 10), Arrays.asList(Locale.getISOCountries()));
        ArrayList arrayListA1S = AnonymousClass177.A1S(listA04);
        Iterator it = listA04.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Country country = (Country) it.next();
            C24750yX.A0F(country);
            C17700kr c17700kr = C17700kr.A00;
            C18P.A1I(country, c17700kr);
            FormCountry formCountry = new FormCountry();
            formCountry.A00 = country;
            formCountry.A01 = c17700kr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S.add(formCountry);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC12100Xa.A14(arrayListA1S, arrayListA0t);
        this.A01 = arrayListA0t;
        C95214d3 c95214d3 = (C95214d3) C273418w.A0D(c48629NDd.A00);
        C43993Koo c43993Koo = new C43993Koo(33, this, c48629NDd);
        C18P.A1J(fbUserSession, c95214d3);
        C49871O1x c49871O1x = new C49871O1x();
        c49871O1x.A00 = fbUserSession;
        c49871O1x.A01 = null;
        c49871O1x.A02 = c95214d3;
        c49871O1x.A04 = c43993Koo;
        c49871O1x.A03 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c49871O1x;
        C0M4 c0m4 = c48629NDd.A03.A00;
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) c0m4.get();
        User userAwz = ((C4BJ) C273418w.A0D(c48629NDd.A04)).Awz();
        String str3 = userAwz != null ? userAwz.A17 : null;
        C24750yX.A0G(anonymousClass469, 0);
        ListenableFuture listenableFutureSubmit = anonymousClass469.submit(new OH2(str3));
        C24750yX.A0F(listenableFutureSubmit);
        AnonymousClass469 anonymousClass4692 = (AnonymousClass469) c0m4.get();
        C24750yX.A0G(anonymousClass4692, 0);
        ListenableFuture listenableFutureSubmit2 = anonymousClass4692.submit(new OH2("autofill_key"));
        C24750yX.A0F(listenableFutureSubmit2);
        C2XC c2xcA02 = C1E6.A02(listenableFutureSubmit, listenableFutureSubmit2);
        c2xcA02.addListener(new OFR(this, c48629NDd, c2xcA02, str, str2), C1E5.A01);
    }

    @Override // p000X.OXD
    public void A6q(OVF ovf) {
        C24750yX.A0G(ovf, 0);
        this.A00.A6q(ovf);
    }

    @Override // p000X.OXD
    public void ANd(OVF ovf) {
        C24750yX.A0G(ovf, 0);
        this.A00.ANd(ovf);
    }
}
