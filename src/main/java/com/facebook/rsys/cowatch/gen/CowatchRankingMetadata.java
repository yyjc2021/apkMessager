package com.facebook.rsys.cowatch.gen;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchRankingMetadata {
    public static InterfaceC881448s CONVERTER = S1J.A00(31);
    public static long sMcfTypeId;
    public final String callType;
    public final ArrayList connectedPeerIds;
    public final String cowatchSessionId;
    public final String localCallId;
    public final String serverInfoData;
    public final String sharedCallId;

    public CowatchRankingMetadata(String str, String str2, String str3, String str4, String str5, ArrayList arrayList) {
        C1RM.A00(str4);
        C1RM.A00(arrayList);
        this.localCallId = str;
        this.sharedCallId = str2;
        this.serverInfoData = str3;
        this.callType = str4;
        this.cowatchSessionId = str5;
        this.connectedPeerIds = arrayList;
    }

    public static native CowatchRankingMetadata createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchRankingMetadata) {
                CowatchRankingMetadata cowatchRankingMetadata = (CowatchRankingMetadata) obj;
                String str = this.localCallId;
                String str2 = cowatchRankingMetadata.localCallId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.sharedCallId;
                    String str4 = cowatchRankingMetadata.sharedCallId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    String str5 = this.serverInfoData;
                    String str6 = cowatchRankingMetadata.serverInfoData;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    if (this.callType.equals(cowatchRankingMetadata.callType)) {
                        String str7 = this.cowatchSessionId;
                        String str8 = cowatchRankingMetadata.cowatchSessionId;
                        if (str7 == null) {
                            if (str8 != null) {
                                return false;
                            }
                        } else if (str7.equals(str8)) {
                        }
                        if (this.connectedPeerIds.equals(cowatchRankingMetadata.connectedPeerIds)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.connectedPeerIds, (AnonymousClass001.A04(this.callType, (((((527 + C18P.A05(this.localCallId)) * 31) + C18P.A05(this.sharedCallId)) * 31) + C18P.A05(this.serverInfoData)) * 31) + AbstractC93734aB.A04(this.cowatchSessionId)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchRankingMetadata{localCallId=");
        sbA0k.append(this.localCallId);
        sbA0k.append(C18M.A00(121));
        sbA0k.append(this.sharedCallId);
        sbA0k.append(AbstractC165597oP.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
        sbA0k.append(this.serverInfoData);
        sbA0k.append(",callType=");
        sbA0k.append(this.callType);
        sbA0k.append(",cowatchSessionId=");
        sbA0k.append(this.cowatchSessionId);
        sbA0k.append(",connectedPeerIds=");
        return AbstractC165637oT.A0v(this.connectedPeerIds, sbA0k);
    }
}
