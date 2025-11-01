package com.facebook.tigon.iface;

import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class FacebookLoggingRequestInfo extends C0JW {
    public final String analyticsTag;
    public final String callerClass;
    public final String logName;

    public FacebookLoggingRequestInfo(String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 3);
        this.logName = str;
        this.analyticsTag = str2;
        this.callerClass = str3;
    }

    public static /* synthetic */ FacebookLoggingRequestInfo copy$default(FacebookLoggingRequestInfo facebookLoggingRequestInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facebookLoggingRequestInfo.logName;
        }
        if ((i & 2) != 0) {
            str2 = facebookLoggingRequestInfo.analyticsTag;
        }
        if ((i & 4) != 0) {
            str3 = facebookLoggingRequestInfo.callerClass;
        }
        return facebookLoggingRequestInfo.copy(str, str2, str3);
    }

    public final String component1() {
        return this.logName;
    }

    public final String component2() {
        return this.analyticsTag;
    }

    public final String component3() {
        return this.callerClass;
    }

    public final FacebookLoggingRequestInfo copy(String str, String str2, String str3) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(str3, 2);
        return new FacebookLoggingRequestInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FacebookLoggingRequestInfo) {
                FacebookLoggingRequestInfo facebookLoggingRequestInfo = (FacebookLoggingRequestInfo) obj;
                if (!C24750yX.areEqual(this.logName, facebookLoggingRequestInfo.logName) || !C24750yX.areEqual(this.analyticsTag, facebookLoggingRequestInfo.analyticsTag) || !C24750yX.areEqual(this.callerClass, facebookLoggingRequestInfo.callerClass)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAnalyticsTag() {
        return this.analyticsTag;
    }

    public final String getCallerClass() {
        return this.callerClass;
    }

    public final String getLogName() {
        return this.logName;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.analyticsTag, this.logName.hashCode() * 31) + this.callerClass.hashCode();
    }

    public String toString() {
        return super.toString();
    }
}
