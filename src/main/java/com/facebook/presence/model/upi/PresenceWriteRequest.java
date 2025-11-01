package com.facebook.presence.model.upi;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WV;
import p000X.C47R;
import p000X.C55102RaJ;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceWriteRequest extends C0JW {
    public static final Companion Companion = new Companion();
    public static final C47R[] A06 = {(C47R) PresenceWriteRequestType.A00.getValue(), null, C2WV.A01("com.facebook.presence.model.upi.PresenceStatus", PresenceStatus.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2", "3"}, new Annotation[][]{null, null, null, null}), (C47R) AppState.A00.getValue(), null, (C47R) PresencePollingMode.A00.getValue()};
    public PresenceWriteRequestType A03 = null;
    public String A05 = null;
    public PresenceStatus A02 = null;
    public AppState A00 = null;
    public Long A04 = null;
    public PresencePollingMode A01 = null;

    public final class Companion {
        public final C47R serializer() {
            return C55102RaJ.A00;
        }
    }

    public PresenceWriteRequest() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PresenceWriteRequest) {
                PresenceWriteRequest presenceWriteRequest = (PresenceWriteRequest) obj;
                if (this.A03 != presenceWriteRequest.A03 || !C24750yX.areEqual(this.A05, presenceWriteRequest.A05) || this.A02 != presenceWriteRequest.A02 || this.A00 != presenceWriteRequest.A00 || !C24750yX.areEqual(this.A04, presenceWriteRequest.A04) || this.A01 != presenceWriteRequest.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((AnonymousClass001.A00(this.A03) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
