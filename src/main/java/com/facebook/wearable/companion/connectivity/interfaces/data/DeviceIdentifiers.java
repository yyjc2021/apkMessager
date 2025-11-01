package com.facebook.wearable.companion.connectivity.interfaces.data;

import kotlinx.serialization.Serializable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50245OIg;

@Serializable
/* loaded from: classes9.dex */
public final class DeviceIdentifiers extends C0JW {
    public static final Companion Companion = new Companion();
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public final class Companion {
        public final C47R serializer() {
            return C50245OIg.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DeviceIdentifiers) {
                DeviceIdentifiers deviceIdentifiers = (DeviceIdentifiers) obj;
                if (!C24750yX.areEqual(this.A03, deviceIdentifiers.A03) || !C24750yX.areEqual(this.A02, deviceIdentifiers.A02) || !C24750yX.areEqual(this.A01, deviceIdentifiers.A01) || !C24750yX.areEqual(this.A00, deviceIdentifiers.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03))));
    }

    public String toString() {
        return AbstractC10760Rg.A17("DeviceIdentifiers(stableIdentifier=", this.A03, ", serialNumber=", this.A02, ", pairingSession=", this.A01, ", btcAddress=", this.A00);
    }
}
