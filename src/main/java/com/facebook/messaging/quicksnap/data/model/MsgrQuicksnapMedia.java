package com.facebook.messaging.quicksnap.data.model;

import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HHV;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class MsgrQuicksnapMedia extends C0JW {
    public static final Companion Companion = new Companion();
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    public final class Companion {
        public final C47R serializer() {
            return HHV.A00;
        }
    }

    public MsgrQuicksnapMedia(String str, String str2, int i, int i2) {
        C24750yX.A0G(str2, 2);
        this.A02 = str;
        this.A03 = str2;
        this.A01 = i;
        this.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrQuicksnapMedia) {
                MsgrQuicksnapMedia msgrQuicksnapMedia = (MsgrQuicksnapMedia) obj;
                if (!C24750yX.areEqual(this.A02, msgrQuicksnapMedia.A02) || !C24750yX.areEqual(this.A03, msgrQuicksnapMedia.A03) || this.A01 != msgrQuicksnapMedia.A01 || this.A00 != msgrQuicksnapMedia.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A03, C18P.A05(this.A02) * 31) + this.A01) * 31) + this.A00;
    }
}
