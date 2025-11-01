package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CoplayMatchState {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(6);
    public static long sMcfTypeId;
    public final String appIconUrl;
    public final long appId;
    public final String appName;
    public final long creatorId;
    public final long matchId;
    public final int matchStatus;
    public final int minPlayers;
    public final ArrayList participants;
    public final String supportedOrientation;

    public CoplayMatchState(long j, long j2, int i, ArrayList arrayList, long j3, int i2, String str, String str2, String str3) {
        C1RM.A00(Long.valueOf(j));
        AbstractC165627oS.A1Q(Long.valueOf(j2), i);
        C1RM.A00(arrayList);
        AbstractC165627oS.A1Q(Long.valueOf(j3), i2);
        this.matchId = j;
        this.appId = j2;
        this.matchStatus = i;
        this.participants = arrayList;
        this.creatorId = j3;
        this.minPlayers = i2;
        this.appName = str;
        this.appIconUrl = str2;
        this.supportedOrientation = str3;
    }

    public static native CoplayMatchState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayMatchState) {
                CoplayMatchState coplayMatchState = (CoplayMatchState) obj;
                if (this.matchId == coplayMatchState.matchId && this.appId == coplayMatchState.appId && this.matchStatus == coplayMatchState.matchStatus && this.participants.equals(coplayMatchState.participants) && this.creatorId == coplayMatchState.creatorId && this.minPlayers == coplayMatchState.minPlayers) {
                    String str = this.appName;
                    String str2 = coplayMatchState.appName;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.appIconUrl;
                        String str4 = coplayMatchState.appIconUrl;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.supportedOrientation;
                        String str6 = coplayMatchState.supportedOrientation;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A01(this.creatorId, AnonymousClass002.A03(this.participants, (AnonymousClass002.A01(this.appId, AnonymousClass002.A01(this.matchId, 527)) + this.matchStatus) * 31)) + this.minPlayers) * 31) + C18P.A05(this.appName)) * 31) + C18P.A05(this.appIconUrl)) * 31) + AbstractC93734aB.A04(this.supportedOrientation);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayMatchState{matchId=");
        sbA0k.append(this.matchId);
        sbA0k.append(",appId=");
        sbA0k.append(this.appId);
        sbA0k.append(",matchStatus=");
        sbA0k.append(this.matchStatus);
        sbA0k.append(",participants=");
        sbA0k.append(this.participants);
        sbA0k.append(",creatorId=");
        sbA0k.append(this.creatorId);
        sbA0k.append(",minPlayers=");
        sbA0k.append(this.minPlayers);
        sbA0k.append(",appName=");
        sbA0k.append(this.appName);
        sbA0k.append(",appIconUrl=");
        sbA0k.append(this.appIconUrl);
        sbA0k.append(",supportedOrientation=");
        return AbstractC165647oU.A0b(this.supportedOrientation, sbA0k);
    }
}
