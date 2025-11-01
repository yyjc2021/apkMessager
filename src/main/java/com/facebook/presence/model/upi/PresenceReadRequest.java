package com.facebook.presence.model.upi;

import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.C51044Oj6;
import p000X.C5IY;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceReadRequest extends C0JW {
    public final PresenceReadRequestType A00;
    public final String A01;
    public final List A02;
    public static final Companion Companion = new Companion();
    public static final C47R[] A03 = {(C47R) PresenceReadRequestType.A00.getValue(), null, new C2WP(C5IY.A01)};

    public final class Companion {
        public final C47R serializer() {
            return C51044Oj6.A00;
        }
    }

    public /* synthetic */ PresenceReadRequest(PresenceReadRequestType presenceReadRequestType, String str, List list, int i) {
        if ((i & 1) == 0) {
            this.A00 = null;
        } else {
            this.A00 = presenceReadRequestType;
        }
        if ((i & 2) == 0) {
            this.A01 = null;
        } else {
            this.A01 = str;
        }
        if ((i & 4) == 0) {
            this.A02 = C17700kr.A00;
        } else {
            this.A02 = list;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PresenceReadRequest) {
                PresenceReadRequest presenceReadRequest = (PresenceReadRequest) obj;
                if (this.A00 != presenceReadRequest.A00 || !C24750yX.areEqual(this.A01, presenceReadRequest.A01) || !C24750yX.areEqual(this.A02, presenceReadRequest.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, ((AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A04(this.A01)) * 31);
    }

    public PresenceReadRequest(PresenceReadRequestType presenceReadRequestType, String str, List list) {
        this.A00 = presenceReadRequestType;
        this.A01 = str;
        this.A02 = list;
    }

    public PresenceReadRequest() {
        this(null, null, C17700kr.A00);
    }
}
