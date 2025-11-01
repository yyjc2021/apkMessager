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
import p000X.C18O;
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
public final class ComposerProductMiniAttachment implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(95);
    public long A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[Catch: Exception -> 0x0078, TRY_LEAVE, TryCatch #0 {Exception -> 0x0078, blocks: (B:3:0x0005, B:5:0x000d, B:23:0x004e, B:25:0x0056, B:29:0x0063, B:14:0x0029, B:16:0x002f, B:17:0x0034, B:19:0x003c, B:20:0x0041, B:22:0x0049, B:26:0x005a), top: B:35:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1076422708) {
                            if (iHashCode != -877823864) {
                                if (iHashCode != 3355) {
                                    if (iHashCode == 3373707 && strA0q.equals("name")) {
                                        strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (AbstractC44810L6p.A1V(strA0q)) {
                                    jA16 = abstractC78133k5.A16();
                                }
                            } else if (strA0q.equals("image_uri")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("price_display")) {
                            strA043 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerProductMiniAttachment.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerProductMiniAttachment composerProductMiniAttachment = new ComposerProductMiniAttachment();
            composerProductMiniAttachment.A00 = jA16;
            composerProductMiniAttachment.A01 = strA04;
            composerProductMiniAttachment.A02 = strA042;
            composerProductMiniAttachment.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerProductMiniAttachment;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerProductMiniAttachment composerProductMiniAttachment = (ComposerProductMiniAttachment) obj;
            c4mk.A0m();
            long j = composerProductMiniAttachment.A00;
            c4mk.A16("id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "image_uri", composerProductMiniAttachment.A01);
            AbstractC39481nm.A0E(c4mk, "name", composerProductMiniAttachment.A02);
            AbstractC39481nm.A0E(c4mk, "price_display", composerProductMiniAttachment.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerProductMiniAttachment) {
                ComposerProductMiniAttachment composerProductMiniAttachment = (ComposerProductMiniAttachment) obj;
                if (this.A00 != composerProductMiniAttachment.A00 || !C24750yX.areEqual(this.A01, composerProductMiniAttachment.A01) || !C24750yX.areEqual(this.A02, composerProductMiniAttachment.A02) || !C24750yX.areEqual(this.A03, composerProductMiniAttachment.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C18O.A00(this.A00) + 31)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
