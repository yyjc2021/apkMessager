package com.facebook.inspiration.model;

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
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.EnumC52256PjB;
import p000X.Pfm;
import p000X.QZm;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPublishState implements Parcelable {
    public static volatile InspirationPostAction A09;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(78);
    public InspirationPostAction A00;
    public PendingStoryShortcutAudience A01;
    public String A02;
    public Set A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0035, B:16:0x003d, B:17:0x0044, B:19:0x004c, B:20:0x0057, B:22:0x005f, B:23:0x0066, B:25:0x006e, B:26:0x0075, B:28:0x007d, B:29:0x0084, B:31:0x008c, B:32:0x0093, B:34:0x009b, B:8:0x001b), top: B:40:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QZm qZm = new QZm();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1281588014:
                                if (!strA0q.equals("publish_pre_processing_status")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qZm.A01(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                            case -1102252398:
                                if (strA0q.equals("is_require_user_reconfirm_sharesheet_open")) {
                                    qZm.A06 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1083632021:
                                if (strA0q.equals("pending_story_shortcut_audience")) {
                                    qZm.A01 = (PendingStoryShortcutAudience) AbstractC39481nm.A03(abstractC78133k5, c4mv, PendingStoryShortcutAudience.class);
                                    break;
                                }
                                break;
                            case -518411788:
                                if (strA0q.equals("is_posted")) {
                                    qZm.A05 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -248442709:
                                if (strA0q.equals("should_skip_posting_after_share_sheet")) {
                                    qZm.A08 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -87773121:
                                if (strA0q.equals("is_share_from_story_shortcut_requested")) {
                                    qZm.A07 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -62544948:
                                if (strA0q.equals("is_media_committed")) {
                                    qZm.A04 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 155971253:
                                if (strA0q.equals("post_action")) {
                                    qZm.A00((InspirationPostAction) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPostAction.class));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPublishState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationPublishState(qZm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPublishState inspirationPublishState = (InspirationPublishState) obj;
            c4mk.A0m();
            boolean z = inspirationPublishState.A04;
            c4mk.A16("is_media_committed");
            c4mk.A1D(z);
            boolean z2 = inspirationPublishState.A05;
            c4mk.A16("is_posted");
            c4mk.A1D(z2);
            boolean z3 = inspirationPublishState.A06;
            c4mk.A16("is_require_user_reconfirm_sharesheet_open");
            c4mk.A1D(z3);
            boolean z4 = inspirationPublishState.A07;
            c4mk.A16("is_share_from_story_shortcut_requested");
            c4mk.A1D(z4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPublishState.A01, "pending_story_shortcut_audience");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPublishState.A00(), "post_action");
            AbstractC39481nm.A0E(c4mk, "publish_pre_processing_status", inspirationPublishState.A02);
            AbstractC50866Og1.A1I(c4mk, "should_skip_posting_after_share_sheet", inspirationPublishState.A08);
        }
    }

    public InspirationPublishState(QZm qZm) {
        this.A04 = qZm.A04;
        this.A05 = qZm.A05;
        this.A06 = qZm.A06;
        this.A07 = qZm.A07;
        this.A01 = qZm.A01;
        this.A00 = qZm.A00;
        String str = qZm.A02;
        C2N6.A07(str, "publishPreProcessingStatus");
        this.A02 = str;
        this.A08 = qZm.A08;
        this.A03 = Collections.unmodifiableSet(qZm.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationPostAction A00() {
        if (this.A03.contains("postAction")) {
            return this.A00;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    A09 = new InspirationPostAction(EnumC52256PjB.A02, Pfm.A09, AbstractC22362AkN.A13("reason", AbstractC93764aE.A0e("action", hashSetA0x, hashSetA0x)), false, false, false, true, false, false);
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPublishState) {
                InspirationPublishState inspirationPublishState = (InspirationPublishState) obj;
                if (this.A04 != inspirationPublishState.A04 || this.A05 != inspirationPublishState.A05 || this.A06 != inspirationPublishState.A06 || this.A07 != inspirationPublishState.A07 || !C24750yX.areEqual(this.A01, inspirationPublishState.A01) || !C24750yX.areEqual(A00(), inspirationPublishState.A00()) || !C24750yX.areEqual(this.A02, inspirationPublishState.A02) || this.A08 != inspirationPublishState.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A02, C2N6.A04(A00(), C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A04), this.A05), this.A06), this.A07)))), this.A08);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
