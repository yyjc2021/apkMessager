package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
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
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.Pii;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AddYoursTemplateParticipationInfo implements Parcelable {
    public static volatile Pii A09;
    public static volatile InspirationOverlayPosition A0A;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(15);
    public Pii A00;
    public InspirationOverlayPosition A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Set A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0026 A[Catch: Exception -> 0x00d2, TryCatch #0 {Exception -> 0x00d2, blocks: (B:3:0x0013, B:5:0x001b, B:6:0x0023, B:7:0x0026, B:11:0x0033, B:13:0x003c, B:14:0x0049, B:16:0x0051, B:17:0x0060, B:19:0x0066, B:20:0x0071, B:22:0x0079, B:23:0x0085, B:25:0x008d, B:26:0x0092, B:28:0x009a, B:29:0x00a4, B:31:0x00ac, B:32:0x00b7, B:34:0x00c0, B:8:0x0029), top: B:40:0x0013 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Pii pii = null;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            String strA04 = "";
            String strA042 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA043 = "";
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1894718941:
                                if (!strA0q.equals("tile_impressions_for_logging")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, AddYoursTemplateTileImpression.class);
                                    C2N6.A07(immutableListM410of2, "tileImpressionsForLogging");
                                    break;
                                }
                            case -911198956:
                                if (strA0q.equals("discovery_surface_influence")) {
                                    pii = (Pii) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pii.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pii, "discoverySurfaceInfluence", hashSetA0x);
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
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
                            case 1003167898:
                                if (strA0q.equals("parent_story_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "parentStoryId");
                                    break;
                                }
                                break;
                            case 1008835929:
                                if (strA0q.equals("creation_app_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "creationAppId");
                                    break;
                                }
                                break;
                            case 1769642752:
                                if (strA0q.equals("template_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "templateId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AddYoursTemplateParticipationInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AddYoursTemplateParticipationInfo(pii, inspirationOverlayPositionA0M, immutableListM410of, immutableListM410of2, strA0z, strA04, strA042, strA043, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AddYoursTemplateParticipationInfo addYoursTemplateParticipationInfo = (AddYoursTemplateParticipationInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "category", addYoursTemplateParticipationInfo.A04);
            AbstractC39481nm.A0E(c4mk, "creation_app_id", addYoursTemplateParticipationInfo.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, addYoursTemplateParticipationInfo.A00(), "discovery_surface_influence");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, addYoursTemplateParticipationInfo.A01(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "parent_story_id", addYoursTemplateParticipationInfo.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "pinned_elements", addYoursTemplateParticipationInfo.A02);
            AbstractC39481nm.A0E(c4mk, "template_id", addYoursTemplateParticipationInfo.A07);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tile_impressions_for_logging", addYoursTemplateParticipationInfo.A03);
            c4mk.A0j();
        }
    }

    public AddYoursTemplateParticipationInfo(Pii pii, InspirationOverlayPosition inspirationOverlayPosition, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, Set set) {
        C2N6.A07(str, "category");
        this.A04 = str;
        C2N6.A07(str2, "creationAppId");
        this.A05 = str2;
        this.A00 = pii;
        this.A01 = inspirationOverlayPosition;
        C2N6.A07(str3, "parentStoryId");
        this.A06 = str3;
        C2N6.A07(immutableList, "pinnedElements");
        this.A02 = immutableList;
        C2N6.A07(str4, "templateId");
        this.A07 = str4;
        C2N6.A07(immutableList2, "tileImpressionsForLogging");
        this.A03 = immutableList2;
        this.A08 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pii A00() {
        if (this.A08.contains("discoverySurfaceInfluence")) {
            return this.A00;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = Pii.NONE;
                }
            }
        }
        return A09;
    }

    public InspirationOverlayPosition A01() {
        if (AbstractC44813L6s.A1S(this.A08)) {
            return this.A01;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = AbstractC44814L6t.A0L();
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
            if (obj instanceof AddYoursTemplateParticipationInfo) {
                AddYoursTemplateParticipationInfo addYoursTemplateParticipationInfo = (AddYoursTemplateParticipationInfo) obj;
                if (!C24750yX.areEqual(this.A04, addYoursTemplateParticipationInfo.A04) || !C24750yX.areEqual(this.A05, addYoursTemplateParticipationInfo.A05) || A00() != addYoursTemplateParticipationInfo.A00() || !C24750yX.areEqual(A01(), addYoursTemplateParticipationInfo.A01()) || !C24750yX.areEqual(this.A06, addYoursTemplateParticipationInfo.A06) || !C24750yX.areEqual(this.A02, addYoursTemplateParticipationInfo.A02) || !C24750yX.areEqual(this.A07, addYoursTemplateParticipationInfo.A07) || !C24750yX.areEqual(this.A03, addYoursTemplateParticipationInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A07, C2N6.A04(this.A02, C2N6.A04(this.A06, C2N6.A04(A01(), (C2N6.A04(this.A05, C2N6.A03(this.A04)) * 31) + AbstractC165647oU.A08(A00()))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C18P.A0x(parcel, this.A00);
        AbstractC44815L6u.A0y(parcel, this.A01, i);
        parcel.writeString(this.A06);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AddYoursTemplatePinnedElement) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A07);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((AddYoursTemplateTileImpression) c4ggA0a2.next(), i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
