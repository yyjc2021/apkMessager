package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass000;
import p000X.C46682MLl;
import p000X.MLK;
import p000X.MLL;
import p000X.NRw;
import p000X.OVO;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class COSEAlgorithmIdentifier implements Parcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(13);
    public OVO A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.MLK[]] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.MLL[]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.MLK] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.MLL] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.MLL] */
    public static COSEAlgorithmIdentifier A00(int i) {
        ?? r5;
        if (i == MLL.LEGACY_RS1.zzb) {
            r5 = MLL.RS1;
        } else {
            ?? Values = MLL.values();
            int length = Values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ?? Values2 = MLK.values();
                    int length2 = Values2.length;
                    for (int i3 = 0; i3 < length2; i3++) {
                        r5 = Values2[i3];
                        if (r5.zzb != i) {
                        }
                    }
                    throw new C46682MLl(AbstractC10760Rg.A0i("Algorithm with COSE value ", AnonymousClass000.A00(84), i));
                }
                r5 = Values[i2];
                if (r5.zzb == i) {
                    break;
                }
                i2++;
            }
        }
        COSEAlgorithmIdentifier cOSEAlgorithmIdentifier = new COSEAlgorithmIdentifier();
        cOSEAlgorithmIdentifier.A00 = (OVO) r5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cOSEAlgorithmIdentifier;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.A00.AYW() == ((COSEAlgorithmIdentifier) obj).A00.AYW();
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.A00), "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00.AYW());
    }
}
