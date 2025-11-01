package com.facebook.auth.usersession.manager;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC056702i;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class FbUserSessionImpl implements FbUserSession {
    public static final Parcelable.Creator CREATOR = new C61592qo(3);
    public final String A00;
    public final String A01;
    public final String A02;
    public final ConcurrentHashMap A03;
    public final boolean A04;

    public FbUserSessionImpl(String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = str2;
        this.A01 = str3;
        boolean zEquals = str.equals(ConstantsKt.CAMERA_ID_FRONT);
        this.A04 = zEquals;
        this.A03 = new ConcurrentHashMap();
        AbstractC056702i.A00();
        if (str.length() <= 0) {
            throw AnonymousClass001.A0L("Session's user id cannot be empty. Use FbUserSessionManager.EMPTY_FB_USER_SESSION to create an empty/loggedOut session.");
        }
        if (str2.length() <= 0) {
            throw AnonymousClass001.A0L("Session's logged-in user id cannot be empty. Use FbUserSessionManager.EMPTY_FB_USER_SESSION for an empty/loggedOut session.");
        }
        if (str3.length() <= 0) {
            throw AnonymousClass001.A0L("Session's underlying account user id cannot be null nor empty. Use FbUserSessionManager.EMPTY_FB_USER_SESSION for an empty/loggedOut session.");
        }
        if (zEquals) {
            return;
        }
        if (str2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            throw AnonymousClass001.A0L("LoggedInUserId is EMPTY_USER_ID. It should not be empty with a valid sessionUserId.");
        }
        if (str3.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            throw AnonymousClass001.A0L("UnderlyingAccountUserId is EMPTY_USER_ID. It should not be empty with a valid sessionUserId.");
        }
    }

    @Override // com.facebook.auth.usersession.FbUserSession
    public final String Ax0() {
        return this.A00;
    }

    @Override // com.facebook.auth.usersession.FbUserSession
    public final boolean BYy() {
        return this.A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof FbUserSessionImpl)) {
            return false;
        }
        return C24750yX.areEqual(this.A02, ((FbUserSessionImpl) obj).A02);
    }

    public int hashCode() {
        return this.A02.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A16("FbUserSession instance ", Integer.toHexString(System.identityHashCode(this)), ", session userId: ", this.A02, ", loggedInId: ", this.A00, ", underlyingId: ", this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
    }
}
