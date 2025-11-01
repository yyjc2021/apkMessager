package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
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
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC39959Ixg;
import p000X.EnumC56757SUr;
import p000X.PgF;
import p000X.Pj7;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StoryViewerCardCtaEntryPointData implements Parcelable {
    public static volatile Pj7 A06;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(29);
    public PgF A00;
    public EnumC56757SUr A01;
    public EnumC39959Ixg A02;
    public Pj7 A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001c A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:38:0x0009, B:40:0x0011, B:41:0x0019, B:42:0x001c, B:46:0x0028, B:48:0x0030, B:49:0x0039, B:51:0x0041, B:52:0x0050, B:54:0x0059, B:55:0x005e, B:57:0x0067, B:58:0x0070, B:60:0x0078, B:43:0x001f), top: B:66:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PgF pgF = null;
            EnumC56757SUr enumC56757SUr = null;
            Pj7 pj7 = null;
            String strA04 = null;
            EnumC39959Ixg enumC39959Ixg = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1422950858:
                                if (!strA0q.equals("action")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    pgF = (PgF) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgF.class);
                                    break;
                                }
                            case -681517650:
                                if (strA0q.equals("inspiration_entry_point")) {
                                    pj7 = (Pj7) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj7.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pj7, "inspirationEntryPoint", hashSetA0x);
                                    break;
                                }
                                break;
                            case 3556653:
                                if (strA0q.equals("text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA0q.equals("type")) {
                                    enumC39959Ixg = (EnumC39959Ixg) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC39959Ixg.class);
                                    break;
                                }
                                break;
                            case 1689396942:
                                if (strA0q.equals("fb_icon_name")) {
                                    enumC56757SUr = (EnumC56757SUr) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56757SUr.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryViewerCardCtaEntryPointData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StoryViewerCardCtaEntryPointData storyViewerCardCtaEntryPointData = new StoryViewerCardCtaEntryPointData();
            storyViewerCardCtaEntryPointData.A00 = pgF;
            storyViewerCardCtaEntryPointData.A01 = enumC56757SUr;
            storyViewerCardCtaEntryPointData.A03 = pj7;
            storyViewerCardCtaEntryPointData.A04 = strA04;
            storyViewerCardCtaEntryPointData.A02 = enumC39959Ixg;
            storyViewerCardCtaEntryPointData.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return storyViewerCardCtaEntryPointData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryViewerCardCtaEntryPointData storyViewerCardCtaEntryPointData = (StoryViewerCardCtaEntryPointData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardCtaEntryPointData.A00, "action");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardCtaEntryPointData.A01, "fb_icon_name");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardCtaEntryPointData.A00(), "inspiration_entry_point");
            AbstractC39481nm.A0E(c4mk, "text", storyViewerCardCtaEntryPointData.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyViewerCardCtaEntryPointData.A02, "type");
            c4mk.A0j();
        }
    }

    public Pj7 A00() {
        if (this.A05.contains("inspirationEntryPoint")) {
            return this.A03;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = Pj7.A0W;
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryViewerCardCtaEntryPointData) {
                StoryViewerCardCtaEntryPointData storyViewerCardCtaEntryPointData = (StoryViewerCardCtaEntryPointData) obj;
                if (this.A00 != storyViewerCardCtaEntryPointData.A00 || this.A01 != storyViewerCardCtaEntryPointData.A01 || A00() != storyViewerCardCtaEntryPointData.A00() || !C24750yX.areEqual(this.A04, storyViewerCardCtaEntryPointData.A04) || this.A02 != storyViewerCardCtaEntryPointData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, ((((AbstractC165647oU.A08(this.A00) + 31) * 31) + AbstractC165647oU.A08(this.A01)) * 31) + AbstractC165647oU.A08(A00()));
        return (iA04 * 31) + ECJ.A01(this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        C18P.A0x(parcel, this.A01);
        C18P.A0x(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A0x(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
