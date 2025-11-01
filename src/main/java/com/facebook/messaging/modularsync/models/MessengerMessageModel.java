package com.facebook.messaging.modularsync.models;

import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.HHO;
import p000X.HHP;

@Serializable
/* loaded from: classes7.dex */
public final class MessengerMessageModel extends C0JW {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;
    public static final Companion Companion = new Companion();
    public static final C47R[] A06 = {null, null, null, null, null, new C2WP(HHP.A00)};

    public final class Companion {
        public final C47R serializer() {
            return HHO.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerMessageModel) {
                MessengerMessageModel messengerMessageModel = (MessengerMessageModel) obj;
                if (!C24750yX.areEqual(this.A01, messengerMessageModel.A01) || !C24750yX.areEqual(this.A04, messengerMessageModel.A04) || !C24750yX.areEqual(this.A02, messengerMessageModel.A02) || !C24750yX.areEqual(this.A03, messengerMessageModel.A03) || this.A00 != messengerMessageModel.A00 || !C24750yX.areEqual(this.A05, messengerMessageModel.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A01))))));
    }
}
