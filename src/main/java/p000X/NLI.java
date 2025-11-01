package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes9.dex */
public final class NLI {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public static final QuickPerformanceLogger A00(NLI nli) {
        return C273418w.A0C(nli.A01);
    }

    public static final String A01(PeB peB) {
        int iOrdinal = peB.ordinal();
        if (iOrdinal == 0) {
            return "image";
        }
        if (iOrdinal == 1) {
            return "video";
        }
        if (iOrdinal == 2) {
            return XplatRemoteAsset.UNKNOWN;
        }
        throw C18N.A16();
    }

    public final void A02(PeB peB, MediaData mediaData, String str, long j) {
        C24750yX.A0G(peB, 1);
        if (C24750yX.areEqual(str, "process_media_ml_success")) {
            C273418w.A0C(this.A01).markerPoint(970530367, mediaData.f3526id.hashCode(), "media_item_process_ml_process_completed");
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "camera_roll_inspiration");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC46661MKn.A01, TraceFieldType.AdhocEventName);
            c62112rgA0A.A7f("media_id", mediaData.f3526id);
            c62112rgA0A.A7f("media_type", A01(peB));
            c62112rgA0A.A6X("process_time", Long.valueOf(j));
            c62112rgA0A.A7f("reason", str);
            c62112rgA0A.Beo();
        }
    }
}
