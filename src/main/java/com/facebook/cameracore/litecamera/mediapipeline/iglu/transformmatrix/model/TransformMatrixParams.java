package com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes10.dex */
public final class TransformMatrixParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L85(92);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public int A0A;
    public int A0B;
    public Integer A0C;
    public Integer A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public TransformMatrixParams(Integer num, Integer num2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C24750yX.A0G(num, 19);
        C24750yX.A0G(num2, 20);
        this.A0H = z;
        this.A07 = f;
        this.A06 = f2;
        this.A08 = f3;
        this.A09 = f4;
        this.A00 = f5;
        this.A0F = z2;
        this.A0G = z3;
        this.A03 = f6;
        this.A02 = f7;
        this.A04 = f8;
        this.A05 = f9;
        this.A01 = f10;
        this.A0E = z4;
        this.A0I = z5;
        this.A0J = z6;
        this.A0B = i;
        this.A0A = i2;
        this.A0D = num;
        this.A0C = num2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "INPUT";
            case 2:
                return "MODEL";
            case 3:
                return "INPUT_AND_MODEL";
            default:
                return "NONE";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransformMatrixParams)) {
            return false;
        }
        TransformMatrixParams transformMatrixParams = (TransformMatrixParams) obj;
        return this.A0H == transformMatrixParams.A0H && this.A07 == transformMatrixParams.A07 && this.A06 == transformMatrixParams.A06 && this.A08 == transformMatrixParams.A08 && this.A09 == transformMatrixParams.A09 && this.A00 == transformMatrixParams.A00 && this.A0F == transformMatrixParams.A0F && this.A0G == transformMatrixParams.A0G && this.A0D == transformMatrixParams.A0D && this.A0C == transformMatrixParams.A0C && this.A03 == transformMatrixParams.A03 && this.A02 == transformMatrixParams.A02 && this.A04 == transformMatrixParams.A04 && this.A05 == transformMatrixParams.A05 && this.A01 == transformMatrixParams.A01 && this.A0E == transformMatrixParams.A0E && this.A0I == transformMatrixParams.A0I && this.A0J == transformMatrixParams.A0J && this.A0B == transformMatrixParams.A0B && this.A0A == transformMatrixParams.A0A;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC56782gY.A02(this.A0H) * 31, this.A07), this.A06), this.A08), this.A09), this.A00), this.A0F), this.A0G);
        Integer num = this.A0D;
        int iA0A = AbstractC36440HSv.A0A(num, A00(num), iA01);
        Integer num2 = this.A0C;
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC36440HSv.A0A(num2, A00(num2), iA0A), this.A03), this.A02), this.A04), this.A05), this.A01), this.A0E), this.A0I), this.A0J) + this.A0B) * 31) + this.A0A;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("scale ");
        sbA0k.append(this.A07);
        sbA0k.append("\nrotation ");
        sbA0k.append(this.A06);
        sbA0k.append("\ntranslationX ");
        sbA0k.append(this.A08);
        sbA0k.append("\ntranslationY ");
        sbA0k.append(this.A09);
        sbA0k.append("\naspectRatio ");
        sbA0k.append(this.A00);
        sbA0k.append("\nforceCenterCropScale ");
        sbA0k.append(this.A0H);
        sbA0k.append("\nflipX ");
        sbA0k.append(this.A0F);
        sbA0k.append("\nflipY ");
        sbA0k.append(this.A0G);
        sbA0k.append("\ntextureTransformTarget ");
        Integer num = this.A0D;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append("\ncontentTransformTarget ");
        Integer num2 = this.A0C;
        sbA0k.append(num2 != null ? A00(num2) : StrictModeDI.empty);
        sbA0k.append("\ncropScale ");
        sbA0k.append(this.A03);
        sbA0k.append("\ncropRotation ");
        sbA0k.append(this.A02);
        sbA0k.append("\ncropTranslationX ");
        sbA0k.append(this.A04);
        sbA0k.append("\ncropTranslationY ");
        sbA0k.append(this.A05);
        sbA0k.append("\ncropAspectRatio ");
        sbA0k.append(this.A01);
        sbA0k.append("\ndisableCropping ");
        sbA0k.append(this.A0E);
        sbA0k.append("\nisFullscreen ");
        sbA0k.append(this.A0I);
        sbA0k.append("\nisSourceFilter ");
        sbA0k.append(this.A0J);
        sbA0k.append("\nsourceWidth ");
        sbA0k.append(this.A0B);
        sbA0k.append("\nsourceHeight ");
        sbA0k.append(this.A0A);
        return AnonymousClass001.A0g(sbA0k, '\n');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeFloat(this.A07);
        parcel.writeFloat(this.A06);
        parcel.writeFloat(this.A08);
        parcel.writeFloat(this.A09);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A05);
        parcel.writeFloat(this.A01);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0B);
        parcel.writeInt(this.A0A);
        parcel.writeString(A00(this.A0D));
        parcel.writeString(A00(this.A0C));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TransformMatrixParams() {
        Integer num = C0RG.A00;
        this(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false);
    }
}
