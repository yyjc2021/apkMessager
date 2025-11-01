package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.plugins.incomingmessagehandler.OrcaIncomingMessageHandlerPluginPostmailbox;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKC extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2090$t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKC(int i, long j, long j2, long j3, Object obj, Object obj2) {
        super(1);
        this.f2090$t = i;
        this.A02 = j;
        this.A00 = j2;
        this.A01 = j3;
        this.A03 = obj;
        this.A04 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f2090$t != 0) {
            long jA07 = AnonymousClass001.A07(obj);
            OrcaIncomingMessageHandlerPluginPostmailbox orcaIncomingMessageHandlerPluginPostmailbox = (OrcaIncomingMessageHandlerPluginPostmailbox) this.A04;
            orcaIncomingMessageHandlerPluginPostmailbox.loadThreadByThreadKey(ThreadKey.A02(jA07), new HKC(0, this.A02, this.A00, this.A01, this.A03, orcaIncomingMessageHandlerPluginPostmailbox));
        } else {
            C24750yX.A0G(obj, 0);
            byte[] bArr = (byte[]) this.A03;
            C24750yX.A0G(bArr, 4);
            AbstractC51992PRh.A02(PT2.A00, bArr).toString();
            C37781kC.A00.A00(2);
            C52025PSz c52025PSz = C52025PSz.A00;
            PT1 pt1 = PT1.A00;
        }
        return C0Es.A00;
    }
}
