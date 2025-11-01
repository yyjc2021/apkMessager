package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.video.gen.VideoStream;
import com.facebook.rtc.plugins.calllifecycle.callaudio.CallAudioCallLifecycle;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qL */
/* loaded from: classes5.dex */
public final class C186628qL extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f445$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186628qL(Object obj, int i) {
        super(0);
        this.f445$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0287  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        String strA00;
        switch (this.f445$t) {
            case 0:
                return C18P.A0b(C1CO.A08(), 36324110380324035L);
            case 1:
                return Long.valueOf(C18N.A0B(C1CO.A08(), 36599383425356794L));
            case 2:
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315705129314276L);
                final C185738oN c185738oN = (C185738oN) ((C8oM) this.A00).A00.A00.get();
                C24750yX.A0G(c185738oN, 4);
                if (!zAc4) {
                    return new AGP();
                }
                final C185748oO c185748oO = new C185748oO();
                return new InterfaceC22224Ai1(c185748oO, c185738oN) { // from class: X.8oP
                    public final C185738oN A00;
                    public final C185748oO A01;
                    public final Set A02 = new LinkedHashSet();

                    {
                        this.A00 = c185738oN;
                        this.A01 = c185748oO;
                    }

                    public static final int A00(Integer num) {
                        C24750yX.A0G(num, 0);
                        switch (num.intValue()) {
                            case 3:
                            case 4:
                                return 816061304;
                            default:
                                return 816066612;
                        }
                    }

                    public static final String A01(Integer num) {
                        C24750yX.A0G(num, 0);
                        switch (num.intValue()) {
                            case 0:
                            case 3:
                                return "1p";
                            case 1:
                            default:
                                return "group";
                            case 2:
                                return "group_join";
                        }
                    }

                    @Override // p000X.InterfaceC22224Ai1
                    public InterfaceC22336Ajx BKZ(Long l) {
                        C185738oN c185738oN2 = this.A00;
                        long jLongValue = l != null ? l.longValue() : -1L;
                        c185738oN2.A00.A00.get();
                        C4D5 c4d5A00 = C94794cD.A05.A00().A00(jLongValue);
                        return c4d5A00 == null ? new C8LH() : new C90P(c4d5A00);
                    }

                    @Override // p000X.InterfaceC22224Ai1
                    public void Bse() {
                        C185748oO c185748oO2 = this.A01;
                        c185748oO2.A02 = true;
                        c185748oO2.A00 = 0;
                        c185748oO2.A01 = 0;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
                    @Override // p000X.InterfaceC22224Ai1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CRE(AbstractC186988qx abstractC186988qx, Long l) {
                        ArrayList arrayList;
                        C185748oO c185748oO2 = this.A01;
                        InterfaceC22336Ajx interfaceC22336AjxBKZ = BKZ(l);
                        InterfaceC881448s interfaceC881448s = State.CONVERTER;
                        C24750yX.A0D(interfaceC881448s);
                        State state = (State) abstractC186988qx.A05(interfaceC881448s);
                        if (state != null) {
                            int i = state.callState;
                            if (i == 3 || i == 4) {
                                c185748oO2.A02 = true;
                                c185748oO2.A00 = 0;
                                c185748oO2.A01 = 0;
                                return;
                            }
                            if (i == 2) {
                                InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
                                C24750yX.A0D(interfaceC881448s2);
                                Object objA05 = abstractC186988qx.A05(interfaceC881448s2);
                                if (objA05 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                CallModel callModel = (CallModel) objA05;
                                int i2 = callModel.inCallState;
                                if (i2 != c185748oO2.A00 && (i2 == 1 || i2 == 7)) {
                                    interfaceC22336AjxBKZ.AHB("signaling_connected");
                                }
                                int i3 = callModel.selfParticipant.state;
                                if (c185748oO2.A02 && (i2 == 1 || i2 == 7)) {
                                    ArrayList arrayList2 = callModel.remoteParticipants;
                                    C24750yX.A0B(arrayList2);
                                    if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                                        interfaceC22336AjxBKZ.DD6("remote_first_frame_rendered");
                                        arrayList = callModel.selfParticipant.mediaState.videoStreams;
                                        if (arrayList != null) {
                                            interfaceC22336AjxBKZ.DD6("self_first_frame_rendered");
                                            c185748oO2.A02 = false;
                                        }
                                    } else {
                                        Iterator it = arrayList2.iterator();
                                        loop1: while (it.hasNext()) {
                                            CallParticipant callParticipant = (CallParticipant) it.next();
                                            ArrayList arrayList3 = callParticipant.mediaState.videoStreams;
                                            if (arrayList3 != null && !arrayList3.isEmpty()) {
                                                ArrayList arrayList4 = callParticipant.mediaState.videoStreams;
                                                C24750yX.A0B(arrayList4);
                                                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                                                    Iterator it2 = arrayList4.iterator();
                                                    while (it2.hasNext()) {
                                                        if (((VideoStream) it2.next()).streamState == 3) {
                                                            break loop1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        interfaceC22336AjxBKZ.DD6("remote_first_frame_rendered");
                                        arrayList = callModel.selfParticipant.mediaState.videoStreams;
                                        if (arrayList != null || arrayList.isEmpty()) {
                                            interfaceC22336AjxBKZ.DD6("self_first_frame_rendered");
                                            c185748oO2.A02 = false;
                                        } else {
                                            ArrayList arrayList5 = callModel.selfParticipant.mediaState.videoStreams;
                                            C24750yX.A0B(arrayList5);
                                            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                                                Iterator it3 = arrayList5.iterator();
                                                while (it3.hasNext()) {
                                                    if (((VideoStream) it3.next()).streamState == 3) {
                                                        break;
                                                    }
                                                }
                                                interfaceC22336AjxBKZ.DD6("self_first_frame_rendered");
                                                c185748oO2.A02 = false;
                                            }
                                        }
                                    }
                                }
                                if (i3 != c185748oO2.A01) {
                                    if (i2 == 1 && i3 == 5) {
                                        interfaceC22336AjxBKZ.DD6("remote_first_frame_rendered");
                                    } else if (i3 == 7) {
                                    }
                                    interfaceC22336AjxBKZ.AHB("media_connected");
                                }
                                c185748oO2.A00 = i2;
                                c185748oO2.A01 = callModel.selfParticipant.state;
                            }
                        }
                    }

                    @Override // p000X.InterfaceC22224Ai1
                    public InterfaceC22336Ajx DCF(Boolean bool, boolean z2, boolean z3) {
                        Integer num = z2 ? C0RG.A0Y : C0RG.A0N;
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        int iA00 = A00(num);
                        String strA01 = A01(num);
                        C125245uy c125245uyA03 = ((C125205uu) this.A00.A00.A00.get()).A03(iA00);
                        if (boolValueOf != null) {
                            c125245uyA03.Bib("is_video", boolValueOf.booleanValue());
                        }
                        c125245uyA03.Bia("call_type", strA01);
                        c125245uyA03.Bib("is_rsys", true);
                        c125245uyA03.Bib("is_multiway", true);
                        c125245uyA03.A7e("call_ui_shown");
                        c125245uyA03.A7e("signaling_connected");
                        c125245uyA03.A7e("media_connected");
                        c125245uyA03.A7e("self_first_frame_rendered");
                        c125245uyA03.A7e("remote_first_frame_rendered");
                        return new C90P(c125245uyA03);
                    }

                    @Override // p000X.InterfaceC22224Ai1
                    public InterfaceC22336Ajx DCI(Boolean bool, boolean z2) {
                        Integer num = C0RG.A0C;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        C24750yX.A0G(num, 1);
                        int iA00 = A00(num);
                        String strA01 = A01(num);
                        C125245uy c125245uyA03 = ((C125205uu) C273418w.A0D(this.A00.A00)).A03(iA00);
                        if (boolValueOf != null) {
                            c125245uyA03.Bib("is_video", boolValueOf.booleanValue());
                        }
                        c125245uyA03.Bia("call_type", strA01);
                        c125245uyA03.Bib("is_rsys", true);
                        if (bool != null) {
                            c125245uyA03.Bib("is_multiway", bool.booleanValue());
                        }
                        c125245uyA03.A7e("call_ui_shown");
                        c125245uyA03.A7e("signaling_connected");
                        c125245uyA03.A7e("media_connected");
                        c125245uyA03.A7e("self_first_frame_rendered");
                        c125245uyA03.A7e("remote_first_frame_rendered");
                        return new C90P(c125245uyA03);
                    }

                    @Override // p000X.InterfaceC22224Ai1
                    public InterfaceC22336Ajx DCY(Boolean bool, boolean z2, boolean z3) {
                        Integer num = z2 ? C0RG.A01 : C0RG.A00;
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        int iA00 = A00(num);
                        String strA01 = A01(num);
                        C125245uy c125245uyA03 = ((C125205uu) this.A00.A00.A00.get()).A03(iA00);
                        if (boolValueOf != null) {
                            c125245uyA03.Bib("is_video", boolValueOf.booleanValue());
                        }
                        c125245uyA03.Bia("call_type", strA01);
                        c125245uyA03.Bib("is_rsys", true);
                        c125245uyA03.Bib("is_multiway", true);
                        int iIntValue = num.intValue();
                        c125245uyA03.A7e("call_ui_shown");
                        if (iIntValue != 0) {
                            c125245uyA03.A7e("signaling_connected");
                            c125245uyA03.A7e("media_connected");
                        } else {
                            c125245uyA03.A7e("signaling_connected");
                        }
                        if (C24750yX.areEqual(boolValueOf, true)) {
                            c125245uyA03.A7e("self_first_frame_rendered");
                        }
                        return new C90P(c125245uyA03);
                    }
                };
            case 3:
                C1BN.A0A();
                return AbstractC203749lv.A00((C185738oN) C273418w.A0D(((C8oM) this.A00).A00), C18N.A1X(C1CO.A08(), 36315705129445349L));
            case 4:
                z = !((C174218Bn) ((CallAudioCallLifecycle) this.A00).A09.A00.get()).A08 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342167252738004405L);
                return Boolean.valueOf(z);
            case 5:
                return Long.valueOf(C18N.A0B(C1CO.A08(), 36598511546536515L));
            case 6:
                return C18P.A0b(C1CO.A08(), 36317036569767930L);
            case 7:
                final InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
                return new Object(interfaceC111315Jt) { // from class: X.5ga
                    public final InterfaceC111315Jt A00;

                    {
                        this.A00 = interfaceC111315Jt;
                    }
                };
            case 8:
                FbVpsController fbVpsController = (FbVpsController) this.A00;
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341933758422963L)) {
                    strA00 = AbstractC203899mA.A00();
                    if (strA00.length() <= 0 || strA00.equals("original_audio")) {
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339597297912030L)) {
                            String strBGH = C273418w.A0B(fbVpsController.A0D).BGH(C18O.A0K(AbstractC28041Cc.A04.A06("fb_shorts/"), "audio_dubbing_selected_language"));
                            if (strBGH == null) {
                                strBGH = "";
                            }
                            if (strBGH.length() > 0) {
                                return strBGH;
                            }
                        }
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) fbVpsController.A0D.A00.get();
                        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("language_switcher/").A06("application_locale");
                        C24750yX.A0C(c4jcA06);
                        String strBGH2 = fbSharedPreferences.BGH((C28051Cd) c4jcA06);
                        strA00 = strBGH2 != null ? strBGH2 : "";
                        if (strA00.length() == 0) {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            C24750yX.A0C(language);
                            return language;
                        }
                    }
                }
                return strA00;
            case 9:
                FbVpsController fbVpsController2 = (FbVpsController) this.A00;
                FbUserSession fbUserSession3 = C19p.A07;
                C0M4 c0m4 = fbVpsController2.A0O.A00;
                C1BN.A06((InterfaceC90234Iy) c0m4.get());
                if (!C18N.A1X(C1CO.A03(), 72339597297780956L) && !C273418w.A0B(C3MD.A01).Ac7(AbstractC189088vZ.A0H, true)) {
                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c0m4.get());
                    C188408uR c188408uR = C188408uR.A00;
                    C24750yX.A0G(fbUserSessionA06, 0);
                    if (!(!C24750yX.areEqual(c188408uR.A00(), "Off"))) {
                    }
                    return Boolean.valueOf(z);
                }
                return Boolean.valueOf(z);
            case 10:
                return Integer.valueOf((int) (((C99234kL) C273418w.A0D(((FbVpsController) this.A00).A06)).A01() * 100.0f));
            case 11:
                int iIntValue = ((C99234kL) C273418w.A0D(((FbVpsController) this.A00).A06)).A02().intValue();
                z = true;
                if (iIntValue != 4 && iIntValue != 3 && iIntValue != 5 && iIntValue != 6) {
                }
                return Boolean.valueOf(z);
            case 12:
                return Double.valueOf(((C86093zc) C273418w.A0D(((FbVpsController) this.A00).A0A)).A00().A01.availMem / 1048576.0f);
            case 13:
                C1LF c1lf = new C1LF();
                c1lf.A04(((FbVpsController) this.A00).A02);
                return c1lf;
            case 14:
                return new C197829Ve((C89C) this.A00);
            case 15:
                AbstractC272018e.A05(68546);
                C144526oy c144526oy = (C144526oy) this.A00;
                return C210219zW.A00(c144526oy.A09.A0C, c144526oy.A05, c144526oy.A0A);
            case 16:
                Context contextA002 = FbInjector.A00();
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                FbUserSession fbUserSession4 = C19p.A07;
                C1BN.A06(interfaceC90234Iy3);
                ThreadKey threadKey = ((C146846tF) this.A00).A05;
                z = false;
                if (threadKey != null && threadKey.A12()) {
                }
                return Boolean.valueOf(z);
            case 17:
                C71Y c71y = (C71Y) this.A00;
                Context context = c71y.A00.getContext();
                C24750yX.A0C(context);
                C1513172d c1513172d = new C1513172d(context, c71y.A01, c71y.A04, c71y.A07, false, false);
                c1513172d.A07(c71y.A03);
                return c1513172d;
            case 18:
                return Integer.valueOf(AbstractC165627oS.A05(((C71Y) this.A00).A00.getContext()));
            case 19:
                AbstractC272018e.A05(67895);
                C140626hx c140626hx = (C140626hx) this.A00;
                return new C169497w3(c140626hx.AZ5(), c140626hx.Ao4(), (InterfaceC22036AeY) ((C149256xQ) c140626hx.A07).A01().getValue(), c140626hx.Af7());
            case 20:
            case 21:
                C140626hx c140626hx2 = (C140626hx) this.A00;
                InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx2.Ar1();
                ThreadKey threadKeyBIw = c140626hx2.BIw();
                Context contextAZ5 = c140626hx2.AZ5();
                FbUserSession fbUserSessionAo4 = c140626hx2.Ao4();
                C4H5 c4h5Adn = c140626hx2.Adn();
                Integer num = C0RG.A01;
                return new C186028pK(contextAZ5, new C186018pJ(contextAZ5, fbUserSessionAo4, threadKeyBIw, c4h5Adn, interfaceC90084IgAr1, num), c140626hx2.BMt(), c140626hx2.Af7(), num);
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 29:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return this.A00;
            case 27:
                C140626hx c140626hx3 = (C140626hx) this.A00;
                return new ANL(((C1279761b) AbstractC29061Hl.A06(c140626hx3.Ao4(), 68552)).Aid(c140626hx3.BIw()).A01);
            case 28:
                C140626hx c140626hx4 = (C140626hx) this.A00;
                return new C170317xO(c140626hx4.AZ5(), c140626hx4.Ar1().BjJ(), c140626hx4.Ao4(), c140626hx4.BIw());
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
                return ((C149256xQ) ((C186848qi) this.A00).A07).A0L.getValue();
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 44:
                return new C1726084h(((C140626hx) this.A00).Amx());
            case 34:
                return new ANK((InterfaceC22270Aiq) AbstractC272018e.A05(68525), ((C140626hx) this.A00).Af7());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((InterfaceC22255Aib) ((C186848qi) this.A00).A08()).BJo();
            case 36:
                return new ANI(((C140626hx) this.A00).BIw());
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C140626hx c140626hx5 = (C140626hx) this.A00;
                return new ANT(c140626hx5.BIw(), c140626hx5.Adn(), c140626hx5.BIu(), c140626hx5.Af7());
            case 46:
                C140626hx c140626hx6 = (C140626hx) this.A00;
                return new C27284Crx(c140626hx6.BIw(), c140626hx6.B96(), c140626hx6.Ar1(), new C187238rR(c140626hx6, 8));
            case 47:
                return ((C50722Lj) C272118f.A01(67578)).A0C(((C166737qk) this.A00).A00, 223050186);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C140626hx c140626hx7 = (C140626hx) this.A00;
                return new C186018pJ(c140626hx7.AZ5(), c140626hx7.Ao4(), c140626hx7.BIw(), c140626hx7.Adn(), c140626hx7.Ar1(), C0RG.A00);
            case 49:
                C170107x3 c170107x3 = (C170107x3) AbstractC272018e.A05(68198);
                C140626hx c140626hx8 = (C140626hx) this.A00;
                Context contextAZ52 = c140626hx8.AZ5();
                ThreadKey threadKeyBIw2 = c140626hx8.BIw();
                return new C170117x4(contextAZ52, c140626hx8.Ao0(), c140626hx8.Ao4(), c140626hx8.BJK(), threadKeyBIw2, c170107x3, c140626hx8.Adn(), c140626hx8.Af7(), c140626hx8.Ar1());
        }
    }
}
