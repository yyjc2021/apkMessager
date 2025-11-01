package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165637oT;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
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
public final class ComposerAIRewriteState implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(23);
    public GraphQLTextWithEntities A00;
    public ComposerRichTextStyle A01;
    public ComposerRichTextStyle A02;
    public ImmutableList A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003c, B:16:0x0044, B:17:0x004d, B:19:0x0055, B:20:0x005e, B:22:0x0066, B:23:0x006f, B:25:0x0077, B:26:0x007c, B:28:0x0084, B:8:0x001f), top: B:34:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            GraphQLTextWithEntities graphQLTextWithEntities = null;
            boolean zA1S = false;
            ComposerRichTextStyle composerRichTextStyle = null;
            ComposerRichTextStyle composerRichTextStyle2 = null;
            boolean zA1S2 = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2023177363:
                                if (!strA1q.equals("undo_stack")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerAIGeneratedTextData.class);
                                    C2N6.A07(immutableListM410of, "undoStack");
                                    break;
                                }
                            case -1526530697:
                                if (strA1q.equals("satp_a_i_background")) {
                                    composerRichTextStyle2 = (ComposerRichTextStyle) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerRichTextStyle.class);
                                    break;
                                }
                                break;
                            case 892694223:
                                if (strA1q.equals("first_undo_stack_entry")) {
                                    graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                                break;
                            case 1371497082:
                                if (strA1q.equals("previous_s_a_t_p_background")) {
                                    composerRichTextStyle = (ComposerRichTextStyle) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerRichTextStyle.class);
                                    break;
                                }
                                break;
                            case 1552633247:
                                if (strA1q.equals("selected_in_text_toolbar")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1921970492:
                                if (strA1q.equals("has_opened_bottom_sheet")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerAIRewriteState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerAIRewriteState composerAIRewriteState = new ComposerAIRewriteState();
            composerAIRewriteState.A00 = graphQLTextWithEntities;
            composerAIRewriteState.A04 = zA1S;
            composerAIRewriteState.A05 = false;
            composerAIRewriteState.A06 = false;
            composerAIRewriteState.A01 = composerRichTextStyle;
            composerAIRewriteState.A02 = composerRichTextStyle2;
            composerAIRewriteState.A07 = zA1S2;
            C2N6.A07(immutableListM410of, "undoStack");
            composerAIRewriteState.A03 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerAIRewriteState;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerAIRewriteState composerAIRewriteState = (ComposerAIRewriteState) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerAIRewriteState.A00, "first_undo_stack_entry");
            boolean z = composerAIRewriteState.A04;
            c4mk.A16("has_opened_bottom_sheet");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerAIRewriteState.A01, "previous_s_a_t_p_background");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerAIRewriteState.A02, "satp_a_i_background");
            boolean z2 = composerAIRewriteState.A07;
            c4mk.A16("selected_in_text_toolbar");
            c4mk.A1D(z2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "undo_stack", composerAIRewriteState.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerAIRewriteState) {
                ComposerAIRewriteState composerAIRewriteState = (ComposerAIRewriteState) obj;
                if (!C24750yX.areEqual(this.A00, composerAIRewriteState.A00) || this.A04 != composerAIRewriteState.A04 || this.A05 != composerAIRewriteState.A05 || this.A06 != composerAIRewriteState.A06 || !C24750yX.areEqual(this.A01, composerAIRewriteState.A01) || !C24750yX.areEqual(this.A02, composerAIRewriteState.A02) || this.A07 != composerAIRewriteState.A07 || !C24750yX.areEqual(this.A03, composerAIRewriteState.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A04), this.A05), this.A06))), this.A07));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerAIRewriteState{firstUndoStackEntry=");
        sbA0k.append(this.A00);
        sbA0k.append(", hasOpenedBottomSheet=");
        sbA0k.append(this.A04);
        sbA0k.append(", isGeneratingResponse=");
        sbA0k.append(this.A05);
        sbA0k.append(", isSatpAIGeneratingResponse=");
        sbA0k.append(this.A06);
        sbA0k.append(", previousSATPBackground=");
        sbA0k.append(this.A01);
        sbA0k.append(", satpAIBackground=");
        sbA0k.append(this.A02);
        sbA0k.append(", selectedInTextToolbar=");
        sbA0k.append(this.A07);
        sbA0k.append(", undoStack=");
        return AbstractC165637oT.A0v(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0x(parcel, this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        ComposerRichTextStyle composerRichTextStyle = this.A01;
        if (composerRichTextStyle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerRichTextStyle.writeToParcel(parcel, i);
        }
        ComposerRichTextStyle composerRichTextStyle2 = this.A02;
        if (composerRichTextStyle2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerRichTextStyle2.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A07 ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerAIGeneratedTextData) c4ggA0a.next(), i);
        }
    }
}
