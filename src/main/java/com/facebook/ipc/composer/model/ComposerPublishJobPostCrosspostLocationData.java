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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerPublishJobPostCrosspostLocationData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(98);
    public String A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: Exception -> 0x0050, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002a, B:15:0x0032, B:19:0x003f, B:10:0x001d, B:12:0x0025, B:16:0x0036), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -407054074) {
                            if (iHashCode == 1284684852 && strA0q.equals("crosspost_location")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("crosspost_location_id")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPublishJobPostCrosspostLocationData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPublishJobPostCrosspostLocationData composerPublishJobPostCrosspostLocationData = new ComposerPublishJobPostCrosspostLocationData();
            composerPublishJobPostCrosspostLocationData.A00 = strA04;
            composerPublishJobPostCrosspostLocationData.A01 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPublishJobPostCrosspostLocationData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPublishJobPostCrosspostLocationData composerPublishJobPostCrosspostLocationData = (ComposerPublishJobPostCrosspostLocationData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "crosspost_location", composerPublishJobPostCrosspostLocationData.A00);
            AbstractC39481nm.A0E(c4mk, "crosspost_location_id", composerPublishJobPostCrosspostLocationData.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPublishJobPostCrosspostLocationData) {
                ComposerPublishJobPostCrosspostLocationData composerPublishJobPostCrosspostLocationData = (ComposerPublishJobPostCrosspostLocationData) obj;
                if (!C24750yX.areEqual(this.A00, composerPublishJobPostCrosspostLocationData.A00) || !C24750yX.areEqual(this.A01, composerPublishJobPostCrosspostLocationData.A01)) {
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
        C18P.A10(parcel, this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
