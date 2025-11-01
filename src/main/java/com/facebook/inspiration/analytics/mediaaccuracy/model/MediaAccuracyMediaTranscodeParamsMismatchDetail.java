package com.facebook.inspiration.analytics.mediaaccuracy.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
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
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyMediaTranscodeParamsMismatchDetail implements Parcelable {
    public static volatile MediaAccuracyMediaTranscodeParams A03;
    public static volatile MediaAccuracyMediaTranscodeParams A04;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(33);
    public MediaAccuracyMediaTranscodeParams A00;
    public MediaAccuracyMediaTranscodeParams A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[Catch: Exception -> 0x0075, TRY_LEAVE, TryCatch #0 {Exception -> 0x0075, blocks: (B:3:0x0006, B:5:0x000e, B:9:0x0020, B:11:0x0028, B:13:0x003b, B:19:0x005f, B:23:0x006b, B:14:0x0040, B:16:0x0048, B:18:0x005b, B:20:0x0062), top: B:29:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams = null;
            MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 419949109) {
                            if (iHashCode == 747368193 && strA0q.equals("media_accuracy_transcode_params_compare")) {
                                mediaAccuracyMediaTranscodeParams2 = (MediaAccuracyMediaTranscodeParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMediaTranscodeParams.class);
                                str = "mediaAccuracyTranscodeParamsCompare";
                                C2N6.A07(mediaAccuracyMediaTranscodeParams2, "mediaAccuracyTranscodeParamsCompare");
                                if (!hashSetA0x.contains("mediaAccuracyTranscodeParamsCompare")) {
                                    hashSetA0x = C18N.A0y(hashSetA0x);
                                    hashSetA0x.add(str);
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("media_accuracy_transcode_params_base")) {
                            mediaAccuracyMediaTranscodeParams = (MediaAccuracyMediaTranscodeParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMediaTranscodeParams.class);
                            str = "mediaAccuracyTranscodeParamsBase";
                            C2N6.A07(mediaAccuracyMediaTranscodeParams, "mediaAccuracyTranscodeParamsBase");
                            if (!hashSetA0x.contains("mediaAccuracyTranscodeParamsBase")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add(str);
                            }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMediaTranscodeParamsMismatchDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyMediaTranscodeParamsMismatchDetail(mediaAccuracyMediaTranscodeParams, mediaAccuracyMediaTranscodeParams2, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMediaTranscodeParamsMismatchDetail mediaAccuracyMediaTranscodeParamsMismatchDetail = (MediaAccuracyMediaTranscodeParamsMismatchDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMediaTranscodeParamsMismatchDetail.A00(), "media_accuracy_transcode_params_base");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMediaTranscodeParamsMismatchDetail.A01(), "media_accuracy_transcode_params_compare");
            c4mk.A0j();
        }
    }

    public MediaAccuracyMediaTranscodeParamsMismatchDetail(MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams, MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams2, Set set) {
        this.A00 = mediaAccuracyMediaTranscodeParams;
        this.A01 = mediaAccuracyMediaTranscodeParams2;
        this.A02 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MediaAccuracyMediaTranscodeParams A00() {
        if (this.A02.contains("mediaAccuracyTranscodeParamsBase")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = new MediaAccuracyMediaTranscodeParams(ImmutableList.m410of(), ImmutableList.m410of(), "DUMMY", -1, -1, -1, -1, 0, false, false, false);
                }
            }
        }
        return A03;
    }

    public MediaAccuracyMediaTranscodeParams A01() {
        if (this.A02.contains("mediaAccuracyTranscodeParamsCompare")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = new MediaAccuracyMediaTranscodeParams(ImmutableList.m410of(), ImmutableList.m410of(), "DUMMY", -1, -1, -1, -1, 0, false, false, false);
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
            if (obj instanceof MediaAccuracyMediaTranscodeParamsMismatchDetail) {
                MediaAccuracyMediaTranscodeParamsMismatchDetail mediaAccuracyMediaTranscodeParamsMismatchDetail = (MediaAccuracyMediaTranscodeParamsMismatchDetail) obj;
                if (!C24750yX.areEqual(A00(), mediaAccuracyMediaTranscodeParamsMismatchDetail.A00()) || !C24750yX.areEqual(A01(), mediaAccuracyMediaTranscodeParamsMismatchDetail.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A03(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
