package com.facebook.media.model.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.media.model.MediaModel;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class MediaModelWithFeatures implements Parcelable {
    public static volatile MediaModel A03;
    public static volatile MediaFeatures A04;
    public static final Parcelable.Creator CREATOR = HVy.A00(17);
    public MediaModel A00;
    public MediaFeatures A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:23:0x006c A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #0 {Exception -> 0x0083, blocks: (B:3:0x0006, B:5:0x000e, B:9:0x0020, B:11:0x0028, B:13:0x003b, B:19:0x005f, B:23:0x006c, B:14:0x0041, B:16:0x0049, B:18:0x005a, B:20:0x0063), top: B:29:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            HashSet hashSet;
            MediaFeatures mediaFeatures = null;
            MediaModel mediaModel = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 == -290659267) {
                            str = "features";
                            if (strA1q.equals("features")) {
                                mediaFeatures = (MediaFeatures) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaFeatures.class);
                                C2N6.A07(mediaFeatures, "features");
                                if (!hashSetA0x.contains("features")) {
                                    hashSet = new HashSet(hashSetA0x);
                                    hashSetA0x = hashSet;
                                    hashSet.add(str);
                                }
                            }
                        } else if (iA03 == -175346 && strA1q.equals("media_model")) {
                            mediaModel = (MediaModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaModel.class);
                            str = "mediaModel";
                            C2N6.A07(mediaModel, "mediaModel");
                            if (!hashSetA0x.contains("mediaModel")) {
                                hashSet = new HashSet(hashSetA0x);
                                hashSetA0x = hashSet;
                                hashSet.add(str);
                            }
                        } else {
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaModelWithFeatures.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaModelWithFeatures mediaModelWithFeatures = new MediaModelWithFeatures();
            mediaModelWithFeatures.A01 = mediaFeatures;
            mediaModelWithFeatures.A00 = mediaModel;
            mediaModelWithFeatures.A02 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaModelWithFeatures;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaModelWithFeatures mediaModelWithFeatures = (MediaModelWithFeatures) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaModelWithFeatures.A01(), "features");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaModelWithFeatures.A00(), "media_model");
            c4mk.A0j();
        }
    }

    public MediaModel A00() {
        if (this.A02.contains("mediaModel")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    HashSet hashSetA0e = AbstractC93764aE.A0e("mediaType", hashSetA0x, hashSetA0x);
                    MediaModel mediaModel = new MediaModel();
                    mediaModel.A00 = 0;
                    mediaModel.A06 = "not_used";
                    mediaModel.A01 = 0;
                    mediaModel.A07 = "";
                    mediaModel.A08 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    mediaModel.A05 = null;
                    mediaModel.A02 = 0;
                    mediaModel.A04 = 0L;
                    mediaModel.A03 = 0;
                    mediaModel.A09 = Collections.unmodifiableSet(hashSetA0e);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A03 = mediaModel;
                }
            }
        }
        return A03;
    }

    public MediaFeatures A01() {
        if (this.A02.contains("features")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    MediaFeatures mediaFeatures = new MediaFeatures();
                    mediaFeatures.A00 = null;
                    mediaFeatures.A01 = null;
                    mediaFeatures.A02 = Collections.unmodifiableSet(hashSetA0x);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A04 = mediaFeatures;
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaModelWithFeatures) {
                MediaModelWithFeatures mediaModelWithFeatures = (MediaModelWithFeatures) obj;
                if (!C24750yX.areEqual(A01(), mediaModelWithFeatures.A01()) || !C24750yX.areEqual(A00(), mediaModelWithFeatures.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A03(A01()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A01, i);
        MediaModel mediaModel = this.A00;
        if (mediaModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaModel.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
