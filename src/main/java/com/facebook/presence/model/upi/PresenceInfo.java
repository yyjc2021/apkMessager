package com.facebook.presence.model.upi;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C2WV;
import p000X.C47R;
import p000X.C55100RaH;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceInfo extends C0JW {
    public static final Companion Companion = new Companion();
    public static final C47R[] A07 = {null, C2WV.A01("com.facebook.presence.model.upi.PresenceStatus", PresenceStatus.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2", "3"}, new Annotation[][]{null, null, null, null}), null, null, null, null, null};
    public Long A05 = null;
    public PresenceStatus A00 = null;
    public Long A04 = null;
    public Long A06 = null;
    public Long A02 = null;
    public Long A01 = null;
    public Long A03 = null;

    public final class Companion {
        public final C47R serializer() {
            return C55100RaH.A00;
        }
    }

    public PresenceInfo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PresenceInfo) {
                PresenceInfo presenceInfo = (PresenceInfo) obj;
                if (!C24750yX.areEqual(this.A05, presenceInfo.A05) || this.A00 != presenceInfo.A00 || !C24750yX.areEqual(this.A04, presenceInfo.A04) || !C24750yX.areEqual(this.A06, presenceInfo.A06) || !C24750yX.areEqual(this.A02, presenceInfo.A02) || !C24750yX.areEqual(this.A01, presenceInfo.A01) || !C24750yX.areEqual(this.A03, presenceInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((AnonymousClass001.A00(this.A05) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A03);
    }
}
