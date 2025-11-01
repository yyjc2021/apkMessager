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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.I8G;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerActionItemData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(25);
    public I8G A00;
    public String A01;
    public boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0054 A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003a, B:20:0x0043, B:24:0x0054, B:12:0x0022, B:14:0x0028, B:15:0x002d, B:17:0x0035, B:21:0x004b), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            I8G i8g = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -2052343406) {
                            if (iHashCode != 3355) {
                                if (iHashCode == 3556653 && strA0q.equals("text")) {
                                    i8g = (I8G) AbstractC39481nm.A03(abstractC78133k5, c4mv, I8G.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (AbstractC44810L6p.A1V(strA0q)) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("is_checked")) {
                            zA1S = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerActionItemData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerActionItemData composerActionItemData = new ComposerActionItemData();
            composerActionItemData.A01 = strA04;
            composerActionItemData.A02 = zA1S;
            composerActionItemData.A00 = i8g;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerActionItemData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerActionItemData composerActionItemData = (ComposerActionItemData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", composerActionItemData.A01);
            boolean z = composerActionItemData.A02;
            c4mk.A16("is_checked");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerActionItemData.A00, "text");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerActionItemData) {
                ComposerActionItemData composerActionItemData = (ComposerActionItemData) obj;
                if (!C24750yX.areEqual(this.A01, composerActionItemData.A01) || this.A02 != composerActionItemData.A02 || !C24750yX.areEqual(this.A00, composerActionItemData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A03(this.A01), this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
        I8G i8g = this.A00;
        if (i8g == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, i8g);
        }
    }
}
