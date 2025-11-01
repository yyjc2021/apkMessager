package com.facebook.messaging.threadview.notificationbanner.model.animated;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AnimatedThreadActivityBannerButtonModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(79);
    public String A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:3:0x0003, B:5:0x000b, B:13:0x002b, B:15:0x0033, B:19:0x0040, B:10:0x001e, B:12:0x0026, B:16:0x0037), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 110371416) {
                            if (iA03 == 1102692958 && strA1q.equals("message_on_action")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("title")) {
                            strA0z = ECH.A0z(abstractC78133k5, "title");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AnimatedThreadActivityBannerButtonModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = new AnimatedThreadActivityBannerButtonModel();
            animatedThreadActivityBannerButtonModel.A00 = strA04;
            ECF.A1Y(strA0z);
            animatedThreadActivityBannerButtonModel.A01 = strA0z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return animatedThreadActivityBannerButtonModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = (AnimatedThreadActivityBannerButtonModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "message_on_action", animatedThreadActivityBannerButtonModel.A00);
            AbstractC39481nm.A0E(c4mk, "title", animatedThreadActivityBannerButtonModel.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnimatedThreadActivityBannerButtonModel) {
                AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = (AnimatedThreadActivityBannerButtonModel) obj;
                if (!C24750yX.areEqual(this.A00, animatedThreadActivityBannerButtonModel.A00) || !C24750yX.areEqual(this.A01, animatedThreadActivityBannerButtonModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A00);
        parcel.writeString(this.A01);
    }
}
