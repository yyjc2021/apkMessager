package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.messengerextensions.model.MessengerExtensionProperties;
import com.facebook.messaging.games.model.InstantGameChannel;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC165597oP;
import p000X.AbstractC19000nL;
import p000X.AbstractC28071Cf;
import p000X.AbstractC29281Ij;
import p000X.AbstractC69023Ea;
import p000X.AbstractC69033Eb;
import p000X.AbstractC70523Lj;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0DB;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CP;
import p000X.C1CQ;
import p000X.C1CR;
import p000X.C1CS;
import p000X.C1CW;
import p000X.C2LD;
import p000X.C2LF;
import p000X.C2MA;
import p000X.C3EZ;
import p000X.C51T;
import p000X.C61592qo;
import p000X.EnumC27841Bf;
import p000X.EnumC30391EKz;
import p000X.EnumC50742Ll;
import p000X.EnumC680838k;
import p000X.EnumC681038m;
import p000X.FL3;

/* loaded from: classes2.dex */
public class User implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(73);
    public long A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final float A09;
    public final float A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final long A0L;
    public final long A0M;
    public final long A0N;
    public final long A0O;
    public final long A0P;
    public final long A0Q;
    public final long A0R;
    public final long A0S;
    public final long A0T;
    public final long A0U;
    public final TriState A0V;
    public final TriState A0W;
    public final C1CR A0X;
    public final MessengerExtensionProperties A0Y;
    public final InstantGameChannel A0Z;
    public final Name A0a;
    public final NeoUserStatusSetting A0b;
    public final EnumC681038m A0c;
    public final EnumC30391EKz A0d;
    public final C1CQ A0e;
    public final EnumC680838k A0f;
    public final C2LD A0g;
    public final EnumC27841Bf A0h;
    public final User A0i;
    public final User A0j;
    public final EnumC50742Ll A0k;
    public final UserIdentifier A0l;
    public final UserIdentifier A0m;
    public final UserKey A0n;
    public final UserLightWeightStatus A0o;
    public final WorkUserForeignEntityInfo A0p;
    public final WorkUserInfo A0q;
    public final Capabilities A0r;
    public final C1CS A0s;
    public final ImmutableList A0t;
    public final ImmutableList A0u;
    public final ImmutableList A0v;
    public final ImmutableList A0w;
    public final ImmutableList A0x;
    public final ImmutableList A0y;
    public final Integer A0z;
    public final Integer A10;
    public final Integer A11;
    public final Integer A12;
    public final Integer A13;
    public final String A14;
    public final String A15;
    public final String A16;
    public final String A17;
    public final String A18;
    public final String A19;
    public final String A1A;
    public final String A1B;
    public final String A1C;
    public final String A1D;
    public final String A1E;
    public final String A1F;
    public final String A1G;
    public final String A1H;
    public final String A1I;
    public final String A1J;
    public final String A1K;
    public final String A1L;
    public final String A1M;
    public final String A1N;
    public final String A1O;
    public final String A1P;
    public final String A1Q;
    public final String A1R;
    public final String A1S;
    public final String A1T;
    public final String A1U;
    public final String A1V;
    public final String A1W;
    public final String A1X;
    public final String A1Y;
    public final String A1Z;
    public final String A1a;
    public final String A1b;
    public final boolean A1c;
    public final boolean A1d;
    public final boolean A1e;
    public final boolean A1f;
    public final boolean A1g;
    public final boolean A1h;
    public final boolean A1i;
    public final boolean A1j;
    public final boolean A1k;
    public final boolean A1l;
    public final boolean A1m;
    public final boolean A1n;
    public final boolean A1o;
    public final boolean A1p;
    public final boolean A1q;
    public final boolean A1r;
    public final boolean A1s;
    public final boolean A1t;
    public final boolean A1u;
    public final boolean A1v;
    public final boolean A1w;
    public final boolean A1x;
    public final boolean A1y;
    public final boolean A1z;
    public final boolean A20;
    public final boolean A21;
    public final boolean A22;
    public final boolean A23;
    public final boolean A24;
    public final boolean A25;
    public final boolean A26;
    public final boolean A27;
    public final boolean A28;
    public final boolean A29;
    public final boolean A2A;
    public final boolean A2B;
    public final boolean A2C;
    public final boolean A2D;
    public final boolean A2E;
    public final boolean A2F;
    public final boolean A2G;
    public final boolean A2H;
    public final boolean A2I;
    public final boolean A2J;
    public final boolean A2K;
    public final Name A2L;
    public final ImmutableList A2M;
    public final ImmutableList A2N;
    public final String A2O;
    public final String A2P;
    public final boolean A2Q;
    public final boolean A2R;
    public volatile PicSquare A2S;
    public volatile ProfilePicUriWithFilePath A2T;
    public volatile String A2U;

    public User(Parcel parcel) {
        C1CQ c1cqValueOf;
        Integer numA00;
        C2LD c2ldValueOf;
        EnumC680838k enumC680838k;
        EnumC681038m enumC681038m;
        String string = parcel.readString();
        this.A17 = string;
        EnumC27841Bf enumC27841BfValueOf = EnumC27841Bf.valueOf(parcel.readString());
        this.A0h = enumC27841BfValueOf;
        this.A0n = new UserKey(enumC27841BfValueOf, string);
        this.A1Y = parcel.readString();
        this.A0U = parcel.readLong();
        this.A0u = ImmutableList.copyOf((Collection) C18O.A0p(parcel, UserEmailAddress.class));
        this.A0y = ImmutableList.copyOf((Collection) C18O.A0p(parcel, ManagingParent.class));
        this.A01 = ImmutableList.copyOf((Collection) C18O.A0p(parcel, UserPhoneNumber.class));
        this.A0a = (Name) C18O.A07(parcel, Name.class);
        this.A2L = (Name) C18O.A07(parcel, Name.class);
        this.A1S = parcel.readString();
        this.A0E = C1CW.A00(parcel.readString());
        this.A2P = parcel.readString();
        this.A1W = parcel.readString();
        this.A15 = parcel.readString();
        this.A2S = (PicSquare) C18O.A07(parcel, PicSquare.class);
        this.A2T = (ProfilePicUriWithFilePath) C18O.A07(parcel, ProfilePicUriWithFilePath.class);
        parcel.readString();
        this.A1V = parcel.readString();
        this.A0A = parcel.readFloat();
        this.A0V = TriState.valueOf(parcel.readString());
        this.A1f = AnonymousClass001.A1N(parcel.readInt());
        this.A1l = C18P.A1S(parcel);
        this.A1b = parcel.readString();
        this.A1Z = parcel.readString();
        this.A1U = parcel.readString();
        this.A1j = C18P.A1S(parcel);
        this.A0T = parcel.readLong();
        this.A0L = parcel.readLong();
        this.A1h = C18P.A1S(parcel);
        this.A1g = C18P.A1S(parcel);
        String string2 = parcel.readString();
        if (string2 == null) {
            c1cqValueOf = C1CQ.UNKNOWN;
        } else {
            try {
                c1cqValueOf = C1CQ.valueOf(string2);
            } catch (IllegalArgumentException e) {
                AbstractC19000nL.A04("User", "Failed to parse FriendshipStatus from db value", e);
                c1cqValueOf = C1CQ.UNKNOWN;
            }
        }
        this.A0e = c1cqValueOf;
        this.A1i = C18P.A1S(parcel);
        this.A1k = C18P.A1S(parcel);
        this.A0D = parcel.readInt();
        this.A0C = parcel.readInt();
        this.A0B = parcel.readInt();
        this.A14 = parcel.readString();
        this.A1X = parcel.readString();
        this.A1a = parcel.readString();
        this.A16 = parcel.readString();
        this.A0l = A00();
        long j = this.A0U;
        this.A0m = j > 0 ? new UserMsysPkIdentifier(j) : A00();
        this.A2E = C18P.A1S(parcel);
        this.A2I = C18P.A1S(parcel);
        this.A2D = C18P.A1S(parcel);
        this.A0W = TriState.fromDbValue(parcel.readInt());
        this.A1r = C18P.A1S(parcel);
        this.A1d = C18P.A1S(parcel);
        this.A1e = C18P.A1S(parcel);
        this.A1v = C18P.A1S(parcel);
        this.A28 = C18P.A1S(parcel);
        parcel.readInt();
        String string3 = parcel.readString();
        Integer num = null;
        if (string3 != null) {
            try {
                if (string3.equals("COMMERCE_PAGE_TYPE_AGENT")) {
                    num = C0RG.A00;
                } else if (string3.equals("COMMERCE_PAGE_TYPE_BANK")) {
                    num = C0RG.A01;
                } else if (string3.equals("COMMERCE_PAGE_TYPE_BUSINESS")) {
                    num = C0RG.A0C;
                } else if (string3.equals("COMMERCE_PAGE_TYPE_RIDE_SHARE")) {
                    num = C0RG.A0N;
                } else if (string3.equals("COMMERCE_PAGE_TYPE_UNKNOWN")) {
                    num = C0RG.A0Y;
                } else {
                    if (!string3.equals("COMMERCE_PAGE_TYPE_MESSENGER_EXTENSION")) {
                        throw AnonymousClass001.A0L(string3);
                    }
                    num = C0RG.A0j;
                }
            } catch (IllegalArgumentException e2) {
                AbstractC19000nL.A04("User", "Failed to parse CommercePageType from string", e2);
            }
        }
        this.A0z = num;
        this.A1m = C18P.A1S(parcel);
        ArrayList arrayListA0p = C18O.A0p(parcel, FL3.class);
        this.A0t = arrayListA0p == null ? null : ImmutableList.copyOf((Collection) arrayListA0p);
        this.A00 = parcel.readLong();
        this.A0R = parcel.readLong();
        parcel.readInt();
        this.A1c = C18P.A1S(parcel);
        this.A1z = C18P.A1S(parcel);
        this.A02 = parcel.readString();
        this.A2U = parcel.readString();
        this.A09 = parcel.readFloat();
        parcel.readArrayList(CallToAction.class.getClassLoader());
        this.A2B = C18P.A1S(parcel);
        this.A1n = C18P.A1S(parcel);
        this.A2A = C18P.A1S(parcel);
        this.A1o = C18P.A1S(parcel);
        try {
            numA00 = AbstractC28071Cf.A00(parcel.readString());
        } catch (IllegalArgumentException | NullPointerException e3) {
            AbstractC19000nL.A04("User", "Failed to parse MessengerUnifiedStoriesAudienceMode from string", e3);
            numA00 = null;
        }
        this.A11 = numA00;
        this.A2J = C18P.A1S(parcel);
        this.A1q = C18P.A1S(parcel);
        this.A1p = C18P.A1S(parcel);
        parcel.readInt();
        this.A0Y = (MessengerExtensionProperties) C18O.A07(parcel, MessengerExtensionProperties.class);
        this.A0j = (User) C18O.A07(parcel, User.class);
        this.A10 = AbstractC70523Lj.A01(parcel.readString());
        this.A13 = AbstractC69023Ea.A00(parcel.readString());
        this.A0i = (User) C18O.A07(parcel, User.class);
        this.A27 = C18P.A1S(parcel);
        parcel.readString();
        ArrayList arrayListA0p2 = C18O.A0p(parcel, CallToAction.class);
        this.A0x = arrayListA0p2 == null ? null : ImmutableList.copyOf((Collection) arrayListA0p2);
        this.A1C = parcel.readString();
        this.A0Z = (InstantGameChannel) C18O.A07(parcel, InstantGameChannel.class);
        this.A0G = parcel.readInt();
        this.A1L = parcel.readString();
        parcel.readString();
        this.A1s = C18P.A1S(parcel);
        ArrayList arrayListA0p3 = C18O.A0p(parcel, AlohaUser.class);
        this.A0v = arrayListA0p3 == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) arrayListA0p3);
        this.A2C = C18P.A1S(parcel);
        this.A29 = C18P.A1S(parcel);
        this.A0w = ImmutableList.copyOf((Collection) C18O.A0p(parcel, AlohaProxyUser.class));
        parcel.readInt();
        this.A1x = C18P.A1S(parcel);
        parcel.readArrayList(String.class.getClassLoader());
        this.A2G = C18P.A1S(parcel);
        this.A2Q = C18P.A1S(parcel);
        this.A2R = C18P.A1S(parcel);
        this.A0S = parcel.readLong();
        this.A1H = parcel.readString();
        this.A0q = (WorkUserInfo) C18O.A07(parcel, WorkUserInfo.class);
        this.A0p = (WorkUserForeignEntityInfo) C18O.A07(parcel, WorkUserForeignEntityInfo.class);
        this.A2O = parcel.readString();
        ArrayList arrayListA0p4 = C18O.A0p(parcel, String.class);
        this.A2M = arrayListA0p4 == null ? null : ImmutableList.copyOf((Collection) arrayListA0p4);
        ArrayList arrayListA0p5 = C18O.A0p(parcel, String.class);
        this.A2N = arrayListA0p5 != null ? ImmutableList.copyOf((Collection) arrayListA0p5) : null;
        this.A2H = C51T.A0L(parcel);
        this.A1F = parcel.readString();
        this.A18 = parcel.readString();
        this.A1N = parcel.readString();
        this.A12 = AbstractC69033Eb.A00(parcel.readString());
        this.A26 = C51T.A0L(parcel);
        this.A1A = parcel.readString();
        this.A1t = C51T.A0L(parcel);
        this.A1B = parcel.readString();
        this.A0I = parcel.readInt();
        String string4 = parcel.readString();
        this.A0X = string4 == null ? C1CR.A0D : C1CR.valueOf(string4);
        this.A1y = C51T.A0L(parcel);
        this.A1w = C51T.A0L(parcel);
        this.A0F = parcel.readInt();
        this.A20 = C51T.A0L(parcel);
        this.A0H = parcel.readInt();
        this.A0J = parcel.readInt();
        this.A0b = (NeoUserStatusSetting) C18O.A07(parcel, NeoUserStatusSetting.class);
        this.A1u = C18P.A1S(parcel);
        this.A1O = parcel.readString();
        this.A2F = C51T.A0L(parcel);
        this.A24 = C18P.A1S(parcel);
        this.A23 = C18P.A1S(parcel);
        this.A25 = C51T.A0L(parcel);
        this.A0s = C2LF.A00(C51T.A07(parcel));
        try {
            c2ldValueOf = C2LD.valueOf(parcel.readString());
        } catch (IllegalArgumentException | NullPointerException e4) {
            AbstractC19000nL.A04("User", "Failed to parse ReachabilityStatusType from string", e4);
            c2ldValueOf = null;
        }
        this.A0g = c2ldValueOf;
        this.A2K = C51T.A0L(parcel);
        this.A0Q = parcel.readLong();
        this.A0M = parcel.readLong();
        long j2 = parcel.readLong();
        this.A0N = j2;
        long j3 = parcel.readLong();
        this.A0O = j3;
        this.A0r = Capabilities.A01.A03(new long[]{j2, j3});
        this.A21 = C51T.A0L(parcel);
        this.A22 = C51T.A0L(parcel);
        this.A1M = parcel.readString();
        this.A1T = parcel.readString();
        this.A0o = (UserLightWeightStatus) C18O.A07(parcel, UserLightWeightStatus.class);
        this.A0P = parcel.readLong();
        this.A1D = parcel.readString();
        this.A0k = (EnumC50742Ll) C51T.A06(parcel, EnumC50742Ll.class);
        this.A1I = parcel.readString();
        this.A1J = parcel.readString();
        this.A19 = parcel.readString();
        this.A1G = parcel.readString();
        this.A08 = C51T.A0L(parcel);
        this.A04 = C51T.A0L(parcel);
        this.A1K = parcel.readString();
        this.A03 = C51T.A0L(parcel);
        this.A05 = C51T.A0L(parcel);
        this.A1R = parcel.readString();
        this.A0K = parcel.readInt();
        this.A1Q = parcel.readString();
        Integer numA07 = C51T.A07(parcel);
        if (numA07 != null) {
            EnumC680838k[] enumC680838kArrValues = EnumC680838k.values();
            int length = enumC680838kArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    enumC680838k = enumC680838kArrValues[i];
                    Integer num2 = enumC680838k.mValue;
                    if (num2 != null && num2.equals(numA07)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    enumC680838k = EnumC680838k.A02;
                    break;
                }
            }
        } else {
            enumC680838k = null;
        }
        this.A0f = enumC680838k;
        this.A0d = EnumC30391EKz.A00(C51T.A07(parcel));
        this.A1E = parcel.readString();
        this.A1P = parcel.readString();
        this.A07 = C51T.A0L(parcel);
        this.A06 = C51T.A0L(parcel);
        Integer numA072 = C51T.A07(parcel);
        if (numA072 != null) {
            EnumC681038m[] enumC681038mArrValues = EnumC681038m.values();
            int length2 = enumC681038mArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 < length2) {
                    enumC681038m = enumC681038mArrValues[i2];
                    Integer num3 = enumC681038m.mValue;
                    if (num3 != null && num3.equals(numA072)) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    enumC681038m = EnumC681038m.A02;
                    break;
                }
            }
        } else {
            enumC681038m = null;
        }
        this.A0c = enumC681038m;
    }

    private UserIdentifier A00() {
        UserPhoneNumber userPhoneNumberA03;
        EnumC27841Bf enumC27841Bf = this.A0h;
        if (enumC27841Bf == EnumC27841Bf.FACEBOOK) {
            return new UserFbidIdentifier(this.A17);
        }
        if (enumC27841Bf != EnumC27841Bf.WHATSAPP || (userPhoneNumberA03 = A03()) == null) {
            return null;
        }
        return new UserSmsIdentifier(userPhoneNumberA03.A03, userPhoneNumberA03.A04);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "FRIENDS";
            case 2:
                return "FOLLOWER";
            case 3:
                return "CONNECTION";
            default:
                return "UNSET";
        }
    }

    public C2MA A02() {
        return (A0D() || !this.A1v) ? this.A28 ? C2MA.BLOCKED_ON_MESSENGER : C2MA.NOT_BLOCKED : C2MA.FULLY_BLOCKED;
    }

    public UserPhoneNumber A03() {
        if (this.A01.isEmpty()) {
            return null;
        }
        return (UserPhoneNumber) C18N.A0p(this.A01);
    }

    public PicSquare A04() {
        if (this.A2S == null) {
            synchronized (this) {
                if (this.A2S == null) {
                    PicSquare picSquare = null;
                    if (!AbstractC29281Ij.A0A(this.A2U)) {
                        try {
                            JSONArray jSONArray = new JSONArray(this.A2U);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                builder.add((Object) new PicSquareUrlWithSize(jSONObjectOptJSONObject.optInt("profile_pic_size"), jSONObjectOptJSONObject.optString(AbstractC93724aA.A00(47))));
                            }
                            picSquare = new PicSquare(builder.build());
                        } catch (JSONException e) {
                            AbstractC19000nL.A04("User", "Failed to deserialize profile pic square JSON", e);
                        }
                    }
                    this.A2S = picSquare;
                }
            }
        }
        return this.A2S;
    }

    public ImmutableList A05() {
        ImmutableList immutableList = this.A01;
        if ((immutableList == null || immutableList.isEmpty()) && !AbstractC29281Ij.A0A(this.A02)) {
            try {
                JSONArray jSONArray = new JSONArray(this.A02);
                ImmutableList.Builder builder = ImmutableList.builder();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject.optString("phone_full_number");
                    builder.add((Object) new UserPhoneNumber(jSONObjectOptJSONObject.has("phone_is_verified") ? TriState.valueOf(jSONObjectOptJSONObject.optBoolean("phone_is_verified")) : TriState.UNSET, jSONObjectOptJSONObject.optString("phone_display_number"), strOptString, strOptString, jSONObjectOptJSONObject.optInt("phone_android_type")));
                }
                ImmutableList immutableListBuild = builder.build();
                if (immutableListBuild != null) {
                    this.A01 = immutableListBuild;
                }
            } catch (JSONException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 != null) {
            return immutableList2;
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        this.A01 = immutableListM410of;
        return immutableListM410of;
    }

    public String A06() {
        String str = this.A2P;
        if (str != null) {
            return str;
        }
        if (this.A2S != null) {
            return this.A2S.mPicSquareUrlsWithSizes.get(0).url;
        }
        return null;
    }

    public String A07() {
        ImmutableList immutableList = this.A0u;
        if (immutableList.isEmpty()) {
            return null;
        }
        return ((UserEmailAddress) C18N.A0p(immutableList)).A01;
    }

    public boolean A08() {
        return this.A2Q || this.A0r.A00(76);
    }

    public boolean A09() {
        return this.A2R || this.A0r.A00(83);
    }

    public boolean A0A() {
        return this.A10 == C0RG.A01;
    }

    public boolean A0B() {
        return this.A08 || "AiBot".equals(this.A1Z);
    }

    public boolean A0C() {
        return Objects.equal("InstagramMessagingUser", this.A1Z) || this.A0X == C1CR.A05;
    }

    public boolean A0D() {
        return "page".equals(this.A1Z) || this.A0X == C1CR.A08;
    }

    public boolean A0E() {
        return C0DB.A00(this.A0y) || Objects.equal("NeoApprovedUser", this.A1Z) || this.A0X == C1CR.A09;
    }

    public boolean A0F() {
        C1CR c1cr;
        return "user".equals(this.A1Z) || (c1cr = this.A0X) == C1CR.A03 || c1cr == C1CR.A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A0a);
        sbA0k.append(" ");
        sbA0k.append(this.A17);
        sbA0k.append(" [");
        sbA0k.append(this.A0h.name());
        sbA0k.append("] ");
        ImmutableList immutableList = this.A0u;
        if (!immutableList.isEmpty()) {
            sbA0k.append(((UserEmailAddress) immutableList.get(0)).A01);
            sbA0k.append(" ");
        }
        ImmutableList immutableList2 = this.A0y;
        if (!immutableList2.isEmpty()) {
            sbA0k.append(((ManagingParent) immutableList2.get(0)).mId);
            sbA0k.append(" ");
        }
        if (!this.A01.isEmpty()) {
            sbA0k.append(((UserPhoneNumber) this.A01.get(0)).A04);
            sbA0k.append(" ");
        }
        sbA0k.append("restrictionType-");
        sbA0k.append(this.A0s);
        return AnonymousClass001.A0e(" ", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String strA00;
        parcel.writeString(this.A17);
        C18N.A1D(parcel, this.A0h);
        parcel.writeString(this.A1Y);
        parcel.writeLong(this.A0U);
        parcel.writeList(this.A0u);
        parcel.writeList(this.A0y);
        parcel.writeList(this.A01);
        parcel.writeParcelable(this.A0a, i);
        parcel.writeParcelable(this.A2L, i);
        parcel.writeString(this.A1S);
        parcel.writeString(C1CW.A01(this.A0E));
        parcel.writeString(this.A2P);
        parcel.writeString(this.A1W);
        parcel.writeString(this.A15);
        parcel.writeParcelable(this.A2S, i);
        parcel.writeParcelable(this.A2T, i);
        parcel.writeString("tmp_value");
        parcel.writeString(this.A1V);
        parcel.writeFloat(this.A0A);
        C18N.A1D(parcel, this.A0V);
        parcel.writeInt(this.A1f ? 1 : 0);
        parcel.writeInt(this.A1l ? 1 : 0);
        parcel.writeString(this.A1b);
        parcel.writeString(this.A1Z);
        parcel.writeString(this.A1U);
        parcel.writeInt(this.A1j ? 1 : 0);
        parcel.writeLong(this.A0T);
        parcel.writeLong(this.A0L);
        parcel.writeInt(this.A1h ? 1 : 0);
        parcel.writeInt(this.A1g ? 1 : 0);
        C18N.A1D(parcel, this.A0e);
        parcel.writeInt(this.A1i ? 1 : 0);
        parcel.writeInt(this.A1k ? 1 : 0);
        parcel.writeInt(this.A0D);
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A0B);
        parcel.writeString(this.A14);
        parcel.writeString(this.A1X);
        parcel.writeString(this.A1a);
        parcel.writeString(this.A16);
        parcel.writeInt(this.A2E ? 1 : 0);
        parcel.writeInt(this.A2I ? 1 : 0);
        parcel.writeInt(this.A2D ? 1 : 0);
        parcel.writeInt(this.A0W.getDbValue());
        parcel.writeInt(this.A1r ? 1 : 0);
        parcel.writeInt(this.A1d ? 1 : 0);
        parcel.writeInt(this.A1e ? 1 : 0);
        parcel.writeInt(this.A1v ? 1 : 0);
        parcel.writeInt(this.A28 ? 1 : 0);
        parcel.writeInt(0);
        Integer num = this.A0z;
        parcel.writeString(num == null ? null : C3EZ.A00(num));
        parcel.writeInt(this.A1m ? 1 : 0);
        parcel.writeList(this.A0t);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A0R);
        parcel.writeInt(0);
        parcel.writeInt(this.A1c ? 1 : 0);
        parcel.writeInt(this.A1z ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A2U);
        parcel.writeFloat(this.A09);
        parcel.writeList(ImmutableList.m410of());
        parcel.writeInt(this.A2B ? 1 : 0);
        parcel.writeInt(this.A1n ? 1 : 0);
        parcel.writeInt(this.A2A ? 1 : 0);
        parcel.writeInt(this.A1o ? 1 : 0);
        Integer num2 = this.A11;
        parcel.writeString(num2 == null ? null : AbstractC28071Cf.A01(num2));
        parcel.writeInt(this.A2J ? 1 : 0);
        parcel.writeInt(this.A1q ? 1 : 0);
        parcel.writeInt(this.A1p ? 1 : 0);
        parcel.writeInt(0);
        parcel.writeParcelable(this.A0Y, i);
        parcel.writeParcelable(this.A0j, i);
        parcel.writeString(AbstractC70523Lj.A02(this.A10));
        switch (this.A13.intValue()) {
            case 1:
                strA00 = "FOLLOWING";
                break;
            case 2:
                strA00 = AbstractC165597oP.A00(66);
                break;
            default:
                strA00 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
        }
        parcel.writeString(strA00);
        parcel.writeParcelable(this.A0i, i);
        parcel.writeInt(this.A27 ? 1 : 0);
        parcel.writeString("tmp_value");
        parcel.writeList(this.A0x);
        parcel.writeString(this.A1C);
        parcel.writeParcelable(this.A0Z, i);
        parcel.writeInt(this.A0G);
        parcel.writeString(this.A1L);
        parcel.writeString("tmp_value");
        parcel.writeInt(this.A1s ? 1 : 0);
        parcel.writeList(this.A0v);
        parcel.writeInt(this.A2C ? 1 : 0);
        parcel.writeInt(this.A29 ? 1 : 0);
        parcel.writeList(this.A0w);
        parcel.writeInt(0);
        parcel.writeInt(this.A1x ? 1 : 0);
        parcel.writeList(ImmutableList.m410of());
        parcel.writeInt(this.A2G ? 1 : 0);
        parcel.writeInt(this.A2Q ? 1 : 0);
        parcel.writeInt(this.A2R ? 1 : 0);
        parcel.writeLong(this.A0S);
        parcel.writeString(this.A1H);
        parcel.writeParcelable(this.A0q, i);
        parcel.writeParcelable(this.A0p, i);
        parcel.writeString(this.A2O);
        parcel.writeList(this.A2M);
        parcel.writeList(this.A2N);
        parcel.writeInt(this.A2H ? 1 : 0);
        parcel.writeString(this.A1F);
        parcel.writeString(this.A18);
        parcel.writeString(this.A1N);
        Integer num3 = this.A12;
        parcel.writeString(num3 != null ? A01(num3) : A01(C0RG.A00));
        parcel.writeInt(this.A26 ? 1 : 0);
        parcel.writeString(this.A1A);
        parcel.writeInt(this.A1t ? 1 : 0);
        parcel.writeString(this.A1B);
        parcel.writeInt(this.A0I);
        C18N.A1D(parcel, this.A0X);
        parcel.writeInt(this.A1y ? 1 : 0);
        parcel.writeInt(this.A1w ? 1 : 0);
        parcel.writeInt(this.A0F);
        parcel.writeInt(this.A20 ? 1 : 0);
        parcel.writeInt(this.A0H);
        parcel.writeInt(this.A0J);
        parcel.writeParcelable(this.A0b, i);
        parcel.writeInt(this.A1u ? 1 : 0);
        parcel.writeString(this.A1O);
        parcel.writeInt(this.A2F ? 1 : 0);
        parcel.writeInt(this.A24 ? 1 : 0);
        parcel.writeInt(this.A23 ? 1 : 0);
        parcel.writeInt(this.A25 ? 1 : 0);
        C51T.A0G(parcel, this.A0s.dbValue);
        C2LD c2ld = this.A0g;
        parcel.writeString(c2ld != null ? c2ld.name() : null);
        parcel.writeInt(this.A2K ? 1 : 0);
        parcel.writeLong(this.A0Q);
        parcel.writeLong(this.A0M);
        parcel.writeLong(this.A0N);
        parcel.writeLong(this.A0O);
        parcel.writeInt(this.A21 ? 1 : 0);
        parcel.writeInt(this.A22 ? 1 : 0);
        parcel.writeString(this.A1M);
        parcel.writeString(this.A1T);
        parcel.writeParcelable(this.A0o, i);
        parcel.writeLong(this.A0P);
        parcel.writeString(this.A1D);
        C51T.A0F(parcel, this.A0k);
        parcel.writeString(this.A1I);
        parcel.writeString(this.A1J);
        parcel.writeString(this.A19);
        parcel.writeString(this.A1G);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A1K);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        String str = this.A1R;
        parcel.writeString(str);
        parcel.writeInt(str == null ? 0 : this.A0K);
        parcel.writeString(this.A1Q);
        EnumC680838k enumC680838k = this.A0f;
        parcel.writeInt(enumC680838k == null ? 0 : enumC680838k.mValue.intValue());
        EnumC30391EKz enumC30391EKz = this.A0d;
        parcel.writeInt(enumC30391EKz == null ? 0 : enumC30391EKz.mValue.intValue());
        parcel.writeString(this.A1E);
        parcel.writeString(this.A1P);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        EnumC681038m enumC681038m = this.A0c;
        parcel.writeInt(enumC681038m != null ? enumC681038m.mValue.intValue() : 0);
    }

    public User(C1CP c1cp) {
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListCopyOf2;
        UserIdentifier userIdentifierA00;
        String str = c1cp.A0x;
        if (str != null) {
            this.A17 = str;
            EnumC27841Bf enumC27841Bf = c1cp.A0a;
            if (enumC27841Bf != null) {
                this.A0h = enumC27841Bf;
                this.A0n = new UserKey(enumC27841Bf, str);
                this.A1Y = c1cp.A1V;
                this.A0U = c1cp.A0M;
                List list = c1cp.A1Y;
                if (list == null) {
                    immutableListCopyOf = ImmutableList.m410of();
                } else {
                    immutableListCopyOf = ImmutableList.copyOf((Collection) list);
                }
                this.A0u = immutableListCopyOf;
                ImmutableList immutableList = c1cp.A0o;
                this.A0y = immutableList == null ? ImmutableList.m410of() : immutableList;
                List list2 = c1cp.A1Z;
                if (list2 == null) {
                    immutableListCopyOf2 = ImmutableList.m410of();
                } else {
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) list2);
                }
                this.A01 = immutableListCopyOf2;
                ImmutableList immutableList2 = c1cp.A0l;
                this.A0v = immutableList2 == null ? ImmutableList.m410of() : immutableList2;
                ImmutableList immutableList3 = c1cp.A0m;
                this.A0w = immutableList3 == null ? ImmutableList.m410of() : immutableList3;
                Name name = c1cp.A0S;
                this.A0a = name == null ? new Name(c1cp.A0w, c1cp.A0y, c1cp.A0v) : name;
                this.A2L = c1cp.A0T;
                this.A1S = c1cp.A1O;
                this.A0E = c1cp.A02;
                this.A2P = c1cp.A1U;
                this.A1W = c1cp.A1T;
                this.A15 = c1cp.A0u;
                this.A2S = c1cp.A0h;
                this.A2T = c1cp.A0i;
                this.A1V = c1cp.A1R;
                this.A0A = c1cp.A01;
                this.A0V = c1cp.A0N;
                this.A1f = c1cp.A1c;
                this.A1l = c1cp.A1e;
                this.A1b = c1cp.A1X;
                this.A1Z = c1cp.A1W;
                this.A1U = c1cp.A1Q;
                this.A1j = c1cp.A1d;
                this.A1d = c1cp.A1a;
                this.A1e = c1cp.A1b;
                this.A0z = c1cp.A0p;
                this.A0t = c1cp.A0k;
                this.A0T = c1cp.A0J;
                this.A0L = c1cp.A0C;
                this.A1h = c1cp.A1z;
                this.A1g = c1cp.A1y;
                this.A0e = c1cp.A0X;
                this.A1i = c1cp.A2C;
                this.A1k = c1cp.A2L;
                this.A0l = A00();
                long j = this.A0U;
                if (j > 0) {
                    userIdentifierA00 = new UserMsysPkIdentifier(j);
                } else {
                    userIdentifierA00 = A00();
                }
                this.A0m = userIdentifierA00;
                this.A0D = c1cp.A06;
                this.A0C = c1cp.A05;
                this.A0B = c1cp.A04;
                this.A14 = c1cp.A13;
                this.A1a = c1cp.A1K;
                this.A1X = c1cp.A1I;
                this.A16 = c1cp.A17;
                this.A2E = c1cp.A2H;
                this.A2I = c1cp.A2O;
                this.A2D = c1cp.A2G;
                this.A0W = c1cp.A0O;
                this.A1r = c1cp.A1l;
                this.A1v = c1cp.A1q;
                this.A28 = c1cp.A2A;
                this.A0Q = c1cp.A0I;
                this.A0M = c1cp.A0D;
                this.A1m = c1cp.A1f;
                this.A00 = c1cp.A0H;
                this.A0R = c1cp.A0K;
                this.A1c = c1cp.A1r;
                this.A1z = c1cp.A1v;
                this.A02 = c1cp.A1S;
                this.A2U = c1cp.A1J;
                this.A09 = c1cp.A00;
                this.A2B = c1cp.A2E;
                this.A1n = c1cp.A1g;
                this.A2A = c1cp.A2D;
                this.A1o = c1cp.A1h;
                this.A11 = c1cp.A0r;
                this.A2J = c1cp.A2P;
                this.A1q = c1cp.A1k;
                this.A1p = c1cp.A1j;
                this.A0Y = c1cp.A0Q;
                this.A0j = c1cp.A0c;
                this.A10 = c1cp.A0q;
                this.A13 = c1cp.A0t;
                this.A0i = c1cp.A0b;
                this.A27 = c1cp.A29;
                this.A0x = c1cp.A0n;
                this.A1C = c1cp.A14;
                this.A0Z = c1cp.A0R;
                this.A0G = c1cp.A07;
                this.A1L = c1cp.A1E;
                this.A1s = c1cp.A1n;
                this.A2C = c1cp.A2F;
                this.A29 = c1cp.A2B;
                this.A1x = c1cp.A1t;
                this.A2G = c1cp.A2M;
                this.A2Q = c1cp.A1i;
                this.A2R = c1cp.A1w;
                this.A0S = c1cp.A0L;
                this.A1H = c1cp.A1A;
                this.A0q = c1cp.A0g;
                this.A0p = c1cp.A0f;
                this.A24 = c1cp.A25;
                this.A23 = c1cp.A24;
                this.A2O = "NA";
                this.A2M = ImmutableList.m410of();
                this.A2N = ImmutableList.m410of();
                this.A2H = c1cp.A2N;
                this.A1F = c1cp.A18;
                this.A18 = c1cp.A0z;
                this.A1N = c1cp.A1G;
                Integer num = c1cp.A0s;
                this.A12 = num == null ? C0RG.A00 : num;
                this.A26 = c1cp.A28;
                this.A1A = c1cp.A11;
                this.A1t = c1cp.A1o;
                this.A1B = c1cp.A12;
                this.A0I = c1cp.A09;
                this.A0X = c1cp.A0P;
                this.A1y = c1cp.A1u;
                this.A1w = c1cp.A1s;
                this.A0F = c1cp.A03;
                this.A20 = c1cp.A1x;
                this.A0H = c1cp.A08;
                this.A0J = c1cp.A0A;
                this.A0b = c1cp.A0U;
                this.A0o = c1cp.A0e;
                this.A1u = c1cp.A1p;
                this.A1O = c1cp.A1H;
                this.A2F = c1cp.A2J;
                this.A25 = c1cp.A26;
                this.A0s = c1cp.A0j;
                this.A0g = c1cp.A0Z;
                this.A2K = c1cp.A2Q;
                long j2 = c1cp.A0E;
                this.A0N = j2;
                long j3 = c1cp.A0F;
                this.A0O = j3;
                this.A0r = Capabilities.A01.A03(new long[]{j2, j3});
                this.A21 = c1cp.A22;
                this.A22 = c1cp.A23;
                this.A1M = c1cp.A1F;
                this.A1T = c1cp.A1P;
                this.A0P = c1cp.A0G;
                this.A1D = c1cp.A15;
                this.A0k = c1cp.A0d;
                this.A1I = c1cp.A1B;
                this.A1J = c1cp.A1C;
                this.A19 = c1cp.A10;
                this.A1G = c1cp.A19;
                this.A08 = c1cp.A20;
                this.A04 = c1cp.A21;
                this.A1K = c1cp.A1D;
                this.A03 = c1cp.A1m;
                this.A05 = c1cp.A27;
                this.A1R = c1cp.A1N;
                this.A0K = c1cp.A0B;
                this.A1Q = c1cp.A1M;
                this.A0f = c1cp.A0Y;
                this.A0d = c1cp.A0W;
                this.A1E = c1cp.A16;
                this.A1P = c1cp.A1L;
                this.A07 = c1cp.A2K;
                this.A06 = c1cp.A2I;
                this.A0c = c1cp.A0V;
                return;
            }
            Preconditions.checkNotNull(enumC27841Bf, "type must not be null");
        } else {
            Preconditions.checkNotNull(str, "id must not be null");
        }
        throw C0RU.createAndThrow();
    }
}
