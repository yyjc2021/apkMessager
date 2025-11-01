package com.facebook.neko.directinstall.digitalturbine;

import kotlinx.serialization.Serializable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50241OIb;

@Serializable
/* loaded from: classes9.dex */
public final class DTTaskInfo extends C0JW {
    public static final Companion Companion = new Companion();
    public int A00;
    public DTApplication A01;
    public Double A02;
    public String A03;
    public String A04;

    public final class Companion {
        public final C47R serializer() {
            return C50241OIb.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DTTaskInfo) {
                DTTaskInfo dTTaskInfo = (DTTaskInfo) obj;
                if (!C24750yX.areEqual(this.A04, dTTaskInfo.A04) || this.A00 != dTTaskInfo.A00 || !C24750yX.areEqual(this.A01, dTTaskInfo.A01) || !C24750yX.areEqual(this.A02, dTTaskInfo.A02) || !C24750yX.areEqual(this.A03, dTTaskInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A03(this.A04) + this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DTTaskInfo(taskId=");
        sbA0k.append(this.A04);
        sbA0k.append(", status=");
        sbA0k.append(this.A00);
        sbA0k.append(", application=");
        sbA0k.append(this.A01);
        sbA0k.append(", progressValue=");
        sbA0k.append(this.A02);
        sbA0k.append(", partnerMetadata=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
