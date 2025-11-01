package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class Mz5 {
    public final C0M4 A01 = AbstractC44811L6q.A0E();
    public Map A00 = AbstractC44812L6r.A1D();

    public void A00(NjL njL) {
        Map map = this.A00;
        if (map != null) {
            MediaResource mediaResource = njL.A01;
            map.put("media_source", mediaResource.A01());
            map.put("otd", mediaResource.A10);
            if (AbstractC29281Ij.A0A(njL.A02)) {
                njL.A02 = C18O.A0e();
            }
            map.put("session_id", njL.A02);
            map.put("stream _id", njL.A03);
            List list = njL.A04;
            if (ImmutableList.copyOf((Collection) list) != null && !ImmutableList.copyOf((Collection) list).isEmpty()) {
                map.put("segment_partition_status", ConstantsKt.CAMERA_ID_BACK);
                map.put("segment_count", Integer.toString(ImmutableList.copyOf((Collection) list).size()));
                for (int i = 0; i < ImmutableList.copyOf((Collection) list).size(); i++) {
                    ImmutableList.copyOf((Collection) list).get(i);
                    ImmutableList.copyOf((Collection) list).get(i);
                }
                AbstractC93734aB.A1S(AnonymousClass001.A0k(), "segment_transcode_status", map);
                AbstractC93734aB.A1S(AnonymousClass001.A0k(), "segment_upload_status", map);
                if (njL.A05) {
                    map.put("upload_cancelled_ratio", ConstantsKt.CAMERA_ID_BACK);
                }
            }
            map.put(TraceFieldType.Duration, String.valueOf(mediaResource.A00()));
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            map.put("transcoded_file_size", String.valueOf(0L));
            C2R7 c2r7A0H = ECF.A0H("messenger_segmented_transcode_upload");
            C2R7.A03(c2r7A0H, map, false);
            C45072LNp.A00(AbstractC44810L6p.A09(this.A01)).A03(c2r7A0H);
        }
    }
}
