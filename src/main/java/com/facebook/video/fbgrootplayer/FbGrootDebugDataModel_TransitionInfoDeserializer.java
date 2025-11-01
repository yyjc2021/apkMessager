package com.facebook.video.fbgrootplayer;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes10.dex */
public class FbGrootDebugDataModel_TransitionInfoDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModel_TransitionInfoDeserializer() {
        this.A00 = FbGrootDebugDataModel.TransitionInfo.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FbGrootDebugDataModel_TransitionInfoDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == -1250447276) {
                    if (str.equals("source_node_id")) {
                        fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.TransitionInfo.class, "sourceNodeId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -1051819737) {
                    if (iHashCode == -661132985 && str.equals("destination_node_id")) {
                        fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.TransitionInfo.class, "destinationNodeId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("transition_state")) {
                        fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.TransitionInfo.class, "transitionState");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
