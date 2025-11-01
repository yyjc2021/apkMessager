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
import p000X.AbstractC53796QbS;
import p000X.AbstractC56223RyW;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerShareToChannelsData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(3);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00c7, TryCatch #0 {Exception -> 0x00c7, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x0038, B:16:0x0041, B:17:0x004c, B:19:0x0054, B:20:0x0059, B:22:0x0061, B:23:0x0066, B:25:0x006e, B:26:0x0078, B:28:0x0080, B:29:0x0085, B:31:0x0091, B:32:0x0096, B:34:0x009e, B:8:0x0022), top: B:40:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            ImmutableList immutableListA0X = null;
            String strA04 = null;
            boolean zA1S4 = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1896980282:
                                if (!strA0q.equals("is_poll_selected")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1314689291:
                                if (strA0q.equals("text_message")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "textMessage");
                                    break;
                                }
                                break;
                            case -892168674:
                                if (strA0q.equals("poll_options")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -626329908:
                                if (strA0q.equals("is_custom_message_selected")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 407390680:
                                if (strA0q.equals("selected_channel_ids")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "selectedChannelIds");
                                    break;
                                }
                                break;
                            case 722477398:
                                if (strA0q.equals("is_sharing_limit_reached")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1320688742:
                                if (strA0q.equals(AbstractC56223RyW.A00(14))) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1625661233:
                                if (strA0q.equals("set_as_default")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerShareToChannelsData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerShareToChannelsData composerShareToChannelsData = new ComposerShareToChannelsData();
            composerShareToChannelsData.A04 = zA1S;
            composerShareToChannelsData.A05 = zA1S2;
            composerShareToChannelsData.A06 = zA1S3;
            composerShareToChannelsData.A00 = immutableListA0X;
            composerShareToChannelsData.A02 = strA04;
            C2N6.A07(immutableListM410of, "selectedChannelIds");
            composerShareToChannelsData.A01 = immutableListM410of;
            composerShareToChannelsData.A07 = zA1S4;
            C2N6.A07(strA042, "textMessage");
            composerShareToChannelsData.A03 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerShareToChannelsData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerShareToChannelsData composerShareToChannelsData = (ComposerShareToChannelsData) obj;
            c4mk.A0m();
            boolean z = composerShareToChannelsData.A04;
            c4mk.A16("is_custom_message_selected");
            c4mk.A1D(z);
            boolean z2 = composerShareToChannelsData.A05;
            c4mk.A16("is_poll_selected");
            c4mk.A1D(z2);
            boolean z3 = composerShareToChannelsData.A06;
            c4mk.A16("is_sharing_limit_reached");
            c4mk.A1D(z3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "poll_options", composerShareToChannelsData.A00);
            AbstractC39481nm.A0E(c4mk, AbstractC56223RyW.A00(14), composerShareToChannelsData.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_channel_ids", composerShareToChannelsData.A01);
            boolean z4 = composerShareToChannelsData.A07;
            c4mk.A16("set_as_default");
            c4mk.A1D(z4);
            AbstractC39481nm.A0E(c4mk, "text_message", composerShareToChannelsData.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerShareToChannelsData) {
                ComposerShareToChannelsData composerShareToChannelsData = (ComposerShareToChannelsData) obj;
                if (this.A04 != composerShareToChannelsData.A04 || this.A05 != composerShareToChannelsData.A05 || this.A06 != composerShareToChannelsData.A06 || !C24750yX.areEqual(this.A00, composerShareToChannelsData.A00) || !C24750yX.areEqual(this.A02, composerShareToChannelsData.A02) || !C24750yX.areEqual(this.A01, composerShareToChannelsData.A01) || this.A07 != composerShareToChannelsData.A07 || !C24750yX.areEqual(this.A03, composerShareToChannelsData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A05(this.A04), this.A05), this.A06)))), this.A07));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A03);
    }
}
