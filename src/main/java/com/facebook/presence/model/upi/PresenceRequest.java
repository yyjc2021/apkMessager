package com.facebook.presence.model.upi;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C51042Oj3;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceRequest extends C0JW {
    public final PresenceReadRequest A00;
    public final PresenceRequestType A01;
    public final PresenceWriteRequest A02;
    public static final Companion Companion = new Companion();
    public static final C47R[] A03 = {(C47R) PresenceRequestType.A00.getValue(), null, null};

    public final class Companion {
        public final C47R serializer() {
            return C51042Oj3.A00;
        }
    }

    public /* synthetic */ PresenceRequest(PresenceReadRequest presenceReadRequest, PresenceRequestType presenceRequestType, PresenceWriteRequest presenceWriteRequest, int i) {
        if ((i & 1) == 0) {
            this.A01 = null;
        } else {
            this.A01 = presenceRequestType;
        }
        if ((i & 2) == 0) {
            this.A00 = null;
        } else {
            this.A00 = presenceReadRequest;
        }
        if ((i & 4) == 0) {
            this.A02 = null;
        } else {
            this.A02 = presenceWriteRequest;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PresenceRequest) {
                PresenceRequest presenceRequest = (PresenceRequest) obj;
                if (this.A01 != presenceRequest.A01 || !C24750yX.areEqual(this.A00, presenceRequest.A00) || !C24750yX.areEqual(this.A02, presenceRequest.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public PresenceRequest(PresenceReadRequest presenceReadRequest, PresenceRequestType presenceRequestType, PresenceWriteRequest presenceWriteRequest) {
        this.A01 = presenceRequestType;
        this.A00 = presenceReadRequest;
        this.A02 = presenceWriteRequest;
    }

    public PresenceRequest() {
        this(null, null, null);
    }
}
