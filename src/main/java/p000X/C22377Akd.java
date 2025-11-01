package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.xma.template.activity.youtube.GenericXmaYoutubePlayerScreenActivity;
import com.facebook.messenger.plugins.entityenrichmentplugin.EntityEnrichmentPluginPostmailbox;
import com.facebook.mqtt.service.XplatNativeClientWrapper;
import com.facebook.mqtt.service.XplatServiceDelegate;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Akd */
/* loaded from: classes6.dex */
public final class C22377Akd extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f859$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22377Akd(Object obj, int i) {
        super(0);
        this.f859$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static C41894JrF A00(C22377Akd c22377Akd) {
        return ((TH3) c22377Akd.A00).A00();
    }

    public static Object A01(C22377Akd c22377Akd, int i) {
        switch (i) {
            case 1:
                GenericXmaYoutubePlayerScreenActivity.A1B((GenericXmaYoutubePlayerScreenActivity) c22377Akd.A00);
                break;
            case 2:
                AbstractC22352AkD.A1V(c22377Akd.A00, C272118f.A01(66024));
                break;
            case 3:
                return new C54194Qy3(AbstractC22353AkE.A0C(c22377Akd.A00));
            case 4:
                return AbstractC22359AkK.A0G(c22377Akd.A00);
            default:
                return AbstractC22353AkE.A0t(c22377Akd.A00);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:304:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x041c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C41894JrF c41894JrFA00;
        boolean z;
        String strA0v;
        Integer num;
        Long lA0l;
        long jLongValue;
        C4A5 c4a5A00;
        long j;
        boolean z2;
        InterfaceC55955RtB c28298DTs;
        String str;
        String str2;
        String strValueOf;
        int i = this.f859$t;
        switch (i) {
            case 0:
                AbstractC65232xP abstractC65232xP = (AbstractC65232xP) this.A00;
                abstractC65232xP.A01.flowEndSuccess(abstractC65232xP.A00);
                abstractC65232xP.A00 = 0L;
                return C0Es.A00;
            case 1:
            case 2:
            case 3:
            case 4:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 46:
            default:
                return A01(this, i);
            case 5:
                D31 d31 = (D31) AbstractC22354AkF.A0w(this.A00);
                if (d31 != null) {
                    C273418w.A0C(d31.A00).markerEnd(385616191, AnonymousClass001.A01(d31.A01.BMe(D31.A02[1])), (short) 4);
                }
                return C0Es.A00;
            case 6:
                C1075453g c1075453g = (C1075453g) this.A00;
                if (AbstractC22352AkD.A0m(c1075453g) == null) {
                    D31 d312 = (D31) AbstractC272018e.A05(83080);
                    C273418w.A0C(d312.A00).markerStart(385616191, AnonymousClass001.A01(d312.A01.BMe(D31.A02[1])));
                    c1075453g.A01(d312);
                }
                return AbstractC22352AkD.A0K(new C22377Akd(c1075453g, 5));
            case 7:
                ((C24555Bhg) this.A00).A03.A03.A00();
                return AnonymousClass001.A0K();
            case 8:
                return ((EntityEnrichmentPluginPostmailbox) this.A00).generateLocalDbFilePath();
            case 9:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 10:
                return new C1071551n((Fragment) this.A00);
            case 11:
                C25012Bp3 c25012Bp3 = (C25012Bp3) this.A00;
                float f = C25012Bp3.A05;
                return c25012Bp3.A03;
            case 12:
                ((C2JG) this.A00).A05(C29917E1k.A00);
                return C0Es.A00;
            case 13:
                C58042ip c58042ip = (C58042ip) this.A00;
                c58042ip.A05.A01();
                c58042ip.A06.A00();
                InterfaceC76563fY interfaceC76563fY = c58042ip.A0C;
                c58042ip.A0C = null;
                if (interfaceC76563fY != null) {
                    interfaceC76563fY.stop();
                }
                return C0Es.A00;
            case 14:
                InterfaceC76563fY interfaceC76563fY2 = ((C58042ip) this.A00).A0C;
                if (interfaceC76563fY2 != null) {
                    interfaceC76563fY2.onNetworkAvailable();
                }
                return C0Es.A00;
            case 15:
            case 16:
                InterfaceC76563fY interfaceC76563fY3 = ((C58042ip) this.A00).A0C;
                if (interfaceC76563fY3 != null) {
                    interfaceC76563fY3.onNetworkUnavailable();
                }
                return C0Es.A00;
            case 17:
                XplatServiceDelegate xplatServiceDelegate = (XplatServiceDelegate) this.A00;
                C2NU c2nu = XplatServiceDelegate.A04;
                XplatNativeClientWrapper xplatNativeClientWrapper = new XplatNativeClientWrapper();
                xplatNativeClientWrapper.addObservers(xplatServiceDelegate.A0P());
                return xplatNativeClientWrapper;
            case 18:
                ((C42113Jvg) this.A00).A02 = true;
                return AbstractC272018e.A05(132500);
            case 19:
                FbUserSession fbUserSession = C19p.A07;
                return C273418w.A04(((C27178Cq9) this.A00).A00);
            case 20:
                c41894JrFA00 = A00(this);
                z = true;
                strA0v = C18N.A0v(C41894JrF.A00(c41894JrFA00), 72902190767145004L);
                switch (strA0v.hashCode()) {
                    case -1078030475:
                        if (strA0v.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM)) {
                            num = z ? C0RG.A15 : C0RG.A1G;
                            lA0l = C18N.A0l(JCN.A00(num));
                            break;
                        }
                        lA0l = null;
                        break;
                    case -513759620:
                        if (strA0v.equals("extraExtraShort")) {
                            num = z ? C0RG.A01 : C0RG.A0C;
                            lA0l = C18N.A0l(JCN.A00(num));
                            break;
                        }
                        lA0l = null;
                        break;
                    case -253540692:
                        if (strA0v.equals("extraLong")) {
                            num = z ? C0RG.A03 : C0RG.A04;
                            lA0l = C18N.A0l(JCN.A00(num));
                            break;
                        }
                        lA0l = null;
                        break;
                    case 3327612:
                        if (strA0v.equals("long")) {
                            num = z ? C0RG.A1O : C0RG.A02;
                            lA0l = C18N.A0l(JCN.A00(num));
                            break;
                        }
                        lA0l = null;
                        break;
                    case 109413500:
                        if (strA0v.equals("short")) {
                            num = z ? C0RG.A0j : C0RG.A0u;
                            lA0l = C18N.A0l(JCN.A00(num));
                            break;
                        }
                        lA0l = null;
                        break;
                    case 736430668:
                        if (strA0v.equals("extraShort")) {
                            num = z ? C0RG.A0N : C0RG.A0Y;
                            lA0l = C18N.A0l(JCN.A00(num));
                            break;
                        }
                        lA0l = null;
                        break;
                    default:
                        lA0l = null;
                        break;
                }
                jLongValue = lA0l == null ? lA0l.longValue() : 400L;
                return Long.valueOf(jLongValue);
            case 21:
                c41894JrFA00 = A00(this);
                z = false;
                strA0v = C18N.A0v(C41894JrF.A00(c41894JrFA00), 72902190767145004L);
                switch (strA0v.hashCode()) {
                    case -1078030475:
                        break;
                    case -513759620:
                        break;
                    case -253540692:
                        break;
                    case 3327612:
                        break;
                    case 109413500:
                        break;
                    case 736430668:
                        break;
                }
                if (lA0l == null) {
                }
                return Long.valueOf(jLongValue);
            case 22:
                jLongValue = C18N.A0B(C41894JrF.A00(A00(this)), 72620715798102096L);
                if (jLongValue < 0) {
                    jLongValue = Long.MAX_VALUE;
                }
                return Long.valueOf(jLongValue);
            case 23:
                C41894JrF c41894JrFA002 = A00(this);
                return Long.valueOf(C18N.A0B(C41894JrF.A00(c41894JrFA002), C18N.A1X(C41894JrF.A00(c41894JrFA002), 72339240821719536L) ? 72620715798495313L : 72620715797512271L));
            case 24:
                return A00(this).A02(false);
            case 25:
                return A00(this).A02(true);
            case 26:
                TH3 th3 = (TH3) this.A00;
                return Integer.valueOf(AbstractC81593qX.A04(C18N.A0F(th3.A05), th3.A0Q.getValue() == EnumC39819IvQ.A02 ? 160 : C18N.A08(C41894JrF.A00(th3.A00()), 72620715792072779L)));
            case 27:
                return Integer.valueOf(AbstractC81593qX.A04(C18N.A0F(((TH3) this.A00).A05), C18N.A08(C41894JrF.A00(r1.A00()), 72620715792007242L)));
            case 28:
                c4a5A00 = C41894JrF.A00(A00(this));
                j = 72620715792203853L;
                return AbstractC22359AkK.A0v(c4a5A00, j);
            case 29:
                c4a5A00 = C41894JrF.A00(A00(this));
                j = 72620715792138316L;
                return AbstractC22359AkK.A0v(c4a5A00, j);
            case 30:
                C41894JrF c41894JrFA003 = A00(this);
                if (C18N.A1X(C41894JrF.A00(c41894JrFA003), 72339240813461959L)) {
                    z2 = C18N.A1X(C41894JrF.A00(c41894JrFA003), 72339223636738376L);
                }
                return Boolean.valueOf(z2);
            case 31:
            case 32:
                boolean zLoadLibrary = C20050pB.loadLibrary("executorch");
                return new C46107LqW(zLoadLibrary, zLoadLibrary ? StrictModeDI.empty : "Failed to load executorch so library", C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C54424R5g((R71) this.A00);
            case 34:
                return new C54422R5e((R71) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C54423R5f((ValueMapFilterModel) this.A00);
            case 36:
                return new C54425R5h((R71) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new C54426R5i((ValueMapFilterModel) ((C03G) this.A00).element);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                B3a b3a = (B3a) this.A00;
                return AbstractC26542CfQ.A00(b3a.A03, new C28303DTx(), b3a.A04);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 47:
                return AbstractC22360AkL.A0I(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Fragment fragment = (Fragment) this.A00;
                return C1g4.A01(fragment, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(fragment, 65552));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                CD4 cd4 = (CD4) this.A00;
                C0K4 c0k4 = cd4.A04;
                c0k4.getValue();
                if (C18N.A1X(C1CO.A08(), 36325544899402333L)) {
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                    String strA15 = cd4.A15();
                    if (strA15 == null) {
                        strA15 = "FB4A";
                    }
                    c28298DTs = new C28299DTt(fbUserSessionA0C, strA15);
                } else {
                    c28298DTs = new C28298DTs();
                }
                InterfaceC55955RtB interfaceC55955RtB = c28298DTs;
                Bundle bundle = cd4.mArguments;
                C34415GQg c34415GQgA00 = C34415GQg.A00(bundle != null ? bundle.getBundle("utm") : null);
                C0GK c0gk = new C0GK();
                AbstractC26202CYj abstractC26202CYjA12 = cd4.A12();
                C24750yX.A0G(abstractC26202CYjA12, 0);
                c0gk.putAll(AbstractC93754aD.A0y("app_name_to_install", abstractC26202CYjA12.A01(), C18N.A17("package_name_to_install", abstractC26202CYjA12.A00())));
                c0gk.putAll(AbstractC33460Fpz.A00(c34415GQgA00));
                Context contextRequireContext = cd4.requireContext();
                Configuration configuration = Resources.getSystem().getConfiguration();
                C24750yX.A0C(configuration);
                String strA03 = D9R.A03(configuration);
                Configuration configuration2 = Resources.getSystem().getConfiguration();
                C24750yX.A0C(configuration2);
                String strA02 = D9R.A02(configuration2);
                Configuration configurationA0A = AbstractC165617oR.A0A(contextRequireContext);
                C24750yX.A0C(configurationA0A);
                String strA032 = D9R.A03(configurationA0A);
                Configuration configurationA0A2 = AbstractC165617oR.A0A(contextRequireContext);
                C24750yX.A0C(configurationA0A2);
                String strA022 = D9R.A02(configurationA0A2);
                try {
                    int i2 = AbstractC165617oR.A0A(contextRequireContext).uiMode & 48;
                    str = i2 != 16 ? i2 != 32 ? "system" : "dark" : "light";
                } catch (Exception unused) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                try {
                    int i3 = Resources.getSystem().getConfiguration().uiMode & 48;
                    str2 = i3 != 16 ? i3 != 32 ? "system" : "dark" : "light";
                } catch (Exception unused2) {
                    str2 = XplatRemoteAsset.UNKNOWN;
                }
                String strA01 = D9R.A01(contextRequireContext);
                String strA00 = D9R.A00(contextRequireContext);
                try {
                    int layoutDirection = AbstractC165617oR.A0A(contextRequireContext).getLayoutDirection();
                    strValueOf = layoutDirection != 0 ? layoutDirection != 1 ? layoutDirection != 2 ? layoutDirection != 3 ? String.valueOf(layoutDirection) : "locale" : "inherit" : "rtl" : "ltr";
                } catch (Exception unused3) {
                    strValueOf = XplatRemoteAsset.UNKNOWN;
                }
                C24750yX.A0G(strA01, 7);
                C0GK c0gk2 = new C0GK();
                c0gk2.put("system_language_locale", strA03);
                c0gk2.put("system_country_locale", strA02);
                c0gk2.put("application_language_locale", strA032);
                c0gk2.put("application_country_locale", strA022);
                c0gk2.put("application_theme", str);
                c0gk2.put("system_theme", str2);
                c0gk2.put("application_resolution", strA01);
                c0gk2.put("application_density_qualifier", strA00);
                c0gk2.put("application_layout_direction", strValueOf);
                c0gk.putAll(c0gk2.A06());
                c0gk.put("application_theme", AbstractC41929Jru.A03(cd4.requireContext()) ? "dark" : "light");
                return new QOE(interfaceC55955RtB, cd4.A03, cd4.A16(), c0gk.A06());
            case 44:
                CD3 cd3 = (CD3) this.A00;
                Context contextRequireContext2 = cd3.requireContext();
                Object value = ((CD4) cd3).A04.getValue();
                Object value2 = ((CHM) cd3).A04.getValue();
                Object value3 = cd3.A06.getValue();
                C18Q.A0W(value, value2, value3);
                return AbstractC22362AkN.A08(C23135Axm.class, C18N.A10(), new C22428AlS(8, contextRequireContext2, value, value2, value3));
        }
    }
}
