package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ComposerShareToStoryData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54143QqF(4);
    public String A00;
    public String A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #0 {Exception -> 0x007b, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0044, B:20:0x004c, B:24:0x005e, B:12:0x0025, B:14:0x002d, B:15:0x0032, B:17:0x003a, B:21:0x0055), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = "ONCE";
            String strA042 = "PUBLIC";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1272961740) {
                            if (iA03 != -109284052) {
                                if (iA03 == 765660601 && strA1q.equals("sharing_frequency")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "sharingFrequency");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("is_enabled")) {
                                zA1S = abstractC78133k5.A1S();
                            }
                        } else if (strA1q.equals("story_audience_mode")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "storyAudienceMode");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerShareToStoryData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerShareToStoryData composerShareToStoryData = new ComposerShareToStoryData();
            composerShareToStoryData.A02 = zA1S;
            C2N6.A07(strA04, "sharingFrequency");
            composerShareToStoryData.A00 = strA04;
            C2N6.A07(strA042, "storyAudienceMode");
            composerShareToStoryData.A01 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerShareToStoryData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerShareToStoryData composerShareToStoryData = (ComposerShareToStoryData) obj;
            c4mk.A0m();
            boolean z = composerShareToStoryData.A02;
            c4mk.A16("is_enabled");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "sharing_frequency", composerShareToStoryData.A00);
            AbstractC39481nm.A0E(c4mk, "story_audience_mode", composerShareToStoryData.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerShareToStoryData) {
                ComposerShareToStoryData composerShareToStoryData = (ComposerShareToStoryData) obj;
                if (this.A02 != composerShareToStoryData.A02 || !C24750yX.areEqual(this.A00, composerShareToStoryData.A00) || !C24750yX.areEqual(this.A01, composerShareToStoryData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A02)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerShareToStoryData{isEnabled=");
        sbA0k.append(this.A02);
        sbA0k.append(", sharingFrequency=");
        sbA0k.append(this.A00);
        sbA0k.append(", storyAudienceMode=");
        return AbstractC165647oU.A0b(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
