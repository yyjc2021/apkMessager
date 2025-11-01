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
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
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
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerGroupAnonymousPostData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(58);
    public ComposerDifferentVoiceData A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002c A[Catch: Exception -> 0x015c, TryCatch #0 {Exception -> 0x015c, blocks: (B:3:0x0015, B:5:0x001f, B:6:0x0029, B:7:0x002c, B:11:0x0039, B:13:0x0041, B:14:0x0046, B:16:0x004e, B:17:0x0053, B:19:0x005b, B:20:0x0060, B:22:0x0068, B:23:0x006d, B:25:0x0075, B:26:0x007a, B:28:0x0082, B:29:0x008d, B:31:0x0095, B:32:0x009a, B:34:0x00a2, B:35:0x00a7, B:37:0x00af, B:38:0x00b7, B:40:0x00bf, B:41:0x00c5, B:43:0x00cd, B:44:0x00d3, B:46:0x00db, B:47:0x00e1, B:49:0x00e9, B:50:0x00ef, B:52:0x00f7, B:53:0x00fd, B:55:0x0105, B:56:0x010d, B:58:0x0115, B:59:0x011b, B:61:0x0123, B:8:0x002f), top: B:67:0x0015 }] */
        /* JADX WARN: Type inference failed for: r13v1, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v2, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v3, types: [X.1nP] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ?? r13;
            EnumC39391nP enumC39391nPA00;
            ComposerDifferentVoiceData composerDifferentVoiceData = null;
            String strA04 = null;
            String strA042 = null;
            ImmutableList immutableListA0X = null;
            ImmutableList immutableListA0X2 = null;
            String strA043 = null;
            boolean zA1S = false;
            String strA044 = null;
            String strA045 = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            boolean zA1S9 = false;
            do {
                try {
                    r13 = abstractC78133k5;
                    if (r13.A19() == EnumC39391nP.A03) {
                        String strA1q = r13.A1q();
                        switch (ECG.A03(r13, strA1q)) {
                            case -2129487503:
                                if (!strA1q.equals("can_defer_voice_fetch")) {
                                    r13.A2B();
                                    break;
                                } else {
                                    zA1S = r13.A1S();
                                    break;
                                }
                            case -2128608917:
                                if (strA1q.equals("anonymous_post_disclaimer_headline")) {
                                    strA042 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case -1475644189:
                                if (strA1q.equals("anonymous_post_disclaimer_messages")) {
                                    immutableListA0X2 = AbstractC50865Og0.A0X(r13, c4mv);
                                    break;
                                }
                                break;
                            case -1168007224:
                                if (strA1q.equals("is_current_actor_anonymous")) {
                                    zA1S5 = r13.A1S();
                                    break;
                                }
                                break;
                            case -796288283:
                                if (strA1q.equals("is_nickname_enabled")) {
                                    zA1S6 = r13.A1S();
                                    break;
                                }
                                break;
                            case -702665382:
                                if (strA1q.equals("confirmation_dialog_message")) {
                                    strA044 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case -12023701:
                                if (strA1q.equals("confirmation_dialog_title")) {
                                    strA045 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 419507130:
                                if (strA1q.equals("is_state_blocked_on_set_actor_mutation")) {
                                    zA1S7 = r13.A1S();
                                    break;
                                }
                                break;
                            case 776364505:
                                if (strA1q.equals("anonymous_post_disclaimer_icon_names")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(r13, c4mv);
                                    break;
                                }
                                break;
                            case 909796539:
                                if (strA1q.equals("disable_confirmation_dialog")) {
                                    zA1S2 = r13.A1S();
                                    break;
                                }
                                break;
                            case 917120570:
                                if (strA1q.equals("has_seen_disclaimer")) {
                                    zA1S3 = r13.A1S();
                                    break;
                                }
                                break;
                            case 1045046090:
                                if (strA1q.equals("anonymous_post_different_voice_data")) {
                                    composerDifferentVoiceData = (ComposerDifferentVoiceData) AbstractC39481nm.A03(r13, c4mv, ComposerDifferentVoiceData.class);
                                    break;
                                }
                                break;
                            case 1482086179:
                                if (strA1q.equals("anonymous_post_disclaimer_button_text")) {
                                    strA04 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 1503369330:
                                if (strA1q.equals("should_show_anon_disclaimer_bottom_sheet")) {
                                    zA1S9 = r13.A1S();
                                    break;
                                }
                                break;
                            case 1749505770:
                                if (strA1q.equals("is_state_blocked_on_toggle_mutation")) {
                                    zA1S8 = r13.A1S();
                                    break;
                                }
                                break;
                            case 1782132257:
                                if (strA1q.equals("anonymous_post_disclaimer_title")) {
                                    strA043 = AbstractC39481nm.A04(r13);
                                    break;
                                }
                                break;
                            case 1906498352:
                                if (strA1q.equals("if_viewer_can_see_nickname_bottomsheet_on_anonymous_toggle")) {
                                    zA1S4 = r13.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                    enumC39391nPA00 = AbstractC39461ni.A00(r13);
                    r13 = EnumC39391nP.A02;
                } catch (Exception e) {
                    AbstractC53796QbS.A01(r13, ComposerGroupAnonymousPostData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (enumC39391nPA00 != r13);
            ComposerGroupAnonymousPostData composerGroupAnonymousPostData = new ComposerGroupAnonymousPostData();
            composerGroupAnonymousPostData.A00 = composerDifferentVoiceData;
            composerGroupAnonymousPostData.A03 = strA04;
            composerGroupAnonymousPostData.A04 = strA042;
            composerGroupAnonymousPostData.A01 = immutableListA0X;
            composerGroupAnonymousPostData.A02 = immutableListA0X2;
            composerGroupAnonymousPostData.A05 = strA043;
            composerGroupAnonymousPostData.A08 = zA1S;
            composerGroupAnonymousPostData.A06 = strA044;
            composerGroupAnonymousPostData.A07 = strA045;
            composerGroupAnonymousPostData.A09 = zA1S2;
            composerGroupAnonymousPostData.A0A = zA1S3;
            composerGroupAnonymousPostData.A0B = zA1S4;
            composerGroupAnonymousPostData.A0C = zA1S5;
            composerGroupAnonymousPostData.A0D = zA1S6;
            composerGroupAnonymousPostData.A0E = zA1S7;
            composerGroupAnonymousPostData.A0F = zA1S8;
            composerGroupAnonymousPostData.A0G = zA1S9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupAnonymousPostData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupAnonymousPostData composerGroupAnonymousPostData = (ComposerGroupAnonymousPostData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupAnonymousPostData.A00, "anonymous_post_different_voice_data");
            AbstractC39481nm.A0E(c4mk, "anonymous_post_disclaimer_button_text", composerGroupAnonymousPostData.A03);
            AbstractC39481nm.A0E(c4mk, "anonymous_post_disclaimer_headline", composerGroupAnonymousPostData.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "anonymous_post_disclaimer_icon_names", composerGroupAnonymousPostData.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "anonymous_post_disclaimer_messages", composerGroupAnonymousPostData.A02);
            AbstractC39481nm.A0E(c4mk, "anonymous_post_disclaimer_title", composerGroupAnonymousPostData.A05);
            boolean z = composerGroupAnonymousPostData.A08;
            c4mk.A16("can_defer_voice_fetch");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "confirmation_dialog_message", composerGroupAnonymousPostData.A06);
            AbstractC39481nm.A0E(c4mk, "confirmation_dialog_title", composerGroupAnonymousPostData.A07);
            boolean z2 = composerGroupAnonymousPostData.A09;
            c4mk.A16("disable_confirmation_dialog");
            c4mk.A1D(z2);
            boolean z3 = composerGroupAnonymousPostData.A0A;
            c4mk.A16("has_seen_disclaimer");
            c4mk.A1D(z3);
            boolean z4 = composerGroupAnonymousPostData.A0B;
            c4mk.A16("if_viewer_can_see_nickname_bottomsheet_on_anonymous_toggle");
            c4mk.A1D(z4);
            boolean z5 = composerGroupAnonymousPostData.A0C;
            c4mk.A16("is_current_actor_anonymous");
            c4mk.A1D(z5);
            boolean z6 = composerGroupAnonymousPostData.A0D;
            c4mk.A16("is_nickname_enabled");
            c4mk.A1D(z6);
            boolean z7 = composerGroupAnonymousPostData.A0E;
            c4mk.A16("is_state_blocked_on_set_actor_mutation");
            c4mk.A1D(z7);
            boolean z8 = composerGroupAnonymousPostData.A0F;
            c4mk.A16("is_state_blocked_on_toggle_mutation");
            c4mk.A1D(z8);
            AbstractC50866Og1.A1I(c4mk, "should_show_anon_disclaimer_bottom_sheet", composerGroupAnonymousPostData.A0G);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupAnonymousPostData) {
                ComposerGroupAnonymousPostData composerGroupAnonymousPostData = (ComposerGroupAnonymousPostData) obj;
                if (!C24750yX.areEqual(this.A00, composerGroupAnonymousPostData.A00) || !C24750yX.areEqual(this.A03, composerGroupAnonymousPostData.A03) || !C24750yX.areEqual(this.A04, composerGroupAnonymousPostData.A04) || !C24750yX.areEqual(this.A01, composerGroupAnonymousPostData.A01) || !C24750yX.areEqual(this.A02, composerGroupAnonymousPostData.A02) || !C24750yX.areEqual(this.A05, composerGroupAnonymousPostData.A05) || this.A08 != composerGroupAnonymousPostData.A08 || !C24750yX.areEqual(this.A06, composerGroupAnonymousPostData.A06) || !C24750yX.areEqual(this.A07, composerGroupAnonymousPostData.A07) || this.A09 != composerGroupAnonymousPostData.A09 || this.A0A != composerGroupAnonymousPostData.A0A || this.A0B != composerGroupAnonymousPostData.A0B || this.A0C != composerGroupAnonymousPostData.A0C || this.A0D != composerGroupAnonymousPostData.A0D || this.A0E != composerGroupAnonymousPostData.A0E || this.A0F != composerGroupAnonymousPostData.A0F || this.A0G != composerGroupAnonymousPostData.A0G) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A00)))))), this.A08))), this.A09), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
    }
}
