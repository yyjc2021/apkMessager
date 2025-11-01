package com.facebook.rsys.countdowntimer.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CountdownTimerModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(12);
    public static long sMcfTypeId;

    /* renamed from: id */
    public final String f3815id;
    public final String initiator;
    public final long lastActionTimestamp;
    public final long remainingDuration;
    public final int status;
    public final long totalDuration;

    public CountdownTimerModel(String str, long j, long j2, int i, String str2, long j3) {
        C1RM.A00(str);
        AbstractC165647oU.A0m(j, j2);
        AbstractC56225RyY.A15(i);
        C1RM.A00(str2);
        AbstractC56225RyY.A16(j3);
        this.f3815id = str;
        this.totalDuration = j;
        this.remainingDuration = j2;
        this.status = i;
        this.initiator = str2;
        this.lastActionTimestamp = j3;
    }

    public static native CountdownTimerModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CountdownTimerModel) {
                CountdownTimerModel countdownTimerModel = (CountdownTimerModel) obj;
                if (!this.f3815id.equals(countdownTimerModel.f3815id) || this.totalDuration != countdownTimerModel.totalDuration || this.remainingDuration != countdownTimerModel.remainingDuration || this.status != countdownTimerModel.status || !this.initiator.equals(countdownTimerModel.initiator) || this.lastActionTimestamp != countdownTimerModel.lastActionTimestamp) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.lastActionTimestamp, AnonymousClass001.A04(this.initiator, (AnonymousClass002.A01(this.remainingDuration, AnonymousClass002.A01(this.totalDuration, AnonymousClass001.A04(this.f3815id, 527))) + this.status) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CountdownTimerModel{id=");
        sbA0k.append(this.f3815id);
        sbA0k.append(",totalDuration=");
        sbA0k.append(this.totalDuration);
        sbA0k.append(",remainingDuration=");
        sbA0k.append(this.remainingDuration);
        sbA0k.append(",status=");
        sbA0k.append(this.status);
        sbA0k.append(",initiator=");
        sbA0k.append(this.initiator);
        sbA0k.append(",lastActionTimestamp=");
        sbA0k.append(this.lastActionTimestamp);
        return C18O.A0n(sbA0k);
    }
}
