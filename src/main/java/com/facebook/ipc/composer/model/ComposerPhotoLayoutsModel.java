package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerPhotoLayoutsModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(89);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0071, TryCatch #0 {Exception -> 0x0071, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0051, B:22:0x0059, B:23:0x005e, B:25:0x0066, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            String strA04 = null;
            String strA042 = null;
            String strA043 = "ff89a1ac";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -298592472:
                                if (!strA1q.equals("frame_photo_layout_background_color")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "framePhotoLayoutBackgroundColor");
                                    break;
                                }
                            case -246341336:
                                if (strA1q.equals("has_layout_picker_auto_expanded")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -206839373:
                                if (strA1q.equals("previous_selected_photo_layout")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 297440095:
                                if (strA1q.equals("is_photo_layouts_bottom_picker_open")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1426360571:
                                if (strA1q.equals("selected_photo_layout")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPhotoLayoutsModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerPhotoLayoutsModel(strA043, strA04, strA042, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPhotoLayoutsModel composerPhotoLayoutsModel = (ComposerPhotoLayoutsModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "frame_photo_layout_background_color", composerPhotoLayoutsModel.A00);
            boolean z = composerPhotoLayoutsModel.A03;
            c4mk.A16("has_layout_picker_auto_expanded");
            c4mk.A1D(z);
            boolean z2 = composerPhotoLayoutsModel.A04;
            c4mk.A16("is_photo_layouts_bottom_picker_open");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "previous_selected_photo_layout", composerPhotoLayoutsModel.A01);
            AbstractC39481nm.A0E(c4mk, "selected_photo_layout", composerPhotoLayoutsModel.A02);
            c4mk.A0j();
        }
    }

    public ComposerPhotoLayoutsModel(String str, String str2, String str3, boolean z, boolean z2) {
        C2N6.A07(str, "framePhotoLayoutBackgroundColor");
        this.A00 = str;
        this.A03 = z;
        this.A04 = z2;
        this.A01 = str2;
        this.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPhotoLayoutsModel) {
                ComposerPhotoLayoutsModel composerPhotoLayoutsModel = (ComposerPhotoLayoutsModel) obj;
                if (!C24750yX.areEqual(this.A00, composerPhotoLayoutsModel.A00) || this.A03 != composerPhotoLayoutsModel.A03 || this.A04 != composerPhotoLayoutsModel.A04 || !C24750yX.areEqual(this.A01, composerPhotoLayoutsModel.A01) || !C24750yX.areEqual(this.A02, composerPhotoLayoutsModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A03), this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
