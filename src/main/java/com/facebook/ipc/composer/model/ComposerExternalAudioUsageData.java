package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerExternalAudioUsageData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(47);
    public ImmutableList A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x007d, TRY_LEAVE, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0046, B:20:0x004e, B:24:0x0060, B:12:0x0025, B:14:0x002d, B:15:0x0034, B:17:0x003c, B:21:0x0057), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            String strA04 = "FB_COMPOSER";
            String strA042 = "FACEBOOK_VOD";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1716035038) {
                            if (iHashCode != 552400987) {
                                if (iHashCode == 1370960642 && strA0q.equals("audio_library_product")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "audioLibraryProduct");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("external_audio_list")) {
                                immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerExternalAudio.class);
                            }
                        } else if (strA0q.equals("derived_content_type")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "derivedContentType");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerExternalAudioUsageData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerExternalAudioUsageData composerExternalAudioUsageData = new ComposerExternalAudioUsageData();
            C2N6.A07(strA04, "audioLibraryProduct");
            composerExternalAudioUsageData.A01 = strA04;
            C2N6.A07(strA042, "derivedContentType");
            composerExternalAudioUsageData.A02 = strA042;
            composerExternalAudioUsageData.A00 = immutableListA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerExternalAudioUsageData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerExternalAudioUsageData composerExternalAudioUsageData = (ComposerExternalAudioUsageData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "audio_library_product", composerExternalAudioUsageData.A01);
            AbstractC39481nm.A0E(c4mk, "derived_content_type", composerExternalAudioUsageData.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "external_audio_list", composerExternalAudioUsageData.A00);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerExternalAudioUsageData) {
                ComposerExternalAudioUsageData composerExternalAudioUsageData = (ComposerExternalAudioUsageData) obj;
                if (!C24750yX.areEqual(this.A01, composerExternalAudioUsageData.A01) || !C24750yX.areEqual(this.A02, composerExternalAudioUsageData.A02) || !C24750yX.areEqual(this.A00, composerExternalAudioUsageData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA16 = ECK.A16(parcel, immutableList);
        while (c4ggA16.hasNext()) {
            parcel.writeParcelable((ComposerExternalAudio) c4ggA16.next(), i);
        }
    }
}
