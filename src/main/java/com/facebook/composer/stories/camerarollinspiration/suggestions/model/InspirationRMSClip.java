package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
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
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PeB;
import p000X.QlH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationRMSClip implements Parcelable {
    public static volatile MediaData A04;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(25);
    public int A00;
    public int A01;
    public MediaData A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #0 {Exception -> 0x006a, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x0041, B:20:0x0049, B:24:0x0060, B:12:0x0027, B:14:0x002f, B:15:0x0034, B:17:0x003c, B:21:0x0057), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            MediaData mediaData = null;
            int iA1y2 = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -478065615) {
                            if (iA03 != 1106770299) {
                                if (iA03 == 1939375909 && strA1q.equals("media_data")) {
                                    mediaData = (MediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaData.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(mediaData, "mediaData", hashSetA0x);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("start_time_ms")) {
                                iA1y2 = abstractC78133k5.A1y();
                            }
                        } else if (strA1q.equals("duration_ms")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationRMSClip.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationRMSClip(mediaData, hashSetA0x, iA1y, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationRMSClip inspirationRMSClip = (InspirationRMSClip) obj;
            c4mk.A0m();
            int i = inspirationRMSClip.A00;
            c4mk.A16("duration_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationRMSClip.A00(), "media_data");
            ECK.A1W(c4mk, "start_time_ms", inspirationRMSClip.A01);
        }
    }

    public InspirationRMSClip(MediaData mediaData, Set set, int i, int i2) {
        this.A00 = i;
        this.A02 = mediaData;
        this.A01 = i2;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MediaData A00() {
        if (this.A03.contains("mediaData")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    QlH qlH = new QlH();
                    qlH.A06("");
                    qlH.A0E = PeB.A04;
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    qlH.A04(uri);
                    A04 = new MediaData(qlH);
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
            if (obj instanceof InspirationRMSClip) {
                InspirationRMSClip inspirationRMSClip = (InspirationRMSClip) obj;
                if (this.A00 != inspirationRMSClip.A00 || !C24750yX.areEqual(A00(), inspirationRMSClip.A00()) || this.A01 != inspirationRMSClip.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(A00(), this.A00 + 31) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        MediaData mediaData = this.A02;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
