package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.CxZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27560CxZ {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C26762Cj9 A07;
    public InterfaceC36308HNj A08;
    public Boolean A09;
    public String A0A;
    public C0K4 A0B;
    public InterfaceC880948m A0C;
    public InterfaceC880948m A0D;

    public static final void A00(View view, C27560CxZ c27560CxZ) {
        C273418w.A0G(c27560CxZ.A02);
        FbUserSession fbUserSession = c27560CxZ.A00;
        if (C5TS.A00(fbUserSession)) {
            AbstractC22360AkL.A1B(c27560CxZ.A02, fbUserSession);
            if (C18N.A1X(C1CO.A08(), 36321039479161922L) && AbstractC22359AkK.A1Y(c27560CxZ.A09)) {
                AbstractC26282Car.A00(AbstractC93734aB.A0B(view), null, C18N.A0a(((FbUserSessionImpl) fbUserSession).A00), C0RG.A0Y);
                return;
            }
        }
        AbstractC44921yC.A00(view).CqG(new C6T(), C6T.__redex_internal_original_name);
    }

    public final GLA A01(Context context) {
        GRY gry;
        UBW c28946DjM;
        C24750yX.A0G(context, 0);
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A00;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36314738761736970L)) {
            String str = this.A0A;
            if (str != null) {
                gry = new GRY();
                gry.A02(context.getString(2132019004));
                EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                gry.A01 = AbstractC157497a8.A01(C0C4.A04(str), AbstractC53282Ze.A06, enumC53302Zg, AbstractC165627oS.A0o(this.A03), "", 0);
                c28946DjM = new C28945DjL(this);
            } else {
                if (!C18N.A1X(C273418w.A09(this.A04), 36314738761933579L)) {
                    C26755Cj2 c26755Cj2 = (C26755Cj2) C273418w.A0D(this.A05);
                    C26763CjA c26763CjA = new C26763CjA(this);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A05("size", 160);
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BA2.class, null, "AvatarProfilePicturePreviewQuery", null, "fbandroid", null, -623141099, 0, 3168432608L, 3168432608L, false, true));
                    c84793wtA0F.A04 = 0L;
                    c84793wtA0F.A0E = false;
                    c84793wtA0F.A0A(10);
                    AbstractC93734aB.A1N(c84793wtA0F, 160562339816799L);
                    C273418w.A0J(c26755Cj2.A00, C28534DcO.A00(c26763CjA, 5), ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(c84793wtA0F));
                }
                gry = new GRY();
                gry.A02(context.getString(2132019004));
                gry.A00 = AnonymousClass701.A00().migIconName;
                c28946DjM = new C28946DjM(this);
            }
        } else {
            gry = new GRY();
            gry.A02(context.getString(2132019004));
            gry.A00 = AnonymousClass701.A00().migIconName;
            c28946DjM = new C28946DjM(this);
        }
        gry.A02 = c28946DjM;
        return new GLA(gry);
    }
}
