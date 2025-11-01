package p000X;

import com.facebook.ffmpeg.FFMpegMediaDemuxer;
import com.google.common.base.Present;
import com.google.common.base.Throwables;
import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QNJ {
    public final C53886Qi0 A01 = (C53886Qi0) AbstractC272018e.A05(148404);
    public final QEW A00 = (QEW) AbstractC272018e.A05(148402);

    public final QGE A00(File file) {
        QGE qge;
        FFMpegMediaDemuxer fFMpegMediaDemuxer = null;
        try {
            QEW qew = this.A00;
            FFMpegMediaDemuxer fFMpegMediaDemuxer2 = new FFMpegMediaDemuxer(qew.A00, file.getPath());
            fFMpegMediaDemuxer2.initialize();
            C52543PpC c52543PpCA01 = this.A01.A01(fFMpegMediaDemuxer2);
            if (c52543PpCA01 != null) {
                String str = c52543PpCA01.A02;
                C24750yX.A0G(str, 1);
                qge = new QGE();
                qge.A00 = new Present(str);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                qge = new QGE();
            }
            fFMpegMediaDemuxer2.release();
            return qge;
        } catch (Throwable th) {
            try {
                C18960nH.A06(QNJ.class, "Exception", th);
                Throwables.propagate(th);
                throw C0RU.createAndThrow();
            } catch (Throwable th2) {
                if (0 != 0) {
                    fFMpegMediaDemuxer.release();
                }
                throw th2;
            }
        }
    }
}
