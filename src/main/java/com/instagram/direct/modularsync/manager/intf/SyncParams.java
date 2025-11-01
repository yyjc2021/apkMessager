package com.instagram.direct.modularsync.manager.intf;

import kotlinx.serialization.Serializable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50250OIm;

@Serializable
/* loaded from: classes9.dex */
public final class SyncParams extends C0JW {
    public static final Companion Companion = new Companion();
    public int A00;
    public long A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    public final class Companion {
        public final C47R serializer() {
            return C50250OIm.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SyncParams) {
                SyncParams syncParams = (SyncParams) obj;
                if (!C24750yX.areEqual(this.A03, syncParams.A03) || !C24750yX.areEqual(this.A05, syncParams.A05) || !C24750yX.areEqual(this.A0A, syncParams.A0A) || this.A01 != syncParams.A01 || !C24750yX.areEqual(this.A09, syncParams.A09) || this.A00 != syncParams.A00 || !C24750yX.areEqual(this.A04, syncParams.A04) || !C24750yX.areEqual(this.A02, syncParams.A02) || !C24750yX.areEqual(this.A07, syncParams.A07) || this.A0B != syncParams.A0B || !C24750yX.areEqual(this.A06, syncParams.A06) || !C24750yX.areEqual(this.A08, syncParams.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A06, AbstractC56782gY.A01((((((((AnonymousClass001.A04(this.A09, AbstractC22364AkP.A00(this.A01, AnonymousClass001.A04(this.A0A, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A03))))) + this.A00) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A07)) * 31, this.A0B)) + AbstractC93734aB.A04(this.A08);
    }
}
