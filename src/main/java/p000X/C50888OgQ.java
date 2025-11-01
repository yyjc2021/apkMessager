package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rtc.localmediashare.p106ui.LocalMediaShareMirrorView;
import com.facebook.rtc.plugins.calllifecycle.callaudio.CallAudioCallLifecycle;
import com.facebook.rtc.screenshare.casttofriends.CastToFriendsDialog;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.mapbox.mapboxsdk.C0424R;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.OgQ */
/* loaded from: classes10.dex */
public final class C50888OgQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3067$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50888OgQ(Object obj, int i) {
        super(0);
        this.f3067$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:428:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x050d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
        AbstractCollection abstractCollectionA1B;
        String strA0o;
        List listA0x;
        List listA0t;
        float fA00;
        C25812CDy c25812CDy;
        boolean z;
        boolean zA03;
        C131986Jb c131986Jb;
        String str;
        C116265dO c116265dO;
        C118845ii c118845iiA00;
        C116755eB c116755eB;
        C6NL c6nl;
        String strBGU;
        String strBGU2;
        String strBGU3;
        String strBGU4;
        String strBGU5;
        C27953DGb c27953DGb;
        switch (this.f3067$t) {
            case 0:
                ((LocalMediaShareMirrorView) this.A00).A05.getValue();
                return C1CO.A08();
            case 1:
                return C18N.A0g();
            case 2:
                return ((A4V) this.A00).A00.getResources().getString(2132018603);
            case 3:
                CallAudioCallLifecycle callAudioCallLifecycle = (CallAudioCallLifecycle) this.A00;
                C0M4 c0m4 = callAudioCallLifecycle.A05.A00;
                ((C176398Lm) c0m4.get()).A06();
                C176398Lm c176398Lm = (C176398Lm) c0m4.get();
                synchronized (c176398Lm) {
                    c176398Lm.A00 = null;
                }
                CallAudioCallLifecycle.A00(callAudioCallLifecycle);
                return C0Es.A00;
            case 4:
                return this.A00;
            case 5:
                return ((Function0) this.A00).invoke();
            case 6:
                return ((ViewModelStoreOwner) ((C0K4) this.A00).getValue()).getViewModelStore();
            case 7:
                CastToFriendsDialog castToFriendsDialog = (CastToFriendsDialog) this.A00;
                FbUserSession fbUserSession = castToFriendsDialog.A01;
                Context contextRequireContext = castToFriendsDialog.requireContext();
                C24750yX.A0G(fbUserSession, 1);
                C27953DGb c27953DGb2 = new C27953DGb();
                c27953DGb2.A01 = fbUserSession;
                c27953DGb2.A00 = contextRequireContext;
                c27953DGb = c27953DGb2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case 8:
                AnonymousClass016.A01(C55287Rem.A00).getValue();
                C40818JTt c40818JTt = (C40818JTt) this.A00;
                long j = C40818JTt.A06;
                C24750yX.A0G(c40818JTt.A01, 0);
                EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A03);
                C24750yX.A0C(enumSetOf);
                return C36021h2.A02(enumSetOf, -1, false);
            case 9:
                List list = ((C24707Bk8) this.A00).A02.A00;
                boolean z2 = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((BTE) it.next()).A04) {
                                z2 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 10:
                abstractCollectionA1B = AbstractC165607oQ.A1B();
                Iterator itA10 = AbstractC22353AkE.A10(((BTQ) this.A00).A02);
                while (itA10.hasNext()) {
                    abstractCollectionA1B.add(Long.valueOf(((C190058xK) itA10.next()).A01));
                }
                return abstractCollectionA1B;
            case 11:
                return ((IdCaptureBaseActivity) this.A00).A2e().A02().AJ0();
            case 12:
                return AbstractC07540Bh.A02(((Fragment) this.A00).mView, R.id._name_removed__res_0x7f0b07a0);
            case 13:
                return AbstractC07540Bh.A02(((Fragment) this.A00).mView, R.id._name_removed__res_0x7f0b124b);
            case 14:
                return AbstractC07540Bh.A02(((Fragment) this.A00).mView, R.id._name_removed__res_0x7f0b124b);
            case 15:
                return new C27541Cwy(AnonymousClass001.A09(), new C187868si(this.A00, 31), 0L);
            case 16:
                C41998JtT c41998JtT = (C41998JtT) this.A00;
                if (c41998JtT.A0K) {
                    return C273318u.A05(c41998JtT.A03, 115550);
                }
                return null;
            case 17:
                ((C38992Ie8) this.A00).A0K.A04();
                return C0Es.A00;
            case 18:
                C38992Ie8 c38992Ie8 = (C38992Ie8) this.A00;
                C273418w.A0G(c38992Ie8.A09);
                return Boolean.valueOf(C18N.A1X(C1CO.A0A((FbUserSession) c38992Ie8.A0O.getValue()), 36317483246301775L));
            case 19:
                return AbstractC93754aD.A0M((Context) this.A00);
            case 20:
                C39061IfX.A00((C39061IfX) this.A00);
                return C0Es.A00;
            case 21:
                ((Handler) this.A00).removeCallbacksAndMessages(null);
                return C0Es.A00;
            case 22:
                Handler handlerA09 = AnonymousClass001.A09();
                handlerA09.postDelayed(new KT7((C2JG) this.A00), 1300L);
                return new C2JO(new C50888OgQ(handlerA09, 21));
            case 23:
                ((C2JG) this.A00).A01();
                return C0Es.A00;
            case 24:
                ((Future) this.A00).cancel(true);
                return C0Es.A00;
            case 25:
                C48169MvB c48169MvB = (C48169MvB) this.A00;
                C28061Ce c28061Ce = C48169MvB.A06;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c48169MvB.A02);
                C28061Ce c28061Ce2 = C48169MvB.A06;
                Set setAvC = fbSharedPreferencesA0B.AvC(c28061Ce2);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator it2 = setAvC.iterator();
                while (it2.hasNext()) {
                    hashSetA0x.add(((C4JC) it2.next()).A02(c28061Ce2));
                }
                return hashSetA0x;
            case 26:
                abstractCollectionA1B = AnonymousClass001.A0x();
                C48169MvB c48169MvB2 = (C48169MvB) this.A00;
                C28061Ce c28061Ce3 = C48169MvB.A06;
                String strA04 = C24750yX.A04(C18O.A0k(AbstractC93744aC.A0L(c48169MvB2.A03), 36874059467784489L));
                int length = strA04.length() - 1;
                int i = 0;
                boolean z3 = false;
                while (i <= length) {
                    int i2 = length;
                    if (!z3) {
                        i2 = i;
                    }
                    boolean zA1Z = ECH.A1Z(C24750yX.A00(strA04.charAt(i2), 32));
                    if (z3) {
                        if (!zA1Z) {
                            strA0o = AbstractC93754aD.A0o(length, i, strA04);
                            if (strA0o != null && strA0o.length() != 0) {
                                listA0x = AbstractC93744aC.A0x(strA0o, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                if (listA0x.isEmpty()) {
                                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                    while (listIteratorA0z.hasPrevious()) {
                                        if (C18P.A09(listIteratorA0z) != 0) {
                                            listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                        }
                                    }
                                    listA0t = C17700kr.A00;
                                } else {
                                    listA0t = C17700kr.A00;
                                }
                                String[] strArrA1b = C18N.A1b(listA0t, 0);
                                abstractCollectionA1B.addAll(AbstractC50864Ofz.A1H(strArrA1b, strArrA1b.length));
                                return abstractCollectionA1B;
                            }
                            return abstractCollectionA1B;
                        }
                        length--;
                    } else if (zA1Z) {
                        i++;
                    } else {
                        z3 = true;
                    }
                }
                strA0o = AbstractC93754aD.A0o(length, i, strA04);
                if (strA0o != null) {
                    listA0x = AbstractC93744aC.A0x(strA0o, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                    if (listA0x.isEmpty()) {
                    }
                    String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                    abstractCollectionA1B.addAll(AbstractC50864Ofz.A1H(strArrA1b2, strArrA1b2.length));
                    return abstractCollectionA1B;
                }
                return abstractCollectionA1B;
            case 27:
                ((IPQ) this.A00).A02.A01(CDT.A00);
                return null;
            case 28:
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) this.A00;
                if (!(interfaceC30055E6s instanceof C25812CDy) || (c25812CDy = (C25812CDy) interfaceC30055E6s) == null) {
                    fA00 = 0.0f;
                    if (interfaceC30055E6s instanceof C25806CDs) {
                        fA00 = 1.0f;
                    }
                } else {
                    fA00 = c25812CDy.A00();
                    if (Float.valueOf(fA00) == null) {
                    }
                }
                return Float.valueOf(fA00);
            case 29:
                FBReliableMediaMonitor fBReliableMediaMonitor = (FBReliableMediaMonitor) this.A00;
                if (fBReliableMediaMonitor.A00 == null) {
                    LAW law = new LAW(fBReliableMediaMonitor, 19);
                    C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C273418w.A0D(fBReliableMediaMonitor.A02)));
                    c1Dq.A05(law, AnonymousClass000.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
                    C28301Dr c28301DrA02 = c1Dq.A02();
                    fBReliableMediaMonitor.A00 = c28301DrA02;
                    C24750yX.A0F(c28301DrA02);
                    c28301DrA02.Cm1();
                    FBReliableMediaMonitor.A00(((FbNetworkManager) C273418w.A0D(fBReliableMediaMonitor.A03)).A0B(null, false), fBReliableMediaMonitor);
                }
                return C0Es.A00;
            case 30:
                return AbstractC10760Rg.A0x("ANDROID_", "ACCESSIBILITY", "_", ((N3S) this.A00).A01());
            case 31:
                return Boolean.valueOf(C18O.A1W(((C44876L9q) C273418w.A0D(((FbVpsController) this.A00).A0F)).A00(), C0RG.A0C));
            case 32:
                C50905Ogl c50905Ogl = (C50905Ogl) this.A00;
                C118835ih c118835ih = c50905Ogl.A0B;
                Boolean boolValueOf = Boolean.valueOf(c118835ih.A0Z());
                C50950OhW c50950OhW = c118835ih.A0H;
                C132016Je c132016Je = c50950OhW.A07;
                Boolean boolValueOf2 = Boolean.valueOf(c132016Je == null ? false : c118835ih.A06.A00().A0P(c132016Je.A0R.A0K));
                C132016Je c132016Je2 = c50950OhW.A07;
                if (c132016Je2 != null) {
                    C115635cD c115635cDA00 = c118835ih.A06.A00();
                    long j2 = c118835ih.A0W;
                    if (c132016Je2.A01() || (c116265dO = c115635cDA00.A06) == null || (c118845iiA00 = c115635cDA00.A0g.A00(j2)) == null || (c116755eB = c118845iiA00.A1N) == null || (c6nl = c116755eB.A0J) == null || c6nl.A0P.size() < 1) {
                        z = false;
                    } else {
                        QOF qofA00 = C6NL.A00(c6nl, 0);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it3 = qofA00.A03.iterator();
                        while (it3.hasNext()) {
                            QXX qxxA0Z = AbstractC50863Ofy.A0Z(it3);
                            int i3 = qxxA0Z.A05;
                            if (i3 == 1) {
                                Iterator it4 = qxxA0Z.A0D.iterator();
                                while (it4.hasNext()) {
                                    AbstractC93734aB.A1a(arrayListA0t2, it4);
                                }
                            } else if (i3 == 2) {
                                Iterator it5 = qxxA0Z.A0D.iterator();
                                while (it5.hasNext()) {
                                    AbstractC93734aB.A1a(arrayListA0t, it5);
                                }
                            }
                        }
                        arrayListA0t.isEmpty();
                        if (arrayListA0t.isEmpty()) {
                            arrayListA0t = null;
                        }
                        if (arrayListA0t2.isEmpty()) {
                            arrayListA0t2 = null;
                        }
                        if ((arrayListA0t != null || arrayListA0t2 != null) && arrayListA0t2 != null) {
                            Iterator it6 = arrayListA0t2.iterator();
                            while (it6.hasNext()) {
                                AbstractC54000QlN abstractC54000QlN = (AbstractC54000QlN) it6.next();
                                C53607QRo c53607QRo = abstractC54000QlN.A04;
                                if (c53607QRo != null) {
                                    if (c116265dO.A09(c53607QRo.A00(abstractC54000QlN.A08()), abstractC54000QlN.A05(), c132016Je2.A0R.A0K, 0L, 1L, c116265dO.A0H.abrSetting.hashUrlForUnique, c132016Je2.A0v, true, c115635cDA00.A0M.useIsCachedApproximate)) {
                                        z = true;
                                    }
                                }
                            }
                            z = false;
                        }
                    }
                }
                Boolean boolValueOf3 = Boolean.valueOf(z);
                C132016Je c132016Je3 = c50950OhW.A07;
                if (c132016Je3 != null) {
                    C115635cD c115635cDA002 = c118835ih.A06.A00();
                    zA03 = (c115635cDA002.A0g == null || (c131986Jb = c132016Je3.A0R) == null || (str = c131986Jb.A0K) == null) ? false : c115635cDA002.A0g.A03(str, c132016Je3.A0X);
                }
                Boolean boolValueOf4 = Boolean.valueOf(zA03);
                Boolean boolValueOf5 = Boolean.valueOf(c50905Ogl.A05 instanceof SurfaceView);
                HashMap map = new HashMap(5);
                map.put("was_warmed", boolValueOf);
                map.put("was_cached_approximate", boolValueOf2);
                map.put("was_audio_cached", boolValueOf3);
                map.put("was_player_ready", boolValueOf4);
                map.put("is_surfaceview", boolValueOf5);
                return Collections.unmodifiableMap(map);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Object obj = this.A00;
                C24750yX.A0G(obj, 1);
                RKX rkx = new RKX();
                rkx.A00 = AbstractC93734aB.A1C(obj);
                c27953DGb = rkx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case 34:
                C53691QWz c53691QWz = (C53691QWz) C273418w.A0D(((AbstractC54531R9s) ((C52463Pnn) this.A00).A00).A00);
                if (c53691QWz.A01) {
                    strBGU = c53691QWz.A00;
                } else {
                    strBGU = ((MobileConfigUnsafeContext) c53691QWz.A04).BGU(C1DO.A09, 72904510063903106L);
                    c53691QWz.A00 = strBGU;
                    c53691QWz.A01 = true;
                }
                if (strBGU == null) {
                    strBGU = "";
                }
                List listA0w = C18O.A0w(strBGU, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                abstractCollectionA1B = AnonymousClass001.A0t();
                Iterator it7 = listA0w.iterator();
                while (it7.hasNext()) {
                    String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it7));
                    if (!AbstractC18130li.A0Q(strA0r) && strA0r != null) {
                        abstractCollectionA1B.add(strA0r);
                    }
                }
                return abstractCollectionA1B;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                QXE qxe = (QXE) C273418w.A0D(((C53690QWy) this.A00).A00);
                if (qxe.A04) {
                    strBGU2 = qxe.A00;
                } else {
                    strBGU2 = ((MobileConfigUnsafeContext) qxe.A08).BGU(C1DO.A09, 72902826422239408L);
                    qxe.A00 = strBGU2;
                    qxe.A04 = true;
                }
                return C53690QWy.A00(strBGU2);
            case 36:
                QXE qxe2 = (QXE) C273418w.A0D(((C53690QWy) this.A00).A00);
                if (qxe2.A05) {
                    strBGU3 = qxe2.A01;
                } else {
                    strBGU3 = ((MobileConfigUnsafeContext) qxe2.A08).BGU(C1DO.A09, 72902826422370481L);
                    qxe2.A01 = strBGU3;
                    qxe2.A05 = true;
                }
                return C53690QWy.A00(strBGU3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                QXE qxe3 = (QXE) C273418w.A0D(((C53690QWy) this.A00).A00);
                if (qxe3.A06) {
                    strBGU4 = qxe3.A02;
                } else {
                    strBGU4 = ((MobileConfigUnsafeContext) qxe3.A08).BGU(C1DO.A09, 72902826422960306L);
                    qxe3.A02 = strBGU4;
                    qxe3.A06 = true;
                }
                return C53690QWy.A00(strBGU4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                QXE qxe4 = (QXE) C273418w.A0D(((C53690QWy) this.A00).A00);
                if (qxe4.A07) {
                    strBGU5 = qxe4.A03;
                } else {
                    strBGU5 = ((MobileConfigUnsafeContext) qxe4.A08).BGU(C1DO.A09, 72902826423025843L);
                    qxe4.A03 = strBGU5;
                    qxe4.A07 = true;
                }
                return C53690QWy.A00(strBGU5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((AbstractC36482HUz) this.A00).A04 = null;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return C54524R9l.A01((C54524R9l) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Surface surface = (Surface) this.A00;
                if (surface.isValid()) {
                    surface.release();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C18P.A0b(AbstractC93744aC.A0L(((C41687Jlo) this.A00).A02), 36311624939081189L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                QW6 qw6 = (QW6) C273418w.A0D(((AbstractC54528R9p) this.A00).A02);
                C24750yX.A0G(qw6, 1);
                C52387PmT c52387PmT = new C52387PmT();
                c52387PmT.A00 = qw6;
                c27953DGb = c52387PmT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case 44:
                QW6 qw62 = (QW6) C273418w.A0D(((AbstractC54528R9p) this.A00).A02);
                C24750yX.A0G(qw62, 1);
                C52388PmU c52388PmU = new C52388PmU();
                c52388PmU.A00 = qw62;
                c27953DGb = c52388PmU;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case 45:
                AbstractC54528R9p abstractC54528R9p = (AbstractC54528R9p) this.A00;
                QXW qxw = (QXW) C273418w.A0D(abstractC54528R9p.A01);
                QW6 qw63 = (QW6) C273418w.A0D(abstractC54528R9p.A02);
                C18P.A1I(qxw, qw63);
                C52465Pnp c52465Pnp = new C52465Pnp();
                c52465Pnp.A01 = qxw;
                c52465Pnp.A00 = qw63;
                c27953DGb = c52465Pnp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case 46:
                QXR qxr = (QXR) C273418w.A0D(((C51841P5y) this.A00).A01);
                C24750yX.A0G(qxr, 1);
                C52386PmS c52386PmS = new C52386PmS();
                c52386PmS.A00 = qxr;
                c27953DGb = c52386PmS;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case 47:
                C51841P5y c51841P5y = (C51841P5y) this.A00;
                QXR qxr2 = (QXR) C273418w.A0D(c51841P5y.A01);
                FbUserSession fbUserSession2 = c51841P5y.A00;
                C18P.A1I(qxr2, fbUserSession2);
                C52464Pno c52464Pno = new C52464Pno();
                c52464Pno.A01 = qxr2;
                c52464Pno.A00 = fbUserSession2;
                c27953DGb = c52464Pno;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27953DGb;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                throw ((Throwable) this.A00);
            default:
                Context context = (Context) this.A00;
                S3W s3w = new S3W(context, null, AbstractC93744aC.A1W(context) ? 1 : 0);
                s3w.A00 = C0CS.A00(context, -150.0f);
                s3w.A04 = AnonymousClass001.A0t();
                s3w.A02 = new C41617JkX(s3w, new C59931U0m(s3w, 5));
                s3w.A03 = new RunnableC54813ROf(s3w);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return s3w;
        }
    }
}
