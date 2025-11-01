package com.facebook.messaging.threadview.notificationbanner.model.animated;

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
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AnimatedThreadActivityBannerDataModel implements Parcelable {
    public static volatile String A06;
    public static final Parcelable.Creator CREATOR = GUZ.A01(80);
    public long A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0021 A[Catch: Exception -> 0x0082, TryCatch #0 {Exception -> 0x0082, blocks: (B:38:0x000e, B:40:0x0016, B:41:0x001e, B:42:0x0021, B:46:0x002d, B:48:0x0035, B:49:0x003a, B:51:0x0042, B:52:0x0047, B:54:0x004f, B:55:0x0058, B:57:0x0060, B:58:0x006a, B:60:0x0072, B:43:0x0024), top: B:66:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            String strA04 = null;
            String strA0z = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA042 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1266120674:
                                if (!strA1q.equals("aggregated_title")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "aggregatedTitle");
                                    break;
                                }
                            case -336959801:
                                if (strA1q.equals("banners")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, AnimatedThreadActivityBannerSingleViewModel.class);
                                    C2N6.A07(immutableListM410of, "banners");
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA1q.equals("type")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "type");
                                    hashSetA0x = AbstractC22362AkN.A13("type", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1242274399:
                                if (strA1q.equals("max_app_version")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1725551537:
                                if (strA1q.equals("end_time")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AnimatedThreadActivityBannerDataModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AnimatedThreadActivityBannerDataModel(immutableListM410of, strA042, strA04, strA0z, hashSetA0x, jA16);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel = (AnimatedThreadActivityBannerDataModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "aggregated_title", animatedThreadActivityBannerDataModel.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "banners", animatedThreadActivityBannerDataModel.A01);
            long j = animatedThreadActivityBannerDataModel.A00;
            c4mk.A16("end_time");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "max_app_version", animatedThreadActivityBannerDataModel.A03);
            AbstractC39481nm.A0E(c4mk, "type", animatedThreadActivityBannerDataModel.A00());
            c4mk.A0j();
        }
    }

    public AnimatedThreadActivityBannerDataModel(ImmutableList immutableList, String str, String str2, String str3, Set set, long j) {
        C2N6.A07(str, "aggregatedTitle");
        this.A02 = str;
        C2N6.A07(immutableList, "banners");
        this.A01 = immutableList;
        this.A00 = j;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A00() {
        if (this.A05.contains("type")) {
            return this.A04;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnimatedThreadActivityBannerDataModel) {
                AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel = (AnimatedThreadActivityBannerDataModel) obj;
                if (!C24750yX.areEqual(this.A02, animatedThreadActivityBannerDataModel.A02) || !C24750yX.areEqual(this.A01, animatedThreadActivityBannerDataModel.A01) || this.A00 != animatedThreadActivityBannerDataModel.A00 || !C24750yX.areEqual(this.A03, animatedThreadActivityBannerDataModel.A03) || !C24750yX.areEqual(A00(), animatedThreadActivityBannerDataModel.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A01, C2N6.A03(this.A02)), this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AnimatedThreadActivityBannerSingleViewModel) c4ggA0a.next(), i);
        }
        parcel.writeLong(this.A00);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
