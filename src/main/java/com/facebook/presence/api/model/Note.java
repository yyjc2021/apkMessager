package com.facebook.presence.api.model;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC123145qx;
import p000X.AbstractC56632gB;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C61592qo;
import p000X.InterfaceC17960lN;

/* loaded from: classes2.dex */
public final class Note extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(68);
    public final double A00;
    public final float A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final GIFMetadata A0A;
    public final LightweightInteractions A0B;
    public final NoteTypeEnum A0C;
    public final NotePresentation A0D;
    public final Emoji A0E;
    public final Capabilities A0F;
    public final Long A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final List A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;

    public Note(GIFMetadata gIFMetadata, LightweightInteractions lightweightInteractions, NoteTypeEnum noteTypeEnum, NotePresentation notePresentation, Emoji emoji, Capabilities capabilities, Long l, String str, String str2, String str3, String str4, String str5, String str6, List list, double d, float f, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(emoji, 3);
        C24750yX.A0G(str, 4);
        C24750yX.A0G(str2, 12);
        C24750yX.A0G(noteTypeEnum, 13);
        C24750yX.A0G(str3, 15);
        C24750yX.A0G(str4, 16);
        C24750yX.A0G(str5, 17);
        C24750yX.A0G(str6, 19);
        C24750yX.A0G(list, 23);
        C24750yX.A0G(capabilities, 26);
        this.A05 = j;
        this.A06 = j2;
        this.A0E = emoji;
        this.A0M = str;
        this.A0G = l;
        this.A04 = j3;
        this.A01 = f;
        this.A03 = j4;
        this.A0P = z;
        this.A0Q = z2;
        this.A00 = d;
        this.A0I = str2;
        this.A0C = noteTypeEnum;
        this.A02 = j5;
        this.A0L = str3;
        this.A0J = str4;
        this.A0K = str5;
        this.A08 = j6;
        this.A0H = str6;
        this.A09 = j7;
        this.A07 = j8;
        this.A0S = z3;
        this.A0N = list;
        this.A0B = lightweightInteractions;
        this.A0R = z4;
        this.A0F = capabilities;
        this.A0A = gIFMetadata;
        this.A0O = z5;
        this.A0D = notePresentation;
    }

    public final Note A00(InterfaceC17960lN interfaceC17960lN) {
        C24750yX.A0G(interfaceC17960lN, 0);
        if (A03(interfaceC17960lN)) {
            return this;
        }
        return null;
    }

    public final String A01(Resources resources) {
        int i;
        Object[] objArr;
        int i2;
        int iOrdinal = this.A0C.ordinal();
        if (iOrdinal == 0) {
            i = 2132029260;
            objArr = new Object[]{this.A0M};
        } else if (iOrdinal == 2) {
            i = 2132029215;
            objArr = new Object[]{this.A0L, this.A0J};
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 4) {
                    i2 = 2132029211;
                } else {
                    if (iOrdinal != 5) {
                        return null;
                    }
                    i2 = 2132029214;
                }
                return resources.getString(i2);
            }
            i = 2132029216;
            objArr = new Object[]{this.A0M, this.A0L, this.A0J};
        }
        return resources.getString(i, objArr);
    }

    public final String A02(Resources resources) {
        int i;
        Object[] objArr;
        C24750yX.A0G(resources, 0);
        NoteTypeEnum noteTypeEnum = this.A0C;
        if (noteTypeEnum == NoteTypeEnum.A07) {
            i = 2132031835;
            objArr = new Object[]{this.A0M};
        } else {
            if (!AbstractC56632gB.A00(noteTypeEnum)) {
                return null;
            }
            i = 2132031834;
            objArr = new Object[]{"\u1f3b5", this.A0L, this.A0J};
        }
        return resources.getString(i, objArr);
    }

    public final boolean A03(InterfaceC17960lN interfaceC17960lN) {
        C24750yX.A0G(interfaceC17960lN, 0);
        return this.A04 > interfaceC17960lN.now();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Note) {
                Note note = (Note) obj;
                if (this.A05 != note.A05 || this.A06 != note.A06 || !C24750yX.areEqual(this.A0E, note.A0E) || !C24750yX.areEqual(this.A0M, note.A0M) || !C24750yX.areEqual(this.A0G, note.A0G) || this.A04 != note.A04 || Float.compare(this.A01, note.A01) != 0 || this.A03 != note.A03 || this.A0P != note.A0P || this.A0Q != note.A0Q || Double.compare(this.A00, note.A00) != 0 || !C24750yX.areEqual(this.A0I, note.A0I) || this.A0C != note.A0C || this.A02 != note.A02 || !C24750yX.areEqual(this.A0L, note.A0L) || !C24750yX.areEqual(this.A0J, note.A0J) || !C24750yX.areEqual(this.A0K, note.A0K) || this.A08 != note.A08 || !C24750yX.areEqual(this.A0H, note.A0H) || this.A09 != note.A09 || this.A07 != note.A07 || this.A0S != note.A0S || !C24750yX.areEqual(this.A0N, note.A0N) || !C24750yX.areEqual(this.A0B, note.A0B) || this.A0R != note.A0R || !C24750yX.areEqual(this.A0F, note.A0F) || !C24750yX.areEqual(this.A0A, note.A0A) || this.A0O != note.A0O || !C24750yX.areEqual(this.A0D, note.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A05;
        int iA01 = AbstractC56782gY.A01((AnonymousClass002.A03(this.A0F, AbstractC56782gY.A01((AnonymousClass002.A03(this.A0N, AbstractC56782gY.A01(AnonymousClass002.A01(this.A07, AnonymousClass002.A01(this.A09, AnonymousClass001.A04(this.A0H, AnonymousClass002.A01(this.A08, AnonymousClass001.A04(this.A0K, AnonymousClass001.A04(this.A0J, AnonymousClass001.A04(this.A0L, AnonymousClass002.A01(this.A02, AnonymousClass002.A03(this.A0C, AnonymousClass001.A04(this.A0I, (AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A01(this.A03, C18N.A01(AnonymousClass002.A01(this.A04, (AnonymousClass001.A04(this.A0M, AnonymousClass002.A03(this.A0E, AnonymousClass002.A01(this.A06, ((int) (j ^ (j >>> 32))) * 31))) + AnonymousClass001.A00(this.A0G)) * 31), this.A01)), this.A0P), this.A0Q) + AbstractC123145qx.A00(this.A00)) * 31)))))))))), this.A0S)) + AnonymousClass001.A00(this.A0B)) * 31, this.A0R)) + AnonymousClass001.A00(this.A0A)) * 31, this.A0O);
        NotePresentation notePresentation = this.A0D;
        return iA01 + (notePresentation != null ? notePresentation.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Note(id=");
        sbA0k.append(this.A05);
        sbA0k.append(", ownerUserId=");
        sbA0k.append(this.A06);
        sbA0k.append(", emoji=");
        sbA0k.append(this.A0E);
        sbA0k.append(", text=");
        sbA0k.append(this.A0M);
        sbA0k.append(", creationTimeMs=");
        sbA0k.append(this.A0G);
        sbA0k.append(", expirationTimeMs=");
        sbA0k.append(this.A04);
        sbA0k.append(", seenCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", clicksCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", hasReplied=");
        sbA0k.append(this.A0P);
        sbA0k.append(", isFirstTimeCreator=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", rankingScore=");
        sbA0k.append(this.A00);
        sbA0k.append(", sharedAudience=");
        sbA0k.append(this.A0I);
        sbA0k.append(", noteType=");
        sbA0k.append(this.A0C);
        sbA0k.append(", audioClusterId=");
        sbA0k.append(this.A02);
        sbA0k.append(", songTitle=");
        sbA0k.append(this.A0L);
        sbA0k.append(", songArtistName=");
        sbA0k.append(this.A0J);
        sbA0k.append(", songCoverArtworkUri=");
        sbA0k.append(this.A0K);
        sbA0k.append(", songStartTimeMs=");
        sbA0k.append(this.A08);
        sbA0k.append(", progressiveDownloadUrl=");
        sbA0k.append(this.A0H);
        sbA0k.append(", songVideoId=");
        sbA0k.append(this.A09);
        sbA0k.append(", songAudioAssetId=");
        sbA0k.append(this.A07);
        sbA0k.append(", songIsExplicit=");
        sbA0k.append(this.A0S);
        sbA0k.append(", mentions=");
        sbA0k.append(this.A0N);
        sbA0k.append(", lightweightInteractions=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isOptimistic=");
        sbA0k.append(this.A0R);
        sbA0k.append(", capabilities=");
        sbA0k.append(this.A0F);
        sbA0k.append(", gifData=");
        sbA0k.append(this.A0A);
        sbA0k.append(", canPlayMusic=");
        sbA0k.append(this.A0O);
        sbA0k.append(", presentation=");
        return AnonymousClass001.A0a(this.A0D, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A06);
        parcel.writeParcelable(this.A0E, i);
        parcel.writeString(this.A0M);
        C18P.A0z(parcel, this.A0G);
        parcel.writeLong(this.A04);
        parcel.writeFloat(this.A01);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeDouble(this.A00);
        parcel.writeString(this.A0I);
        this.A0C.writeToParcel(parcel, i);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0K);
        parcel.writeLong(this.A08);
        parcel.writeString(this.A0H);
        parcel.writeLong(this.A09);
        parcel.writeLong(this.A07);
        parcel.writeInt(this.A0S ? 1 : 0);
        List list = this.A0N;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((NoteMentionEntry) it.next()).writeToParcel(parcel, i);
        }
        LightweightInteractions lightweightInteractions = this.A0B;
        if (lightweightInteractions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lightweightInteractions.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeParcelable(this.A0F, i);
        GIFMetadata gIFMetadata = this.A0A;
        if (gIFMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            gIFMetadata.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeParcelable(this.A0D, i);
    }
}
