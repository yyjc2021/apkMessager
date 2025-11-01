package com.facebook.inspiration.model.movableoverlay;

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
import p000X.C54145QqH;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AddYoursTemplateTileImpression implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(17);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0039, B:16:0x0042, B:17:0x004d, B:19:0x0055, B:20:0x0061, B:22:0x0069, B:8:0x001e), top: B:28:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA0z = "";
            String strA04 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1735468805:
                                if (!strA0q.equals("parent_story_post_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "parentStoryPostId");
                                    break;
                                }
                            case -1680546735:
                                if (strA0q.equals("template_prompt_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "templatePromptId");
                                    break;
                                }
                                break;
                            case -295128706:
                                if (strA0q.equals("pinned_elements")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, AddYoursTemplatePinnedElement.class);
                                    C2N6.A07(immutableListM410of, "pinnedElements");
                                    break;
                                }
                                break;
                            case 50511102:
                                if (strA0q.equals("category")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "category");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AddYoursTemplateTileImpression.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AddYoursTemplateTileImpression addYoursTemplateTileImpression = new AddYoursTemplateTileImpression();
            C2N6.A07(strA0z, "category");
            addYoursTemplateTileImpression.A01 = strA0z;
            C2N6.A07(strA04, "parentStoryPostId");
            addYoursTemplateTileImpression.A02 = strA04;
            C2N6.A07(immutableListM410of, "pinnedElements");
            addYoursTemplateTileImpression.A00 = immutableListM410of;
            C2N6.A07(strA042, "templatePromptId");
            addYoursTemplateTileImpression.A03 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return addYoursTemplateTileImpression;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AddYoursTemplateTileImpression addYoursTemplateTileImpression = (AddYoursTemplateTileImpression) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "category", addYoursTemplateTileImpression.A01);
            AbstractC39481nm.A0E(c4mk, "parent_story_post_id", addYoursTemplateTileImpression.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "pinned_elements", addYoursTemplateTileImpression.A00);
            AbstractC39481nm.A0E(c4mk, "template_prompt_id", addYoursTemplateTileImpression.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AddYoursTemplateTileImpression) {
                AddYoursTemplateTileImpression addYoursTemplateTileImpression = (AddYoursTemplateTileImpression) obj;
                if (!C24750yX.areEqual(this.A01, addYoursTemplateTileImpression.A01) || !C24750yX.areEqual(this.A02, addYoursTemplateTileImpression.A02) || !C24750yX.areEqual(this.A00, addYoursTemplateTileImpression.A00) || !C24750yX.areEqual(this.A03, addYoursTemplateTileImpression.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AddYoursTemplatePinnedElement) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A03);
    }
}
