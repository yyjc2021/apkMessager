package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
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
import p000X.EnumC32486FMe;
import p000X.EnumC39391nP;
import p000X.SDW;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerDestinationsBottomSheetData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(43);
    public EnumC32486FMe A00;
    public SDW A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[Catch: Exception -> 0x006d, TRY_LEAVE, TryCatch #0 {Exception -> 0x006d, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0045, B:20:0x004d, B:24:0x005a, B:12:0x0023, B:14:0x002b, B:15:0x0034, B:17:0x003c, B:21:0x0051), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC32486FMe enumC32486FMe = null;
            SDW sdw = null;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -2108410933) {
                            if (iA03 != -927003438) {
                                if (iA03 == 1201396781 && strA1q.equals("selected_album_profile_pic_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("group_visibility")) {
                                enumC32486FMe = (EnumC32486FMe) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC32486FMe.class);
                            }
                        } else if (strA1q.equals("selected_album")) {
                            sdw = (SDW) AbstractC39481nm.A03(abstractC78133k5, c4mv, SDW.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerDestinationsBottomSheetData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerDestinationsBottomSheetData composerDestinationsBottomSheetData = new ComposerDestinationsBottomSheetData();
            composerDestinationsBottomSheetData.A00 = enumC32486FMe;
            composerDestinationsBottomSheetData.A01 = sdw;
            composerDestinationsBottomSheetData.A02 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerDestinationsBottomSheetData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerDestinationsBottomSheetData composerDestinationsBottomSheetData = (ComposerDestinationsBottomSheetData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerDestinationsBottomSheetData.A00, "group_visibility");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerDestinationsBottomSheetData.A01, "selected_album");
            AbstractC39481nm.A0E(c4mk, "selected_album_profile_pic_uri", composerDestinationsBottomSheetData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerDestinationsBottomSheetData) {
                ComposerDestinationsBottomSheetData composerDestinationsBottomSheetData = (ComposerDestinationsBottomSheetData) obj;
                if (this.A00 != composerDestinationsBottomSheetData.A00 || !C24750yX.areEqual(this.A01, composerDestinationsBottomSheetData.A01) || !C24750yX.areEqual(this.A02, composerDestinationsBottomSheetData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, AbstractC165647oU.A08(this.A00) + 31));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        AbstractC44815L6u.A0x(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
