package com.facebook.messaging.attachments;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.AnonymousClass492;
import p000X.C06D;
import p000X.C0CP;
import p000X.C0CU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C4DM;
import p000X.C4M6;
import p000X.C51T;
import p000X.EnumC55022cq;
import p000X.InterfaceC162317iX;

/* loaded from: classes3.dex */
public final class VideoAttachmentData implements Parcelable, InterfaceC162317iX {
    public static final Parcelable.Creator CREATOR = new C4M6(4);
    public Integer A00;
    public String A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final Uri A0D;
    public final Uri A0E;
    public final Uri A0F;
    public final AnonymousClass492 A0G;
    public final EnumC55022cq A0H;
    public final MediaResource A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final List A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;

    public VideoAttachmentData(Uri uri, Uri uri2, Uri uri3, AnonymousClass492 anonymousClass492, EnumC55022cq enumC55022cq, MediaResource mediaResource, Integer num, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, boolean z2, boolean z3) {
        this.A0C = i11;
        this.A08 = i7;
        this.A0A = i9;
        this.A04 = i3;
        this.A09 = i8;
        this.A06 = i5;
        this.A0O = list;
        this.A0F = uri3;
        this.A0E = uri2;
        this.A0M = str5;
        this.A0H = enumC55022cq;
        this.A0K = str2;
        this.A0I = mediaResource;
        this.A0B = i10;
        this.A05 = i4;
        this.A0G = anonymousClass492;
        this.A0Q = z2;
        this.A0P = z;
        this.A0J = str;
        this.A0L = str4;
        this.A0N = str6;
        this.A03 = i2;
        this.A07 = i6;
        this.A02 = i;
        this.A0D = uri;
        this.A0R = z3;
        this.A01 = str3;
        this.A00 = num;
    }

    public VideoAttachmentData(Parcel parcel) {
        this.A0C = parcel.readInt();
        this.A08 = parcel.readInt();
        this.A0A = parcel.readInt();
        this.A04 = parcel.readInt();
        this.A09 = parcel.readInt();
        this.A06 = parcel.readInt();
        this.A0O = parcel.readArrayList(VideoDataSource.class.getClassLoader());
        this.A0F = (Uri) C18O.A07(parcel, Uri.class);
        this.A0E = (Uri) C18O.A07(parcel, Uri.class);
        this.A0M = parcel.readString();
        String string = parcel.readString();
        C06D.A02(string);
        this.A0H = EnumC55022cq.valueOf(string);
        this.A0K = parcel.readString();
        this.A0I = (MediaResource) C18O.A07(parcel, MediaResource.class);
        this.A0B = parcel.readInt();
        this.A05 = parcel.readInt();
        this.A0G = (AnonymousClass492) parcel.readSerializable();
        this.A0Q = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0P = C18P.A1T(parcel);
        this.A0J = parcel.readString();
        this.A0L = parcel.readString();
        this.A0N = parcel.readString();
        this.A03 = parcel.readInt();
        this.A07 = parcel.readInt();
        this.A02 = parcel.readInt();
        this.A0D = (Uri) C18O.A07(parcel, Uri.class);
        this.A0R = parcel.readInt() == 1;
        this.A00 = C51T.A07(parcel);
        this.A01 = parcel.readString();
    }

    public VideoDataSource A00() {
        List<VideoDataSource> list = this.A0O;
        VideoDataSource videoDataSource = null;
        if (list != null && !list.isEmpty()) {
            for (VideoDataSource videoDataSource2 : list) {
                if (videoDataSource2.A08 == C4DM.A03) {
                    Uri uri = videoDataSource2.A07;
                    if (C0CP.A03(uri)) {
                        String path = uri.getPath();
                        C06D.A02(path);
                        if (new File(path).exists()) {
                            return videoDataSource2;
                        }
                    }
                }
                if (videoDataSource == null) {
                    videoDataSource = videoDataSource2;
                }
            }
            if (videoDataSource == null) {
                return (VideoDataSource) C18N.A0p(list);
            }
        }
        return videoDataSource;
    }

    @Override // p000X.InterfaceC162317iX
    public boolean BWY() {
        if (this.A0G != AnonymousClass492.FACEBOOK_STORY_ATTACHMENT) {
            Iterator it = this.A0O.iterator();
            while (it.hasNext()) {
                Uri uri = ((VideoDataSource) it.next()).A07;
                if (C0CU.A05(uri) || (this.A0J != null && C0CP.A02(uri))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A0A);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A09);
        parcel.writeInt(this.A06);
        parcel.writeList(this.A0O);
        parcel.writeParcelable(this.A0F, i);
        parcel.writeParcelable(this.A0E, i);
        parcel.writeString(this.A0M);
        C18N.A1D(parcel, this.A0H);
        parcel.writeString(this.A0K);
        parcel.writeParcelable(this.A0I, i);
        parcel.writeInt(this.A0B);
        parcel.writeInt(this.A05);
        parcel.writeSerializable(this.A0G);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0N);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A02);
        parcel.writeParcelable(this.A0D, i);
        parcel.writeInt(this.A0R ? 1 : 0);
        C51T.A0G(parcel, this.A00);
        parcel.writeString(this.A01);
    }
}
