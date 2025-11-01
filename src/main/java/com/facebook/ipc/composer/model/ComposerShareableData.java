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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerShareableData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(5);
    public String A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0058 A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #0 {Exception -> 0x0071, blocks: (B:37:0x0004, B:39:0x000c, B:52:0x003c, B:54:0x0045, B:58:0x0058, B:46:0x0023, B:48:0x0029, B:49:0x002e, B:51:0x0037, B:55:0x004f), top: B:64:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1954321250) {
                            if (iHashCode != 3355) {
                                if (iHashCode == 519182448 && strA0q.equals("type_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "typeName");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (AbstractC44810L6p.A1V(strA0q)) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("tracking_codes")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerShareableData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerShareableData composerShareableData = new ComposerShareableData();
            composerShareableData.A00 = strA04;
            composerShareableData.A01 = strA042;
            C2N6.A07(strA043, "typeName");
            composerShareableData.A02 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerShareableData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerShareableData composerShareableData = (ComposerShareableData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", composerShareableData.A00);
            AbstractC39481nm.A0E(c4mk, "tracking_codes", composerShareableData.A01);
            AbstractC39481nm.A0E(c4mk, "type_name", composerShareableData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerShareableData) {
                ComposerShareableData composerShareableData = (ComposerShareableData) obj;
                if (!C24750yX.areEqual(this.A00, composerShareableData.A00) || !C24750yX.areEqual(this.A01, composerShareableData.A01) || !C24750yX.areEqual(this.A02, composerShareableData.A02)) {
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
        return AbstractC10760Rg.A15("ComposerShareableData{id=", this.A00, ", trackingCodes=", this.A01, ", typeName=", this.A02, "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
    }
}
