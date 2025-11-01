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
public class FbGrootDebugDataModel_SoundToggleStateDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FbGrootDebugDataModel_SoundToggleStateDeserializer() {
        this.A00 = FbGrootDebugDataModel.SoundToggleState.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FbGrootDebugDataModel_SoundToggleStateDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                if (str.hashCode() == -1880528067 && str.equals("toggle_status")) {
                    fbJsonFieldA0B = C18Q.A0A(FbGrootDebugDataModel.SoundToggleState.class, "toggle_status");
                    A00.put(str, fbJsonFieldA0B);
                } else {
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
