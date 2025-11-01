package p000X;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.media.Ringtone;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.conditionalworker.ConditionalWorkerManager;
import com.facebook.http.networkstatelogger.NetworkStateLogger;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rtc.plugins.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187628sF implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f516$t;
    public final Object A00;

    public C187628sF(Object obj, int i) {
        this.f516$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f7  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) throws Throwable {
        int iA04;
        int i;
        ConditionalWorkerManager conditionalWorkerManager;
        EnumC106214yv enumC106214yvA00;
        C49Y c49y;
        Intent intentA08;
        double doubleExtra;
        boolean z;
        KeyguardManager keyguardManager;
        boolean zA1V;
        switch (this.f516$t) {
            case 0:
                iA04 = C18P.A04(intent, 1549863458);
                int intExtra = intent.getIntExtra("event", AbstractC58222jC.A00(C0RG.A0N));
                NetChecker netChecker = (NetChecker) this.A00;
                Integer numA01 = AbstractC58222jC.A01(intExtra);
                C24750yX.A0C(numA01);
                NetChecker.A01(netChecker, numA01);
                i = 1821345618;
                break;
            case 1:
                iA04 = C0D8.A00(-2029918653);
                C105944yT c105944yT = (C105944yT) this.A00;
                EnumC106214yv enumC106214yvA002 = C105944yT.A00(c105944yT);
                EnumC106214yv enumC106214yv = c105944yT.A06;
                if (enumC106214yvA002 == null) {
                    if (enumC106214yv != null) {
                        enumC106214yvA002 = null;
                        c105944yT.A06 = enumC106214yvA002;
                        conditionalWorkerManager = c105944yT.A05;
                        enumC106214yvA00 = C105944yT.A00(conditionalWorkerManager.A06);
                        if (ConditionalWorkerManager.A00(conditionalWorkerManager, enumC106214yvA00 != null ? "DISCONNECTED" : enumC106214yvA00.name())) {
                            conditionalWorkerManager.A01("on_network_changed");
                        }
                    }
                    i = 1377701628;
                    break;
                } else {
                    if (!enumC106214yvA002.equals(enumC106214yv)) {
                        c105944yT.A06 = enumC106214yvA002;
                        conditionalWorkerManager = c105944yT.A05;
                        enumC106214yvA00 = C105944yT.A00(conditionalWorkerManager.A06);
                        if (ConditionalWorkerManager.A00(conditionalWorkerManager, enumC106214yvA00 != null ? "DISCONNECTED" : enumC106214yvA00.name())) {
                        }
                    }
                    i = 1377701628;
                }
            case 2:
                iA04 = C0D8.A00(1058273191);
                NetworkStateLogger networkStateLogger = (NetworkStateLogger) this.A00;
                if (!networkStateLogger.A0C) {
                    i = -47896117;
                    break;
                } else {
                    String action = intent.getAction();
                    Preconditions.checkNotNull(action);
                    if (action.equals(AbstractC93724aA.A00(1029))) {
                        networkStateLogger.A07 = "INET_CHANGE";
                        networkStateLogger.A0A = AnonymousClass001.A1P(intent.getIntExtra("INET_CONDITION", -1), 100);
                    } else {
                        networkStateLogger.A07 = "NETWORK_CHANGE";
                    }
                    synchronized (networkStateLogger) {
                        if (networkStateLogger.A0C) {
                            NetworkStateLogger.A00(networkStateLogger);
                        }
                    }
                    i = 1293139229;
                    break;
                }
            case 3:
                iA04 = C0D8.A00(-409165008);
                C5OB c5ob = (C5OB) this.A00;
                AnonymousClass289 anonymousClass289 = C5OB.A0H;
                if (!c5ob.A02) {
                    C5OB.A03(c5ob.A05, c5ob, AnonymousClass000.A00(94));
                }
                i = 557077790;
                break;
            case 4:
                iA04 = C0D8.A00(-1602277839);
                C24750yX.A0G(intent, 1);
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra != null) {
                    C113035Rq c113035Rq = (C113035Rq) this.A00;
                    if (parcelableArrayListExtra.contains(c113035Rq.A07)) {
                        c113035Rq.A00();
                    }
                }
                i = -1216420175;
                break;
            case 5:
                iA04 = C0D8.A00(1502198879);
                C24750yX.A0G(intent, 1);
                C117685g6.A02((C117685g6) this.A00, intent.getAction());
                i = 89382045;
                break;
            case 6:
                iA04 = C0D8.A00(333865400);
                C117235fD c117235fD = (C117235fD) this.A00;
                ImmutableSet immutableSet = C117235fD.A0Q;
                MediaResource mediaResource = (MediaResource) intent.getParcelableExtra("resource");
                GLD gldA01 = GLD.A01(mediaResource);
                String action2 = intent.getAction();
                if (AbstractC93724aA.A00(138).equals(action2) || AbstractC93724aA.A00(320).equals(action2)) {
                    c49y = c117235fD.A03;
                    intentA08 = AnonymousClass001.A08("com.facebook.orca.media.upload.PROCESS_MEDIA_COMPLETE");
                    intentA08.putExtra("resource", mediaResource);
                } else {
                    double doubleExtra2 = 0.0d;
                    if (AbstractC93724aA.A00(137).equals(action2)) {
                        doubleExtra = intent.getDoubleExtra(MDo.__redex_internal_original_name, 0.0d);
                    } else if (AbstractC93724aA.A00(136).equals(action2)) {
                        doubleExtra = 1.0d;
                    } else if (AbstractC93724aA.A00(34).equals(action2)) {
                        doubleExtra2 = intent.getDoubleExtra(MDo.__redex_internal_original_name, 0.0d);
                        doubleExtra = 1.0d;
                    } else if ("com.facebook.orca.media.upload.MEDIA_STREAMING_UPLOAD_FAILUE".equals(action2)) {
                        c117235fD.DCs(mediaResource, true);
                        i = -369788569;
                        break;
                    } else {
                        doubleExtra = 0.0d;
                    }
                    C117255fF c117255fF = c117235fD.A04;
                    GLD gldA00 = GLD.A00(mediaResource);
                    InterfaceC50553OYf interfaceC50553OYf = c117255fF.A00;
                    synchronized (interfaceC50553OYf) {
                        C7QA c7qa = (C7QA) interfaceC50553OYf.AsH(gldA00);
                        z = c7qa == null ? true : c7qa.A01;
                    }
                    double dA00 = C117405fV.A00(mediaResource.A0R, doubleExtra, doubleExtra2, z);
                    InterfaceC50553OYf interfaceC50553OYf2 = c117235fD.A07;
                    Number number = (Number) interfaceC50553OYf2.AsH(gldA01);
                    if (number == null || number.doubleValue() <= dA00) {
                        interfaceC50553OYf2.Cju(gldA01, Double.valueOf(dA00));
                        c49y = c117235fD.A03;
                        intentA08 = AnonymousClass001.A08(AbstractC93724aA.A00(75));
                        intentA08.putExtra("resource", mediaResource);
                        intentA08.putExtra(MDo.__redex_internal_original_name, dA00);
                    }
                    i = -369788569;
                }
                c49y.Cur(intentA08);
                i = -369788569;
                break;
            case 7:
                iA04 = C0D8.A00(-1500786809);
                C146376sT.A00((C146376sT) this.A00);
                i = 2086521872;
                break;
            case 8:
                iA04 = C0D8.A00(-118606295);
                C8CF.A00((C8CF) this.A00);
                i = -1490605041;
                break;
            case 9:
                iA04 = C0D8.A00(2121389190);
                C8CF c8cf = (C8CF) this.A00;
                Runnable runnable = c8cf.A01;
                if (runnable != null) {
                    AbstractC93754aD.A0I(c8cf.A06).removeCallbacks(runnable);
                }
                c8cf.A01 = null;
                i = 1103075027;
                break;
            case 10:
                iA04 = C18P.A04(intent, 1382476317);
                ((C6UD) this.A00).A02.Cfe((ExtensionParams) intent.getParcelableExtra(AbstractC22351AkC.A00(523)));
                i = -137441757;
                break;
            case 11:
                iA04 = C18P.A04(intent, -418600222);
                intent.setAction("com.facebook.orca.media.progress.MEDIA_LOAD_COMPLETE_SECOND");
                C28251Dj c28251Dj = (C28251Dj) this.A00;
                if (c28251Dj != null) {
                    c28251Dj.Cur(intent);
                }
                i = 1323648520;
                break;
            case 12:
                iA04 = C0D8.A00(-1246567240);
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra2 != null) {
                    C6SR c6sr = (C6SR) this.A00;
                    ImmutableSet immutableSet2 = C6SR.A4C;
                    if (parcelableArrayListExtra2.contains(c6sr.A0g)) {
                        C6SR.A0u(c6sr, true, false);
                    }
                }
                i = -593371736;
                break;
            case 13:
                iA04 = C0D8.A00(-840777092);
                C6SR.A0u((C6SR) this.A00, true, false);
                i = 928801346;
                break;
            case 14:
                iA04 = C0D8.A00(-625855150);
                C8BY c8by = (C8BY) this.A00;
                if (!c8by.A1W.BV1()) {
                    i = -800874048;
                    break;
                } else {
                    C0M4 c0m4 = c8by.A0s.A00;
                    ((C8CD) c0m4.get()).A03();
                    ((C8CD) c0m4.get()).A06("MessengerWebrtcUiHandler");
                    C78343kV.A03.A05("MessengerWebrtcUiHandler", "network connectivity changed: ", C18N.A1Z());
                    i = 1056366714;
                    break;
                }
            case 15:
                iA04 = C0D8.A00(-1594769254);
                C8BY c8by2 = (C8BY) this.A00;
                C40531pn c40531pn = c8by2.A1W;
                if (!c40531pn.A0P && ((c40531pn.A09 == C0RG.A0C || c40531pn.BYq()) && (((keyguardManager = (KeyguardManager) c8by2.A0M.getSystemService("keyguard")) == null || !keyguardManager.inKeyguardRestrictedInputMode()) && c8by2.A0v()))) {
                    ((C8GQ) c8by2.A0R.get()).A04(AbstractC10760Rg.A0Z("MessengerWebrtcUiHandler", "_screen_on"), false);
                }
                i = 759259511;
                break;
            case 16:
                iA04 = C0D8.A00(-1955833877);
                C8BY c8by3 = (C8BY) this.A00;
                C176398Lm c176398LmA00 = C8BY.A00(c8by3);
                synchronized (c176398LmA00) {
                    Ringtone ringtone = c176398LmA00.A04.A05.A01;
                    zA1V = ringtone != null ? AbstractC165627oS.A1V(ringtone.isPlaying() ? 1 : 0) : false;
                }
                if (zA1V) {
                    c8by3.A0d();
                }
                i = -1424068363;
                break;
            case 17:
                iA04 = C0D8.A00(-1792572896);
                C24750yX.A0G(intent, 1);
                ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra3 != null) {
                    Iterator it = parcelableArrayListExtra3.iterator();
                    C24750yX.A0C(it);
                    while (true) {
                        if (!it.hasNext()) {
                            i = 706206300;
                            break;
                        } else {
                            Object next = it.next();
                            FetchThreadModelCallLifecycle fetchThreadModelCallLifecycle = (FetchThreadModelCallLifecycle) this.A00;
                            if (C24750yX.areEqual(next, ((C40531pn) fetchThreadModelCallLifecycle.A02.A00.get()).A05)) {
                                FetchThreadModelCallLifecycle.A00(fetchThreadModelCallLifecycle);
                                i = 1745974547;
                                break;
                            }
                        }
                    }
                } else {
                    i = -1960637579;
                    break;
                }
            case 18:
                iA04 = C0D8.A00(-548288956);
                C52R.A03((C52R) this.A00, (short) 2);
                i = -1497269449;
                break;
            case 19:
                iA04 = C0D8.A00(-21500340);
                FbVpsController.A05((FbVpsController) this.A00);
                i = 1922466855;
                break;
            default:
                iA04 = C0D8.A00(-971872167);
                C24750yX.A0G(intent, 1);
                boolean booleanExtra = intent.getBooleanExtra("state", false);
                AtomicBoolean atomicBoolean = C131746Ic.A00().A00;
                if (booleanExtra) {
                    atomicBoolean.set(true);
                    Object obj = ((C190978yv) this.A00).A03.get();
                    if (obj == null) {
                        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                        C0D8.A01(617496208, iA04);
                        throw illegalStateExceptionA0O;
                    }
                    C52Q c52q = (C52Q) obj;
                    EnumC105054wK enumC105054wK = EnumC105054wK.A1A;
                    synchronized (c52q) {
                        C52Q.A06(enumC105054wK, c52q, false, true);
                    }
                } else {
                    atomicBoolean.set(false);
                }
                i = 637547590;
                break;
        }
        C0D8.A01(i, iA04);
    }
}
