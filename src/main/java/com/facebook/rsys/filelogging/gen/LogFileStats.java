package com.facebook.rsys.filelogging.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187158rI;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class LogFileStats {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(38);
    public static long sMcfTypeId;
    public final int droppedLogBytes;
    public final int droppedLogsCount;
    public final int logBytes;
    public final int logsCount;

    public LogFileStats(int i, int i2, int i3, int i4) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null || (numValueOf = Integer.valueOf(i2)) == null || (numValueOf = Integer.valueOf(i3)) == null || (numValueOf = Integer.valueOf(i4)) == null) {
            C1RM.A00(numValueOf);
            throw C0RU.createAndThrow();
        }
        this.logsCount = i;
        this.logBytes = i2;
        this.droppedLogsCount = i3;
        this.droppedLogBytes = i4;
    }

    public static native LogFileStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LogFileStats) {
                LogFileStats logFileStats = (LogFileStats) obj;
                if (this.logsCount != logFileStats.logsCount || this.logBytes != logFileStats.logBytes || this.droppedLogsCount != logFileStats.droppedLogsCount || this.droppedLogBytes != logFileStats.droppedLogBytes) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + this.logsCount) * 31) + this.logBytes) * 31) + this.droppedLogsCount) * 31) + this.droppedLogBytes;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LogFileStats{logsCount=");
        sbA0k.append(this.logsCount);
        sbA0k.append(",logBytes=");
        sbA0k.append(this.logBytes);
        sbA0k.append(",droppedLogsCount=");
        sbA0k.append(this.droppedLogsCount);
        sbA0k.append(",droppedLogBytes=");
        sbA0k.append(this.droppedLogBytes);
        return C18O.A0n(sbA0k);
    }
}
