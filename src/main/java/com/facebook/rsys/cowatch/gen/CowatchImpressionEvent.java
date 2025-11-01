package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CowatchImpressionEvent {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(9);
    public static long sMcfTypeId;
    public final long duration;
    public final boolean isSearch;
    public final int itemPosition;
    public final String mediaId;
    public final String rankingRequestId;
    public final String sectionId;
    public final int sectionPosition;
    public final String tabId;
    public final String targetId;

    public CowatchImpressionEvent(String str, String str2, long j, int i, String str3, int i2, String str4, boolean z, String str5) {
        AbstractC165627oS.A1Q(Long.valueOf(j), i);
        AbstractC165627oS.A1Q(str3, i2);
        AbstractC165627oS.A1S(str4, z);
        C1RM.A00(str5);
        this.mediaId = str;
        this.targetId = str2;
        this.duration = j;
        this.itemPosition = i;
        this.sectionId = str3;
        this.sectionPosition = i2;
        this.tabId = str4;
        this.isSearch = z;
        this.rankingRequestId = str5;
    }

    public static native CowatchImpressionEvent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchImpressionEvent) {
                CowatchImpressionEvent cowatchImpressionEvent = (CowatchImpressionEvent) obj;
                String str = this.mediaId;
                String str2 = cowatchImpressionEvent.mediaId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.targetId;
                    String str4 = cowatchImpressionEvent.targetId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.duration != cowatchImpressionEvent.duration || this.itemPosition != cowatchImpressionEvent.itemPosition || !this.sectionId.equals(cowatchImpressionEvent.sectionId) || this.sectionPosition != cowatchImpressionEvent.sectionPosition || !this.tabId.equals(cowatchImpressionEvent.tabId) || this.isSearch != cowatchImpressionEvent.isSearch || !this.rankingRequestId.equals(cowatchImpressionEvent.rankingRequestId)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.rankingRequestId, (AnonymousClass001.A04(this.tabId, (AnonymousClass001.A04(this.sectionId, (AbstractC22364AkP.A00(this.duration, (((527 + C18P.A05(this.mediaId)) * 31) + AbstractC93734aB.A04(this.targetId)) * 31) + this.itemPosition) * 31) + this.sectionPosition) * 31) + (this.isSearch ? 1 : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchImpressionEvent{mediaId=");
        sbA0k.append(this.mediaId);
        sbA0k.append(",targetId=");
        sbA0k.append(this.targetId);
        sbA0k.append(",duration=");
        sbA0k.append(this.duration);
        sbA0k.append(",itemPosition=");
        sbA0k.append(this.itemPosition);
        sbA0k.append(",sectionId=");
        sbA0k.append(this.sectionId);
        sbA0k.append(",sectionPosition=");
        sbA0k.append(this.sectionPosition);
        sbA0k.append(",tabId=");
        sbA0k.append(this.tabId);
        sbA0k.append(",isSearch=");
        sbA0k.append(this.isSearch);
        sbA0k.append(",rankingRequestId=");
        return AbstractC165647oU.A0b(this.rankingRequestId, sbA0k);
    }
}
