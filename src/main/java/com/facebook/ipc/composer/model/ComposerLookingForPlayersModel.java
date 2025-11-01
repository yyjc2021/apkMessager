package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerLookingForPlayersModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(76);
    public int A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0036, B:16:0x003e, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2107390546:
                                if (!strA0q.equals("follower_count")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1183168043:
                                if (strA0q.equals("game_photo_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -195606392:
                                if (strA0q.equals("game_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "gameId");
                                    break;
                                }
                                break;
                            case 971019211:
                                if (strA0q.equals("game_title")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "gameTitle");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerLookingForPlayersModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerLookingForPlayersModel composerLookingForPlayersModel = new ComposerLookingForPlayersModel();
            composerLookingForPlayersModel.A00 = iA1y;
            C2N6.A07(strA042, "gameId");
            composerLookingForPlayersModel.A01 = strA042;
            composerLookingForPlayersModel.A02 = strA04;
            C2N6.A07(strA043, "gameTitle");
            composerLookingForPlayersModel.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerLookingForPlayersModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerLookingForPlayersModel composerLookingForPlayersModel = (ComposerLookingForPlayersModel) obj;
            c4mk.A0m();
            int i = composerLookingForPlayersModel.A00;
            c4mk.A16("follower_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "game_id", composerLookingForPlayersModel.A01);
            AbstractC39481nm.A0E(c4mk, "game_photo_url", composerLookingForPlayersModel.A02);
            AbstractC39481nm.A0E(c4mk, "game_title", composerLookingForPlayersModel.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerLookingForPlayersModel) {
                ComposerLookingForPlayersModel composerLookingForPlayersModel = (ComposerLookingForPlayersModel) obj;
                if (this.A00 != composerLookingForPlayersModel.A00 || !C24750yX.areEqual(this.A01, composerLookingForPlayersModel.A01) || !C24750yX.areEqual(this.A02, composerLookingForPlayersModel.A02) || !C24750yX.areEqual(this.A03, composerLookingForPlayersModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, this.A00 + 31)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        ECK.A1N(parcel, this.A02);
        parcel.writeString(this.A03);
    }
}
