package com.facebookpay.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC47401MhW;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C48761NRv;
import p000X.EnumC46644MJa;

/* loaded from: classes9.dex */
public final class ClientSuppressionPolicy implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(19);
    public EnumC46644MJa A00;
    public Integer A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClientSuppressionPolicy) {
                ClientSuppressionPolicy clientSuppressionPolicy = (ClientSuppressionPolicy) obj;
                if (!C24750yX.areEqual(this.A02, clientSuppressionPolicy.A02) || this.A00 != clientSuppressionPolicy.A00 || this.A01 != clientSuppressionPolicy.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((C18P.A05(this.A02) * 31) + AbstractC93734aB.A02(this.A00)) * 31;
        Integer num = this.A01;
        return iA05 + C18Q.A03(num, AbstractC47401MhW.A00(num));
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClientSuppressionPolicy(eventName=");
        sbA0k.append(this.A02);
        sbA0k.append(", payloadField=");
        sbA0k.append(this.A00);
        sbA0k.append(", suppressionMode=");
        Integer num = this.A01;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "EVENT";
                    break;
                case 2:
                    str = "PAYLOAD_FIELD";
                    break;
                default:
                    str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC22360AkL.A0t(str, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        EnumC46644MJa enumC46644MJa = this.A00;
        if (enumC46644MJa == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC46644MJa);
        }
        parcel.writeString(AbstractC47401MhW.A00(this.A01));
    }
}
