package com.facebook.inspiration.analytics.mediaaccuracy.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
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
import p000X.C54144QqG;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MediaAccuracyGLRenderer implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(30);
    public RelativeImageOverlayParams A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x0049 A[Catch: Exception -> 0x0053, TRY_LEAVE, TryCatch #0 {Exception -> 0x0053, blocks: (B:32:0x0003, B:34:0x000b, B:42:0x0030, B:44:0x0038, B:48:0x0049, B:39:0x001e, B:41:0x0026, B:45:0x0040), top: B:54:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            RelativeImageOverlayParams relativeImageOverlayParams = null;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 1194415158) {
                            if (iA03 == 1257558860 && strA1q.equals("relative_image_overlay_params")) {
                                relativeImageOverlayParams = (RelativeImageOverlayParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, RelativeImageOverlayParams.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("render_key")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA04, "renderKey");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyGLRenderer.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyGLRenderer(relativeImageOverlayParams, strA04);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyGLRenderer mediaAccuracyGLRenderer = (MediaAccuracyGLRenderer) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyGLRenderer.A00, "relative_image_overlay_params");
            AbstractC39481nm.A0E(c4mk, "render_key", mediaAccuracyGLRenderer.A01);
            c4mk.A0j();
        }
    }

    public MediaAccuracyGLRenderer(RelativeImageOverlayParams relativeImageOverlayParams, String str) {
        this.A00 = relativeImageOverlayParams;
        C2N6.A07(str, "renderKey");
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyGLRenderer) {
                MediaAccuracyGLRenderer mediaAccuracyGLRenderer = (MediaAccuracyGLRenderer) obj;
                if (!C24750yX.areEqual(this.A00, mediaAccuracyGLRenderer.A00) || !C24750yX.areEqual(this.A01, mediaAccuracyGLRenderer.A01)) {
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
        RelativeImageOverlayParams relativeImageOverlayParams = this.A00;
        if (relativeImageOverlayParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            relativeImageOverlayParams.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A01);
    }
}
