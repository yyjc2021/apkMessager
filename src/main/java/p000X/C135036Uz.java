package p000X;

import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;

/* renamed from: X.6Uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135036Uz implements InterfaceC21988Adl {
    public final InterfaceC165037nE A00;
    public final InterfaceC1519378y A01;

    public C135036Uz(InterfaceC165037nE interfaceC165037nE, InterfaceC1519378y interfaceC1519378y) {
        this.A00 = interfaceC165037nE;
        this.A01 = interfaceC1519378y;
    }

    @Override // p000X.InterfaceC21988Adl
    public void CL9(GroupPollingInfoProperties groupPollingInfoProperties) {
        ThreadKey threadKeyBIw = this.A01.BIw();
        if (threadKeyBIw == null) {
            throw AnonymousClass001.A0O();
        }
        ExtensionParams extensionParams = GPQ.A00;
        this.A00.Cfe(GPQ.A01(threadKeyBIw, new PollingInputParams(EnumC198449Za.VIEW_POLL_ADMIN_MSG, threadKeyBIw, null, groupPollingInfoProperties.A02, null, groupPollingInfoProperties.A04)));
    }
}
