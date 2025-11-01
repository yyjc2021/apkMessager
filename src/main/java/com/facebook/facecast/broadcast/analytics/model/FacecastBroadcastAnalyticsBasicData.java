package com.facebook.facecast.broadcast.analytics.model;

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
import p000X.AbstractC53796QbS;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52241Phl;
import p000X.PhJ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FacecastBroadcastAnalyticsBasicData implements Parcelable {
    public static volatile EnumC52241Phl A06;
    public static volatile PhJ A07;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(78);
    public EnumC52241Phl A00;
    public PhJ A01;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00bb, TryCatch #0 {Exception -> 0x00bb, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x003b, B:16:0x0043, B:17:0x004d, B:19:0x0055, B:20:0x005f, B:22:0x006b, B:23:0x007a, B:25:0x0083, B:8:0x0020), top: B:31:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC52241Phl enumC52241Phl = null;
            PhJ phJ = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2084558552:
                                if (!strA0q.equals("target_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    phJ = (PhJ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhJ.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(phJ, "targetType", hashSetA0x);
                                    break;
                                }
                            case -923160439:
                                if (strA0q.equals(AbstractC76793hO.A00(18))) {
                                    enumC52241Phl = (EnumC52241Phl) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52241Phl.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52241Phl, "sourceSurface", hashSetA0x);
                                    break;
                                }
                                break;
                            case -847808322:
                                if (strA0q.equals("camera_session_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "cameraSessionId");
                                    break;
                                }
                                break;
                            case -84625186:
                                if (strA0q.equals("source_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "sourceType");
                                    break;
                                }
                                break;
                            case 1661853540:
                                if (strA0q.equals("session_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "sessionId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FacecastBroadcastAnalyticsBasicData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            FacecastBroadcastAnalyticsBasicData facecastBroadcastAnalyticsBasicData = new FacecastBroadcastAnalyticsBasicData();
            C2N6.A07(strA04, "cameraSessionId");
            facecastBroadcastAnalyticsBasicData.A02 = strA04;
            C2N6.A07(strA042, "sessionId");
            facecastBroadcastAnalyticsBasicData.A03 = strA042;
            facecastBroadcastAnalyticsBasicData.A00 = enumC52241Phl;
            C2N6.A07(strA043, "sourceType");
            facecastBroadcastAnalyticsBasicData.A04 = strA043;
            facecastBroadcastAnalyticsBasicData.A01 = phJ;
            facecastBroadcastAnalyticsBasicData.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return facecastBroadcastAnalyticsBasicData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FacecastBroadcastAnalyticsBasicData facecastBroadcastAnalyticsBasicData = (FacecastBroadcastAnalyticsBasicData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "camera_session_id", facecastBroadcastAnalyticsBasicData.A02);
            AbstractC39481nm.A0E(c4mk, "session_id", facecastBroadcastAnalyticsBasicData.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, facecastBroadcastAnalyticsBasicData.A00(), AbstractC76793hO.A00(18));
            AbstractC39481nm.A0E(c4mk, "source_type", facecastBroadcastAnalyticsBasicData.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, facecastBroadcastAnalyticsBasicData.A01(), "target_type");
            c4mk.A0j();
        }
    }

    public EnumC52241Phl A00() {
        if (this.A05.contains("sourceSurface")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = EnumC52241Phl.A1D;
                }
            }
        }
        return A06;
    }

    public PhJ A01() {
        if (this.A05.contains("targetType")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = PhJ.A0K;
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FacecastBroadcastAnalyticsBasicData) {
                FacecastBroadcastAnalyticsBasicData facecastBroadcastAnalyticsBasicData = (FacecastBroadcastAnalyticsBasicData) obj;
                if (!C24750yX.areEqual(this.A02, facecastBroadcastAnalyticsBasicData.A02) || !C24750yX.areEqual(this.A03, facecastBroadcastAnalyticsBasicData.A03) || A00() != facecastBroadcastAnalyticsBasicData.A00() || !C24750yX.areEqual(this.A04, facecastBroadcastAnalyticsBasicData.A04) || A01() != facecastBroadcastAnalyticsBasicData.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, (C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + AbstractC165647oU.A08(A00()));
        return (iA04 * 31) + ECJ.A01(A01());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A04);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
