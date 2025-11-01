package com.facebook.ipc.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.InspirationVideoSegment;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SmartTrimTrimmerBackupData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(82);
    public InspirationVideoSegment A00;
    public ImmutableList A01;
    public ImmutableList A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x006c A[Catch: Exception -> 0x008a, TRY_LEAVE, TryCatch #0 {Exception -> 0x008a, blocks: (B:37:0x0009, B:39:0x0011, B:52:0x0050, B:54:0x0058, B:58:0x006c, B:46:0x0029, B:48:0x0031, B:49:0x003a, B:51:0x0043, B:55:0x0063), top: B:64:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationVideoSegment inspirationVideoSegment = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -2023177363) {
                            if (iHashCode != 3056464) {
                                if (iHashCode == 1948551431 && strA0q.equals("redo_stack")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEditingData.class);
                                    C2N6.A07(immutableListM410of, "redoStack");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("clip")) {
                                inspirationVideoSegment = (InspirationVideoSegment) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoSegment.class);
                            }
                        } else if (strA0q.equals("undo_stack")) {
                            immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEditingData.class);
                            C2N6.A07(immutableListM410of2, "undoStack");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SmartTrimTrimmerBackupData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SmartTrimTrimmerBackupData smartTrimTrimmerBackupData = new SmartTrimTrimmerBackupData();
            smartTrimTrimmerBackupData.A00 = inspirationVideoSegment;
            C2N6.A07(immutableListM410of, "redoStack");
            smartTrimTrimmerBackupData.A01 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "undoStack");
            smartTrimTrimmerBackupData.A02 = immutableListM410of2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return smartTrimTrimmerBackupData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SmartTrimTrimmerBackupData smartTrimTrimmerBackupData = (SmartTrimTrimmerBackupData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, smartTrimTrimmerBackupData.A00, "clip");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "redo_stack", smartTrimTrimmerBackupData.A01);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "undo_stack", smartTrimTrimmerBackupData.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SmartTrimTrimmerBackupData) {
                SmartTrimTrimmerBackupData smartTrimTrimmerBackupData = (SmartTrimTrimmerBackupData) obj;
                if (!C24750yX.areEqual(this.A00, smartTrimTrimmerBackupData.A00) || !C24750yX.areEqual(this.A01, smartTrimTrimmerBackupData.A01) || !C24750yX.areEqual(this.A02, smartTrimTrimmerBackupData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationVideoSegment inspirationVideoSegment = this.A00;
        if (inspirationVideoSegment == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationVideoSegment.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationEditingData) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationEditingData) c4ggA0a2.next(), i);
        }
    }
}
