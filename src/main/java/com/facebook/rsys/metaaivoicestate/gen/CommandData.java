package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CommandData {
    public static InterfaceC881448s CONVERTER = S1J.A00(59);
    public static long sMcfTypeId;
    public final SendMessageCommandData sendMessageCommandData;
    public final ShapeOfFeedCommandData shapeOfFeedCommandData;
    public final ThreadSummaryCommandData threadSummaryCommandData;

    public CommandData(ShapeOfFeedCommandData shapeOfFeedCommandData, ThreadSummaryCommandData threadSummaryCommandData, SendMessageCommandData sendMessageCommandData) {
        this.shapeOfFeedCommandData = shapeOfFeedCommandData;
        this.threadSummaryCommandData = threadSummaryCommandData;
        this.sendMessageCommandData = sendMessageCommandData;
    }

    public static native CommandData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommandData) {
                CommandData commandData = (CommandData) obj;
                ShapeOfFeedCommandData shapeOfFeedCommandData = this.shapeOfFeedCommandData;
                ShapeOfFeedCommandData shapeOfFeedCommandData2 = commandData.shapeOfFeedCommandData;
                if (shapeOfFeedCommandData != null ? shapeOfFeedCommandData.equals(shapeOfFeedCommandData2) : shapeOfFeedCommandData2 == null) {
                    ThreadSummaryCommandData threadSummaryCommandData = this.threadSummaryCommandData;
                    ThreadSummaryCommandData threadSummaryCommandData2 = commandData.threadSummaryCommandData;
                    if (threadSummaryCommandData == null) {
                        if (threadSummaryCommandData2 != null) {
                            return false;
                        }
                    } else if (threadSummaryCommandData.equals(threadSummaryCommandData2)) {
                    }
                    SendMessageCommandData sendMessageCommandData = this.sendMessageCommandData;
                    SendMessageCommandData sendMessageCommandData2 = commandData.sendMessageCommandData;
                    if (sendMessageCommandData == null) {
                        if (sendMessageCommandData2 != null) {
                            return false;
                        }
                    } else if (sendMessageCommandData.equals(sendMessageCommandData2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + AnonymousClass001.A00(this.shapeOfFeedCommandData)) * 31) + AnonymousClass001.A00(this.threadSummaryCommandData)) * 31) + AbstractC93734aB.A02(this.sendMessageCommandData);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommandData{shapeOfFeedCommandData=");
        sbA0k.append(this.shapeOfFeedCommandData);
        sbA0k.append(",threadSummaryCommandData=");
        sbA0k.append(this.threadSummaryCommandData);
        sbA0k.append(",sendMessageCommandData=");
        return AbstractC165637oT.A0v(this.sendMessageCommandData, sbA0k);
    }
}
