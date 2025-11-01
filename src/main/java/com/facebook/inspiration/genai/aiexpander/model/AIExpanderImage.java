package com.facebook.inspiration.genai.aiexpander.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.proxygen.TraceFieldType;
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
import p000X.ECF;
import p000X.EnumC39391nP;
import p000X.QlH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AIExpanderImage implements Parcelable {
    public static volatile MediaData A04;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(49);
    public MediaData A00;
    public String A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04;
            MediaData mediaDataA0U = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str2 = "";
            String str3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode == 116076) {
                                str = TraceFieldType.Uri;
                                if (strA0q.equals(TraceFieldType.Uri)) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str3 = strA04;
                                    C2N6.A07(strA04, str);
                                }
                            } else if (iHashCode == 1939375909 && strA0q.equals("media_data")) {
                                mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                hashSetA0x = AbstractC44815L6u.A0p(mediaDataA0U, "mediaData", hashSetA0x);
                            }
                            abstractC78133k5.A2B();
                        } else {
                            str = "id";
                            if (strA0q.equals("id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                str2 = strA04;
                                C2N6.A07(strA04, str);
                            }
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AIExpanderImage.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AIExpanderImage(mediaDataA0U, str2, str3, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AIExpanderImage aIExpanderImage = (AIExpanderImage) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", aIExpanderImage.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, aIExpanderImage.A00(), "media_data");
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Uri, aIExpanderImage.A02);
            c4mk.A0j();
        }
    }

    public AIExpanderImage(MediaData mediaData, String str, String str2, Set set) {
        ECF.A1W(str);
        this.A01 = str;
        this.A00 = mediaData;
        C2N6.A07(str2, TraceFieldType.Uri);
        this.A02 = str2;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MediaData A00() {
        if (this.A03.contains("mediaData")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = QlH.A00();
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
            if (obj instanceof AIExpanderImage) {
                AIExpanderImage aIExpanderImage = (AIExpanderImage) obj;
                if (!C24750yX.areEqual(this.A01, aIExpanderImage.A01) || !C24750yX.areEqual(A00(), aIExpanderImage.A00()) || !C24750yX.areEqual(this.A02, aIExpanderImage.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A00(), C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        MediaData mediaData = this.A00;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
