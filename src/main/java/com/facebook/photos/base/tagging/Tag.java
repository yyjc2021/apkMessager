package com.facebook.photos.base.tagging;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.tagging.model.TaggingProfile;
import com.facebook.user.model.Name;
import com.google.common.base.Objects;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC36437HSs;
import p000X.AbstractC46710MMq;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44888LAh;
import p000X.MGI;
import p000X.MGh;
import p000X.OYS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Tag extends AbstractC46710MMq implements Parcelable, OYS {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(57);
    public long A00;
    public long A01;
    public long A02;
    public TagTarget A03;
    public MGI A04;
    public TaggingProfile.Type A05;
    public Name A06;
    public String A07;
    public String A08;
    public Map A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.OYS
    public OYS AGC(PointF pointF, RectF rectF, float f) {
        Parcelable faceBox;
        TagTarget tagTarget = this.A03;
        if (tagTarget instanceof TagPoint) {
            PointF pointF2 = new PointF(pointF.x, pointF.y);
            List list = ((TagPoint) tagTarget).A02;
            TagPoint tagPoint = new TagPoint();
            tagPoint.A00 = pointF2;
            float f2 = pointF2.x;
            float f3 = pointF2.y;
            tagPoint.A01 = new RectF(f2, f3, f2, f3);
            tagPoint.A02 = list;
            faceBox = tagPoint;
        } else if (tagTarget instanceof FaceBox) {
            FaceBox faceBox2 = (FaceBox) tagTarget;
            faceBox = new FaceBox(rectF, faceBox2.A09, faceBox2.A0B, true);
        } else {
            FaceBoxStub faceBoxStub = new FaceBoxStub();
            faceBoxStub.A02 = rectF;
            faceBoxStub.A01 = new PointF(rectF.centerX(), rectF.bottom);
            faceBoxStub.A00 = new PointF(rectF.centerX(), rectF.centerY());
            faceBox = faceBoxStub;
        }
        Name name = this.A06;
        long j = this.A00;
        TaggingProfile.Type type = this.A05;
        C24750yX.A0G(name, 2);
        Tag tag = new Tag();
        tag.A04 = MGI.A05;
        tag.A03 = (TagTarget) faceBox;
        tag.A06 = name;
        tag.A00 = j;
        tag.A0A = false;
        tag.A0B = false;
        if (type == null) {
            type = TaggingProfile.Type.UNKNOWN;
        }
        tag.A05 = type;
        tag.A09 = new EnumMap(MGh.class);
        tag.A02 = -1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tag.A0A = this.A0A;
        Map map = this.A09;
        C24750yX.A0G(map, 0);
        tag.A09.putAll(map);
        tag.A01 = this.A01;
        tag.A08 = this.A08;
        tag.A07 = this.A07;
        tag.A02 = this.A02;
        return tag;
    }

    @Override // p000X.OYS
    public RectF Auc() {
        return this.A03.AcR();
    }

    @Override // p000X.OYS
    public PointF Aui() {
        return this.A03.BHr();
    }

    @Override // p000X.OYS
    public MGI B3y() {
        return this.A04;
    }

    @Override // p000X.OYS
    public float BBF() {
        return 0.0f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return this.A00 == tag.A00 && Objects.equal(this.A06, tag.A06) && this.A02 == tag.A02;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Long.valueOf(this.A00), this.A06, Long.valueOf(this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeLong(this.A00);
        AbstractC93734aB.A1J(parcel, this.A05);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        Map map = this.A09;
        parcel.writeInt(map.size());
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            MGh mGh = (MGh) itA0v.next();
            parcel.writeSerializable(mGh);
            Object obj = map.get(mGh);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            parcel.writeFloat(((PointF) obj).x);
            Object obj2 = map.get(mGh);
            if (obj2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            parcel.writeFloat(((PointF) obj2).y);
        }
        parcel.writeLong(this.A01);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A02);
    }
}
