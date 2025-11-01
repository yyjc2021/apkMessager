package com.facebook.photos.base.tagging;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44888LAh;
import p000X.MGI;
import p000X.MGh;
import p000X.OYS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FaceBox implements OYS, TagTarget {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(55);
    public int A00;
    public int A01;
    public PointF A03;
    public PointF A04;
    public RectF A05;
    public RectF A06;
    public List A09;
    public Map A0A;
    public boolean A0B;
    public boolean A0C;
    public byte[] A0D;
    public MGI A07 = MGI.A05;
    public String A08 = C18O.A0e();
    public long A02 = -1;

    public FaceBox(RectF rectF, List list, boolean z, boolean z2) {
        this.A0C = z2;
        this.A06 = rectF;
        if (z2) {
            RectF rectF2 = new RectF(rectF);
            Matrix matrix = new Matrix();
            matrix.setTranslate(0.0f, rectF2.height() * (-0.1f));
            matrix.mapRect(rectF2);
            Matrix matrix2 = new Matrix();
            matrix2.setScale(1.25f, 1.25f, rectF2.centerX(), rectF2.centerY());
            matrix2.mapRect(rectF2);
            rectF = rectF2;
        }
        this.A05 = rectF;
        this.A04 = new PointF(rectF.centerX(), this.A05.bottom);
        this.A03 = new PointF(this.A05.centerX(), this.A05.centerY());
        EnumMap enumMap = new EnumMap(MGh.class);
        this.A0A = enumMap;
        A00(MGh.A02, enumMap, this.A05.centerX(), this.A05.bottom);
        A00(MGh.A07, enumMap, this.A05.centerX(), this.A05.top);
        MGh mGh = MGh.A05;
        RectF rectF3 = this.A05;
        A00(mGh, enumMap, rectF3.left, rectF3.centerY());
        MGh mGh2 = MGh.A06;
        RectF rectF4 = this.A05;
        A00(mGh2, enumMap, rectF4.right, rectF4.centerY());
        MGh mGh3 = MGh.A03;
        RectF rectF5 = this.A05;
        A00(mGh3, enumMap, rectF5.left, rectF5.bottom);
        MGh mGh4 = MGh.A04;
        RectF rectF6 = this.A05;
        A00(mGh4, enumMap, rectF6.right, rectF6.bottom);
        MGh mGh5 = MGh.A08;
        RectF rectF7 = this.A05;
        A00(mGh5, enumMap, rectF7.left, rectF7.top);
        MGh mGh6 = MGh.A09;
        RectF rectF8 = this.A05;
        A00(mGh6, enumMap, rectF8.right, rectF8.top);
        this.A0B = z;
        this.A09 = list;
        this.A01 = -1;
        this.A00 = -1;
        this.A0D = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(Enum r1, EnumMap enumMap, float f, float f2) {
        enumMap.put((EnumMap) r1, (Enum) new PointF(f, f2));
    }

    @Override // p000X.OYS
    public OYS AGC(PointF pointF, RectF rectF, float f) {
        return new FaceBox(rectF, this.A09, this.A0B, this.A0C);
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public RectF AcR() {
        return this.A05;
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public PointF AeH() {
        return this.A03;
    }

    @Override // p000X.OYS
    public RectF Auc() {
        return this.A05;
    }

    @Override // p000X.OYS
    public PointF Aui() {
        return this.A04;
    }

    @Override // p000X.OYS
    public MGI B3y() {
        return this.A07;
    }

    @Override // p000X.OYS
    public float BBF() {
        return 0.0f;
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public PointF BHr() {
        return this.A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A08);
        AbstractC44815L6u.A0u(this.A06, parcel);
        AbstractC44815L6u.A0u(this.A05, parcel);
        PointF pointF = this.A04;
        parcel.writeFloat(pointF.x);
        parcel.writeFloat(pointF.y);
        PointF pointF2 = this.A03;
        parcel.writeFloat(pointF2.x);
        parcel.writeFloat(pointF2.y);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        byte[] bArr = this.A0D;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        List list = this.A09;
        if (list != null) {
            parcel.writeInt(list.size());
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeParcelable((Parcelable) list.get(i2), i);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(AbstractC165607oQ.A0y(this.A0A).size());
        for (MGh mGh : AbstractC165607oQ.A0y(this.A0A).keySet()) {
            parcel.writeSerializable(mGh);
            Object obj = AbstractC165607oQ.A0y(this.A0A).get(mGh);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            parcel.writeFloat(((PointF) obj).x);
            Object obj2 = AbstractC165607oQ.A0y(this.A0A).get(mGh);
            if (obj2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            parcel.writeFloat(((PointF) obj2).y);
        }
        parcel.writeLong(this.A02);
    }
}
