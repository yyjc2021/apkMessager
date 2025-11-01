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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerVideoLinkingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(12);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0075, TryCatch #0 {Exception -> 0x0075, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002d, B:14:0x0032, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x004d, B:22:0x0055, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -395831868:
                                if (!strA0q.equals("post_composer_session_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "postComposerSessionId");
                                    break;
                                }
                            case 1417923280:
                                if (strA0q.equals("should_link_to_video")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1422899789:
                                if (strA0q.equals("target_video_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1607246653:
                                if (strA0q.equals("target_video_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerVideoLinkingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerVideoLinkingData composerVideoLinkingData = new ComposerVideoLinkingData();
            C2N6.A07(strA043, "postComposerSessionId");
            composerVideoLinkingData.A00 = strA043;
            composerVideoLinkingData.A03 = zA1S;
            composerVideoLinkingData.A01 = strA04;
            composerVideoLinkingData.A02 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerVideoLinkingData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerVideoLinkingData composerVideoLinkingData = (ComposerVideoLinkingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "post_composer_session_id", composerVideoLinkingData.A00);
            boolean z = composerVideoLinkingData.A03;
            c4mk.A16("should_link_to_video");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "target_video_id", composerVideoLinkingData.A01);
            AbstractC39481nm.A0E(c4mk, "target_video_name", composerVideoLinkingData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerVideoLinkingData) {
                ComposerVideoLinkingData composerVideoLinkingData = (ComposerVideoLinkingData) obj;
                if (!C24750yX.areEqual(this.A00, composerVideoLinkingData.A00) || this.A03 != composerVideoLinkingData.A03 || !C24750yX.areEqual(this.A01, composerVideoLinkingData.A01) || !C24750yX.areEqual(this.A02, composerVideoLinkingData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A03)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
