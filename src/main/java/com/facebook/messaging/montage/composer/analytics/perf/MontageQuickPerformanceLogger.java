package com.facebook.messaging.montage.composer.analytics.perf;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import p000X.AbstractC065506r;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22360AkL;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C06q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C1CO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29024Dlm;
import p000X.C2M9;
import p000X.C5VN;
import p000X.HIU;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class MontageQuickPerformanceLogger {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A00 = C273318u.A00(83179);

    public static final QuickPerformanceLogger A00(MontageQuickPerformanceLogger montageQuickPerformanceLogger) {
        return C273418w.A0C(montageQuickPerformanceLogger.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(FbUserSession fbUserSession, MontageQuickPerformanceLogger montageQuickPerformanceLogger, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        HIU hiu;
        if (interfaceC09350Kg instanceof HIU) {
            hiu = (HIU) interfaceC09350Kg;
            int i3 = hiu.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hiu.label = i3 - Integer.MIN_VALUE;
            } else {
                hiu = new HIU(montageQuickPerformanceLogger, interfaceC09350Kg);
            }
        }
        Object obj = hiu.result;
        C0AY c0ay = C0AY.A02;
        int i4 = hiu.label;
        if (i4 == 0) {
            C0AX.A01(obj);
            AbstractC22360AkL.A1B(montageQuickPerformanceLogger.A00, fbUserSession);
            long jA03 = AbstractC065506r.A03(C06q.A08, C18N.A0B(C1CO.A03(), 72622803145262244L));
            hiu.L$0 = montageQuickPerformanceLogger;
            hiu.I$0 = i;
            hiu.I$1 = i2;
            hiu.label = 1;
            if (AbstractC43451vZ.A02(hiu, jA03) == c0ay) {
                return c0ay;
            }
        } else {
            if (i4 != 1) {
                throw AnonymousClass001.A0N();
            }
            i2 = hiu.I$1;
            i = hiu.I$0;
            montageQuickPerformanceLogger = (MontageQuickPerformanceLogger) hiu.L$0;
            C0AX.A01(obj);
        }
        if (C273418w.A0C(montageQuickPerformanceLogger.A01).isMarkerOn(i, i2)) {
            C273418w.A0C(montageQuickPerformanceLogger.A01).markerEnd(i, i2, (short) 113);
        }
        return C0Es.A00;
    }

    public final void A02(FbUserSession fbUserSession, int i, int i2) {
        boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72341328168491800L);
        C273418w c273418w = this.A01;
        if (!zA1X) {
            C273418w.A0C(c273418w).markerStart(i, i2);
            return;
        }
        C273418w.A0C(c273418w).markerStartWithCancelPolicy(i, false, i2);
        AbstractC42681u7.A02(null, null, new C29024Dlm(this, fbUserSession, null, i, i2, 2), AbstractC93754aD.A10(), 3);
    }

    public final void A03(MediaResource mediaResource, int i, int i2) {
        C2M9 c2m9;
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "media_type", mediaResource.A0R.name());
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "media_size", mediaResource.A07);
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "media_duration_ms", mediaResource.A00());
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
        ThreadKey threadKey = mediaResource.A0K;
        quickPerformanceLoggerA0C.markerAnnotate(i, i2, "thread_type", (threadKey == null || (c2m9 = threadKey.A06) == null) ? null : c2m9.name());
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "media_width", mediaResource.A04);
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "media_height", mediaResource.A00);
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "is_music_attached", AnonymousClass001.A1S(mediaResource.A0L));
        C273418w.A0C(this.A01).markerAnnotate(i, i2, AbstractC50862Ofx.A00(244), AnonymousClass001.A1S(mediaResource.A0N));
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "has_animated_overlay", C5VN.A02(mediaResource));
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "media_extension", mediaResource.A0y);
        C273418w.A0C(this.A01).markerAnnotate(i, i2, "offline_threading_id", mediaResource.A10);
        String path = mediaResource.A0G.getPath();
        if (path != null) {
            File fileA0G = AnonymousClass001.A0G(path);
            C273418w.A0C(this.A01).markerAnnotate(i, i2, "file_path", fileA0G.getPath());
            C273418w.A0C(this.A01).markerAnnotate(i, i2, "file_can_read", fileA0G.canRead());
            C273418w.A0C(this.A01).markerAnnotate(i, i2, "file_can_write", fileA0G.canWrite());
            C273418w.A0C(this.A01).markerAnnotate(i, i2, "file_length", fileA0G.length());
        }
    }
}
