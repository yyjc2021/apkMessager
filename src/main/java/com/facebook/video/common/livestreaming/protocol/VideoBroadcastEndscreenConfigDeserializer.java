package com.facebook.video.common.livestreaming.protocol;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class VideoBroadcastEndscreenConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VideoBroadcastEndscreenConfigDeserializer() {
        this.A00 = VideoBroadcastEndscreenConfig.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VideoBroadcastEndscreenConfigDeserializer.class) {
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
                    case -1565688814:
                        if (str.equals("clientSpecOverride")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "clientSpecOverride");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -509784193:
                        if (str.equals("liveToReelsBottomsheetEnabled")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "liveToReelsBottomsheetEnabled");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -426471967:
                        if (str.equals("defaultTTLSelection")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "defaultTTLSelection");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 24103219:
                        if (str.equals("disableSixMonthsLiveTTL")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "disableSixMonthsLiveTTL");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 72680724:
                        if (str.equals("optionalTTLSelectScreen")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "optionalTTLSelectScreen");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1161011068:
                        if (str.equals("showBoosting")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "showBoosting");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1668418280:
                        if (str.equals("showBusinessSuiteText")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "showBusinessSuiteText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1711367039:
                        if (str.equals("useKeepForTextForOptions")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "useKeepForTextForOptions");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1815243521:
                        if (str.equals("disableForeverLiveTTL")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "disableForeverLiveTTL");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1824663458:
                        if (str.equals("force30dRetention")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "force30dRetention");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1941006174:
                        if (str.equals("wasLiveDeletionEnabled")) {
                            fbJsonFieldA0B = C18Q.A0A(VideoBroadcastEndscreenConfig.class, "wasLiveDeletionEnabled");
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
