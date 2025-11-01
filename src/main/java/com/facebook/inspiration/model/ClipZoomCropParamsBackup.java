package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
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
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ClipZoomCropParamsBackup implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(53);
    public InspirationZoomCropParams A00;
    public ImmutableList A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x004c A[Catch: Exception -> 0x0063, TRY_LEAVE, TryCatch #0 {Exception -> 0x0063, blocks: (B:32:0x0005, B:34:0x000d, B:42:0x0036, B:44:0x003f, B:48:0x004c, B:39:0x0020, B:41:0x0029, B:45:0x0043), top: B:54:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationZoomCropParams inspirationZoomCropParamsA0R = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1367159727) {
                            if (iHashCode == 1291294633 && strA0q.equals("zoom_crop_params")) {
                                inspirationZoomCropParamsA0R = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("video_crop_params")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoCropParams.class);
                            C2N6.A07(immutableListM410of, "videoCropParams");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ClipZoomCropParamsBackup.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ClipZoomCropParamsBackup clipZoomCropParamsBackup = new ClipZoomCropParamsBackup();
            C2N6.A07(immutableListM410of, "videoCropParams");
            clipZoomCropParamsBackup.A01 = immutableListM410of;
            clipZoomCropParamsBackup.A00 = inspirationZoomCropParamsA0R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return clipZoomCropParamsBackup;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ClipZoomCropParamsBackup clipZoomCropParamsBackup = (ClipZoomCropParamsBackup) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_crop_params", clipZoomCropParamsBackup.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, clipZoomCropParamsBackup.A00, "zoom_crop_params");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipZoomCropParamsBackup) {
                ClipZoomCropParamsBackup clipZoomCropParamsBackup = (ClipZoomCropParamsBackup) obj;
                if (!C24750yX.areEqual(this.A01, clipZoomCropParamsBackup.A01) || !C24750yX.areEqual(this.A00, clipZoomCropParamsBackup.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoCropParams) c4ggA0a.next(), i);
        }
        InspirationZoomCropParams inspirationZoomCropParams = this.A00;
        if (inspirationZoomCropParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationZoomCropParams.writeToParcel(parcel, i);
        }
    }
}
