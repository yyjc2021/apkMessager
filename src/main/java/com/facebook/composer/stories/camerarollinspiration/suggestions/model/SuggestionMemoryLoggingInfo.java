package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC22364AkP;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SuggestionMemoryLoggingInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(31);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x00bb, TryCatch #0 {Exception -> 0x00bb, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004d, B:20:0x0057, B:22:0x005f, B:23:0x0069, B:25:0x0071, B:26:0x007b, B:28:0x0083, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -270906245:
                                if (!strA0q.equals("share_source")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "shareSource");
                                    break;
                                }
                            case 531712199:
                                if (strA0q.equals("shared_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "sharedText");
                                    break;
                                }
                                break;
                            case 1342366594:
                                if (strA0q.equals("archive_story_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "archiveStoryId");
                                    break;
                                }
                                break;
                            case 1494523972:
                                if (strA0q.equals("story_type")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "storyType");
                                    break;
                                }
                                break;
                            case 1513980642:
                                if (strA0q.equals("archive_date_timestamp")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1717754021:
                                if (strA0q.equals("story_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "storyId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SuggestionMemoryLoggingInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SuggestionMemoryLoggingInfo suggestionMemoryLoggingInfo = new SuggestionMemoryLoggingInfo();
            suggestionMemoryLoggingInfo.A00 = numA0l;
            C2N6.A07(strA04, "archiveStoryId");
            suggestionMemoryLoggingInfo.A01 = strA04;
            C2N6.A07(strA042, "shareSource");
            suggestionMemoryLoggingInfo.A02 = strA042;
            C2N6.A07(strA043, "sharedText");
            suggestionMemoryLoggingInfo.A03 = strA043;
            C2N6.A07(strA044, "storyId");
            suggestionMemoryLoggingInfo.A04 = strA044;
            C2N6.A07(strA045, "storyType");
            suggestionMemoryLoggingInfo.A05 = strA045;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return suggestionMemoryLoggingInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SuggestionMemoryLoggingInfo suggestionMemoryLoggingInfo = (SuggestionMemoryLoggingInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, suggestionMemoryLoggingInfo.A00, "archive_date_timestamp");
            AbstractC39481nm.A0E(c4mk, "archive_story_id", suggestionMemoryLoggingInfo.A01);
            AbstractC39481nm.A0E(c4mk, "share_source", suggestionMemoryLoggingInfo.A02);
            AbstractC39481nm.A0E(c4mk, "shared_text", suggestionMemoryLoggingInfo.A03);
            AbstractC39481nm.A0E(c4mk, "story_id", suggestionMemoryLoggingInfo.A04);
            AbstractC39481nm.A0E(c4mk, "story_type", suggestionMemoryLoggingInfo.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuggestionMemoryLoggingInfo) {
                SuggestionMemoryLoggingInfo suggestionMemoryLoggingInfo = (SuggestionMemoryLoggingInfo) obj;
                if (!C24750yX.areEqual(this.A00, suggestionMemoryLoggingInfo.A00) || !C24750yX.areEqual(this.A01, suggestionMemoryLoggingInfo.A01) || !C24750yX.areEqual(this.A02, suggestionMemoryLoggingInfo.A02) || !C24750yX.areEqual(this.A03, suggestionMemoryLoggingInfo.A03) || !C24750yX.areEqual(this.A04, suggestionMemoryLoggingInfo.A04) || !C24750yX.areEqual(this.A05, suggestionMemoryLoggingInfo.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A00));
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
