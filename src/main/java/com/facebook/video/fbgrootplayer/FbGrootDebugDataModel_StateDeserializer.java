package com.facebook.video.fbgrootplayer;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class FbGrootDebugDataModel_StateDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModel_StateDeserializer() {
        this.A00 = FbGrootDebugDataModel.State.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FbGrootDebugDataModel_StateDeserializer.class) {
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
                    case -1973895848:
                        if (str.equals("transition_info")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "transitionInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1531809689:
                        if (str.equals("current_player")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "currentPlayer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1134944390:
                        if (str.equals("player_error_plugin_state")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "playerErrorPlugin");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 31736667:
                        if (str.equals("event_bus")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "eventBus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 261956886:
                        if (str.equals("sound_toggle_state")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "soundToggleState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 283356424:
                        if (str.equals("tv_cast_plugin_state")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "tvCastPluginState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 296832999:
                        if (str.equals("state_player_format")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "statePlayerFormat");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 369124366:
                        if (str.equals("loading_spinner_plugin_state")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "loadingSpinnerPluginState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 556992278:
                        if (str.equals("state_player_origin")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "statePlayerOrigin");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 787413029:
                        if (str.equals("cover_image_state")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "coverImageState");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1151387487:
                        if (str.equals(TraceFieldType.VideoId)) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "videoId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1318197129:
                        if (str.equals("state_id")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "stateId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1632320957:
                        if (str.equals("video_container")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "videoContainer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2062182047:
                        if (str.equals("default_player")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.State.class, "defaultPlayer");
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
