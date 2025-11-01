package com.facebook.xapp.messaging.threadview.model.video;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165597oP;
import p000X.AbstractC36434HSp;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C140756iD;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.EnumC55022cq;

/* loaded from: classes4.dex */
public final class VideoAttachment implements Parcelable {
    public static volatile ImmutableList A0O;
    public static final Parcelable.Creator CREATOR = new C186168pY(32);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final long A0A;
    public final Uri A0B;
    public final Uri A0C;
    public final EnumC55022cq A0D;
    public final MediaResource A0E;
    public final ImmutableList A0F;
    public final String A0G;
    public final Set A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;

    public VideoAttachment(Uri uri, EnumC55022cq enumC55022cq, MediaResource mediaResource, ImmutableList immutableList, String str, Set set, int i, int i2, long j, long j2, boolean z, boolean z2, boolean z3) {
        this.A00 = 0;
        this.A01 = 0;
        this.A07 = j;
        this.A08 = 0L;
        this.A09 = j2;
        this.A02 = 0;
        this.A03 = i;
        this.A0G = str;
        this.A0I = z;
        this.A0J = z2;
        this.A0K = false;
        this.A0L = false;
        this.A04 = 0;
        this.A0B = null;
        this.A05 = 0;
        this.A0M = z3;
        this.A0N = false;
        this.A0D = enumC55022cq;
        this.A0A = 0L;
        this.A0C = uri;
        this.A0E = mediaResource;
        this.A0F = immutableList;
        this.A06 = i2;
        this.A0H = Collections.unmodifiableSet(set);
    }

