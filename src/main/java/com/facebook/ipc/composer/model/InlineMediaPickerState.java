package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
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
import p000X.C53706QYm;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.InterfaceC56042Ruq;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InlineMediaPickerState implements Parcelable, InterfaceC56042Ruq {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(27);
    public int A00;
    public int A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003b, B:17:0x0045, B:19:0x004d, B:20:0x0054, B:22:0x005c, B:23:0x0068, B:25:0x0070, B:26:0x007c, B:28:0x0084, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53706QYm c53706QYm = new C53706QYm();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1268966290:
                                if (!strA0q.equals("folder")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53706QYm.A04 = strA04;
                                    C2N6.A07(strA04, "folder");
                                    break;
                                }
                            case -1229927169:
                                if (strA0q.equals("folder_bucket_id")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53706QYm.A05 = strA042;
                                    C2N6.A07(strA042, "folderBucketId");
                                    break;
                                }
                                break;
                            case -827720857:
                                if (strA0q.equals("folder_ids")) {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53706QYm.A02 = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "folderIds");
                                    break;
                                }
                                break;
                            case -779799744:
                                if (strA0q.equals("scroll_to_index")) {
                                    c53706QYm.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -599096525:
                                if (strA0q.equals("selected_medias")) {
                                    c53706QYm.A00(AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class));
                                    break;
                                }
                                break;
                            case 1760471013:
                                if (strA0q.equals("scroll_to_offset")) {
                                    c53706QYm.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InlineMediaPickerState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InlineMediaPickerState(c53706QYm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InlineMediaPickerState inlineMediaPickerState = (InlineMediaPickerState) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "folder", inlineMediaPickerState.A04);
            AbstractC39481nm.A0E(c4mk, "folder_bucket_id", inlineMediaPickerState.A05);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "folder_ids", inlineMediaPickerState.A02);
            int i = inlineMediaPickerState.A00;
            c4mk.A16("scroll_to_index");
            c4mk.A0q(i);
            int i2 = inlineMediaPickerState.A01;
            c4mk.A16("scroll_to_offset");
            c4mk.A0q(i2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "selected_medias", inlineMediaPickerState.A03);
            c4mk.A0j();
        }
    }

    public InlineMediaPickerState(C53706QYm c53706QYm) {
        String str = c53706QYm.A04;
        C2N6.A07(str, "folder");
        this.A04 = str;
        String str2 = c53706QYm.A05;
        C2N6.A07(str2, "folderBucketId");
        this.A05 = str2;
        ImmutableList immutableList = c53706QYm.A02;
        C2N6.A07(immutableList, "folderIds");
        this.A02 = immutableList;
        this.A00 = c53706QYm.A00;
        this.A01 = c53706QYm.A01;
        ImmutableList immutableList2 = c53706QYm.A03;
        C2N6.A07(immutableList2, "selectedMedias");
        this.A03 = immutableList2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InlineMediaPickerState) {
                InlineMediaPickerState inlineMediaPickerState = (InlineMediaPickerState) obj;
                if (!C24750yX.areEqual(this.A04, inlineMediaPickerState.A04) || !C24750yX.areEqual(this.A05, inlineMediaPickerState.A05) || !C24750yX.areEqual(this.A02, inlineMediaPickerState.A02) || this.A00 != inlineMediaPickerState.A00 || this.A01 != inlineMediaPickerState.A01 || !C24750yX.areEqual(this.A03, inlineMediaPickerState.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (((C2N6.A04(this.A02, C2N6.A04(this.A05, C2N6.A03(this.A04))) * 31) + this.A00) * 31) + this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A03);
        while (c4ggA0a2.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a2, i);
        }
    }
}
