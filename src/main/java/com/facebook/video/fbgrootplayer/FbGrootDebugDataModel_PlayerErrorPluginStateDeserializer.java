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
public class FbGrootDebugDataModel_PlayerErrorPluginStateDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModel_PlayerErrorPluginStateDeserializer() {
        this.A00 = FbGrootDebugDataModel.PlayerErrorPluginState.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FbGrootDebugDataModel_PlayerErrorPluginStateDeserializer.class) {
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
                    case -1938755376:
                        if (str.equals("error_message")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.PlayerErrorPluginState.class, "errorMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1139539550:
                        if (str.equals("visibility_count")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.PlayerErrorPluginState.class, "visibilityCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 373877113:
                        if (str.equals("can_retry")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.PlayerErrorPluginState.class, "canRetry");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1635686852:
                        if (str.equals(TraceFieldType.ErrorCode)) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.PlayerErrorPluginState.class, "errorCode");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1941332754:
                        if (str.equals("visibility")) {
                            fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.PlayerErrorPluginState.class, "visibility");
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
