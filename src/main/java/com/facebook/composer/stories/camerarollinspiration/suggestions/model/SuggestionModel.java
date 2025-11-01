package com.facebook.composer.stories.camerarollinspiration.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.composer.stories.camerarollinspiration.mediaprovider.model.CollageLoggingInfo;
import com.facebook.inspiration.emp.model.EMPModel;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.Ph0;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SuggestionModel implements Parcelable {
    public static volatile Ph0 A0C;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(32);
    public Ph0 A00;
    public CollageLoggingInfo A01;
    public StoryViewerCardEntryPointData A02;
    public SuggestionMemoryLoggingInfo A03;
    public EMPModel A04;
    public ImmutableList A05;
    public Boolean A06;
    public Long A07;
    public String A08;
    public String A09;
    public Set A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0029 A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:53:0x0012, B:55:0x001c, B:56:0x0026, B:57:0x0029, B:61:0x0036, B:63:0x003e, B:64:0x0047, B:66:0x004f, B:67:0x0058, B:69:0x0060, B:70:0x0069, B:72:0x0071, B:73:0x007a, B:75:0x0082, B:76:0x0087, B:78:0x008f, B:79:0x0094, B:81:0x009c, B:82:0x00ab, B:84:0x00b3, B:85:0x00b9, B:87:0x00c1, B:88:0x00c7, B:90:0x00d3, B:58:0x002c), top: B:96:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            CollageLoggingInfo collageLoggingInfo = null;
            Long lA19 = null;
            EMPModel eMPModel = null;
            Ph0 ph0 = null;
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            Boolean boolA0h = null;
            StoryViewerCardEntryPointData storyViewerCardEntryPointData = null;
            SuggestionMemoryLoggingInfo suggestionMemoryLoggingInfo = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2031472398:
                                if (!strA0q.equals("emp_model")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    eMPModel = (EMPModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, EMPModel.class);
                                    break;
                                }
                            case -1090473030:
                                if (strA0q.equals("collage_logging_info")) {
                                    collageLoggingInfo = (CollageLoggingInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, CollageLoggingInfo.class);
                                    break;
                                }
                                break;
                            case -632326958:
                                if (strA0q.equals("story_viewer_card_entry_point_data")) {
                                    storyViewerCardEntryPointData = (StoryViewerCardEntryPointData) AbstractC39481nm.A03(abstractC78133k5, c4mv, StoryViewerCardEntryPointData.class);
                                    break;
                                }
                                break;
                            case -376743599:
                                if (strA0q.equals("suggestion_memory_logging_info")) {
                                    suggestionMemoryLoggingInfo = (SuggestionMemoryLoggingInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, SuggestionMemoryLoggingInfo.class);
                                    break;
                                }
                                break;
                            case 474540897:
                                if (strA0q.equals("recommendation_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1014577290:
                                if (strA0q.equals("product_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1458614914:
                                if (strA0q.equals("format_type")) {
                                    ph0 = (Ph0) AbstractC39481nm.A03(abstractC78133k5, c4mv, Ph0.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(ph0, "formatType", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1921319487:
                                if (strA0q.equals("is_hide_this_suggestion_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1937593174:
                                if (strA0q.equals("should_use_client_blur_background")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2003148228:
                                if (strA0q.equals(AbstractC93724aA.A00(36))) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SuggestionModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SuggestionModel suggestionModel = new SuggestionModel();
            suggestionModel.A01 = collageLoggingInfo;
            suggestionModel.A07 = lA19;
            suggestionModel.A04 = eMPModel;
            suggestionModel.A00 = ph0;
            suggestionModel.A0B = zA1S;
            C2N6.A07(immutableListM410of, "medias");
            suggestionModel.A05 = immutableListM410of;
            suggestionModel.A08 = strA04;
            suggestionModel.A09 = strA042;
            suggestionModel.A06 = boolA0h;
            suggestionModel.A02 = storyViewerCardEntryPointData;
            suggestionModel.A03 = suggestionMemoryLoggingInfo;
            suggestionModel.A0A = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return suggestionModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SuggestionModel suggestionModel = (SuggestionModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, suggestionModel.A01, "collage_logging_info");
            AbstractC39481nm.A0D(c4mk, suggestionModel.A07, AbstractC93724aA.A00(36));
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, suggestionModel.A04, "emp_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, suggestionModel.A00(), "format_type");
            boolean z = suggestionModel.A0B;
            c4mk.A16("is_hide_this_suggestion_enabled");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "product_type", suggestionModel.A08);
            AbstractC39481nm.A0E(c4mk, "recommendation_id", suggestionModel.A09);
            AbstractC39481nm.A09(c4mk, suggestionModel.A06, "should_use_client_blur_background");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, suggestionModel.A02, "story_viewer_card_entry_point_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, suggestionModel.A03, "suggestion_memory_logging_info");
            c4mk.A0j();
        }
    }

    public Ph0 A00() {
        if (this.A0A.contains("formatType")) {
            return this.A00;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = Ph0.NONE;
                }
            }
        }
        return A0C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuggestionModel) {
                SuggestionModel suggestionModel = (SuggestionModel) obj;
                if (!C24750yX.areEqual(this.A01, suggestionModel.A01) || !C24750yX.areEqual(this.A07, suggestionModel.A07) || !C24750yX.areEqual(this.A04, suggestionModel.A04) || A00() != suggestionModel.A00() || this.A0B != suggestionModel.A0B || !C24750yX.areEqual(this.A05, suggestionModel.A05) || !C24750yX.areEqual(this.A08, suggestionModel.A08) || !C24750yX.areEqual(this.A09, suggestionModel.A09) || !C24750yX.areEqual(this.A06, suggestionModel.A06) || !C24750yX.areEqual(this.A02, suggestionModel.A02) || !C24750yX.areEqual(this.A03, suggestionModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A06, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A05, C2N6.A02((C2N6.A04(this.A04, C2N6.A04(this.A07, C2N6.A03(this.A01))) * 31) + AbstractC165647oU.A08(A00()), this.A0B)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CollageLoggingInfo collageLoggingInfo = this.A01;
        if (collageLoggingInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            collageLoggingInfo.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A07);
        EMPModel eMPModel = this.A04;
        if (eMPModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            eMPModel.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A00);
        parcel.writeInt(this.A0B ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A05);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a, i);
        }
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        AbstractC93764aE.A0o(parcel, this.A06);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0A);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
