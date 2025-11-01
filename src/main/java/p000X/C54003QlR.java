package p000X;

import android.net.Uri;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.QlR */
/* loaded from: classes10.dex */
public final class C54003QlR {
    public Uri A01;
    public InterfaceC56007RuB A02;
    public C53376QEm A03;
    public C6BT A04;
    public ListenableFuture A05;
    public boolean A06;
    public boolean A07;
    public final C273418w A09 = C273518x.A00(16424);
    public final C273418w A0C = C273518x.A00(16397);
    public final C273418w A0E = C273518x.A00(16398);
    public final C273418w A0D = C273518x.A00(16436);
    public final C273418w A0B = C273318u.A00(67873);
    public final C273418w A0A = C273518x.A00(68502);
    public final QHY A0F = (QHY) AbstractC272018e.A05(148434);
    public final Handler A08 = (Handler) AbstractC272018e.A05(16396);
    public final Set A0J = AnonymousClass001.A0x();
    public final C47180Mdm A0I = (C47180Mdm) AbstractC272018e.A05(148435);
    public final C50899Ogd A0G = (C50899Ogd) C272118f.A01(148433);
    public float A00 = 1.0f;
    public final Runnable A0H = new RMW(this);

    public static final void A00(C54003QlR c54003QlR) {
        long jA0N;
        if (c54003QlR.A05().getPath() != null) {
            String path = c54003QlR.A05().getPath();
            if (path == null) {
                throw AnonymousClass001.A0O();
            }
            jA0N = AbstractC50864Ofz.A0N(path) / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            c54003QlR.A0G.A04("vmplayback_filesize", String.valueOf(jA0N));
        } else {
            jA0N = 0;
        }
        int iA03 = c54003QlR.A03();
        if (iA03 > 0) {
            long jRound = Math.round(iA03 / 1000.0d);
            if (jRound >= 0 && jRound <= 1800) {
                C50899Ogd c50899Ogd = c54003QlR.A0G;
                c50899Ogd.A04("vmplayback_duration", String.valueOf(jRound));
                if (jA0N > 0 && jRound > 0) {
                    c50899Ogd.A04("vmplayback_bitrate", String.valueOf((long) ((jA0N * 8.0d) / jRound)));
                }
            }
        }
        c54003QlR.A0G.A04("vmplayback_speed", String.valueOf(c54003QlR.A00));
    }

    public static final void A01(C54003QlR c54003QlR) {
        c54003QlR.A07 = false;
        C273418w.A0E(c54003QlR.A0D).execute(new RMV(c54003QlR));
    }

