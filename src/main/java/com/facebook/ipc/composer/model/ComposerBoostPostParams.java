package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerBoostPostParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(35);
    public boolean A00;
    public boolean A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x0065, TRY_LEAVE, TryCatch #0 {Exception -> 0x0065, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003d, B:20:0x0045, B:24:0x0052, B:12:0x0023, B:14:0x002b, B:15:0x0030, B:17:0x0038, B:21:0x0049), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -836689350) {
                            if (iA03 != 1212783341) {
                                if (iA03 == 1542296723 && strA1q.equals("is_video_boost_from_creator_composer")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("is_boost_post_on")) {
                                zA1S = abstractC78133k5.A1S();
                            }
                        } else if (strA1q.equals("should_skip_boost_post_bottom_sheet")) {
                            zA1S3 = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerBoostPostParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerBoostPostParams composerBoostPostParams = new ComposerBoostPostParams();
            composerBoostPostParams.A00 = zA1S;
            composerBoostPostParams.A01 = zA1S2;
            composerBoostPostParams.A02 = zA1S3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerBoostPostParams;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerBoostPostParams composerBoostPostParams = (ComposerBoostPostParams) obj;
            c4mk.A0m();
            boolean z = composerBoostPostParams.A00;
            c4mk.A16("is_boost_post_on");
            c4mk.A1D(z);
            boolean z2 = composerBoostPostParams.A01;
            c4mk.A16("is_video_boost_from_creator_composer");
            c4mk.A1D(z2);
            AbstractC50866Og1.A1I(c4mk, "should_skip_boost_post_bottom_sheet", composerBoostPostParams.A02);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerBoostPostParams) {
                ComposerBoostPostParams composerBoostPostParams = (ComposerBoostPostParams) obj;
                if (this.A00 != composerBoostPostParams.A00 || this.A01 != composerBoostPostParams.A01 || this.A02 != composerBoostPostParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A05(this.A00), this.A01), this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
