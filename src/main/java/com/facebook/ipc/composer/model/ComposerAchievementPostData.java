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
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerAchievementPostData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(24);
    public String A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[Catch: Exception -> 0x0077, TRY_LEAVE, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0044, B:20:0x004c, B:24:0x0059, B:12:0x0024, B:14:0x002d, B:15:0x0032, B:17:0x003a, B:21:0x0050), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = "";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1390416064) {
                            if (iHashCode != 110371416) {
                                if (iHashCode == 1939875509 && strA0q.equals("media_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("title")) {
                                strA0z = ECH.A0z(abstractC78133k5, "title");
                            }
                        } else if (strA0q.equals("icon_type")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "iconType");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerAchievementPostData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerAchievementPostData composerAchievementPostData = new ComposerAchievementPostData();
            C2N6.A07(strA042, "iconType");
            composerAchievementPostData.A00 = strA042;
            composerAchievementPostData.A01 = strA04;
            C2N6.A07(strA0z, "title");
            composerAchievementPostData.A02 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerAchievementPostData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerAchievementPostData composerAchievementPostData = (ComposerAchievementPostData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "icon_type", composerAchievementPostData.A00);
            AbstractC39481nm.A0E(c4mk, "media_type", composerAchievementPostData.A01);
            AbstractC39481nm.A0E(c4mk, "title", composerAchievementPostData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerAchievementPostData) {
                ComposerAchievementPostData composerAchievementPostData = (ComposerAchievementPostData) obj;
                if (!C24750yX.areEqual(this.A00, composerAchievementPostData.A00) || !C24750yX.areEqual(this.A01, composerAchievementPostData.A01) || !C24750yX.areEqual(this.A02, composerAchievementPostData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        ECK.A1N(parcel, this.A01);
        parcel.writeString(this.A02);
    }
}
