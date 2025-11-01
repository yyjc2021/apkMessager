package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class SoundSyncState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54145QqH(6);
    public int A00;
    public ImmutableList A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0062 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:37:0x0007, B:39:0x000f, B:52:0x0046, B:54:0x004e, B:58:0x0062, B:46:0x0027, B:48:0x002f, B:49:0x0039, B:51:0x0041, B:55:0x0059), top: B:64:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1840920871) {
                            if (iA03 != 460897700) {
                                if (iA03 == 926616000 && strA1q.equals("sound_synced_clips_duration_ms")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    C2N6.A07(immutableListM410of, "soundSyncedClipsDurationMs");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("music_asset_id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "musicAssetId");
                            }
                        } else if (strA1q.equals("music_track_start_time_in_ms")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SoundSyncState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new SoundSyncState(immutableListM410of, strA04, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SoundSyncState soundSyncState = (SoundSyncState) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "music_asset_id", soundSyncState.A02);
            int i = soundSyncState.A00;
            c4mk.A16("music_track_start_time_in_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sound_synced_clips_duration_ms", soundSyncState.A01);
            c4mk.A0j();
        }
    }

    public SoundSyncState(ImmutableList immutableList, String str, int i) {
        C2N6.A07(str, "musicAssetId");
        this.A02 = str;
        this.A00 = i;
        C2N6.A07(immutableList, "soundSyncedClipsDurationMs");
        this.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SoundSyncState) {
                SoundSyncState soundSyncState = (SoundSyncState) obj;
                if (!C24750yX.areEqual(this.A02, soundSyncState.A02) || this.A00 != soundSyncState.A00 || !C24750yX.areEqual(this.A01, soundSyncState.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, (C2N6.A03(this.A02) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a));
        }
    }
}
