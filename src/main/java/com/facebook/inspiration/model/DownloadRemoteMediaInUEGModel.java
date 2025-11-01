package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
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
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PhT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class DownloadRemoteMediaInUEGModel implements Parcelable {
    public static volatile PhT A04;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(54);
    public PhT A00;
    public String A01;
    public Set A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: Exception -> 0x0080, TRY_LEAVE, TryCatch #0 {Exception -> 0x0080, blocks: (B:3:0x0008, B:5:0x0010, B:18:0x0048, B:20:0x0050, B:24:0x0062, B:12:0x0028, B:14:0x0030, B:15:0x0035, B:17:0x003d, B:21:0x0059), top: B:30:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PhT phTA0O = null;
            boolean zA1S = false;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -481912821) {
                            if (iHashCode != 127171878) {
                                if (iHashCode == 2140787348 && strA0q.equals("media_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "mediaUrl");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("is_video")) {
                                zA1S = abstractC78133k5.A1S();
                            }
                        } else if (strA0q.equals("inspiration_media_source")) {
                            phTA0O = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                            hashSetA0x = AbstractC44815L6u.A0p(phTA0O, "inspirationMediaSource", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, DownloadRemoteMediaInUEGModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel = new DownloadRemoteMediaInUEGModel();
            downloadRemoteMediaInUEGModel.A00 = phTA0O;
            downloadRemoteMediaInUEGModel.A03 = zA1S;
            C2N6.A07(strA04, "mediaUrl");
            downloadRemoteMediaInUEGModel.A01 = strA04;
            downloadRemoteMediaInUEGModel.A02 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return downloadRemoteMediaInUEGModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel = (DownloadRemoteMediaInUEGModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, downloadRemoteMediaInUEGModel.A00(), "inspiration_media_source");
            boolean z = downloadRemoteMediaInUEGModel.A03;
            c4mk.A16("is_video");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "media_url", downloadRemoteMediaInUEGModel.A01);
            c4mk.A0j();
        }
    }

    public PhT A00() {
        if (this.A02.contains("inspirationMediaSource")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = PhT.A0a;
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
            if (obj instanceof DownloadRemoteMediaInUEGModel) {
                DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel = (DownloadRemoteMediaInUEGModel) obj;
                if (A00() != downloadRemoteMediaInUEGModel.A00() || this.A03 != downloadRemoteMediaInUEGModel.A03 || !C24750yX.areEqual(this.A01, downloadRemoteMediaInUEGModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(AbstractC165647oU.A08(A00()) + 31, this.A03));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A00));
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
