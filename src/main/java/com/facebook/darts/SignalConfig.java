package com.facebook.darts;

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
import p000X.C5IV;
import p000X.OIR;

@Serializable
/* loaded from: classes9.dex */
public final class SignalConfig extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public EventId A04;
    public Float A05;
    public Integer A06;
    public String A07;
    public List A08;
    public static final Companion Companion = new Companion();
    public static final C47R[] A09 = {null, null, null, null, null, null, null, null, new C2WP(C5IV.A01)};

    public final class Companion {
        public final C47R serializer() {
            return OIR.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SignalConfig) {
                SignalConfig signalConfig = (SignalConfig) obj;
                if (this.A04 != signalConfig.A04 || this.A03 != signalConfig.A03 || !C24750yX.areEqual(this.A07, signalConfig.A07) || !C24750yX.areEqual(this.A05, signalConfig.A05) || this.A01 != signalConfig.A01 || this.A02 != signalConfig.A02 || this.A00 != signalConfig.A00 || !C24750yX.areEqual(this.A06, signalConfig.A06) || !C24750yX.areEqual(this.A08, signalConfig.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A08, (((((((((AnonymousClass001.A04(this.A07, AbstractC22364AkP.A00(this.A03, C18N.A06(this.A04))) + AnonymousClass001.A00(this.A05)) * 31) + this.A01) * 31) + this.A02) * 31) + this.A00) * 31) + AbstractC93734aB.A02(this.A06)) * 31);
    }
}
