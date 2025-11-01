package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerVideoPollData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(15);
    public ImmutableMap A00;
    public Boolean A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0043, B:20:0x004c, B:24:0x0059, B:12:0x0023, B:14:0x002b, B:15:0x0036, B:17:0x003e, B:21:0x0050), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Boolean boolA0h = null;
            ImmutableMap immutableMapA0Z = null;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1633334329) {
                            if (iHashCode != -1249474914) {
                                if (iHashCode == 110371416 && strA0q.equals("title")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("options")) {
                                immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                            }
                        } else if (strA0q.equals("is_poll_setting_enabled")) {
                            boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerVideoPollData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerVideoPollData composerVideoPollData = new ComposerVideoPollData();
            composerVideoPollData.A01 = boolA0h;
            composerVideoPollData.A00 = immutableMapA0Z;
            composerVideoPollData.A02 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerVideoPollData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerVideoPollData composerVideoPollData = (ComposerVideoPollData) obj;
            c4mk.A0m();
            AbstractC39481nm.A09(c4mk, composerVideoPollData.A01, "is_poll_setting_enabled");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerVideoPollData.A00, "options");
            AbstractC39481nm.A0E(c4mk, "title", composerVideoPollData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerVideoPollData) {
                ComposerVideoPollData composerVideoPollData = (ComposerVideoPollData) obj;
                if (!C24750yX.areEqual(this.A01, composerVideoPollData.A01) || !C24750yX.areEqual(this.A00, composerVideoPollData.A00) || !C24750yX.areEqual(this.A02, composerVideoPollData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93764aE.A0o(parcel, this.A01);
        ImmutableMap immutableMap = this.A00;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
