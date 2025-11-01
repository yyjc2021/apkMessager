package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.My9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48257My9 {
    public final Map A00;

    public C48257My9() {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A00 = mapA0w;
        mapA0w.put("num_fetching_offset", ConstantsKt.CAMERA_ID_FRONT);
        mapA0w.put("num_send_bytes", ConstantsKt.CAMERA_ID_FRONT);
    }

    public void A00(Integer num) {
        String str;
        Map map = this.A00;
        switch (num.intValue()) {
            case 0:
                str = "START_UPLOAD";
                break;
            case 1:
                str = "FILE_KEY_COMPUTED";
                break;
            case 2:
                str = "UPLOAD_STARTED";
                break;
            case 3:
                str = "TIMED_OUT_UPLOAD";
                break;
            case 4:
                str = "USER_CANCELLED";
                break;
            case 5:
                str = "VIDEO_UPLOAD_COMPLETED";
                break;
            default:
                str = "VIDEO_POST_PROCESS_COMPLETED";
                break;
        }
        map.put("upload_state", str);
    }
}
