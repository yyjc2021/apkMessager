package com.facebook.auth.viewercontext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1B5;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ViewerContext implements Parcelable {
    public static final ViewerContext A01;
    public static final ThreadLocal A02 = new ThreadLocal() { // from class: X.1AP
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return Boolean.FALSE;
        }
    };
    public static final Parcelable.Creator CREATOR;
    public final String A00;
    public final String mAuthToken;
    public final boolean mIsContextualProfileContext;
    public final boolean mIsGroupsAnonymousVoice;
    public final boolean mIsPPlusContinuityModeContext;
    public final boolean mIsPageContext;
    public final boolean mIsRoomGuestContext;
    public final boolean mIsTimelineViewAsContext;
    public final String mSessionCookiesString;
    public final String mSessionKey;
    public final String mSessionSecret;
    public final String mUserId;
    public final String mUsername;

    static {
        C1B5 c1b5 = new C1B5();
        c1b5.A05 = ConstantsKt.CAMERA_ID_FRONT;
        c1b5.A01 = "";
        A01 = c1b5.A00();
        CREATOR = new C61592qo(4);
    }

    public ViewerContext(Parcel parcel) {
        this.mUserId = parcel.readString();
        this.mAuthToken = parcel.readString();
        this.mSessionCookiesString = parcel.readString();
        this.mIsPageContext = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.mIsTimelineViewAsContext = C18P.A1T(parcel);
        this.mIsContextualProfileContext = C18P.A1T(parcel);
        this.mIsPPlusContinuityModeContext = C18P.A1T(parcel);
        this.mSessionSecret = parcel.readString();
        this.mSessionKey = parcel.readString();
        this.mUsername = parcel.readString();
        this.A00 = parcel.readString();
        this.mIsRoomGuestContext = C18P.A1T(parcel);
        this.mIsGroupsAnonymousVoice = parcel.readInt() == 1;
    }

    public String A00() {
        return this.mAuthToken;
    }

    public String A01() {
        return this.mUserId;
    }

    public boolean A02() {
        return (this.mIsPageContext || this.mIsTimelineViewAsContext || this.mIsContextualProfileContext || this.mIsRoomGuestContext || this.mIsPPlusContinuityModeContext) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ViewerContext viewerContext = (ViewerContext) obj;
                if (this.mIsPageContext == viewerContext.mIsPageContext && this.mIsTimelineViewAsContext == viewerContext.mIsTimelineViewAsContext && this.mIsContextualProfileContext == viewerContext.mIsContextualProfileContext && this.mIsPPlusContinuityModeContext == viewerContext.mIsPPlusContinuityModeContext && this.mIsRoomGuestContext == viewerContext.mIsRoomGuestContext && this.mIsGroupsAnonymousVoice == viewerContext.mIsGroupsAnonymousVoice) {
                    String str = this.mUserId;
                    String str2 = viewerContext.mUserId;
                    if (str != null) {
                        if (str.equals(str2)) {
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    String str3 = this.mAuthToken;
                    String str4 = viewerContext.mAuthToken;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                    String str5 = this.mSessionCookiesString;
                    String str6 = viewerContext.mSessionCookiesString;
                    if (str5 != null) {
                        if (!str5.equals(str6)) {
                            return false;
                        }
                    } else if (str6 != null) {
                        return false;
                    }
                    String str7 = this.mSessionSecret;
                    String str8 = viewerContext.mSessionSecret;
                    if (str7 != null) {
                        if (!str7.equals(str8)) {
                            return false;
                        }
                    } else if (str8 != null) {
                        return false;
                    }
                    String str9 = this.mSessionKey;
                    String str10 = viewerContext.mSessionKey;
                    if (str9 != null) {
                        if (!str9.equals(str10)) {
                            return false;
                        }
                    } else if (str10 != null) {
                        return false;
                    }
                    String str11 = this.A00;
                    String str12 = viewerContext.A00;
                    if (str11 != null) {
                        if (!str11.equals(str12)) {
                            return false;
                        }
                    } else if (str12 != null) {
                        return false;
                    }
                    String str13 = this.mUsername;
                    String str14 = viewerContext.mUsername;
                    if (str13 != null) {
                        return str13.equals(str14);
                    }
                    if (str14 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.mUserId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mAuthToken;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mSessionCookiesString;
        int iHashCode3 = (((((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.mIsPageContext ? 1 : 0)) * 31) + (this.mIsTimelineViewAsContext ? 1 : 0)) * 31) + (this.mIsContextualProfileContext ? 1 : 0)) * 31) + (this.mIsPPlusContinuityModeContext ? 1 : 0)) * 31) + (this.mIsRoomGuestContext ? 1 : 0)) * 31) + (this.mIsGroupsAnonymousVoice ? 1 : 0)) * 31;
        String str4 = this.mSessionSecret;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.mSessionKey;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.mUsername;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.A00;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mUserId);
        parcel.writeString(this.mAuthToken);
        parcel.writeString(this.mSessionCookiesString);
        parcel.writeInt(this.mIsPageContext ? 1 : 0);
        parcel.writeInt(this.mIsTimelineViewAsContext ? 1 : 0);
        parcel.writeInt(this.mIsContextualProfileContext ? 1 : 0);
        parcel.writeInt(this.mIsPPlusContinuityModeContext ? 1 : 0);
        parcel.writeString(this.mSessionSecret);
        parcel.writeString(this.mSessionKey);
        parcel.writeString(this.mUsername);
        parcel.writeString(this.A00);
        parcel.writeInt(this.mIsRoomGuestContext ? 1 : 0);
        parcel.writeInt(this.mIsGroupsAnonymousVoice ? 1 : 0);
    }

    public ViewerContext(C1B5 c1b5) {
        String str = c1b5.A05;
        if (str != null && str.length() != 0) {
            this.mUserId = str;
            String str2 = c1b5.A01;
            if (str2 != null) {
                this.mAuthToken = str2;
                this.mSessionCookiesString = c1b5.A02;
                this.mIsPageContext = c1b5.A0A;
                this.mIsTimelineViewAsContext = c1b5.A0C;
                this.mIsContextualProfileContext = c1b5.A07;
                this.mIsPPlusContinuityModeContext = c1b5.A09;
                this.mSessionSecret = c1b5.A04;
                this.mSessionKey = c1b5.A03;
                this.mUsername = c1b5.A06;
                this.A00 = c1b5.A00;
                this.mIsRoomGuestContext = c1b5.A0B;
                this.mIsGroupsAnonymousVoice = c1b5.A08;
                return;
            }
            AnonymousClass066.A00(str2);
        } else {
            AnonymousClass066.A04(false);
        }
        throw C0RU.createAndThrow();
    }

    public ViewerContext() {
        this.mUserId = null;
        this.mAuthToken = null;
        this.mSessionCookiesString = null;
        this.mIsPageContext = false;
        this.mIsTimelineViewAsContext = false;
        this.mIsContextualProfileContext = false;
        this.mIsPPlusContinuityModeContext = false;
        this.mSessionSecret = null;
        this.mSessionKey = null;
        this.mUsername = null;
        this.A00 = null;
        this.mIsRoomGuestContext = false;
        this.mIsGroupsAnonymousVoice = false;
    }
}
