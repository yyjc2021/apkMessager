package com.facebook.video.fbgrootplayer;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class FbGrootDebugDataModel_PlayerDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModel_PlayerDeserializer() {
        this.A00 = FbGrootDebugDataModel.Player.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (FbGrootDebugDataModel_PlayerDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                switch (str.hashCode()) {
                    case -2123453971:
                        if (str.equals("surface_id")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "surfaceId");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1889504201:
                        if (str.equals("player_events")) {
                            fbJsonFieldA0A = FbJsonField.jsonField(FbGrootDebugDataModel.Player.class.getDeclaredField("playerEvents"), FbGrootDebugDataModel.PlayerEvent.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1872044231:
                        if (str.equals("player_id")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerId");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1866953963:
                        if (str.equals("player_format")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerFormat");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1606794684:
                        if (str.equals("player_origin")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerOrigin");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1360206187:
                        if (str.equals("player_view_state")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerViewState");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1304849432:
                        if (str.equals("player_force_texture_view_match_parent")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerForceTextureViewMatchParent");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1266463649:
                        if (str.equals("player_video_container")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerContainer");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -378768515:
                        if (str.equals("player_event_bus")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "eventBus");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 128195803:
                        if (str.equals("player_released")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playerReleased");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 264010036:
                        if (str.equals("hero_player_id")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "heroPlayerId");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 741271619:
                        if (str.equals("groot_player_id")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "grootPlayerId");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 765861503:
                        if (str.equals("surface_state")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "surfaceState");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1151387487:
                        if (str.equals(TraceFieldType.VideoId)) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "videoId");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1572388205:
                        if (str.equals("playback_state")) {
                            fbJsonFieldA0A = C18Q.A0A(FbGrootDebugDataModel.Player.class, "playbackState");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    default:
                        return null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
