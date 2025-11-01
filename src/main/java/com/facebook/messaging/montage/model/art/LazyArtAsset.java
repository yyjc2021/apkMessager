package com.facebook.messaging.montage.model.art;

import android.graphics.Color;
import android.os.Parcel;
import com.facebook.graphservice.tree.TreeJNI;
import p000X.AbstractC10760Rg;
import p000X.C18O;
import p000X.C51T;
import p000X.C58462jc;
import p000X.ECF;
import p000X.FKP;
import p000X.HT4;

/* loaded from: classes7.dex */
public abstract class LazyArtAsset extends ArtAsset {
    public final FKP A00;
    public final ArtAssetDimensions A01;
    public final ArtAssetDimensions A02;
    public final Object A03;
    public final boolean A04;
    public final float A05;
    public final float A06;
    public final String A07;

    public LazyArtAsset(Parcel parcel, FKP fkp) {
        this.A04 = false;
        this.A00 = fkp;
        this.A03 = null;
        this.A05 = parcel.readFloat();
        this.A06 = parcel.readFloat();
        this.A01 = (ArtAssetDimensions) C18O.A07(parcel, ArtAssetDimensions.class);
        this.A02 = (ArtAssetDimensions) C18O.A07(parcel, ArtAssetDimensions.class);
        this.A07 = parcel.readString();
    }

    public float A02() {
        return this.A04 ? (float) ((TreeJNI) this.A03).getDoubleValue(-1267206133) : this.A05;
    }

    public float A03() {
        return this.A04 ? ((float) ECF.A01((TreeJNI) this.A03)) * 180.0f : this.A06;
    }

    public String A04() {
        return this.A04 ? ((HT4) this.A03).A0t(506361563) : this.A07;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeToParcel(Parcel parcel, int i) {
        String strA0n;
        Object obj;
        Object obj2;
        C51T.A0F(parcel, this.A00);
        parcel.writeFloat(A02());
        parcel.writeFloat(A03());
        parcel.writeParcelable(A00(), i);
        parcel.writeParcelable(A01(), i);
        parcel.writeString(A04());
        if (this instanceof TextAsset) {
            TextAsset textAsset = (TextAsset) this;
            boolean z = ((LazyArtAsset) textAsset).A04;
            parcel.writeInt((!z || (obj2 = ((LazyArtAsset) textAsset).A03) == null) ? textAsset.A00 : Color.parseColor(AbstractC10760Rg.A0Z("#", ((HT4) obj2).A0t(94842723))));
            C51T.A0F(parcel, textAsset.A06());
            parcel.writeParcelable(textAsset.A05(), i);
            parcel.writeString((!z || (obj = ((LazyArtAsset) textAsset).A03) == null) ? textAsset.A04 : ((HT4) obj).A0t(951530617));
            C51T.A0F(parcel, textAsset.A07());
            return;
        }
        if (this instanceof StickerAsset) {
            parcel.writeParcelable(((StickerAsset) this).A00, i);
            return;
        }
        ImageAsset imageAsset = (ImageAsset) this;
        Object obj3 = imageAsset.A03;
        if (obj3 == null) {
            strA0n = null;
        } else if (imageAsset.A04) {
            HT4 ht4A0Q = ECF.A0Q((HT4) obj3, C58462jc.class, -102393834);
            if (ht4A0Q != null) {
                strA0n = ht4A0Q.A0n();
            }
        } else {
            strA0n = imageAsset.A00;
        }
        parcel.writeString(strA0n);
    }

    public LazyArtAsset(FKP fkp, Object obj) {
        this.A04 = true;
        this.A00 = fkp;
        this.A03 = obj;
        this.A05 = 1.0f;
        this.A06 = 0.0f;
        this.A01 = null;
        this.A02 = null;
        this.A07 = null;
    }
}
