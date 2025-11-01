package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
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
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationTimelineEditorBackupData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(85);
    public InspirationMultiCaptureState A00;
    public InspirationVideoEditingData A01;
    public ImmutableList A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x005d A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:37:0x0003, B:39:0x000b, B:52:0x0043, B:54:0x004c, B:58:0x005d, B:46:0x0023, B:48:0x002b, B:49:0x0032, B:51:0x003a, B:55:0x0054), top: B:64:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            InspirationMultiCaptureState inspirationMultiCaptureState = null;
            InspirationVideoEditingData inspirationVideoEditingData = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -610242094) {
                            if (iHashCode != 14035526) {
                                if (iHashCode == 1380132661 && strA0q.equals("video_editing_data")) {
                                    inspirationVideoEditingData = (InspirationVideoEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoEditingData.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("movable_overlay_params")) {
                                immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class);
                            }
                        } else if (strA0q.equals("multi_capture_state")) {
                            inspirationMultiCaptureState = (InspirationMultiCaptureState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMultiCaptureState.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTimelineEditorBackupData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTimelineEditorBackupData(inspirationMultiCaptureState, inspirationVideoEditingData, immutableListA01);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTimelineEditorBackupData inspirationTimelineEditorBackupData = (InspirationTimelineEditorBackupData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "movable_overlay_params", inspirationTimelineEditorBackupData.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTimelineEditorBackupData.A00, "multi_capture_state");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTimelineEditorBackupData.A01, "video_editing_data");
            c4mk.A0j();
        }
    }

    public InspirationTimelineEditorBackupData(InspirationMultiCaptureState inspirationMultiCaptureState, InspirationVideoEditingData inspirationVideoEditingData, ImmutableList immutableList) {
        this.A02 = immutableList;
        this.A00 = inspirationMultiCaptureState;
        this.A01 = inspirationVideoEditingData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationTimelineEditorBackupData) {
                InspirationTimelineEditorBackupData inspirationTimelineEditorBackupData = (InspirationTimelineEditorBackupData) obj;
                if (!C24750yX.areEqual(this.A02, inspirationTimelineEditorBackupData.A02) || !C24750yX.areEqual(this.A00, inspirationTimelineEditorBackupData.A00) || !C24750yX.areEqual(this.A01, inspirationTimelineEditorBackupData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A02)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC50866Og1.A19(parcel, c4ggA16, i);
            }
        }
        C18P.A0w(parcel, this.A00, i);
        InspirationVideoEditingData inspirationVideoEditingData = this.A01;
        if (inspirationVideoEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(inspirationVideoEditingData, i);
        }
    }
}
