package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.F5i */
/* loaded from: classes7.dex */
public final class C32203F5i extends F6Z {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        Integer num;
        C24750yX.A0G(c34199GCc, 1);
        C35832H3w c35832H3w = (C35832H3w) C32393FEv.A00((C32393FEv) c34199GCc.A02, 66);
        if (c35832H3w.threadKey != null) {
            ThreadKey threadKeyA01 = ((GQV) C273418w.A0D(this.A03)).A01(c35832H3w.threadKey);
            if (c35832H3w.livingRoomId == null || c35832H3w.event == null) {
                return;
            }
            C33747Fuw c33747Fuw = (C33747Fuw) C273418w.A0D(this.A01);
            String strA0g = C18O.A0g(threadKeyA01);
            String string = c35832H3w.livingRoomId.toString();
            FP7 fp7 = c35832H3w.event;
            C24750yX.A0B(fp7);
            int iOrdinal = fp7.ordinal();
            if (iOrdinal == 0) {
                num = C0RG.A00;
            } else {
                if (iOrdinal != 1) {
                    throw AnonymousClass002.A05(fp7, "Unknown event: ", AnonymousClass001.A0k());
                }
                num = C0RG.A01;
            }
            C24750yX.A0G(num, 2);
            C33748Fux c33748Fux = c33747Fuw.A00;
            if (c33748Fux != null) {
                if (num == C0RG.A01) {
                    string = null;
                }
                if (strA0g != null) {
                    C34587Gby c34587Gby = c33748Fux.A00;
                    Map map = c34587Gby.A03;
                    if (!map.containsKey(strA0g) || !C24750yX.areEqual(map.get(strA0g), string)) {
                        map.put(strA0g, string);
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) c34587Gby.A02.get(strA0g);
                        if (copyOnWriteArrayList != null) {
                            c34587Gby.A03.get(strA0g);
                            Iterator it = copyOnWriteArrayList.iterator();
                            C24750yX.A0C(it);
                            while (it.hasNext()) {
                                ((Reference) it.next()).get();
                            }
                        }
                    }
                }
            }
            ((C1OF) C273418w.A0D(this.A02)).A09(this.A00, threadKeyA01, "DeltaLivingRoomStatusUpdateHandler");
        }
    }
}
