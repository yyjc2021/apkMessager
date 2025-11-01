package com.facebook.messaging.model.attachment;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC57752iI;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C51T;
import p000X.C54982cl;
import p000X.C61592qo;
import p000X.EnumC55002cn;

/* loaded from: classes2.dex */
public final class Attachment implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(26);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final EnumC55002cn A04;
    public final AudioData A05;
    public final EphemeralMediaData A06;
    public final ImageData A07;
    public final VideoData A08;
    public final ImmutableMap A09;
    public final Integer A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final byte[] A0T;

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Attachment(Parcel parcel) {
        EnumC55002cn enumC55002cn;
        this.A0K = parcel.readString();
        this.A0M = parcel.readString();
        this.A0H = parcel.readString();
        this.A0N = parcel.readString();
        this.A0I = parcel.readString();
        this.A00 = parcel.readInt();
        this.A07 = (ImageData) C18O.A07(parcel, ImageData.class);
        this.A08 = (VideoData) C18O.A07(parcel, VideoData.class);
        this.A05 = (AudioData) C18O.A07(parcel, AudioData.class);
        this.A0D = parcel.readString();
        this.A0E = parcel.readString();
        this.A0T = (byte[]) parcel.readValue(null);
        this.A0L = parcel.readString();
        this.A09 = ImmutableMap.copyOf((Map) parcel.readHashMap(Attachment.class.getClassLoader()));
        this.A02 = parcel.readLong();
        this.A06 = (EphemeralMediaData) C18O.A07(parcel, EphemeralMediaData.class);
        int i = parcel.readInt();
        if (i >= 0) {
            EnumC55002cn[] enumC55002cnArr = EnumC55002cn.A00;
            enumC55002cn = i < enumC55002cnArr.length ? enumC55002cnArr[i] : EnumC55002cn.NONE;
        }
        this.A04 = enumC55002cn;
        this.A01 = parcel.readLong();
        this.A0G = parcel.readString();
        this.A0O = parcel.readString();
        this.A03 = parcel.readLong();
        this.A0P = parcel.readString();
        this.A0S = AnonymousClass001.A1N(parcel.readInt());
        this.A0B = parcel.readString();
        this.A0F = parcel.readString();
        this.A0A = C51T.A07(parcel);
        this.A0J = parcel.readString();
        this.A0R = C18P.A1S(parcel);
        this.A0C = parcel.readString();
        this.A0Q = parcel.readInt() != 0;
    }

    public boolean A00() {
        ImmutableMap immutableMap = this.A09;
        if (immutableMap == null) {
            return false;
        }
        return ConstantsKt.CAMERA_ID_BACK.equals(immutableMap.get("is_preview"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Attachment attachment = (Attachment) obj;
            if (this.A00 == attachment.A00) {
                String str = this.A0K;
                String str2 = attachment.A0K;
                if (str == null ? str2 == null : str.equals(str2)) {
                    String str3 = this.A0M;
                    String str4 = attachment.A0M;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 == null) {
                    }
                    String str5 = this.A0H;
                    String str6 = attachment.A0H;
                    if (str5 != null) {
                        if (!str5.equals(str6)) {
                            return false;
                        }
                    } else if (str6 == null) {
                    }
                    String str7 = this.A0N;
                    String str8 = attachment.A0N;
                    if (str7 != null) {
                        if (!str7.equals(str8)) {
                            return false;
                        }
                    } else if (str8 == null) {
                    }
                    String str9 = this.A0I;
                    String str10 = attachment.A0I;
                    if (str9 != null) {
                        if (!str9.equals(str10)) {
                            return false;
                        }
                    } else if (str10 == null) {
                    }
                    ImageData imageData = this.A07;
                    ImageData imageData2 = attachment.A07;
                    if (imageData != null) {
                        if (!imageData.equals(imageData2)) {
                            return false;
                        }
                    } else if (imageData2 == null) {
                    }
                    VideoData videoData = this.A08;
                    VideoData videoData2 = attachment.A08;
                    if (videoData != null) {
                        if (!videoData.equals(videoData2)) {
                            return false;
                        }
                    } else if (videoData2 == null) {
                    }
                    AudioData audioData = this.A05;
                    AudioData audioData2 = attachment.A05;
                    if (audioData != null) {
                        if (!audioData.equals(audioData2)) {
                            return false;
                        }
                    } else if (audioData2 == null) {
                    }
                    String str11 = this.A0D;
                    String str12 = attachment.A0D;
                    if (str11 != null) {
                        if (!str11.equals(str12)) {
                            return false;
                        }
                    } else if (str12 == null) {
                    }
                    String str13 = this.A0E;
                    String str14 = attachment.A0E;
                    if (str13 != null) {
                        if (!str13.equals(str14)) {
                            return false;
                        }
                    } else if (str14 == null) {
                    }
                    if (Arrays.equals(this.A0T, attachment.A0T) && AbstractC57752iI.A00(this.A0J, attachment.A0J) && AbstractC57752iI.A00(this.A0A, attachment.A0A)) {
                        String str15 = this.A0L;
                        String str16 = attachment.A0L;
                        if (str15 == null ? str16 == null : str15.equals(str16)) {
                            if (Objects.equal(this.A06, attachment.A06) && Objects.equal(this.A04, attachment.A04) && this.A01 == attachment.A01 && Objects.equal(this.A0G, attachment.A0G) && Objects.equal(this.A0O, attachment.A0O) && this.A03 == attachment.A03 && Objects.equal(this.A0P, attachment.A0P) && this.A0S == attachment.A0S && this.A0B == attachment.A0B && this.A0R == attachment.A0R && Objects.equal(this.A0C, attachment.A0C) && this.A0Q == attachment.A0Q && Objects.equal(this.A0F, attachment.A0F)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.A0K;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.A0M;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.A0H;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.A0N;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.A0I;
        int iHashCode5 = (((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.A00) * 31;
        ImageData imageData = this.A07;
        int iHashCode6 = (iHashCode5 + (imageData != null ? imageData.hashCode() : 0)) * 31;
        VideoData videoData = this.A08;
        int iHashCode7 = (iHashCode6 + (videoData != null ? videoData.hashCode() : 0)) * 31;
        AudioData audioData = this.A05;
        int iHashCode8 = (iHashCode7 + (audioData != null ? audioData.hashCode() : 0)) * 31;
        String str6 = this.A0D;
        int iHashCode9 = (iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.A0E;
        int iHashCode10 = (((iHashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31) + Arrays.hashCode(this.A0T)) * 31;
        String str8 = this.A0L;
        int iHashCode11 = (iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        EphemeralMediaData ephemeralMediaData = this.A06;
        int iHashCode12 = (iHashCode11 + (ephemeralMediaData != null ? ephemeralMediaData.hashCode() : 0)) * 31;
        EnumC55002cn enumC55002cn = this.A04;
        int iHashCode13 = enumC55002cn != null ? enumC55002cn.hashCode() : 0;
        long j = this.A01;
        int i = (((iHashCode12 + iHashCode13) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str9 = this.A0G;
        int iHashCode14 = (i + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.A0O;
        int iHashCode15 = str10 != null ? str10.hashCode() : 0;
        long j2 = this.A03;
        int i2 = (((iHashCode14 + iHashCode15) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str11 = this.A0P;
        int iHashCode16 = (((i2 + (str11 != null ? str11.hashCode() : 0)) * 31) + (this.A0S ? 1 : 0)) * 31;
        String str12 = this.A0B;
        int iHashCode17 = (iHashCode16 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.A0F;
        int iHashCode18 = (iHashCode17 + (str13 != null ? str13.hashCode() : 0)) * 31;
        Integer num = this.A0A;
        int iHashCode19 = (iHashCode18 + (num != null ? num.hashCode() : 0)) * 31;
        String str14 = this.A0J;
        int iHashCode20 = (((iHashCode19 + (str14 != null ? str14.hashCode() : 0)) * 31) + (this.A0R ? 1 : 0)) * 31;
        String str15 = this.A0C;
        return ((iHashCode20 + (str15 != null ? str15.hashCode() : 0)) * 31) + (this.A0Q ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0I);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A08, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeValue(this.A0T);
        parcel.writeString(this.A0L);
        parcel.writeMap(this.A09);
        parcel.writeLong(this.A02);
        parcel.writeParcelable(this.A06, i);
        EnumC55002cn enumC55002cn = this.A04;
        parcel.writeInt(enumC55002cn != null ? enumC55002cn.value : 0);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0O);
        parcel.writeLong(this.A03);
        parcel.writeString(this.A0P);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0F);
        C51T.A0G(parcel, this.A0A);
        parcel.writeString(this.A0J);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A0Q ? 1 : 0);
    }

    public Attachment(C54982cl c54982cl) {
        this.A0K = c54982cl.A0S;
        this.A0M = c54982cl.A0T;
        this.A0H = c54982cl.A0G;
        this.A0N = c54982cl.A0K;
        this.A0I = c54982cl.A0H;
        this.A00 = c54982cl.A00;
        this.A07 = c54982cl.A07;
        this.A08 = c54982cl.A08;
        this.A05 = c54982cl.A05;
        this.A0D = c54982cl.A0C;
        this.A0E = c54982cl.A0D;
        this.A0T = c54982cl.A0R;
        this.A0L = c54982cl.A0J;
        Map map = c54982cl.A0N;
        this.A09 = ImmutableMap.copyOf(map == null ? new HashMap() : map);
        this.A02 = c54982cl.A02;
        this.A06 = c54982cl.A06;
        this.A04 = c54982cl.A04;
        this.A01 = c54982cl.A01;
        this.A0G = c54982cl.A0F;
        this.A0O = c54982cl.A0L;
        this.A03 = c54982cl.A03;
        this.A0P = c54982cl.A0M;
        this.A0S = c54982cl.A0Q;
        this.A0B = c54982cl.A0A;
        this.A0F = c54982cl.A0E;
        this.A0J = c54982cl.A0I;
        this.A0A = c54982cl.A09;
        this.A0R = c54982cl.A0P;
        this.A0C = c54982cl.A0B;
        this.A0Q = c54982cl.A0O;
    }
}
