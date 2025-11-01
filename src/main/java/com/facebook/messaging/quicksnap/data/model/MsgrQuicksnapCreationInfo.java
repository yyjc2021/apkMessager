package com.facebook.messaging.quicksnap.data.model;

import android.net.Uri;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HHU;

@Serializable
/* loaded from: classes7.dex */
public final class MsgrQuicksnapCreationInfo extends C0JW {
    public static final Companion Companion = new Companion();
    public Uri A00;
    public MsgrQuicksnapArchive A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public final class Companion {
        public final C47R serializer() {
            return HHU.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrQuicksnapCreationInfo) {
                MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo = (MsgrQuicksnapCreationInfo) obj;
                if (!C24750yX.areEqual(this.A04, msgrQuicksnapCreationInfo.A04) || !C24750yX.areEqual(this.A03, msgrQuicksnapCreationInfo.A03) || !C24750yX.areEqual(this.A05, msgrQuicksnapCreationInfo.A05) || !C24750yX.areEqual(this.A02, msgrQuicksnapCreationInfo.A02) || !C24750yX.areEqual(this.A00, msgrQuicksnapCreationInfo.A00) || !C24750yX.areEqual(this.A01, msgrQuicksnapCreationInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)))) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
