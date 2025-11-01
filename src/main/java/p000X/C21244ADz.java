package p000X;

import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.ADz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21244ADz implements InterfaceC21988Adl {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ InterfaceC165037nE A01;
    public final /* synthetic */ Capabilities A02;
    public final /* synthetic */ boolean A03;

    public C21244ADz(ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, Capabilities capabilities, boolean z) {
        this.A02 = capabilities;
        this.A03 = z;
        this.A00 = threadKey;
        this.A01 = interfaceC165037nE;
    }

    @Override // p000X.InterfaceC21988Adl
    public final void CL9(GroupPollingInfoProperties groupPollingInfoProperties) {
        if (this.A02.A00(36) && this.A03) {
            ThreadKey threadKey = this.A00;
            ExtensionParams extensionParams = GPQ.A00;
            C2N6.A07(threadKey, "threadKey");
            String str = groupPollingInfoProperties.A02;
            EnumC198449Za enumC198449Za = EnumC198449Za.VIEW_POLL_ADMIN_MSG;
            boolean z = groupPollingInfoProperties.A04;
            C2N6.A07(threadKey, "threadKey");
            this.A01.Cfe(GPQ.A01(threadKey, new PollingInputParams(enumC198449Za, threadKey, null, str, null, z)));
        }
    }
}
