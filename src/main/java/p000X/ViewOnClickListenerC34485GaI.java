package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.marketingmessages.plugins.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GaI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34485GaI implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1788$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public ViewOnClickListenerC34485GaI(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f1788$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
        this.A03 = obj4;
        this.A04 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01b3  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        String strA0g;
        int i;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        switch (this.f1788$t) {
            case 0:
                iA05 = C0DX.A05(-1970153457);
                Context contextA03 = AbstractC22354AkF.A03(this.A01);
                C24750yX.A0F(view);
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                String str = this.A04;
                C24750yX.A0G(contextA03, 0);
                C18Q.A0W(view, migColorScheme, str);
                AbstractC18000lS.A02(contextA03, str, null);
                AbstractC22359AkK.A17(contextA03, view, migColorScheme, AbstractC22359AkK.A0g(contextA03), 2132019878);
                C31945EwB c31945EwB = (C31945EwB) this.A03;
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                ThreadSummary threadSummary = c31945EwB.A02;
                Long lA1A = null;
                if (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) {
                    strA0g = null;
                    if (threadSummary != null) {
                    }
                    String strValueOf = String.valueOf(lA1A);
                    if (threadSummary != null || (threadKey = threadSummary.A0i) == null || (strA0g = C18O.A0g(threadKey)) == null) {
                        String strA0g2 = c31945EwB.A09;
                    }
                    c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, null, "copy_link", "direct_invite_sheet_null_state", AbstractC22351AkC.A00(763), c31945EwB.A08, null, null));
                    i = -1696662440;
                    break;
                } else {
                    strA0g = C18O.A0g(threadKey2);
                }
                lA1A = ECF.A1A(threadSummary);
                String strValueOf2 = String.valueOf(lA1A);
                if (threadSummary != null) {
                    String strA0g22 = c31945EwB.A09;
                    c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf2, strA0g22, null, "copy_link", "direct_invite_sheet_null_state", AbstractC22351AkC.A00(763), c31945EwB.A08, null, null));
                    i = -1696662440;
                }
                break;
            case 1:
                iA05 = C0DX.A05(480705572);
                MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation = (MarketingMessageOptInThreadViewOnDemandBannerImplementation) this.A03;
                FbUserSession fbUserSession = marketingMessageOptInThreadViewOnDemandBannerImplementation.A05;
                if (C18N.A1X(C1CO.A03(), 72339455561893281L)) {
                    AbstractC272018e.A05(100483);
                    GF0.A00(marketingMessageOptInThreadViewOnDemandBannerImplementation.A04, fbUserSession, this.A04);
                } else {
                    ((NM5) this.A01).A04(null);
                }
                NM5 nm5 = (NM5) this.A01;
                if (AbstractC33474FqD.A00(nm5.A0B.primaryAction)) {
                    LC1 lc1 = (LC1) this.A02;
                    nm5.A03();
                    lc1.A00();
                }
                i = 1394167454;
                break;
            case 2:
                iA05 = C0DX.A05(-1975154323);
                Context context = (Context) this.A00;
                AbstractC202769jY.A00(C9ZY.PUBLIC_BROADCAST_CHANNEL, (ThreadKey) this.A02);
                String str2 = this.A04;
                Intent intentA03 = AbstractC76803hP.A03();
                AbstractC93734aB.A1H(intentA03, str2);
                intentA03.putExtra("extra_mdotme_source", Pj8.A0m.mValue);
                AbstractC10200Or.A09(context, intentA03);
                i = 1507316186;
                break;
            case 3:
                iA05 = C0DX.A05(-244765954);
                C27750D2l c27750D2l = (C27750D2l) this.A03;
                String str3 = this.A04;
                C62112rg c62112rgA0A = C18O.A0A(C27750D2l.A00(c27750D2l), C18M.A00(1669));
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
                    AbstractC22363AkO.A1B(new C30542ERv(), c62112rgA0A, str3);
                }
                ((InterfaceC30121E9h) this.A02).BnH((C41681s6) this.A00);
                i = 1589745119;
                break;
            default:
                iA05 = C0DX.A05(432280393);
                C39222Ijf c39222Ijf = (C39222Ijf) this.A03;
                CallerContext callerContext = C39222Ijf.A0D;
                C0M4 c0m4 = c39222Ijf.A06;
                if (c0m4 == null) {
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    C0DX.A0B(241609600, iA05);
                    throw illegalStateExceptionA0P;
                }
                C37652HuR c37652HuRA00 = C37652HuR.A00((C35291fi) c0m4.get());
                String str4 = this.A04;
                AbstractC93754aD.A1J(str4);
                C2R7 c2r7A0H = ECF.A0H("fundraiser_xma_tap_donate");
                c2r7A0H.A0E("pigeon_reserved_keyword_module", AbstractC36434HSp.A00(315));
                if (str4.length() != 0) {
                    c2r7A0H.A0E(AbstractC36434HSp.A00(314), str4);
                }
                c37652HuRA00.A03(c2r7A0H);
                String strA0o = ((HT4) this.A01).A0o();
                if (strA0o == null) {
                    C140926iV c140926iVA0K = ECH.A0K(c39222Ijf.A0C);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    Context context2 = c39222Ijf.A00;
                    if (context2 != null) {
                        Uri uri = Uri.parse(((HT4) this.A02).A0t(1238162268));
                        C24750yX.A0C(uri);
                        c140926iVA0K.A0M(context2, uri, fbUserSession2, "FundraiserAttachmentView.getDonateButtonClickListener");
                        i = -1274218530;
                    }
                    C24750yX.A0O("context");
                    throw C0RU.createAndThrow();
                }
                Uri uri2 = Uri.parse(strA0o);
                C24750yX.A0C(uri2);
                Uri uriA00 = JFJ.A00(uri2);
                C140926iV c140926iVA0K2 = ECH.A0K(c39222Ijf.A0C);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                Context context3 = c39222Ijf.A00;
                if (context3 != null) {
                    c140926iVA0K2.A0M(context3, uriA00, fbUserSession3, "FundraiserAttachmentView.getDonateButtonClickListener.storyAttachment");
                    i = -1274218530;
                    break;
                }
                C24750yX.A0O("context");
                throw C0RU.createAndThrow();
        }
        C0DX.A0B(i, iA05);
    }
}
