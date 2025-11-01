package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC10760Rg;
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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerCrossPostingSelectedGroup implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(42);
    public String A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[Catch: Exception -> 0x0062, TRY_LEAVE, TryCatch #0 {Exception -> 0x0062, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003a, B:20:0x0042, B:24:0x004f, B:12:0x0022, B:14:0x0028, B:15:0x002d, B:17:0x0035, B:21:0x0046), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -174080654) {
                            if (iHashCode != 3355) {
                                if (iHashCode == 3373707 && strA0q.equals("name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (AbstractC44810L6p.A1V(strA0q)) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("profile_image_uri")) {
                            strA043 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerCrossPostingSelectedGroup.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerCrossPostingSelectedGroup composerCrossPostingSelectedGroup = new ComposerCrossPostingSelectedGroup();
            composerCrossPostingSelectedGroup.A00 = strA04;
            composerCrossPostingSelectedGroup.A01 = strA042;
            composerCrossPostingSelectedGroup.A02 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerCrossPostingSelectedGroup;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerCrossPostingSelectedGroup composerCrossPostingSelectedGroup = (ComposerCrossPostingSelectedGroup) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", composerCrossPostingSelectedGroup.A00);
            AbstractC39481nm.A0E(c4mk, "name", composerCrossPostingSelectedGroup.A01);
            AbstractC39481nm.A0E(c4mk, "profile_image_uri", composerCrossPostingSelectedGroup.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerCrossPostingSelectedGroup) {
                ComposerCrossPostingSelectedGroup composerCrossPostingSelectedGroup = (ComposerCrossPostingSelectedGroup) obj;
                if (!C24750yX.areEqual(this.A00, composerCrossPostingSelectedGroup.A00) || !C24750yX.areEqual(this.A01, composerCrossPostingSelectedGroup.A01) || !C24750yX.areEqual(this.A02, composerCrossPostingSelectedGroup.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    public String toString() {
        return AbstractC10760Rg.A15("ComposerCrossPostingSelectedGroup{id=", this.A00, ", name=", this.A01, ", profileImageUri=", this.A02, "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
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
