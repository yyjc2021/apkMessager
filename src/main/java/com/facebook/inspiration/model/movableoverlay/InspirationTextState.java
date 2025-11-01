package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53715QYw;
import p000X.C54145QqH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC52159Pdm;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationTextState implements Parcelable {
    public static volatile EnumC52159Pdm A0A;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(81);
    public InspirationPollInfo A00;
    public TextToolActiveState A01;
    public EnumC52159Pdm A02;
    public ImmutableList A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003d, B:17:0x0048, B:19:0x0050, B:20:0x0057, B:22:0x005f, B:23:0x006b, B:25:0x0073, B:26:0x007c, B:28:0x0084, B:29:0x008b, B:31:0x0093, B:32:0x009a, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:8:0x001b), top: B:43:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53715QYw c53715QYw = new C53715QYw();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1741863256:
                                if (!strA0q.equals("inspiration_poll_info_backup")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53715QYw.A00 = (InspirationPollInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPollInfo.class);
                                    break;
                                }
                            case -1384549254:
                                if (strA0q.equals("has_entered_text")) {
                                    c53715QYw.A06 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1055757798:
                                if (strA0q.equals("is_mention_drop_down_shown")) {
                                    c53715QYw.A09 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -812628197:
                                if (strA0q.equals("has_entered_non_white_space_text")) {
                                    c53715QYw.A05 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -211198225:
                                if (strA0q.equals("generated_color_palette")) {
                                    c53715QYw.A03 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    break;
                                }
                                break;
                            case -87973415:
                                if (strA0q.equals("open_reason")) {
                                    c53715QYw.A00((EnumC52159Pdm) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52159Pdm.class));
                                    break;
                                }
                                break;
                            case 672268369:
                                if (strA0q.equals("has_hashtag_or_mention_symbol")) {
                                    c53715QYw.A07 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 722550477:
                                if (strA0q.equals("text_tool_active_state")) {
                                    c53715QYw.A01 = (TextToolActiveState) AbstractC39481nm.A03(abstractC78133k5, c4mv, TextToolActiveState.class);
                                    break;
                                }
                                break;
                            case 911888717:
                                if (strA0q.equals("is_keyboard_open")) {
                                    c53715QYw.A08 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTextState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTextState(c53715QYw);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTextState inspirationTextState = (InspirationTextState) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "generated_color_palette", inspirationTextState.A03);
            boolean z = inspirationTextState.A05;
            c4mk.A16("has_entered_non_white_space_text");
            c4mk.A1D(z);
            boolean z2 = inspirationTextState.A06;
            c4mk.A16("has_entered_text");
            c4mk.A1D(z2);
            boolean z3 = inspirationTextState.A07;
            c4mk.A16("has_hashtag_or_mention_symbol");
            c4mk.A1D(z3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextState.A00, "inspiration_poll_info_backup");
            boolean z4 = inspirationTextState.A08;
            c4mk.A16("is_keyboard_open");
            c4mk.A1D(z4);
            boolean z5 = inspirationTextState.A09;
            c4mk.A16("is_mention_drop_down_shown");
            c4mk.A1D(z5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextState.A00(), "open_reason");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextState.A01, "text_tool_active_state");
            c4mk.A0j();
        }
    }

    public InspirationTextState(C53715QYw c53715QYw) {
        this.A03 = c53715QYw.A03;
        this.A05 = c53715QYw.A05;
        this.A06 = c53715QYw.A06;
        this.A07 = c53715QYw.A07;
        this.A00 = c53715QYw.A00;
        this.A08 = c53715QYw.A08;
        this.A09 = c53715QYw.A09;
        this.A02 = c53715QYw.A02;
        this.A01 = c53715QYw.A01;
        this.A04 = Collections.unmodifiableSet(c53715QYw.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52159Pdm A00() {
        if (this.A04.contains("openReason")) {
            return this.A02;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = EnumC52159Pdm.A03;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationTextState) {
                InspirationTextState inspirationTextState = (InspirationTextState) obj;
                if (!C24750yX.areEqual(this.A03, inspirationTextState.A03) || this.A05 != inspirationTextState.A05 || this.A06 != inspirationTextState.A06 || this.A07 != inspirationTextState.A07 || !C24750yX.areEqual(this.A00, inspirationTextState.A00) || this.A08 != inspirationTextState.A08 || this.A09 != inspirationTextState.A09 || A00() != inspirationTextState.A00() || !C24750yX.areEqual(this.A01, inspirationTextState.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, (C2N6.A02(C2N6.A02(C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A03), this.A05), this.A06), this.A07)), this.A08), this.A09) * 31) + AbstractC165647oU.A08(A00()));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationTextState{generatedColorPalette=");
        sbA0k.append(this.A03);
        sbA0k.append(", hasEnteredNonWhiteSpaceText=");
        sbA0k.append(this.A05);
        sbA0k.append(", hasEnteredText=");
        sbA0k.append(this.A06);
        sbA0k.append(", hasHashtagOrMentionSymbol=");
        sbA0k.append(this.A07);
        sbA0k.append(", inspirationPollInfoBackup=");
        sbA0k.append(this.A00);
        sbA0k.append(", isKeyboardOpen=");
        sbA0k.append(this.A08);
        sbA0k.append(", isMentionDropDownShown=");
        sbA0k.append(this.A09);
        sbA0k.append(", openReason=");
        sbA0k.append(A00());
        sbA0k.append(", textToolActiveState=");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeInt(C18P.A08(c4ggA16));
            }
        }
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A0x(parcel, this.A02);
        C18P.A0w(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
