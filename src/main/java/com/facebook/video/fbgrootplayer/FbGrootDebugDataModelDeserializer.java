package com.facebook.video.fbgrootplayer;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class FbGrootDebugDataModelDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModelDeserializer() {
        this.A00 = FbGrootDebugDataModel.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FbGrootDebugDataModelDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1980960044:
                        if (str.equals("last_active_player_origin")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.class, "lastActivePlayerOrigin");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1056583865:
                        if (str.equals("transition_nodes")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(FbGrootDebugDataModel.class.getDeclaredField("transitionNodes"), FbGrootDebugDataModel.State.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -728742847:
                        if (str.equals("is_from_dialog_open")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.class, "isFromDialogOpen");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 4179526:
                        if (str.equals("video_states")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(FbGrootDebugDataModel.class.getDeclaredField("videoStates"), FbGrootDebugDataModel.State.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 489887936:
                        if (str.equals("is_in_fullscreen")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.class, "isInFullscreen");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 570817743:
                        if (str.equals("last_active_video_id")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.class, "lastActiveVideoId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1504909071:
                        if (str.equals("is_device_casting")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.class, "isDeviceCasting");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1854249270:
                        if (str.equals("is_in_groot_fullscreen")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.class, "isInGrootFullscreen");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
