package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165637oT;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C58577TWh;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ComposerGroupReshareData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C58577TWh(65);
    public ImmutableList A00;
    public ImmutableList A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #0 {Exception -> 0x0061, blocks: (B:3:0x0005, B:5:0x000d, B:13:0x0034, B:15:0x003c, B:19:0x004b, B:10:0x0020, B:12:0x0028, B:16:0x0042), top: B:25:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1979901977) {
                            if (iA03 == -892881797 && strA1q.equals("filter_groups")) {
                                immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("reshare_groups")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ReshareGroupData.class);
                            C2N6.A07(immutableListM410of, "reshareGroups");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupReshareData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupReshareData composerGroupReshareData = new ComposerGroupReshareData();
            composerGroupReshareData.A00 = immutableListA01;
            C2N6.A07(immutableListM410of, "reshareGroups");
            composerGroupReshareData.A01 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupReshareData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupReshareData composerGroupReshareData = (ComposerGroupReshareData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "filter_groups", composerGroupReshareData.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "reshare_groups", composerGroupReshareData.A01);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupReshareData) {
                ComposerGroupReshareData composerGroupReshareData = (ComposerGroupReshareData) obj;
                if (!C24750yX.areEqual(this.A00, composerGroupReshareData.A00) || !C24750yX.areEqual(this.A01, composerGroupReshareData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerGroupReshareData{filterGroups=");
        sbA0k.append(this.A00);
        sbA0k.append(", reshareGroups=");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ReshareGroupData) c4ggA0a.next(), i);
        }
    }
}
