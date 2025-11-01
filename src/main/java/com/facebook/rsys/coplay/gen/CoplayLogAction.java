package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;

/* loaded from: classes5.dex */
public class CoplayLogAction {
    public final Long appId;
    public final String event;
    public final Long exceptionCode;
    public final String exceptionMessage;
    public final String exceptionTrace;
    public final String exceptionType;
    public final Long indexInGameList;
    public final Long matchId;
    public final String subSurface;
    public final String surface;

    public CoplayLogAction(String str, String str2, String str3, Long l, Long l2, Long l3, Long l4, String str4, String str5, String str6) {
        C1RM.A00(str);
        this.event = str;
        this.surface = str2;
        this.subSurface = str3;
        this.appId = l;
        this.matchId = l2;
        this.indexInGameList = l3;
        this.exceptionCode = l4;
        this.exceptionMessage = str4;
        this.exceptionTrace = str5;
        this.exceptionType = str6;
    }

    public static native CoplayLogAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayLogAction) {
                CoplayLogAction coplayLogAction = (CoplayLogAction) obj;
                if (this.event.equals(coplayLogAction.event)) {
                    String str = this.surface;
                    String str2 = coplayLogAction.surface;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.subSurface;
                        String str4 = coplayLogAction.subSurface;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        Long l = this.appId;
                        Long l2 = coplayLogAction.appId;
                        if (l == null) {
                            if (l2 != null) {
                                return false;
                            }
                        } else if (l.equals(l2)) {
                        }
                        Long l3 = this.matchId;
                        Long l4 = coplayLogAction.matchId;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        Long l5 = this.indexInGameList;
                        Long l6 = coplayLogAction.indexInGameList;
                        if (l5 == null) {
                            if (l6 != null) {
                                return false;
                            }
                        } else if (l5.equals(l6)) {
                        }
                        Long l7 = this.exceptionCode;
                        Long l8 = coplayLogAction.exceptionCode;
                        if (l7 == null) {
                            if (l8 != null) {
                                return false;
                            }
                        } else if (l7.equals(l8)) {
                        }
                        String str5 = this.exceptionMessage;
                        String str6 = coplayLogAction.exceptionMessage;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        String str7 = this.exceptionTrace;
                        String str8 = coplayLogAction.exceptionTrace;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        String str9 = this.exceptionType;
                        String str10 = coplayLogAction.exceptionType;
                        if (str9 == null) {
                            if (str10 != null) {
                                return false;
                            }
                        } else if (str9.equals(str10)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((AnonymousClass001.A04(this.event, 527) + C18P.A05(this.surface)) * 31) + C18P.A05(this.subSurface)) * 31) + AnonymousClass001.A00(this.appId)) * 31) + AnonymousClass001.A00(this.matchId)) * 31) + AnonymousClass001.A00(this.indexInGameList)) * 31) + AnonymousClass001.A00(this.exceptionCode)) * 31) + C18P.A05(this.exceptionMessage)) * 31) + C18P.A05(this.exceptionTrace)) * 31) + AbstractC93734aB.A04(this.exceptionType);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayLogAction{event=");
        sbA0k.append(this.event);
        sbA0k.append(",surface=");
        sbA0k.append(this.surface);
        sbA0k.append(",subSurface=");
        sbA0k.append(this.subSurface);
        sbA0k.append(",appId=");
        sbA0k.append(this.appId);
        sbA0k.append(",matchId=");
        sbA0k.append(this.matchId);
        sbA0k.append(",indexInGameList=");
        sbA0k.append(this.indexInGameList);
        sbA0k.append(",exceptionCode=");
        sbA0k.append(this.exceptionCode);
        sbA0k.append(",exceptionMessage=");
        sbA0k.append(this.exceptionMessage);
        sbA0k.append(",exceptionTrace=");
        sbA0k.append(this.exceptionTrace);
        sbA0k.append(",exceptionType=");
        return AbstractC165647oU.A0b(this.exceptionType, sbA0k);
    }
}
