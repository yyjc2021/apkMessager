package com.facebook.messaging.business.plugins.suggestedreply.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class SuggestedReplyOpenTopSheetParams implements Parcelable, ComposerTopSheetOpenParams {
    public static final Parcelable.Creator CREATOR = HVy.A00(95);
    public long A00;
    public long A01;
    public ImmutableList A02;
    public String A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001d A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:38:0x000a, B:40:0x0012, B:41:0x001a, B:42:0x001d, B:46:0x0029, B:48:0x0031, B:49:0x0036, B:51:0x003e, B:52:0x0043, B:54:0x004b, B:55:0x0050, B:57:0x0058, B:58:0x005d, B:60:0x0065, B:43:0x0020), top: B:66:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            long jA162 = 0;
            boolean zA1S = false;
            String strA04 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1266437061:
                                if (!strA1q.equals("reply_entries")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ReplyEntry.class);
                                    C2N6.A07(immutableListM410of, "replyEntries");
                                    break;
                                }
                            case -858398204:
                                if (strA1q.equals("consumer_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -803548981:
                                if (strA1q.equals("page_id")) {
                                    jA162 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -342624974:
                                if (strA1q.equals("typed_message")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 852570333:
                                if (strA1q.equals("should_log_suggestion_impression")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SuggestedReplyOpenTopSheetParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new SuggestedReplyOpenTopSheetParams(immutableListM410of, strA04, jA16, jA162, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = (SuggestedReplyOpenTopSheetParams) obj;
            c4mk.A0m();
            long j = suggestedReplyOpenTopSheetParams.A00;
            c4mk.A16("consumer_id");
            c4mk.A0u(j);
            long j2 = suggestedReplyOpenTopSheetParams.A01;
            c4mk.A16("page_id");
            c4mk.A0u(j2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "reply_entries", suggestedReplyOpenTopSheetParams.A02);
            boolean z = suggestedReplyOpenTopSheetParams.A04;
            c4mk.A16("should_log_suggestion_impression");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "typed_message", suggestedReplyOpenTopSheetParams.A03);
            c4mk.A0j();
        }
    }

    public SuggestedReplyOpenTopSheetParams(ImmutableList immutableList, String str, long j, long j2, boolean z) {
        this.A00 = j;
        this.A01 = j2;
        C2N6.A07(immutableList, "replyEntries");
        this.A02 = immutableList;
        this.A04 = z;
        this.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuggestedReplyOpenTopSheetParams) {
                SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = (SuggestedReplyOpenTopSheetParams) obj;
                if (this.A00 != suggestedReplyOpenTopSheetParams.A00 || this.A01 != suggestedReplyOpenTopSheetParams.A01 || !C24750yX.areEqual(this.A02, suggestedReplyOpenTopSheetParams.A02) || this.A04 != suggestedReplyOpenTopSheetParams.A04 || !C24750yX.areEqual(this.A03, suggestedReplyOpenTopSheetParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A01(C18O.A00(this.A00) + 31, this.A01)), this.A04));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestedReplyOpenTopSheetParams{consumerId=");
        sbA0k.append(this.A00);
        sbA0k.append(", pageId=");
        sbA0k.append(this.A01);
        sbA0k.append(", replyEntries=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldLogSuggestionImpression=");
        sbA0k.append(this.A04);
        sbA0k.append(", typedMessage=");
        return AbstractC165647oU.A0b(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ReplyEntry) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A04 ? 1 : 0);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
