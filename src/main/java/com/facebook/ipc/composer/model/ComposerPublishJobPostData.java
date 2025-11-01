package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerPublishJobPostData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(99);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00bb, TryCatch #0 {Exception -> 0x00bb, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0051, B:22:0x0059, B:23:0x005e, B:25:0x0066, B:26:0x006b, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:32:0x0090, B:34:0x0098, B:8:0x0021), top: B:40:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1936812067:
                                if (!strA1q.equals("job_photo_uri")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1615559507:
                                if (strA1q.equals("job_city")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1154752291:
                                if (strA1q.equals("job_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -848705958:
                                if (strA1q.equals("job_subtitle")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -783228658:
                                if (strA1q.equals("created_via_interception")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -696779599:
                                if (strA1q.equals(AbstractC36434HSp.A00(58))) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1170524863:
                                if (strA1q.equals("crosspost_locations")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerPublishJobPostCrosspostLocationData.class);
                                    C2N6.A07(immutableListM410of, "crosspostLocations");
                                    break;
                                }
                                break;
                            case 1472962390:
                                if (strA1q.equals("job_title")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPublishJobPostData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerPublishJobPostData composerPublishJobPostData = new ComposerPublishJobPostData();
            composerPublishJobPostData.A07 = zA1S;
            C2N6.A07(immutableListM410of, "crosspostLocations");
            composerPublishJobPostData.A00 = immutableListM410of;
            composerPublishJobPostData.A01 = strA04;
            composerPublishJobPostData.A02 = strA042;
            composerPublishJobPostData.A03 = strA043;
            composerPublishJobPostData.A04 = strA044;
            composerPublishJobPostData.A05 = strA045;
            composerPublishJobPostData.A06 = strA046;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerPublishJobPostData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPublishJobPostData composerPublishJobPostData = (ComposerPublishJobPostData) obj;
            c4mk.A0m();
            boolean z = composerPublishJobPostData.A07;
            c4mk.A16("created_via_interception");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "crosspost_locations", composerPublishJobPostData.A00);
            AbstractC39481nm.A0E(c4mk, "job_city", composerPublishJobPostData.A01);
            AbstractC39481nm.A0E(c4mk, "job_id", composerPublishJobPostData.A02);
            AbstractC39481nm.A0E(c4mk, "job_photo_uri", composerPublishJobPostData.A03);
            AbstractC39481nm.A0E(c4mk, "job_subtitle", composerPublishJobPostData.A04);
            AbstractC39481nm.A0E(c4mk, "job_title", composerPublishJobPostData.A05);
            AbstractC39481nm.A0E(c4mk, AbstractC36434HSp.A00(58), composerPublishJobPostData.A06);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPublishJobPostData) {
                ComposerPublishJobPostData composerPublishJobPostData = (ComposerPublishJobPostData) obj;
                if (this.A07 != composerPublishJobPostData.A07 || !C24750yX.areEqual(this.A00, composerPublishJobPostData.A00) || !C24750yX.areEqual(this.A01, composerPublishJobPostData.A01) || !C24750yX.areEqual(this.A02, composerPublishJobPostData.A02) || !C24750yX.areEqual(this.A03, composerPublishJobPostData.A03) || !C24750yX.areEqual(this.A04, composerPublishJobPostData.A04) || !C24750yX.areEqual(this.A05, composerPublishJobPostData.A05) || !C24750yX.areEqual(this.A06, composerPublishJobPostData.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A07))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A07 ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerPublishJobPostCrosspostLocationData) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
