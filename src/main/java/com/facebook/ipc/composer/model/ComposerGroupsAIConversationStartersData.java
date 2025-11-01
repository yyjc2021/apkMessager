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
import p000X.AbstractC50865Og0;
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
public final class ComposerGroupsAIConversationStartersData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(66);
    public String A00;
    public boolean A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[Catch: Exception -> 0x005b, TRY_LEAVE, TryCatch #0 {Exception -> 0x005b, blocks: (B:3:0x0003, B:5:0x000b, B:13:0x0030, B:15:0x0038, B:19:0x0045, B:10:0x001e, B:12:0x0026, B:16:0x003c), top: B:25:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 428061858) {
                            if (iHashCode == 1410355908 && strA0q.equals("should_show_education_nux")) {
                                zA1S = abstractC78133k5.A1S();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("conversation_starter_i_d")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA04, "conversationStarterID");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupsAIConversationStartersData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupsAIConversationStartersData composerGroupsAIConversationStartersData = new ComposerGroupsAIConversationStartersData();
            C2N6.A07(strA04, "conversationStarterID");
            composerGroupsAIConversationStartersData.A00 = strA04;
            composerGroupsAIConversationStartersData.A01 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupsAIConversationStartersData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupsAIConversationStartersData composerGroupsAIConversationStartersData = (ComposerGroupsAIConversationStartersData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "conversation_starter_i_d", composerGroupsAIConversationStartersData.A00);
            AbstractC50866Og1.A1I(c4mk, "should_show_education_nux", composerGroupsAIConversationStartersData.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupsAIConversationStartersData) {
                ComposerGroupsAIConversationStartersData composerGroupsAIConversationStartersData = (ComposerGroupsAIConversationStartersData) obj;
                if (!C24750yX.areEqual(this.A00, composerGroupsAIConversationStartersData.A00) || this.A01 != composerGroupsAIConversationStartersData.A01) {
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
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
