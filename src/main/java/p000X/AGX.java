package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtcactivity.interfaces.DataSender;
import java.util.Collection;

/* loaded from: classes5.dex */
public final class AGX implements DataSender {
    public FbUserSession A00;
    public C273418w A01;

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeers(String str, byte[] bArr, Collection collection) {
        AbstractC93764aE.A13(str, bArr, collection);
        C273418w.A0D(this.A01);
        if (C209689yP.A00(C1BN.A02(), str)) {
            ((DataSender) AbstractC29061Hl.A06(this.A00, 67076)).sendDataMessageToPeers(str, bArr, collection);
        }
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeersTransacted(String str, byte[] bArr, Collection collection) {
        AbstractC93764aE.A13(str, bArr, collection);
        C273418w.A0D(this.A01);
        if (C209689yP.A00(C1BN.A02(), str)) {
            return;
        }
        ((DataSender) AbstractC29061Hl.A06(this.A00, 67076)).sendDataMessageToPeersTransacted(str, bArr, collection);
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeers(String str, byte[] bArr) {
        C24750yX.A0I(str, bArr);
        C273418w.A0D(this.A01);
        if (C209689yP.A00(C1BN.A02(), str)) {
            ((DataSender) AbstractC29061Hl.A06(this.A00, 67076)).sendDataMessageToPeers(str, bArr);
        }
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeersTransacted(String str, byte[] bArr) {
        C24750yX.A0I(str, bArr);
        C273418w.A0D(this.A01);
        if (C209689yP.A00(C1BN.A02(), str)) {
            ((DataSender) AbstractC29061Hl.A06(this.A00, 67076)).sendDataMessageToPeersTransacted(str, bArr);
        }
    }
}
