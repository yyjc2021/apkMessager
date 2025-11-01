package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.pages.app.composer.activity.xytag.model.TagItem;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC50865Og0;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerBizReelsShareSheetDataModel implements Parcelable {
    public static volatile Long A0D;
    public static volatile String A0E;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(34);
    public GraphQLTextWithEntities A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0034 A[Catch: Exception -> 0x0159, TryCatch #0 {Exception -> 0x0159, blocks: (B:3:0x001d, B:5:0x0027, B:6:0x0031, B:7:0x0034, B:11:0x0041, B:13:0x0049, B:14:0x0053, B:16:0x005b, B:17:0x0064, B:19:0x006c, B:20:0x0071, B:22:0x0079, B:23:0x0083, B:25:0x008b, B:26:0x0096, B:28:0x009e, B:29:0x00a3, B:31:0x00af, B:33:0x00bf, B:34:0x00ca, B:36:0x00d2, B:37:0x00df, B:39:0x00e7, B:40:0x00ed, B:42:0x00f5, B:43:0x00fb, B:45:0x0103, B:46:0x010e, B:48:0x0116, B:8:0x0037), top: B:54:0x001d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            String strA042 = null;
            Long lValueOf = null;
            GraphQLTextWithEntities graphQLTextWithEntities = null;
            String strA043 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            ImmutableList immutableListM410of4 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1793964087:
                                if (!strA1q.equals("fb_tagged_items_ids")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "fbTaggedItemsIds");
                                    break;
                                }
                            case -1775033915:
                                if (strA1q.equals("text_with_entities_description")) {
                                    graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                                break;
                            case -1056098280:
                                if (strA1q.equals("is_ig_only")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -722806873:
                                if (strA1q.equals("ig_tagged_items_ids")) {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "igTaggedItemsIds");
                                    break;
                                }
                                break;
                            case -84350555:
                                if (strA1q.equals("publish_option")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    hashSetA0x = AbstractC44815L6u.A0p(strA042, "publishOption", hashSetA0x);
                                    break;
                                }
                                break;
                            case -5599152:
                                if (strA1q.equals("is_boost_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 162743461:
                                if (strA1q.equals(AbstractC50862Ofx.A00(117))) {
                                    lValueOf = Long.valueOf(abstractC78133k5.A16());
                                    if (!hashSetA0x.contains("schedulePublishTime")) {
                                        HashSet hashSet = new HashSet(hashSetA0x);
                                        hashSetA0x = hashSet;
                                        hashSet.add("schedulePublishTime");
                                        break;
                                    }
                                }
                                break;
                            case 211047769:
                                if (strA1q.equals("tagged_accounts")) {
                                    immutableListM410of4 = AbstractC39481nm.A01(abstractC78133k5, c4mv, TagItem.class);
                                    C2N6.A07(immutableListM410of4, "taggedAccounts");
                                    break;
                                }
                                break;
                            case 497178369:
                                if (strA1q.equals("is_from_draft")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1330532588:
                                if (strA1q.equals("thumbnail")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1551928914:
                                if (strA1q.equals("selected_placements")) {
                                    immutableListM410of3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of3, "selectedPlacements");
                                    break;
                                }
                                break;
                            case 1623135275:
                                if (strA1q.equals("edit_reel_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerBizReelsShareSheetDataModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerBizReelsShareSheetDataModel composerBizReelsShareSheetDataModel = new ComposerBizReelsShareSheetDataModel();
            composerBizReelsShareSheetDataModel.A06 = strA04;
            C2N6.A07(immutableListM410of, "fbTaggedItemsIds");
            composerBizReelsShareSheetDataModel.A01 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "igTaggedItemsIds");
            composerBizReelsShareSheetDataModel.A02 = immutableListM410of2;
            composerBizReelsShareSheetDataModel.A0A = zA1S;
            composerBizReelsShareSheetDataModel.A0B = zA1S2;
            composerBizReelsShareSheetDataModel.A0C = zA1S3;
            composerBizReelsShareSheetDataModel.A07 = strA042;
            composerBizReelsShareSheetDataModel.A05 = lValueOf;
            C2N6.A07(immutableListM410of3, "selectedPlacements");
            composerBizReelsShareSheetDataModel.A03 = immutableListM410of3;
            C2N6.A07(immutableListM410of4, "taggedAccounts");
            composerBizReelsShareSheetDataModel.A04 = immutableListM410of4;
            composerBizReelsShareSheetDataModel.A00 = graphQLTextWithEntities;
            composerBizReelsShareSheetDataModel.A08 = strA043;
            composerBizReelsShareSheetDataModel.A09 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerBizReelsShareSheetDataModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerBizReelsShareSheetDataModel composerBizReelsShareSheetDataModel = (ComposerBizReelsShareSheetDataModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "edit_reel_id", composerBizReelsShareSheetDataModel.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "fb_tagged_items_ids", composerBizReelsShareSheetDataModel.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ig_tagged_items_ids", composerBizReelsShareSheetDataModel.A02);
            boolean z = composerBizReelsShareSheetDataModel.A0A;
            c4mk.A16("is_boost_enabled");
            c4mk.A1D(z);
            boolean z2 = composerBizReelsShareSheetDataModel.A0B;
            c4mk.A16("is_from_draft");
            c4mk.A1D(z2);
            boolean z3 = composerBizReelsShareSheetDataModel.A0C;
            c4mk.A16("is_ig_only");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "publish_option", composerBizReelsShareSheetDataModel.A01());
            String strA00 = AbstractC50862Ofx.A00(117);
            long jA00 = composerBizReelsShareSheetDataModel.A00();
            c4mk.A16(strA00);
            c4mk.A0u(jA00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_placements", composerBizReelsShareSheetDataModel.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tagged_accounts", composerBizReelsShareSheetDataModel.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerBizReelsShareSheetDataModel.A00, "text_with_entities_description");
            AbstractC39481nm.A0E(c4mk, "thumbnail", composerBizReelsShareSheetDataModel.A08);
            c4mk.A0j();
        }
    }

    public long A00() {
        Long l;
        if (this.A09.contains("schedulePublishTime")) {
            l = this.A05;
        } else {
            if (A0D == null) {
                synchronized (this) {
                    if (A0D == null) {
                        A0D = 0L;
                    }
                }
            }
            l = A0D;
        }
        return l.longValue();
    }

    public String A01() {
        if (this.A09.contains("publishOption")) {
            return this.A07;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = "NOW";
                }
            }
        }
        return A0E;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerBizReelsShareSheetDataModel) {
                ComposerBizReelsShareSheetDataModel composerBizReelsShareSheetDataModel = (ComposerBizReelsShareSheetDataModel) obj;
                if (!C24750yX.areEqual(this.A06, composerBizReelsShareSheetDataModel.A06) || !C24750yX.areEqual(this.A01, composerBizReelsShareSheetDataModel.A01) || !C24750yX.areEqual(this.A02, composerBizReelsShareSheetDataModel.A02) || this.A0A != composerBizReelsShareSheetDataModel.A0A || this.A0B != composerBizReelsShareSheetDataModel.A0B || this.A0C != composerBizReelsShareSheetDataModel.A0C || !C24750yX.areEqual(A01(), composerBizReelsShareSheetDataModel.A01()) || A00() != composerBizReelsShareSheetDataModel.A00() || !C24750yX.areEqual(this.A03, composerBizReelsShareSheetDataModel.A03) || !C24750yX.areEqual(this.A04, composerBizReelsShareSheetDataModel.A04) || !C24750yX.areEqual(this.A00, composerBizReelsShareSheetDataModel.A00) || !C24750yX.areEqual(this.A08, composerBizReelsShareSheetDataModel.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A01(C2N6.A04(A01(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A06))), this.A0A), this.A0B), this.A0C)), A00())))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A06);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        C18P.A10(parcel, this.A07);
        C18P.A0z(parcel, this.A05);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a4.hasNext()) {
            ((TagItem) c4ggA0a4.next()).writeToParcel(parcel, i);
        }
        AbstractC44815L6u.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
