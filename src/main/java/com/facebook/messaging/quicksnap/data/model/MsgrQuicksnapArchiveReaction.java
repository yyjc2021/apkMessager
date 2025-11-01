package com.facebook.messaging.quicksnap.data.model;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HHR;

@Serializable
/* loaded from: classes7.dex */
public final class MsgrQuicksnapArchiveReaction extends C0JW {
    public static final Companion Companion = new Companion();
    public String A00;
    public String A01;

    public final class Companion {
        public final C47R serializer() {
            return HHR.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrQuicksnapArchiveReaction) {
                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = (MsgrQuicksnapArchiveReaction) obj;
                if (!C24750yX.areEqual(this.A00, msgrQuicksnapArchiveReaction.A00) || !C24750yX.areEqual(this.A01, msgrQuicksnapArchiveReaction.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }
}