    public static final void A02(C54003QlR c54003QlR, Integer num) {
        ArrayList arrayListA0v;
        Set set = c54003QlR.A0J;
        synchronized (set) {
            arrayListA0v = AnonymousClass001.A0v(set);
        }
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            ((InterfaceC55676Rmd) it.next()).CKa(num);
        }
    }

    @NeverInline
    public int A03() {
        if (!A0D()) {
            return 0;
        }
        InterfaceC56007RuB interfaceC56007RuB = this.A02;
        C24750yX.A0F(interfaceC56007RuB);
        return interfaceC56007RuB.getDuration();
    }

    @NeverInline
    public int A04() {
        if (!A0D()) {
            return -1;
        }
        InterfaceC56007RuB interfaceC56007RuB = this.A02;
        C24750yX.A0F(interfaceC56007RuB);
        return interfaceC56007RuB.getCurrentPosition();
    }

    public final Uri A05() {
        Uri uri = this.A01;
        if (uri != null) {
            return uri;
        }
        C24750yX.A0O(TraceFieldType.Uri);
        throw C0RU.createAndThrow();
    }

    public final void A06() {
        Set set = this.A0J;
        synchronized (set) {
            set.clear();
        }
    }

    public final void A07() {
        try {
            if (A0D()) {
                InterfaceC56007RuB interfaceC56007RuB = this.A02;
                C24750yX.A0F(interfaceC56007RuB);
                if (interfaceC56007RuB.isPlaying()) {
                    InterfaceC56007RuB interfaceC56007RuB2 = this.A02;
                    C24750yX.A0F(interfaceC56007RuB2);
                    interfaceC56007RuB2.pause();
                    A02(this, C0RG.A0j);
                }
            }
        } catch (IllegalStateException unused) {
            C18960nH.A02(C54003QlR.class, "The player finished playing before pause() was called");
        }
        this.A08.removeCallbacks(this.A0H);
    }

    public final void A08() {
        C50899Ogd c50899Ogd = this.A0G;
        QH0 qh0 = c50899Ogd.A01;
        QuickPerformanceLogger qPLInstance = qh0.A00;
        if (qPLInstance == null) {
            qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            qh0.A00 = qPLInstance;
        }
        int i = QH0.A03;
        int i2 = QH0.A01;
        if (i == i2) {
            if (qPLInstance != null) {
                qPLInstance.markerAnnotate(299633217, "has_duplicate_start", ConstantsKt.CAMERA_ID_BACK);
            }
            QuickPerformanceLogger quickPerformanceLogger = qh0.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerEnd(299633217, (short) 3);
            }
            i2 = QH0.A01 + 1;
            QH0.A01 = i2;
        }
        QH0.A03 = i2;
        QuickPerformanceLogger quickPerformanceLogger2 = qh0.A00;
        if (quickPerformanceLogger2 != null) {
            quickPerformanceLogger2.markerStart(299633217);
        }
        QuickPerformanceLogger quickPerformanceLogger3 = qh0.A00;
        if (quickPerformanceLogger3 != null) {
            quickPerformanceLogger3.markerAnnotate(299633217, C18M.A00(115), "acp_play");
        }
        QuickPerformanceLogger quickPerformanceLogger4 = qh0.A00;
        if (quickPerformanceLogger4 != null) {
            quickPerformanceLogger4.markerAnnotate(299633217, TraceFieldType.MsgId, QH0.A01);
        }
        c50899Ogd.A01("vmplayback_start");
        A02(this, C0RG.A02);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C273418w.A0G(this.A0B);
        C24750yX.A0G(fbUserSessionA02, 0);
        InterfaceC56007RuB r5h = (C181788h1.A00(fbUserSessionA02) && C18N.A1X(C1CO.A08(), 36322349443730252L)) ? new R5H() : this.A06 ? new R96() : new KB1();
        this.A02 = r5h;
        QHY qhy = this.A0F;
        synchronized (qhy) {
            qhy.A00 = r5h;
        }
        InterfaceC56007RuB interfaceC56007RuB = this.A02;
        if (interfaceC56007RuB != null) {
            interfaceC56007RuB.D0h(new QP2(this));
        }
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A0C)).submit(new RYD(this, 3));
        this.A05 = listenableFutureSubmit;
        C273418w.A0J(this.A0E, new RED(this, 1), listenableFutureSubmit);
    }

    public final void A09() {
        InterfaceC56007RuB interfaceC56007RuB = this.A02;
        C24750yX.A0F(interfaceC56007RuB);
        interfaceC56007RuB.start();
        ((InterfaceC17960lN) C273418w.A0D(this.A0F.A01)).now();
        A02(this, C0RG.A0u);
        this.A08.post(this.A0H);
    }

    public final void A0A() {
        C50899Ogd c50899Ogd = this.A0G;
        c50899Ogd.A01("acp_stop_play_ok");
        A00(this);
        c50899Ogd.A01("vmplayback_success");
        c50899Ogd.A00();
        ListenableFuture listenableFuture = this.A05;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
        }
        A02(this, C0RG.A15);
        A01(this);
        A02(this, C0RG.A0C);
    }

    public final void A0B(InterfaceC55676Rmd interfaceC55676Rmd) {
        C24750yX.A0G(interfaceC55676Rmd, 0);
        Set set = this.A0J;
        synchronized (set) {
            set.add(interfaceC55676Rmd);
        }
    }

    public final void A0C(InterfaceC55676Rmd interfaceC55676Rmd) {
        Set set = this.A0J;
        synchronized (set) {
            C07260Aa.A00(set).remove(interfaceC55676Rmd);
        }
    }

    public boolean A0D() {
        return this.A02 != null && this.A07;
    }

    public boolean A0E() {
        InterfaceC56007RuB interfaceC56007RuB;
        return (!A0D() || (interfaceC56007RuB = this.A02) == null || interfaceC56007RuB.isPlaying()) ? false : true;
    }
}
