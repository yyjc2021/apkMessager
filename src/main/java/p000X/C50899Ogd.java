package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.Ogd */
/* loaded from: classes10.dex */
public final class C50899Ogd {
    public final C273418w A00 = C273318u.A00(65552);
    public final QH0 A01 = new QH0();

    public final void A00() {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A00);
        QuickPerformanceLogger quickPerformanceLogger = this.A01.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(299633217, (short) 2);
        }
        QH0.A01++;
    }

    public final void A01(String str) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A00);
        QuickPerformanceLogger quickPerformanceLogger = this.A01.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(299633217, str);
        }
    }

    public final void A02(String str) {
        QuickPerformanceLogger quickPerformanceLogger = this.A01.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(299643486, str);
        }
    }

    public final void A03(String str) {
        QH0 qh0 = this.A01;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        qh0.A00 = qPLInstance;
        int i = QH0.A04;
        int i2 = QH0.A02;
        if (i == i2) {
            if (qPLInstance != null) {
                qPLInstance.markerAnnotate(299643486, "has_duplicate_start", ConstantsKt.CAMERA_ID_BACK);
            }
            QuickPerformanceLogger quickPerformanceLogger = qh0.A00;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerEnd(299643486, (short) 3);
            }
            i2 = QH0.A02 + 1;
            QH0.A02 = i2;
        }
        QH0.A04 = i2;
        QuickPerformanceLogger quickPerformanceLogger2 = qh0.A00;
        if (quickPerformanceLogger2 != null) {
            quickPerformanceLogger2.markerStart(299643486);
        }
        QuickPerformanceLogger quickPerformanceLogger3 = qh0.A00;
        if (quickPerformanceLogger3 != null) {
            quickPerformanceLogger3.markerAnnotate(299643486, C18M.A00(115), str);
        }
        QuickPerformanceLogger quickPerformanceLogger4 = qh0.A00;
        if (quickPerformanceLogger4 != null) {
            quickPerformanceLogger4.markerAnnotate(299643486, TraceFieldType.MsgId, QH0.A02);
        }
    }

    public final void A04(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger;
        QH0 qh0 = this.A01;
        if (str2 == null || (quickPerformanceLogger = qh0.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerAnnotate(299633217, str, str2);
    }

    public final void A05(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger;
        QH0 qh0 = this.A01;
        if (str == null || str2 == null || (quickPerformanceLogger = qh0.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerAnnotate(299643486, str, str2);
    }
}
