package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerDubbingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(45);
    public ImmutableList A00;
    public ImmutableMap A01;
    public Boolean A02;
    public Boolean A03;
    public Boolean A04;
    public Boolean A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:23:0x0061, B:25:0x0069, B:26:0x006e, B:28:0x0076, B:29:0x007b, B:31:0x0083, B:32:0x0088, B:34:0x0090, B:8:0x001e), top: B:40:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Boolean boolA0h = null;
            Boolean boolA0h2 = null;
            Boolean boolA0h3 = null;
            ImmutableMap immutableMapA0Z = null;
            Boolean boolA0h4 = null;
            ImmutableList immutableListA0X = null;
            String strA04 = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1278314374:
                                if (!strA0q.equals("is_audio_ineligible")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    boolA0h4 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -897533522:
                                if (strA0q.equals("enable_require_review")) {
                                    boolA0h3 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -95481018:
                                if (strA0q.equals("selected_voice_option")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 244808463:
                                if (strA0q.equals("enable_for_future_reels")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 747380345:
                                if (strA0q.equals("extra_data")) {
                                    immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                                    break;
                                }
                                break;
                            case 1398498307:
                                if (strA0q.equals("enable_lip_sync")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1576566647:
                                if (strA0q.equals("selected_languages")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1926017912:
                                if (strA0q.equals("source_language_for_dubbing")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerDubbingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerDubbingData composerDubbingData = new ComposerDubbingData();
            composerDubbingData.A02 = boolA0h;
            composerDubbingData.A03 = boolA0h2;
            composerDubbingData.A04 = boolA0h3;
            composerDubbingData.A01 = immutableMapA0Z;
            composerDubbingData.A05 = boolA0h4;
            composerDubbingData.A00 = immutableListA0X;
            composerDubbingData.A06 = strA04;
            composerDubbingData.A07 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerDubbingData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerDubbingData composerDubbingData = (ComposerDubbingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A09(c4mk, composerDubbingData.A02, "enable_for_future_reels");
            AbstractC39481nm.A09(c4mk, composerDubbingData.A03, "enable_lip_sync");
            AbstractC39481nm.A09(c4mk, composerDubbingData.A04, "enable_require_review");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerDubbingData.A01, "extra_data");
            AbstractC39481nm.A09(c4mk, composerDubbingData.A05, "is_audio_ineligible");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_languages", composerDubbingData.A00);
            AbstractC39481nm.A0E(c4mk, "selected_voice_option", composerDubbingData.A06);
            AbstractC39481nm.A0E(c4mk, "source_language_for_dubbing", composerDubbingData.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerDubbingData) {
                ComposerDubbingData composerDubbingData = (ComposerDubbingData) obj;
                if (!C24750yX.areEqual(this.A02, composerDubbingData.A02) || !C24750yX.areEqual(this.A03, composerDubbingData.A03) || !C24750yX.areEqual(this.A04, composerDubbingData.A04) || !C24750yX.areEqual(this.A01, composerDubbingData.A01) || !C24750yX.areEqual(this.A05, composerDubbingData.A05) || !C24750yX.areEqual(this.A00, composerDubbingData.A00) || !C24750yX.areEqual(this.A06, composerDubbingData.A06) || !C24750yX.areEqual(this.A07, composerDubbingData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93764aE.A0o(parcel, this.A02);
        AbstractC93764aE.A0o(parcel, this.A03);
        AbstractC93764aE.A0o(parcel, this.A04);
        ImmutableMap immutableMap = this.A01;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        AbstractC93764aE.A0o(parcel, this.A05);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
