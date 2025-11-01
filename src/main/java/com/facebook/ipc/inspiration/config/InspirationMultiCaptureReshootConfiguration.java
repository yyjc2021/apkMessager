package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationMultiCaptureReshootConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(65);
    public int A00;
    public MusicTrackParams A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0041, B:20:0x0049, B:24:0x0056, B:12:0x0023, B:14:0x002b, B:15:0x0034, B:17:0x003c, B:21:0x004d), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MusicTrackParams musicTrackParams = null;
            int iA1y = 0;
            boolean zA1S = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1892372556) {
                            if (iHashCode != 478374612) {
                                if (iHashCode == 1673165271 && strA0q.equals("should_disable_landing_screen")) {
                                    zA1S = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("music_track_params")) {
                                musicTrackParams = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                            }
                        } else if (strA0q.equals("reshot_segment_index")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMultiCaptureReshootConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationMultiCaptureReshootConfiguration inspirationMultiCaptureReshootConfiguration = new InspirationMultiCaptureReshootConfiguration();
            inspirationMultiCaptureReshootConfiguration.A01 = musicTrackParams;
            inspirationMultiCaptureReshootConfiguration.A00 = iA1y;
            inspirationMultiCaptureReshootConfiguration.A02 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationMultiCaptureReshootConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMultiCaptureReshootConfiguration inspirationMultiCaptureReshootConfiguration = (InspirationMultiCaptureReshootConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureReshootConfiguration.A01, "music_track_params");
            int i = inspirationMultiCaptureReshootConfiguration.A00;
            c4mk.A16("reshot_segment_index");
            c4mk.A0q(i);
            AbstractC50866Og1.A1I(c4mk, "should_disable_landing_screen", inspirationMultiCaptureReshootConfiguration.A02);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMultiCaptureReshootConfiguration) {
                InspirationMultiCaptureReshootConfiguration inspirationMultiCaptureReshootConfiguration = (InspirationMultiCaptureReshootConfiguration) obj;
                if (!C24750yX.areEqual(this.A01, inspirationMultiCaptureReshootConfiguration.A01) || this.A00 != inspirationMultiCaptureReshootConfiguration.A00 || this.A02 != inspirationMultiCaptureReshootConfiguration.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02((C2N6.A03(this.A01) * 31) + this.A00, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationMultiCaptureReshootConfiguration{musicTrackParams=");
        sbA0k.append(this.A01);
        sbA0k.append(", reshotSegmentIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldDisableLandingScreen=");
        return AbstractC165647oU.A0c(sbA0k, this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        MusicTrackParams musicTrackParams = this.A01;
        if (musicTrackParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            musicTrackParams.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
