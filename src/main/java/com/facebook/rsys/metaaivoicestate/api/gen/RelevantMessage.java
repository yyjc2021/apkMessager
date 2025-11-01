package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165597oP;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class RelevantMessage {
    public static InterfaceC881448s CONVERTER = new C36502HVw(18);
    public static long sMcfTypeId;
    public final double distance;
    public final boolean isSenderCurrentUser;
    public final String messageId;
    public final int messageType;
    public final String profilePicUrl;
    public final String senderId;
    public final String senderName;
    public final String text;
    public final long timestampSeconds;
    public final int timezoneOffsetHour;

    public RelevantMessage(int i, String str, String str2, boolean z, long j, int i2, String str3, double d, String str4, String str5) {
        C1RM.A00(Integer.valueOf(i));
        C1RM.A00(str);
        AbstractC165627oS.A1S(str2, z);
        AbstractC165627oS.A1Q(Long.valueOf(j), i2);
        C1RM.A00(str3);
        AbstractC165617oR.A1Y(Double.valueOf(d), str4, str5);
        this.messageType = i;
        this.text = str;
        this.senderName = str2;
        this.isSenderCurrentUser = z;
        this.timestampSeconds = j;
        this.timezoneOffsetHour = i2;
        this.profilePicUrl = str3;
        this.distance = d;
        this.messageId = str4;
        this.senderId = str5;
    }

    public static native RelevantMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RelevantMessage) {
                RelevantMessage relevantMessage = (RelevantMessage) obj;
                if (this.messageType != relevantMessage.messageType || !this.text.equals(relevantMessage.text) || !this.senderName.equals(relevantMessage.senderName) || this.isSenderCurrentUser != relevantMessage.isSenderCurrentUser || this.timestampSeconds != relevantMessage.timestampSeconds || this.timezoneOffsetHour != relevantMessage.timezoneOffsetHour || !this.profilePicUrl.equals(relevantMessage.profilePicUrl) || this.distance != relevantMessage.distance || !this.messageId.equals(relevantMessage.messageId) || !this.senderId.equals(relevantMessage.senderId)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.senderId, AnonymousClass001.A04(this.messageId, AnonymousClass002.A01(Double.doubleToLongBits(this.distance), AnonymousClass001.A04(this.profilePicUrl, (AnonymousClass002.A01(this.timestampSeconds, (AnonymousClass001.A04(this.senderName, AnonymousClass001.A04(this.text, (527 + this.messageType) * 31)) + (this.isSenderCurrentUser ? 1 : 0)) * 31) + this.timezoneOffsetHour) * 31))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RelevantMessage{messageType=");
        sbA0k.append(this.messageType);
        sbA0k.append(",text=");
        sbA0k.append(this.text);
        sbA0k.append(",senderName=");
        sbA0k.append(this.senderName);
        sbA0k.append(",isSenderCurrentUser=");
        sbA0k.append(this.isSenderCurrentUser);
        sbA0k.append(",timestampSeconds=");
        sbA0k.append(this.timestampSeconds);
        sbA0k.append(",timezoneOffsetHour=");
        sbA0k.append(this.timezoneOffsetHour);
        sbA0k.append(",profilePicUrl=");
        sbA0k.append(this.profilePicUrl);
        sbA0k.append(",distance=");
        sbA0k.append(this.distance);
        sbA0k.append(AbstractC165597oP.A00(124));
        sbA0k.append(this.messageId);
        sbA0k.append(",senderId=");
        return AbstractC165647oU.A0b(this.senderId, sbA0k);
    }
}
