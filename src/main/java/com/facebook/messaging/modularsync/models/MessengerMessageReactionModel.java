package com.facebook.messaging.modularsync.models;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HHP;

@Serializable
/* loaded from: classes7.dex */
public final class MessengerMessageReactionModel extends C0JW {
    public static final Companion Companion = new Companion();
    public long A00;
    public String A01;
    public String A02;
    public String A03;

    public final class Companion {
        public final C47R serializer() {
            return HHP.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerMessageReactionModel) {
                MessengerMessageReactionModel messengerMessageReactionModel = (MessengerMessageReactionModel) obj;
                if (!C24750yX.areEqual(this.A02, messengerMessageReactionModel.A02) || !C24750yX.areEqual(this.A03, messengerMessageReactionModel.A03) || !C24750yX.areEqual(this.A01, messengerMessageReactionModel.A01) || this.A00 != messengerMessageReactionModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02))) + C18O.A00(this.A00);
    }
}
