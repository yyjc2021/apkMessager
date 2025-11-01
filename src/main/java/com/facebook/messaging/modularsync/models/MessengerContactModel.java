package com.facebook.messaging.modularsync.models;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HHN;

@Serializable
/* loaded from: classes7.dex */
public final class MessengerContactModel extends C0JW {
    public static final Companion Companion = new Companion();
    public String A00;
    public String A01;
    public String A02;

    public final class Companion {
        public final C47R serializer() {
            return HHN.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerContactModel) {
                MessengerContactModel messengerContactModel = (MessengerContactModel) obj;
                if (!C24750yX.areEqual(this.A00, messengerContactModel.A00) || !C24750yX.areEqual(this.A01, messengerContactModel.A01) || !C24750yX.areEqual(this.A02, messengerContactModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }
}
