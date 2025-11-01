package com.facebook.ipc.composer.model;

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
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC56730STn;
import p000X.QlH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CollaborativePostContributionData implements Parcelable {
    public static volatile EnumC56730STn A04;
    public static volatile MediaData A05;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(19);
    public EnumC56730STn A00;
    public MediaData A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:28:0x007a A[Catch: Exception -> 0x009a, TRY_LEAVE, TryCatch #0 {Exception -> 0x009a, blocks: (B:3:0x0007, B:5:0x000f, B:11:0x0026, B:13:0x002e, B:15:0x003d, B:24:0x006e, B:28:0x007a, B:19:0x004f, B:21:0x0057, B:23:0x006a, B:16:0x0042, B:18:0x004a, B:25:0x0071), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04 = null;
            EnumC56730STn enumC56730STn = null;
            MediaData mediaDataA0U = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 1743115447) {
                            if (iHashCode != 1874533587) {
                                if (iHashCode == 1939375909 && strA0q.equals("media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    str = "mediaData";
                                    C2N6.A07(mediaDataA0U, "mediaData");
                                    if (!hashSetA0x.contains("mediaData")) {
                                        hashSetA0x = C18N.A0y(hashSetA0x);
                                        hashSetA0x.add(str);
                                    }
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("contribution_format_type")) {
                                enumC56730STn = (EnumC56730STn) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56730STn.class);
                                str = "contributionFormatType";
                                C2N6.A07(enumC56730STn, "contributionFormatType");
                                if (!hashSetA0x.contains("contributionFormatType")) {
                                    hashSetA0x = C18N.A0y(hashSetA0x);
                                    hashSetA0x.add(str);
                                }
                            }
                        } else if (strA0q.equals("contribution_caption")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CollaborativePostContributionData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CollaborativePostContributionData collaborativePostContributionData = new CollaborativePostContributionData();
            collaborativePostContributionData.A02 = strA04;
            collaborativePostContributionData.A00 = enumC56730STn;
            collaborativePostContributionData.A01 = mediaDataA0U;
            collaborativePostContributionData.A03 = Collections.unmodifiableSet(hashSetA0x);
            collaborativePostContributionData.A01().A03();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return collaborativePostContributionData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CollaborativePostContributionData collaborativePostContributionData = (CollaborativePostContributionData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "contribution_caption", collaborativePostContributionData.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, collaborativePostContributionData.A00(), "contribution_format_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, collaborativePostContributionData.A01(), "media_data");
            c4mk.A0j();
        }
    }

    public EnumC56730STn A00() {
        if (this.A03.contains("contributionFormatType")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC56730STn.A02;
                }
            }
        }
        return A04;
    }

    public MediaData A01() {
        if (this.A03.contains("mediaData")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = new MediaData(new QlH());
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CollaborativePostContributionData) {
                CollaborativePostContributionData collaborativePostContributionData = (CollaborativePostContributionData) obj;
                if (!C24750yX.areEqual(this.A02, collaborativePostContributionData.A02) || A00() != collaborativePostContributionData.A00() || !C24750yX.areEqual(A01(), collaborativePostContributionData.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), (C2N6.A03(this.A02) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A0x(parcel, this.A00);
        AbstractC50866Og1.A0z(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
