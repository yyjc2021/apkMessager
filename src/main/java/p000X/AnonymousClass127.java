package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.127, reason: invalid class name */
/* loaded from: classes.dex */
public enum AnonymousClass127 implements InterfaceC256211y {
    PublishAcknowledgementMs(0),
    StackSendingLatencyMs(1),
    StackReceivingLatencyMs(2);

    public final String mJsonKey;
    public final Class mType = AtomicLong.class;

    AnonymousClass127(int i) {
        this.mJsonKey = str;
    }

    @Override // p000X.InterfaceC256211y
    public String Av1() {
        return this.mJsonKey;
    }

    @Override // p000X.InterfaceC256211y
    public Class BMp() {
        return this.mType;
    }
}
