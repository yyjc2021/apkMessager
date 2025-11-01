package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class ThreadSummaryCommandData {
    public static InterfaceC881448s CONVERTER = S1J.A00(72);
    public static long sMcfTypeId;
    public final Integer maxMessagesToSummarize;

    public ThreadSummaryCommandData(Integer num) {
        this.maxMessagesToSummarize = num;
    }

    public static native ThreadSummaryCommandData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadSummaryCommandData) {
                Integer num = this.maxMessagesToSummarize;
                Integer num2 = ((ThreadSummaryCommandData) obj).maxMessagesToSummarize;
                if (num != null ? !num.equals(num2) : num2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + AnonymousClass001.A00(this.maxMessagesToSummarize);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadSummaryCommandData{maxMessagesToSummarize=");
        return AbstractC165637oT.A0v(this.maxMessagesToSummarize, sbA0k);
    }
}
