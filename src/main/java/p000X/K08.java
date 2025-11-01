package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.plugins.suggestasyoutype.disclosure.SAYTDisclosureBanner;
import com.facebook.messaging.business.plugins.suggestedreply.settings.mesettings.SuggestedReplySettingsActivity;
import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.rapidreporting.model.Tag;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import java.lang.ref.Reference;
import java.lang.reflect.InvocationTargetException;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class K08 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2316$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public K08(ViewOnTouchListenerC42249K0g viewOnTouchListenerC42249K0g, I04 i04, InterfaceC44543KyP interfaceC44543KyP, int i) {
        this.f2316$t = i;
        this.A00 = viewOnTouchListenerC42249K0g;
        if (1 - i != 0) {
            this.A02 = i04;
            this.A01 = interfaceC44543KyP;
        } else {
            this.A01 = i04;
            this.A02 = interfaceC44543KyP;
        }
    }

    public static void A00(View view, Object obj, Object obj2, Object obj3, int i) {
        view.setOnClickListener(new K08(i, obj, obj2, obj3));
    }

    public static final boolean A01(I8V i8v) {
        Enum enumA0h;
        HT4 ht4A0J = C18N.A0J(i8v, C58462jc.class, -1778283818, 1526082198);
        return (ht4A0J == null || (enumA0h = ht4A0J.A0h(EnumC52233Pgw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1605858595)) == null || EnumC52233Pgw.USER != enumA0h) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x00fa, code lost:
    
        if (r6 != null) goto L210;
     */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x010d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        int iA05;
        int i;
        String strA0j;
        int i2;
        HT4 ht4A0J;
        TreeJNI treeJNIA0L;
        boolean booleanValue;
        String strA0m;
        String strLocaleSafe;
        String str;
        String strA0m2;
        HT4 ht4A0J2;
        HT4 ht4;
        String strA0m3;
        switch (this.f2316$t) {
            case 0:
                iA05 = C0DX.A05(-443740600);
                HTZ htz = (HTZ) this.A00;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                C118825ig c118825ig = (C118825ig) this.A01;
                c36443HSzA0k.A03(c118825ig);
                AbstractC36766Hcw.A03(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
                i = 1385359516;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(1773991594);
                ((C42019Jtv) this.A01).A07();
                InterfaceC44543KyP interfaceC44543KyP2 = (InterfaceC44543KyP) this.A02;
                if (interfaceC44543KyP2 != null) {
                    ViewOnTouchListenerC42249K0g viewOnTouchListenerC42249K0g = (ViewOnTouchListenerC42249K0g) this.A00;
                    AbstractC36766Hcw.A01(viewOnTouchListenerC42249K0g.A06, viewOnTouchListenerC42249K0g.A04, C44871L9k.A01, interfaceC44543KyP2);
                }
                i = 807232862;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(199346026);
                ((C42019Jtv) this.A02).A07();
                InterfaceC44543KyP interfaceC44543KyP3 = (InterfaceC44543KyP) this.A01;
                ViewOnTouchListenerC42249K0g viewOnTouchListenerC42249K0g2 = (ViewOnTouchListenerC42249K0g) this.A00;
                AbstractC36766Hcw.A01(viewOnTouchListenerC42249K0g2.A06, viewOnTouchListenerC42249K0g2.A04, C44871L9k.A01, interfaceC44543KyP3);
                i = 942752505;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-603722063);
                C39223Ijg.A00((C39223Ijg) this.A02, (C118265hN) this.A01);
                i = -501459240;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                PaU paU = (PaU) this.A00;
                Context context = (Context) this.A01;
                MapboxMap mapboxMap = (MapboxMap) this.A02;
                JLL jll = paU.A0B;
                CameraPosition cameraPosition = mapboxMap.getCameraPosition();
                C37736Hvn c37736Hvn = jll.A00;
                int width = (int) mapboxMap.getWidth();
                int height = (int) mapboxMap.getHeight();
                Resources resources = context.getResources();
                String str2 = AbstractC85703yw.A05;
                StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = new StaticMapView$StaticMapOptions(AbstractC10760Rg.A0Z("fb", "_dynamic_map_report_button"));
                staticMapView$StaticMapOptions.A04 = "AbstractVectorMapInfoGlyphBuilder.java";
                LatLng latLng = cameraPosition.target;
                staticMapView$StaticMapOptions.A01(new com.facebook.android.maps.model.LatLng(latLng.latitude, latLng.longitude));
                staticMapView$StaticMapOptions.A0B = String.valueOf((int) cameraPosition.zoom);
                c37736Hvn.A01(context, AbstractC37308Hn4.A00(resources, staticMapView$StaticMapOptions, str2, width, height), EnumSet.of(EnumC39881IwQ.OSM));
                return;
            case 5:
                iA05 = C0DX.A05(1851464910);
                JW6 jw6 = (JW6) this.A00;
                boolean z = jw6.A00;
                TextView textView = (TextView) this.A01;
                ImageView imageView = (ImageView) this.A02;
                textView.setTransformationMethod(z ? HideReturnsTransformationMethod.getInstance() : PasswordTransformationMethod.getInstance());
                AbstractC36436HSr.A1F(imageView, z ? EnumC34131dQ.A30 : EnumC34131dQ.A31, AbstractC36435HSq.A0q(jw6.A01));
                jw6.A00 = !jw6.A00;
                i = 1326821388;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-534208116);
                Context context2 = (Context) this.A00;
                Intent intentA0E = C18N.A0E(context2, SuggestedReplySettingsActivity.class);
                intentA0E.putExtra("settings_entrypoint", EnumC40056IzW.DISCLAIMER);
                intentA0E.putExtra(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "sayt");
                AbstractC10200Or.A09(context2, intentA0E);
                ((LC1) this.A01).A00();
                SAYTDisclosureBanner sAYTDisclosureBanner = (SAYTDisclosureBanner) this.A02;
                C28051Cd c28051Cd = SAYTDisclosureBanner.A06;
                JXV jxv = (JXV) C273418w.A0D(sAYTDisclosureBanner.A04);
                FbUserSession fbUserSession = sAYTDisclosureBanner.A01;
                C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), "biim_smart_suggestions_suggestion_disclaimer_click");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A);
                    AbstractC36439HSu.A1H(new C37695Hv8(), c62112rgA0A, fbUserSession);
                    JXV.A00(c62112rgA0A, jxv);
                }
                i = -1298333119;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(1290392701);
                I8V i8v = (I8V) this.A01;
                boolean zA01 = A01(i8v);
                boolean z2 = true;
                HT4 ht4A0J3 = C18N.A0J(i8v, C58462jc.class, -1778283818, 1526082198);
                if (zA01) {
                    if (ht4A0J3 != null && (ht4A0J2 = C18N.A0J(ht4A0J3, C58462jc.class, -1889705731, -2036240761)) != null && (ht4 = (HT4) ht4A0J2.A0V(C58462jc.class, 1614340779)) != null && (strA0m3 = ht4.A0m()) != null) {
                        booleanValue = strA0m3.equals(null);
                        if (!booleanValue) {
                        }
                        boolean zA012 = A01(i8v);
                        strA0m = ht4A0J3 != null ? ht4A0J3.A0m() : null;
                        String strA00 = AbstractC93724aA.A00(398);
                        if (strA0m == null) {
                            if (ht4A0J3 == null) {
                                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0S, i8v.A0m(), strA00, Boolean.valueOf(z2));
                            } else {
                                HT4 ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, 1193469627, 64491610);
                                if (ht4A0J4 == null || (strA0m2 = ht4A0J4.A0m()) == null || !z2 || zA012) {
                                    String strA0m4 = ht4A0J3.A0m();
                                    if (strA0m4 != null && zA012 && z2) {
                                        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0U, strA0m4, strA00);
                                    }
                                } else {
                                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0T, ht4A0J3.A0m(), strA00, strA0m2);
                                }
                            }
                            Uri uriA0H = AbstractC93734aB.A0H(strLocaleSafe);
                            C24750yX.A0F(uriA0H);
                            Uri uri = Uri.parse(AbstractC10760Rg.A0Z("https://m.facebook.com/job_application/", i8v.A0m()));
                            C24750yX.A0C(uri);
                            C38844Ib2 c38844Ib2 = (C38844Ib2) this.A02;
                            C0M4 c0m4 = c38844Ib2.A03;
                            if (c0m4 == null) {
                                str = "deepLinkLauncher";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            ((C45611zV) c0m4.get()).A0C(AbstractC93734aB.A0B(c38844Ib2), uriA0H, uri, (FbUserSession) this.A00, C0RG.A1O);
                            i = -423918261;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                    z2 = false;
                    boolean zA0122 = A01(i8v);
                    if (ht4A0J3 != null) {
                    }
                    String strA002 = AbstractC93724aA.A00(398);
                    if (strA0m == null) {
                    }
                } else {
                    if (ht4A0J3 != null && (treeJNIA0L = ht4A0J3.A0L(1193469627, C58462jc.class, 64491610)) != null) {
                        booleanValue = treeJNIA0L.getBooleanValue(-283164482);
                        if (!booleanValue) {
                        }
                        boolean zA01222 = A01(i8v);
                        if (ht4A0J3 != null) {
                        }
                        String strA0022 = AbstractC93724aA.A00(398);
                        if (strA0m == null) {
                        }
                    }
                    z2 = false;
                    boolean zA012222 = A01(i8v);
                    if (ht4A0J3 != null) {
                    }
                    String strA00222 = AbstractC93724aA.A00(398);
                    if (strA0m == null) {
                    }
                }
                break;
            case 8:
                iA05 = C0DX.A05(-1145342698);
                Reference reference = (Reference) this.A02;
                if (reference == null || reference.get() == null) {
                    strA0j = null;
                } else {
                    strA0j = AbstractC93744aC.A0j();
                    C158757cV.A00(((JNP) reference.get()).A00, strA0j, C5QV.A0J.toString());
                }
                ReqContext reqContextA04 = C03H.A04("LocationSharingMapOverlayHelper", ReqContextTypeResolver.resolveName("ui_components"));
                try {
                    ((InterfaceC44519Ky1) this.A01).CKA(strA0j);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = 588659104;
                    C0DX.A0B(i, iA05);
                    return;
                } catch (Throwable th) {
                    th = th;
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    i2 = 537366577;
                    break;
                }
            case 9:
                iA05 = C0DX.A05(160463713);
                ((C6WJ) ((MWF) ((MarketplaceThreadBanner) this.A00).A04.get()).A0N.get()).Cgy((FbUserSession) this.A02, (Context) this.A01);
                i = -113494578;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(21602035);
                IZB izb = (IZB) this.A00;
                EnumSet enumSet = IZB.A05;
                J8Q j8q = izb.A02;
                String str3 = j8q.A01.A0B.A0K.get("qr_code_hash") != null ? (String) j8q.A01.A0B.A0K.get("qr_code_hash") : "";
                izb.A03.A00.A09.A05();
                GLO glo = (GLO) this.A02;
                String lowerCase = j8q.A01.A0A.toString().toLowerCase();
                C18P.A1I(lowerCase, str3);
                C62112rg c62112rgA0A2 = C18O.A0A(GLO.A00(glo), C18M.A00(2034));
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A7f("qr_unique_id", str3);
                    AbstractC93734aB.A1M(c62112rgA0A2, lowerCase);
                    c62112rgA0A2.Beo();
                }
                i = 1853549263;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-860068928);
                if (((C02S) C272118f.A01(131140)).A02.equals(C02P.A0Q)) {
                    C140926iV c140926iV = (C140926iV) C272118f.A01(100027);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    Context context3 = ((View) this.A00).getContext();
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/services_vertical/appointment/details/?request_id=%s", AbstractC36435HSq.A1J((L0V) this.A02)));
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    AnonymousClass066.A00(uriA04);
                    c140926iV.A0M(context3, uriA04, fbUserSession2, "BookingAttachmentCtaContainer.addViewDetailsButtonForAdmin");
                } else {
                    boolean zAc4 = AbstractC112195Nk.A00((FbUserSession) this.A01).Ac4(54324687687843892L);
                    Bundle bundleA0G = C18N.A0G();
                    if (zAc4) {
                        bundleA0G.putInt("custom_title_bar_nav_icon", C01892.fb_ic_cross_outline_24);
                    }
                    C39217IjN c39217IjN = (C39217IjN) this.A00;
                    ((GSD) c39217IjN.A03.get()).A03(c39217IjN.getContext(), bundleA0G, StringFormatUtil.formatStrLocaleSafe(C33651cP.A0q, AbstractC36435HSq.A1J((L0V) this.A02), "BUBBLE", C18N.A0g()));
                }
                i = 874759363;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(-23462041);
                C38842Ib0 c38842Ib0 = (C38842Ib0) this.A00;
                Message message = (Message) this.A02;
                if (C38842Ib0.A01(message, c38842Ib0)) {
                    C38842Ib0.A00(message, c38842Ib0);
                }
                i = 1152042511;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1148971608);
                C37519HsE c37519HsE = (C37519HsE) this.A00;
                JQJ jqj = c37519HsE.A01;
                int iA01 = AnonymousClass001.A01(c37519HsE.A04.get(this.A02));
                C39224Ijo c39224Ijo = jqj.A01;
                c39224Ijo.A0U.A01.get(iA01);
                C39224Ijo.A04(c39224Ijo, iA01);
                C39224Ijo.A03(c39224Ijo, iA01);
                ((C44C) this.A01).A0I.setSelected(true);
                i = -1224099098;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(664461249);
                ((Dialog) this.A01).dismiss();
                ((C40862JVo) this.A02).A00((MessageSuggestedReply) this.A00);
                i = -1746933842;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-2106623479);
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                CallToAction callToAction = (CallToAction) this.A02;
                PaymentsErrorActionDialog.A08((Button) this.A01, paymentsErrorActionDialog, callToAction.A00(), callToAction.A02);
                i = 1659906599;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(490442435);
                PaymentsErrorActionDialog paymentsErrorActionDialog2 = (PaymentsErrorActionDialog) this.A00;
                CallToAction callToAction2 = (CallToAction) this.A02;
                PaymentsErrorActionDialog.A08((Button) this.A01, paymentsErrorActionDialog2, callToAction2.A00(), callToAction2.A02);
                i = 1361552039;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(1073085557);
                C39226Ijs c39226Ijs = (C39226Ijs) this.A00;
                C6UO c6uo = c39226Ijs.A05;
                MZp mZpA04 = C45074LNr.A04("action_click");
                AbstractC36438HSt.A1T(c39226Ijs.A04, mZpA04);
                mZpA04.A02(ML3.PRIMARY_BUTTON);
                c6uo.A06(mZpA04);
                ((InterfaceC44458Kx0) this.A02).CDg();
                i = 1232919819;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(-263291496);
                C39226Ijs c39226Ijs2 = (C39226Ijs) this.A00;
                C6UO c6uo2 = c39226Ijs2.A05;
                MZp mZpA042 = C45074LNr.A04("action_click");
                AbstractC36438HSt.A1T(c39226Ijs2.A04, mZpA042);
                mZpA042.A02(ML3.SECONDARY_BUTTON);
                c6uo2.A06(mZpA042);
                ((InterfaceC44458Kx0) this.A02).CSR();
                i = -1817925207;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(675323913);
                C39227Ijt c39227Ijt = (C39227Ijt) this.A00;
                CallerContext callerContext = C39227Ijt.A0D;
                C6UO c6uo3 = c39227Ijt.A05;
                MZp mZpA043 = C45074LNr.A04("action_click");
                AbstractC36438HSt.A1T(c39227Ijt.A04, mZpA043);
                mZpA043.A02(ML3.PRIMARY_BUTTON);
                c6uo3.A06(mZpA043);
                ((InterfaceC44458Kx0) this.A02).CDg();
                i = 761414199;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-1879413847);
                C39227Ijt c39227Ijt2 = (C39227Ijt) this.A00;
                CallerContext callerContext2 = C39227Ijt.A0D;
                C6UO c6uo4 = c39227Ijt2.A05;
                MZp mZpA044 = C45074LNr.A04("action_click");
                AbstractC36438HSt.A1T(c39227Ijt2.A04, mZpA044);
                mZpA044.A02(ML3.SECONDARY_BUTTON);
                c6uo4.A06(mZpA044);
                ((InterfaceC44458Kx0) this.A02).CSR();
                i = -1591987927;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-444746328);
                InterfaceC44127KrX interfaceC44127KrX = (InterfaceC44127KrX) this.A01;
                Tag tag = (Tag) this.A02;
                C37324Hnb c37324Hnb = (C37324Hnb) this.A00;
                C37333Hnw c37333Hnw = (C37333Hnw) interfaceC44127KrX;
                boolean z3 = tag.A0B;
                String str4 = tag.A07;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("screen", "frx_tag_selection_screen");
                mapA0w.put("tag_name", str4);
                mapA0w.put("enabled", Boolean.toString(!z3));
                if (z3) {
                    c37324Hnb.A00(tag);
                    if (tag.A01 == null) {
                        c37333Hnw.A0A.setVisibility(8);
                    }
                } else {
                    tag.A0B = true;
                    if (c37324Hnb.A04) {
                        for (Tag tag2 : c37324Hnb.A03) {
                            if (!tag2.equals(tag)) {
                                c37324Hnb.A00(tag2);
                            }
                        }
                    }
                }
                DialogStateData dialogStateData = c37333Hnw.A0J;
                List list = dialogStateData.A0J;
                C38022I4p c38022I4p = dialogStateData.A02;
                String strA0k = (c38022I4p == null || (ht4A0J = C18N.A0J(c38022I4p, C58462jc.class, -2060497896, 177872488)) == null) ? null : ht4A0J.A0k();
                ImmutableList immutableListA01 = dialogStateData.A01();
                c37333Hnw.A08.removeAllViews();
                C37333Hnw.A01(c37333Hnw, immutableListA01, strA0k, list);
                C37333Hnw.A00(c37333Hnw);
                i = 1642761510;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(-195992600);
                C39222Ijf c39222Ijf = (C39222Ijf) this.A02;
                CallerContext callerContext3 = C39222Ijf.A0D;
                C0M4 c0m42 = c39222Ijf.A06;
                if (c0m42 == null) {
                    th = AnonymousClass001.A0O();
                    i2 = 1269512507;
                    C0DX.A0B(i2, iA05);
                    throw th;
                }
                C37652HuR c37652HuRA00 = C37652HuR.A00((C35291fi) c0m42.get());
                String str5 = c39222Ijf.A09;
                if (str5 == null) {
                    str = "fundraiserId";
                } else {
                    C2R7 c2r7 = new C2R7("fundraiser_xma_tap_attachment");
                    c2r7.A0E("pigeon_reserved_keyword_module", "fundraiser_xma");
                    if (str5.length() != 0) {
                        c2r7.A0E("fundraiser_campaign_id", str5);
                    }
                    c37652HuRA00.A03(c2r7);
                    C140926iV c140926iV2 = (C140926iV) C273418w.A0D(c39222Ijf.A0C);
                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                    Context context4 = c39222Ijf.A00;
                    if (context4 != null) {
                        c140926iV2.A0M(context4, (Uri) this.A01, fbUserSession3, "FundraiserAttachmentView.getFundraiserXmaOnClickListener");
                        i = 2112094046;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "context";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }

    public K08(int i, Object obj, Object obj2, Object obj3) {
        this.f2316$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }
}
