package com.facebook.composer.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.composer.model.ExternalSongOverlayInfo;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ComposerMediaOverlayData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(16);
    public ExternalSongOverlayInfo A00;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ExternalSongOverlayInfo externalSongOverlayInfo = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        if (ECG.A03(abstractC78133k5, strA1q) == 234633907 && strA1q.equals("external_song_overlay_info")) {
                            externalSongOverlayInfo = (ExternalSongOverlayInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, ExternalSongOverlayInfo.class);
                        } else {
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMediaOverlayData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMediaOverlayData composerMediaOverlayData = new ComposerMediaOverlayData();
            composerMediaOverlayData.A00 = externalSongOverlayInfo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMediaOverlayData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, ((ComposerMediaOverlayData) obj).A00, "external_song_overlay_info");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ComposerMediaOverlayData) && C24750yX.areEqual(this.A00, ((ComposerMediaOverlayData) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ExternalSongOverlayInfo externalSongOverlayInfo = this.A00;
        if (externalSongOverlayInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            externalSongOverlayInfo.writeToParcel(parcel, i);
        }
    }
}
