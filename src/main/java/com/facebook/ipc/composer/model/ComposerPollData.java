package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC56822SXk;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerPollData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(90);
    public EnumC56822SXk A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00a9, TryCatch #0 {Exception -> 0x00a9, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x0036, B:16:0x003e, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:23:0x0066, B:25:0x006e, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:8:0x0020), top: B:37:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            EnumC56822SXk enumC56822SXk = null;
            String strA04 = null;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1458830246:
                                if (!strA1q.equals("can_viewer_choose_multiple")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1249474914:
                                if (strA1q.equals("options")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerPollOptionData.class);
                                    C2N6.A07(immutableListM410of, "options");
                                    break;
                                }
                                break;
                            case -1030340122:
                                if (strA1q.equals("question_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA1q.equals("entry_point")) {
                                    enumC56822SXk = (EnumC56822SXk) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56822SXk.class);
                                    break;
                                }
                                break;
                            case -147696445:
                                if (strA1q.equals("can_viewer_add")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1342431204:
                                if (strA1q.equals("should_make_results_visible")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1991782322:
                                if (strA1q.equals("should_close_poll")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPollData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPollData composerPollData = new ComposerPollData();
            composerPollData.A03 = zA1S;
            composerPollData.A04 = zA1S2;
            composerPollData.A00 = enumC56822SXk;
            C2N6.A07(immutableListM410of, "options");
            composerPollData.A01 = immutableListM410of;
            composerPollData.A02 = strA04;
            composerPollData.A05 = zA1S3;
            composerPollData.A06 = zA1S4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPollData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPollData composerPollData = (ComposerPollData) obj;
            c4mk.A0m();
            boolean z = composerPollData.A03;
            c4mk.A16("can_viewer_add");
            c4mk.A1D(z);
            boolean z2 = composerPollData.A04;
            c4mk.A16("can_viewer_choose_multiple");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPollData.A00, "entry_point");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "options", composerPollData.A01);
            AbstractC39481nm.A0E(c4mk, "question_text", composerPollData.A02);
            boolean z3 = composerPollData.A05;
            c4mk.A16("should_close_poll");
            c4mk.A1D(z3);
            AbstractC50866Og1.A1I(c4mk, "should_make_results_visible", composerPollData.A06);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPollData) {
                ComposerPollData composerPollData = (ComposerPollData) obj;
                if (this.A03 != composerPollData.A03 || this.A04 != composerPollData.A04 || this.A00 != composerPollData.A00 || !C24750yX.areEqual(this.A01, composerPollData.A01) || !C24750yX.areEqual(this.A02, composerPollData.A02) || this.A05 != composerPollData.A05 || this.A06 != composerPollData.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, (C2N6.A02(C2N6.A05(this.A03), this.A04) * 31) + AbstractC165647oU.A08(this.A00))), this.A05), this.A06);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        C18P.A0x(parcel, this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerPollOptionData) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
