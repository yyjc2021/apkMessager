package p000X;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QYO {
    public static final C54048Qn3 A01 = new C54048Qn3();
    public static final List A02;
    public static final Map A03;
    public static final Set A04;
    public static final Set A05;
    public final QVB A00;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A04 = hashSetA0x;
        hashSetA0x.add("OMX.ittiam.video.encoder.avc");
        hashSetA0x.add("OMX.Exynos.avc.enc");
        HashMap mapA0w = AnonymousClass001.A0w();
        A03 = mapA0w;
        mapA0w.put("OMX.qcom.video.encoder.avc", 21);
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        A05 = hashSetA0x2;
        hashSetA0x2.add("GT-S6812i");
        hashSetA0x2.add("GT-I8552");
        hashSetA0x2.add("GT-I8552B");
        hashSetA0x2.add("GT-I8262B");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A02 = arrayListA0t;
        arrayListA0t.add("OMX.SEC.AVC.Encoder");
        arrayListA0t.add("OMX.SEC.avc.enc");
    }

    public QYO() {
        QVB qvb = QVB.A01;
        C24750yX.A0G(qvb, 1);
        this.A00 = qvb;
    }

    public final C53783Qb5 A00(MediaFormat mediaFormat, Surface surface, QSX qsx, C51346OrA c51346OrA, List list, boolean z) throws IOException {
        String strA0q = AbstractC50863Ofy.A0q(mediaFormat);
        if (strA0q == null) {
            throw AnonymousClass001.A0O();
        }
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                if (AbstractC50864Ofz.A1H(supportedTypes, supportedTypes.length).contains(strA0q)) {
                    String name = codecInfoAt.getName();
                    C24750yX.A0C(name);
                    if ((list.isEmpty() || !list.contains(name)) && (!z || Build.VERSION.SDK_INT < 29 || codecInfoAt.isSoftwareOnly())) {
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(name);
                        C24750yX.A0C(mediaCodecCreateByCodecName);
                        mediaFormat.setInteger("max-input-size", 0);
                        return C54048Qn3.A01(mediaCodecCreateByCodecName, mediaFormat, surface, A01, qsx, c51346OrA);
                    }
                } else {
                    continue;
                }
            }
        }
        AbstractC54086QoK.A09(false, null);
        throw C0RU.createAndThrow();
    }
}
