package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerAffiliateLinksData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(28);
    public ImmutableList A00;
    public boolean A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002c, B:15:0x0034, B:19:0x0041, B:10:0x001d, B:12:0x0025, B:16:0x0038), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            boolean zA1S = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 70863431) {
                            if (iHashCode == 1511755268 && strA0q.equals("enabled_paid_partnership_label")) {
                                zA1S = abstractC78133k5.A1S();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("affiliate_links")) {
                            immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerAffiliateLink.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerAffiliateLinksData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerAffiliateLinksData composerAffiliateLinksData = new ComposerAffiliateLinksData();
            composerAffiliateLinksData.A00 = immutableListA01;
            composerAffiliateLinksData.A01 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerAffiliateLinksData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerAffiliateLinksData composerAffiliateLinksData = (ComposerAffiliateLinksData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "affiliate_links", composerAffiliateLinksData.A00);
            AbstractC50866Og1.A1I(c4mk, "enabled_paid_partnership_label", composerAffiliateLinksData.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerAffiliateLinksData) {
                ComposerAffiliateLinksData composerAffiliateLinksData = (ComposerAffiliateLinksData) obj;
                if (!C24750yX.areEqual(this.A00, composerAffiliateLinksData.A00) || this.A01 != composerAffiliateLinksData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A03(this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((ComposerAffiliateLink) c4ggA16.next(), i);
            }
        }
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
