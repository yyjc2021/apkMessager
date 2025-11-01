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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.InterfaceC56055Rv3;
import p000X.QKU;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MinutiaeTag implements Parcelable, InterfaceC56055Rv3 {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(35);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0093, TryCatch #0 {Exception -> 0x0093, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003b, B:17:0x0042, B:19:0x004a, B:20:0x0051, B:22:0x0059, B:23:0x0060, B:25:0x0068, B:26:0x006f, B:28:0x0077, B:29:0x007e, B:31:0x0086, B:8:0x001b), top: B:37:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QKU qku = new QKU();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2120346822:
                                if (!strA0q.equals("og_icon_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qku.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1937625996:
                                if (strA0q.equals("og_object_id")) {
                                    qku.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -345996979:
                                if (strA0q.equals("og_action_type_id_graph_ql")) {
                                    qku.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 345656590:
                                if (strA0q.equals("is_og_hide_attachment")) {
                                    qku.A06 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1486558949:
                                if (strA0q.equals("og_suggestion_mechanism")) {
                                    qku.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1857774718:
                                if (strA0q.equals("og_action_type_id")) {
                                    qku.A00 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2076363520:
                                if (strA0q.equals("og_phrase")) {
                                    qku.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MinutiaeTag.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MinutiaeTag(qku);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MinutiaeTag minutiaeTag = (MinutiaeTag) obj;
            c4mk.A0m();
            boolean z = minutiaeTag.A06;
            c4mk.A16("is_og_hide_attachment");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "og_action_type_id", minutiaeTag.A00);
            AbstractC39481nm.A0E(c4mk, "og_action_type_id_graph_ql", minutiaeTag.A01);
            AbstractC39481nm.A0E(c4mk, "og_icon_id", minutiaeTag.A02);
            AbstractC39481nm.A0E(c4mk, "og_object_id", minutiaeTag.A03);
            AbstractC39481nm.A0E(c4mk, "og_phrase", minutiaeTag.A04);
            AbstractC39481nm.A0E(c4mk, "og_suggestion_mechanism", minutiaeTag.A05);
            c4mk.A0j();
        }
    }

    public MinutiaeTag(QKU qku) {
        this.A06 = qku.A06;
        this.A00 = qku.A00;
        this.A01 = qku.A01;
        this.A02 = qku.A02;
        this.A03 = qku.A03;
        this.A04 = qku.A04;
        this.A05 = qku.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MinutiaeTag) {
                MinutiaeTag minutiaeTag = (MinutiaeTag) obj;
                if (this.A06 != minutiaeTag.A06 || !C24750yX.areEqual(this.A00, minutiaeTag.A00) || !C24750yX.areEqual(this.A01, minutiaeTag.A01) || !C24750yX.areEqual(this.A02, minutiaeTag.A02) || !C24750yX.areEqual(this.A03, minutiaeTag.A03) || !C24750yX.areEqual(this.A04, minutiaeTag.A04) || !C24750yX.areEqual(this.A05, minutiaeTag.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A05(this.A06)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A06 ? 1 : 0);
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
