package com.facebook.video.engine.api;

import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.video.heroplayer.ipc.VideoProtocolProps;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C18170lm;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C45V;
import p000X.C4DM;
import p000X.C4M6;
import p000X.C6G2;
import p000X.EnumC90224Ix;
import p000X.InterfaceC162907ja;

/* loaded from: classes3.dex */
public final class VideoDataSource implements Parcelable, InterfaceC162907ja {
    public static final RectF A0D = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public static final ImmutableList A0E = ImmutableList.m412of((Object) "_nc_rl", (Object) "oh");
    public static final Parcelable.Creator CREATOR = new C4M6(23);
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public final RectF A04;
    public final Uri A05;
    public final Uri A06;
    public final Uri A07;
    public final C4DM A08;
    public final EnumC90224Ix A09;
    public final VideoProtocolProps A0A;
    public final String A0B;
    public final String A0C;

    public VideoDataSource(RectF rectF, Uri uri, Uri uri2, C4DM c4dm, EnumC90224Ix enumC90224Ix, String str) {
        this.A02 = "SD";
        this.A07 = uri2;
        this.A06 = uri;
        this.A05 = null;
        this.A0C = null;
        this.A0B = str;
        this.A08 = c4dm;
        this.A04 = rectF;
        this.A09 = enumC90224Ix;
        this.A0A = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoDataSource(Parcel parcel) {
        this.A02 = "SD";
        this.A07 = (Uri) parcel.readParcelable(null);
        this.A06 = (Uri) parcel.readParcelable(null);
        this.A05 = (Uri) parcel.readParcelable(null);
        this.A0B = parcel.readString();
        String string = parcel.readString();
        this.A08 = C4DM.valueOf(string == null ? C4DM.A06.value : string);
        this.A04 = (RectF) C18O.A07(parcel, RectF.class);
        this.A09 = (EnumC90224Ix) EnumC90224Ix.A00.get(parcel.readInt());
        this.A0A = parcel.readByte() != 1 ? (VideoProtocolProps) VideoProtocolProps.CREATOR.createFromParcel(parcel) : null;
        this.A0C = parcel.readString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:77|(11:122|85|118|87|89|(0)|114|93|95|(4:98|(6:116|100|120|102|104|(3:125|106|129)(1:128))(1:127)|126|96)|124)|92|114|93|95|(1:96)|124) */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0114, code lost:
    
        r0 = p000X.C18170lm.A00;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0048 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(VideoDataSource videoDataSource, Object obj, Set set, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean zEquals;
        boolean z5;
        boolean z6;
        Uri uri;
        boolean zEquals2;
        boolean z7;
        boolean zAreEqual;
        boolean z8;
        Iterator<String> it;
        String queryParameter;
        String queryParameter2;
        Set<String> queryParameterNames;
        Set<String> queryParameterNames2;
        if (obj != videoDataSource) {
            if (obj instanceof VideoDataSource) {
                if (z2) {
                    z4 = false;
                    if (C24750yX.areEqual(videoDataSource.A0B, ((VideoDataSource) obj).A0B)) {
                    }
                    if (!z4 && set != null) {
                        set.add("ABR Manifest");
                    }
                    Uri uri2 = videoDataSource.A07;
                    VideoDataSource videoDataSource2 = (VideoDataSource) obj;
                    Uri uri3 = videoDataSource2.A07;
                    if (!z3) {
                        zEquals = true;
                        if (uri2 == null) {
                            if (uri3 != null) {
                                zEquals = false;
                            }
                            if (zEquals) {
                                if (set != null) {
                                    set.add("Video Source");
                                }
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (z) {
                                Uri uri4 = videoDataSource.A06;
                                Uri uri5 = videoDataSource2.A06;
                                z6 = uri4 != null ? !(uri5 == null || !uri4.equals(uri5)) : uri5 == null;
                                if (!z6 && set != null) {
                                    set.add("HD Video Source");
                                }
                                uri = videoDataSource.A05;
                                Uri uri6 = videoDataSource2.A05;
                                if (uri == null) {
                                    zEquals2 = true;
                                    if (uri6 != null) {
                                        zEquals2 = false;
                                    }
                                    if (!zEquals2 && set != null) {
                                        set.add("Captions");
                                    }
                                    z7 = videoDataSource.A08 == videoDataSource2.A08;
                                    if (!z7 && set != null) {
                                        set.add("Stream Source");
                                    }
                                    zAreEqual = C24750yX.areEqual(videoDataSource.A04, videoDataSource2.A04);
                                    if (!zAreEqual && set != null) {
                                        set.add("CropRect");
                                    }
                                    z8 = videoDataSource.A09 == videoDataSource2.A09;
                                    if (!z8 && set != null) {
                                        set.add("VideoMirror");
                                    }
                                    if (z5 || !z6 || !zEquals2 || !z4 || !z7 || !zAreEqual || !z8) {
                                    }
                                } else {
                                    if (uri6 != null) {
                                        zEquals2 = uri.equals(uri6);
                                    }
                                    if (!zEquals2) {
                                        set.add("Captions");
                                    }
                                    if (videoDataSource.A08 == videoDataSource2.A08) {
                                    }
                                    if (!z7) {
                                        set.add("Stream Source");
                                    }
                                    zAreEqual = C24750yX.areEqual(videoDataSource.A04, videoDataSource2.A04);
                                    if (!zAreEqual) {
                                        set.add("CropRect");
                                    }
                                    if (videoDataSource.A09 == videoDataSource2.A09) {
                                    }
                                    if (!z8) {
                                        set.add("VideoMirror");
                                    }
                                    if (z5) {
                                    }
                                }
                            }
                            if (!z6) {
                                set.add("HD Video Source");
                            }
                            uri = videoDataSource.A05;
                            Uri uri62 = videoDataSource2.A05;
                            if (uri == null) {
                            }
                        } else {
                            if (uri3 != null) {
                                if (C24750yX.areEqual(uri2.getScheme(), uri3.getScheme()) && C24750yX.areEqual(uri2.getAuthority(), uri3.getAuthority()) && C24750yX.areEqual(uri2.getPath(), uri3.getPath()) && C24750yX.areEqual(uri2.getFragment(), uri3.getFragment())) {
                                    try {
                                        queryParameterNames = uri2.getQueryParameterNames();
                                        C24750yX.A0F(queryParameterNames);
                                    } catch (UnsupportedOperationException unused) {
                                        queryParameterNames = C18170lm.A00;
                                    }
                                    try {
                                        queryParameterNames2 = uri3.getQueryParameterNames();
                                        C24750yX.A0F(queryParameterNames2);
                                    } catch (UnsupportedOperationException unused2) {
                                        queryParameterNames2 = C18170lm.A00;
                                    }
                                    if (!C24750yX.areEqual(queryParameterNames, queryParameterNames2)) {
                                    }
                                    Set<String> queryParameterNames3 = uri2.getQueryParameterNames();
                                    C24750yX.A0F(queryParameterNames3);
                                    it = queryParameterNames3.iterator();
                                    while (it.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it);
                                        if (!A0E.contains(strA0h)) {
                                            try {
                                                queryParameter = uri2.getQueryParameter(strA0h);
                                            } catch (UnsupportedOperationException unused3) {
                                                queryParameter = null;
                                            }
                                            try {
                                                queryParameter2 = uri3.getQueryParameter(strA0h);
                                            } catch (UnsupportedOperationException unused4) {
                                                queryParameter2 = null;
                                            }
                                            if (!C24750yX.areEqual(queryParameter, queryParameter2)) {
                                                zEquals = false;
                                            }
                                        }
                                    }
                                }
                                zEquals = false;
                                Set<String> queryParameterNames32 = uri2.getQueryParameterNames();
                                C24750yX.A0F(queryParameterNames32);
                                it = queryParameterNames32.iterator();
                                while (it.hasNext()) {
                                }
                            }
                            if (zEquals) {
                            }
                            if (z) {
                            }
                            if (!z6) {
                            }
                            uri = videoDataSource.A05;
                            Uri uri622 = videoDataSource2.A05;
                            if (uri == null) {
                            }
                        }
                    } else if (uri2 == null) {
                        zEquals = true;
                        if (uri3 != null) {
                        }
                        if (zEquals) {
                        }
                        if (z) {
                        }
                        if (!z6) {
                        }
                        uri = videoDataSource.A05;
                        Uri uri6222 = videoDataSource2.A05;
                        if (uri == null) {
                        }
                    } else {
                        if (uri3 != null) {
                            zEquals = uri2.equals(uri3);
                        }
                        if (zEquals) {
                        }
                        if (z) {
                        }
                        if (!z6) {
                        }
                        uri = videoDataSource.A05;
                        Uri uri62222 = videoDataSource2.A05;
                        if (uri == null) {
                        }
                    }
                }
                z4 = true;
                if (!z4) {
                    set.add("ABR Manifest");
                }
                Uri uri22 = videoDataSource.A07;
                VideoDataSource videoDataSource22 = (VideoDataSource) obj;
                Uri uri32 = videoDataSource22.A07;
                if (!z3) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        Uri uri = this.A07;
        if (uri != null) {
            c6g2.A05("VideoDataSource", "videoUri", uri.toString());
        }
        Uri uri2 = this.A06;
        if (uri2 != null) {
            c6g2.A05("VideoDataSource", "videoHdUri", uri2.toString());
        }
        Uri uri3 = this.A05;
        if (uri3 != null) {
            c6g2.A05("VideoDataSource", "captionsUri", uri3.toString());
        }
        String str = this.A0B;
        if (str != null) {
            c6g2.A05("VideoDataSource", "abrManifestContent", str);
        }
        C4DM c4dm = this.A08;
        if (c4dm != null) {
            c6g2.A05("VideoDataSource", "streamSourceType", c4dm.toString());
        }
        RectF rectF = this.A04;
        if (rectF != null) {
            c6g2.A05("VideoDataSource", "cropRectangle", rectF.toString());
        }
        EnumC90224Ix enumC90224Ix = this.A09;
        if (enumC90224Ix != null) {
            c6g2.A05("VideoDataSource", "videoMirroringMode", enumC90224Ix.toString());
        }
        VideoProtocolProps videoProtocolProps = this.A0A;
        if (videoProtocolProps != null) {
            c6g2.A05("VideoDataSource", "videoProtocolProps", videoProtocolProps.toString());
        }
        String str2 = this.A0C;
        if (str2 != null) {
            c6g2.A05("VideoDataSource", "impSpec", str2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return A00(this, obj, null, true, true, false);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A07, this.A06, this.A05, this.A0B, this.A08, this.A04, this.A09, this.A0A, this.A0C});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A07);
        sbA0k.append(" (");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeString(this.A0B);
        C4DM c4dm = this.A08;
        C24750yX.A0F(c4dm);
        C18N.A1D(parcel, c4dm);
        parcel.writeParcelable(this.A04, i);
        EnumC90224Ix enumC90224Ix = this.A09;
        C24750yX.A0F(enumC90224Ix);
        parcel.writeInt(enumC90224Ix.ordinal());
        VideoProtocolProps videoProtocolProps = this.A0A;
        if (videoProtocolProps == null) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
            videoProtocolProps.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0C);
    }

    public VideoDataSource(C45V c45v) {
        this.A02 = "SD";
        this.A07 = c45v.A03;
        this.A06 = c45v.A02;
        this.A05 = c45v.A01;
        this.A0C = c45v.A08;
        this.A0B = c45v.A07;
        this.A08 = c45v.A04;
        this.A04 = c45v.A00;
        this.A09 = c45v.A05;
        this.A0A = c45v.A06;
    }
}