    public VideoAttachment(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A07 = parcel.readLong();
        this.A08 = parcel.readLong();
        this.A09 = parcel.readLong();
        this.A02 = parcel.readInt();
        this.A03 = parcel.readInt();
        this.A0G = parcel.readString();
        int iA02 = 0;
        this.A0I = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0J = C18P.A1T(parcel);
        this.A0K = C18P.A1T(parcel);
        this.A0L = C18P.A1T(parcel);
        this.A04 = parcel.readInt();
        ImmutableList immutableListCopyOf = null;
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        this.A05 = parcel.readInt();
        this.A0M = C18P.A1T(parcel);
        this.A0N = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A0D = null;
        } else {
            this.A0D = EnumC55022cq.values()[parcel.readInt()];
        }
        this.A0A = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = (Uri) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0E = null;
        } else {
            this.A0E = (MediaResource) MediaResource.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() != 0) {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayListA0u.add(VideoDataSource.CREATOR.createFromParcel(parcel));
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        this.A0F = immutableListCopyOf;
        this.A06 = parcel.readInt();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i3 = parcel.readInt();
        while (iA02 < i3) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0H = Collections.unmodifiableSet(hashSetA0x);
    }

    @NeverInline
    public ImmutableList A00() {
        if (this.A0H.contains("videoSources")) {
            return this.A0F;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = C18N.A0c();
                }
            }
        }
        return A0O;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoAttachment) {
                VideoAttachment videoAttachment = (VideoAttachment) obj;
                if (this.A00 != videoAttachment.A00 || this.A01 != videoAttachment.A01 || this.A07 != videoAttachment.A07 || this.A08 != videoAttachment.A08 || this.A09 != videoAttachment.A09 || this.A02 != videoAttachment.A02 || this.A03 != videoAttachment.A03 || !C24750yX.areEqual(this.A0G, videoAttachment.A0G) || this.A0I != videoAttachment.A0I || this.A0J != videoAttachment.A0J || this.A0K != videoAttachment.A0K || this.A0L != videoAttachment.A0L || this.A04 != videoAttachment.A04 || !C24750yX.areEqual(this.A0B, videoAttachment.A0B) || this.A05 != videoAttachment.A05 || this.A0M != videoAttachment.A0M || this.A0N != videoAttachment.A0N || this.A0D != videoAttachment.A0D || this.A0A != videoAttachment.A0A || !C24750yX.areEqual(this.A0C, videoAttachment.A0C) || !C24750yX.areEqual(this.A0E, videoAttachment.A0E) || !C24750yX.areEqual(A00(), videoAttachment.A00()) || this.A06 != videoAttachment.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = C2N6.A02(C2N6.A02((C2N6.A04(this.A0B, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0G, (((C2N6.A01(C2N6.A01(C2N6.A01(((this.A00 + 31) * 31) + this.A01, this.A07), this.A08), this.A09) * 31) + this.A02) * 31) + this.A03), this.A0I), this.A0J), this.A0K), this.A0L) * 31) + this.A04) * 31) + this.A05, this.A0M), this.A0N);
        EnumC55022cq enumC55022cq = this.A0D;
        return (C2N6.A04(A00(), C2N6.A04(this.A0E, C2N6.A04(this.A0C, C2N6.A01((iA02 * 31) + (enumC55022cq == null ? -1 : enumC55022cq.ordinal()), this.A0A)))) * 31) + this.A06;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoAttachment{atomSize=");
        sbA0k.append(this.A00);
        sbA0k.append(", bitrate=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(12));
        sbA0k.append(this.A07);
        sbA0k.append(", endPositionMs=");
        sbA0k.append(this.A08);
        sbA0k.append(", fileSize=");
        sbA0k.append(this.A09);
        sbA0k.append(", hdBitrate=");
        sbA0k.append(this.A02);
        sbA0k.append(", height=");
        sbA0k.append(this.A03);
        sbA0k.append(", id=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isGif=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isHdSend=");
        sbA0k.append(this.A0J);
        sbA0k.append(", isPreview=");
        sbA0k.append(this.A0K);
        sbA0k.append(", isThirdPartyContent=");
        sbA0k.append(this.A0L);
        sbA0k.append(", loopCount=");
        sbA0k.append(this.A04);
        sbA0k.append(", miniPreviewBase64Uri=");
        sbA0k.append(this.A0B);
        sbA0k.append(AbstractC50862Ofx.A00(2));
        sbA0k.append(this.A05);
        sbA0k.append(", shouldDisableDownload=");
        sbA0k.append(this.A0M);
        sbA0k.append(", shouldLoop=");
        sbA0k.append(this.A0N);
        sbA0k.append(AnonymousClass000.A00(88));
        sbA0k.append(this.A0D);
        sbA0k.append(", startPositionMs=");
        sbA0k.append(this.A0A);
        sbA0k.append(", thumbnailUri=");
        sbA0k.append(this.A0C);
        sbA0k.append(", uploadedMediaResource=");
        sbA0k.append(this.A0E);
        sbA0k.append(", videoSources=");
        sbA0k.append(A00());
        sbA0k.append(AbstractC165597oP.A00(121));
        sbA0k.append(this.A06);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeLong(this.A07);
        parcel.writeLong(this.A08);
        parcel.writeLong(this.A09);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A04);
        C18P.A0w(parcel, this.A0B, i);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        C18P.A0x(parcel, this.A0D);
        parcel.writeLong(this.A0A);
        C18P.A0w(parcel, this.A0C, i);
        MediaResource mediaResource = this.A0E;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
        ImmutableList immutableList = this.A0F;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a = C18P.A0a(parcel, immutableList);
            while (c4ggA0a.hasNext()) {
                ((VideoDataSource) c4ggA0a.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0H);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    public VideoAttachment(C140756iD c140756iD) {
        this.A00 = c140756iD.A00;
        this.A01 = c140756iD.A01;
        this.A07 = c140756iD.A07;
        this.A08 = c140756iD.A08;
        this.A09 = c140756iD.A09;
        this.A02 = c140756iD.A02;
        this.A03 = c140756iD.A03;
        String str = c140756iD.A0G;
        if (str != null) {
            this.A0G = str;
            this.A0I = c140756iD.A0I;
            this.A0J = c140756iD.A0J;
            this.A0K = c140756iD.A0K;
            this.A0L = c140756iD.A0L;
            this.A04 = c140756iD.A04;
            this.A0B = c140756iD.A0B;
            this.A05 = c140756iD.A05;
            this.A0M = c140756iD.A0M;
            this.A0N = c140756iD.A0N;
            this.A0D = c140756iD.A0D;
            this.A0A = c140756iD.A0A;
            this.A0C = c140756iD.A0C;
            this.A0E = c140756iD.A0E;
            this.A0F = c140756iD.A0F;
            this.A06 = c140756iD.A06;
            this.A0H = Collections.unmodifiableSet(c140756iD.A0H);
            return;
        }
        C2N6.A07(str, "id");
        throw C0RU.createAndThrow();
    }
}
