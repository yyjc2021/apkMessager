package com.facebook.messaging.montage.model.art;

import android.os.Parcelable;
import java.util.Comparator;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C36129HFt;
import p000X.C58462jc;
import p000X.EDQ;
import p000X.HT4;

/* loaded from: classes7.dex */
public abstract class ArtAsset implements Parcelable {
    public static final Comparator A00 = new C36129HFt(2);
    public static final Parcelable.Creator CREATOR = EDQ.A00(86);

    public ArtAssetDimensions A00() {
        LazyArtAsset lazyArtAsset = (LazyArtAsset) this;
        if (!lazyArtAsset.A04) {
            ArtAssetDimensions artAssetDimensions = lazyArtAsset.A01;
            if (artAssetDimensions == null) {
                throw AnonymousClass001.A0P("Landscape dimensions cannot be null for non-lazy art asset");
            }
            return artAssetDimensions;
        }
        Object obj = lazyArtAsset.A03;
        if (lazyArtAsset instanceof TextAsset) {
            HT4 ht4 = (HT4) obj;
            return ArtAssetDimensions.A00(C18N.A0K(ht4, 1730945797, -215960785), C18N.A0K(ht4, -655902163, 620638590), C18N.A0K(ht4, -607069047, 579769526));
        }
        C58462jc c58462jc = (C58462jc) obj;
        return ArtAssetDimensions.A00(C18N.A0K(c58462jc, 1730945797, -215960785), C18N.A0K(c58462jc, -655902163, 620638590), C18N.A0K(c58462jc, -607069047, 579769526));
    }

    public ArtAssetDimensions A01() {
        LazyArtAsset lazyArtAsset = (LazyArtAsset) this;
        if (!lazyArtAsset.A04) {
            ArtAssetDimensions artAssetDimensions = lazyArtAsset.A02;
            if (artAssetDimensions == null) {
                throw AnonymousClass001.A0P("Portrait dimensions cannot be null for non-lazy art asset");
            }
            return artAssetDimensions;
        }
        Object obj = lazyArtAsset.A03;
        if (lazyArtAsset instanceof TextAsset) {
            HT4 ht4 = (HT4) obj;
            return ArtAssetDimensions.A00(C18N.A0K(ht4, -1894455771, -215960785), C18N.A0K(ht4, -1971720883, 620638590), C18N.A0K(ht4, 1552223593, 579769526));
        }
        C58462jc c58462jc = (C58462jc) obj;
        return ArtAssetDimensions.A00(C18N.A0K(c58462jc, -1894455771, -215960785), C18N.A0K(c58462jc, -1971720883, 620638590), C18N.A0K(c58462jc, 1552223593, 579769526));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return ((LazyArtAsset) this).A00.ordinal();
    }
}
