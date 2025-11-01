package com.facebook.facedetection.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import p000X.AbstractC44810L6p;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes10.dex */
public final class TagDescriptor implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(79);

    @JsonProperty("bottom")
    public float _bottom;

    @JsonProperty("confidence")
    public float _confidence;

    @JsonProperty("crop")
    public byte[] _crop;

    @JsonProperty("crop_height")
    public int _cropHeight;

    @JsonProperty("crop_width")
    public int _cropWidth;

    @JsonProperty("left")
    public float _left;

    @JsonProperty("model")
    public int _model;

    @JsonProperty("right")
    public float _right;

    @JsonProperty("scale")
    public int _scale;

    @JsonProperty("target_id")
    public float _targetId;

    @JsonProperty("top")
    public float _top;

    /* renamed from: _x */
    @JsonProperty("x")
    public float f3524_x;

    /* renamed from: _y */
    @JsonProperty("y")
    public float f3525_y;

    public TagDescriptor(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2, float f8, byte[] bArr, int i3, int i4) {
        this._targetId = f;
        this.f3524_x = f2;
        this.f3525_y = f3;
        this._left = f4;
        this._top = f5;
        this._right = f6;
        this._bottom = f7;
        this._scale = i;
        this._model = i2;
        this._confidence = f8;
        this._crop = bArr;
        this._cropWidth = i3;
        this._cropHeight = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonProperty("crop")
    public final byte[] getCrop() {
        byte[] bArr = this._crop;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeFloat(this._targetId);
        parcel.writeFloat(this.f3524_x);
        parcel.writeFloat(this.f3525_y);
        parcel.writeFloat(this._left);
        parcel.writeFloat(this._top);
        parcel.writeFloat(this._right);
        parcel.writeFloat(this._bottom);
        parcel.writeInt(this._scale);
        parcel.writeInt(this._model);
        parcel.writeFloat(this._confidence);
        parcel.writeByteArray(this._crop);
        parcel.writeInt(this._cropWidth);
        parcel.writeInt(this._cropHeight);
    }

    public TagDescriptor() {
        this._targetId = 0.0f;
        this.f3524_x = 0.0f;
        this.f3525_y = 0.0f;
        this._left = 0.0f;
        this._top = 0.0f;
        this._right = 0.0f;
        this._bottom = 0.0f;
        this._scale = 0;
        this._model = 0;
        this._confidence = 0.0f;
        this._crop = null;
        this._cropWidth = 0;
        this._cropHeight = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
