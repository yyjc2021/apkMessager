package com.facebook.messaging.photos.editing.layer;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.messaging.font.FontAsset;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C41734Jmf;
import p000X.EGL;
import p000X.EnumC32439FKg;
import p000X.EnumC39833Ive;
import p000X.FKG;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class TextLayer extends Layer {
    public static final Parcelable.Creator CREATOR = new EGL(5);
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A05;
    public CharSequence A0A;
    public int A04 = -1;
    public int A06 = 1;
    public FKG A08 = FKG.CLEAR;
    public FontAsset A07 = null;
    public boolean A0C = false;
    public boolean A0D = true;
    public boolean A0E = false;
    public EnumC32439FKg A09 = EnumC32439FKg.REGULAR;
    public Integer A0B = C0RG.A00;

    public TextLayer() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public boolean A04() {
        if (this.A09 != EnumC32439FKg.USER_PROMPT) {
            CharSequence charSequence = this.A0A;
            if (charSequence != null) {
                String strValueOf = String.valueOf(charSequence);
                int length = strValueOf.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    int i2 = length;
                    if (!z) {
                        i2 = i;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(strValueOf, i2);
                    if (z) {
                        if (!zA1K) {
                            break;
                        }
                        length--;
                    } else if (zA1K) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                if (AbstractC93754aD.A0o(length, i, strValueOf).length() == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public boolean A05() {
        return false;
    }

    public final void A0B(float f, float f2, float f3) {
        this.A00 = f;
        this.A02 = f2;
        this.A01 = f3;
        C41734Jmf.A00(this, EnumC39833Ive.A08);
    }

    public final void A0C(CharSequence charSequence) {
        this.A0A = charSequence;
        C41734Jmf.A00(this, EnumC39833Ive.A05);
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.A0A, parcel, 0);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A01);
    }
}
