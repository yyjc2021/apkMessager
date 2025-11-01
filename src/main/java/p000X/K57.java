package p000X;

import android.net.NetworkInfo;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public final class K57 implements InterfaceC162087iA, CallerContextable {
    public static final C28051Cd A0E = C18O.A0K(AbstractC28041Cc.A03, "camera_ar_effect_previously_clicked_time");
    public static final String __redex_internal_original_name = "MontageArtPrefetcherWorker";
    public String A00;
    public ConcurrentLinkedQueue A01;
    public final CallerContext A02;
    public final C1Ae A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final CallerContext A0C;
    public final String[] A0D;

    public K57(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = C273318u.A03(interfaceC76673fl, 100770);
        this.A06 = C273518x.A00(16809);
        this.A08 = C273518x.A00(32785);
        this.A09 = C273318u.A03(interfaceC76673fl, 83179);
        C273418w c273418wA00 = C273518x.A00(100655);
        this.A0A = c273418wA00;
        this.A0B = C273518x.A00(65777);
        this.A07 = C18N.A0L();
        this.A05 = AbstractC93734aB.A0d();
        this.A00 = ((C868642i) C273418w.A0D(c273418wA00)).A02();
        this.A0C = CallerContext.A0A(K57.class, "messenger_montage_art_prefetch", "prefetch_frames");
        this.A02 = CallerContext.A0A(K57.class, "messenger_montage_art_prefetch", "prefetch_thumbnails");
        this.A0D = Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"} : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static final void A00(FbUserSession fbUserSession, K57 k57) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        EffectItem effectItem;
        NetworkInfo networkInfoA01;
        C0M4 c0m4 = k57.A06.A00;
        if ((((DeviceConditionHelper) c0m4.get()).A01() == null || (networkInfoA01 = ((DeviceConditionHelper) c0m4.get()).A01()) == null || networkInfoA01.getType() != 0) && (C05E.A01().A05() >> 20) >= 500 && (concurrentLinkedQueue = k57.A01) != null && (effectItem = (EffectItem) concurrentLinkedQueue.poll()) != null) {
            ((IYt) AbstractC29061Hl.A05(k57.A03.A00.A00, fbUserSession, 114903)).A07(null, new ACO(fbUserSession, k57, 1), effectItem, true);
        }
    }

    public static final void A01(FbUserSession fbUserSession, K57 k57) {
        InterfaceC76673fl interfaceC76673fl = k57.A03.A00.A00;
        C273318u.A06(interfaceC76673fl, 100772);
        C197199Qs c197199Qs = new C197199Qs(fbUserSession, ECI.A09(interfaceC76673fl));
        ((AbstractC36548HYb) c197199Qs).A00 = new EXm(fbUserSession, k57, 1);
        C41733Jme c41733Jme = (C41733Jme) C273418w.A0D(k57.A04);
        C273418w.A0G(k57.A09);
        c197199Qs.A0A(c41733Jme.A01(k57.A00, true));
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01() || !((L77) C273418w.A0D(this.A0B)).A09(this.A0D)) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        A01(fbUserSessionA00, this);
        return true;
    }
}
