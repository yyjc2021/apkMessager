package com.facebook.wearable.datax.util;

import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes10.dex */
public final class MessageInfo {
    public final int channelId;
    public final boolean complete;
    public final int errorId;
    public final boolean hasError;
    public final boolean hasExtension;
    public final boolean isClosed;
    public final int len;
    public final int messageType;
    public final int serviceId;
    public final boolean setService;
    public final boolean setType;
    public final boolean valid;

    public MessageInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, int i2, int i3, int i4, int i5) {
        this.valid = z;
        this.complete = z2;
        this.hasExtension = z3;
        this.setService = z4;
        this.setType = z5;
        this.hasError = z6;
        this.isClosed = z7;
        this.len = i;
        this.channelId = i2;
        this.serviceId = i3;
        this.messageType = i4;
        this.errorId = i5;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final int getErrorId() {
        return this.errorId;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final boolean getHasExtension() {
        return this.hasExtension;
    }

    public final int getLen() {
        return this.len;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final boolean getSetService() {
        return this.setService;
    }

    public final boolean getSetType() {
        return this.setType;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[Valid=");
        sbA0k.append(this.valid);
        sbA0k.append(", Complete=");
        sbA0k.append(this.complete);
        sbA0k.append(", Closed=");
        sbA0k.append(this.isClosed);
        sbA0k.append(", ChannelId=");
        sbA0k.append(this.channelId);
        sbA0k.append(", Service=");
        sbA0k.append(this.serviceId);
        sbA0k.append(", MessageType=");
        sbA0k.append(this.messageType);
        sbA0k.append(", Length=");
        sbA0k.append(this.len);
        sbA0k.append(this.hasError ? AbstractC10760Rg.A0V(", ErrorId: ", this.errorId) : "");
        return C18P.A0p(sbA0k);
    }
}
