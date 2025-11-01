package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.7bt */
/* loaded from: classes4.dex */
public final class C158457bt implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        String str;
        C24750yX.A0I(fbUserSession, file);
        PrintWriter printWriter = new PrintWriter(file);
        try {
            C2U5 c2u5 = (C2U5) C1C7.A05(fbUserSession, 16796);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("SendInProgressQueueSet\n");
            for (PendingSendQueueKey pendingSendQueueKey : c2u5.A03) {
                sbA0k.append("  ");
                C24750yX.A0F(pendingSendQueueKey);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(pendingSendQueueKey.A01);
                AnonymousClass001.A1G(sbA0k2);
                sbA0k2.append(pendingSendQueueKey.A00);
                AnonymousClass001.A1H(sbA0k, sbA0k2);
                sbA0k.append("\n");
            }
            sbA0k.append("\nPendingSendMap\n");
            Map map = c2u5.A02.A00;
            C24750yX.A0C(map);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                PendingSendQueueKey pendingSendQueueKey2 = (PendingSendQueueKey) entryA13.getKey();
                C2UC c2uc = (C2UC) entryA13.getValue();
                sbA0k.append("  ");
                C24750yX.A0F(pendingSendQueueKey2);
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append(pendingSendQueueKey2.A01);
                AnonymousClass001.A1G(sbA0k3);
                sbA0k3.append(pendingSendQueueKey2.A00);
                AnonymousClass001.A1H(sbA0k, sbA0k3);
                sbA0k.append(", CurrentMessageOfflineThreadingId=");
                synchronized (c2uc) {
                    str = c2uc.A05;
                }
                sbA0k.append(str);
                sbA0k.append("\n");
                List listA02 = c2uc.A02();
                C24750yX.A0C(listA02);
                Iterator it = listA02.iterator();
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    sbA0k.append("    ");
                    sbA0k.append(C4IA.A02(messageA0h));
                    sbA0k.append("\n");
                }
            }
            printWriter.write(C24750yX.A03(sbA0k));
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "pending_send.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0A();
        return !C18N.A1X(C1CO.A08(), 2342153590447604348L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "PendingSendExtraFileProvider";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
