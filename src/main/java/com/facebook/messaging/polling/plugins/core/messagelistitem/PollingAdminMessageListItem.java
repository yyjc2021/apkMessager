package com.facebook.messaging.polling.plugins.core.messagelistitem;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import p000X.AEC;
import p000X.AbstractC165617oR;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C18Q;
import p000X.C195139Im;
import p000X.C196789Ox;
import p000X.C21244ADz;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C2P5;
import p000X.C41681s6;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22326Ajn;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class PollingAdminMessageListItem {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C196789Ox A00(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC22329Ajq interfaceC22329Ajq, Capabilities capabilities) {
        boolean z;
        C18Q.A0J(0, threadKey, interfaceC165037nE, capabilities, interfaceC22326Ajn);
        AbstractC165617oR.A1U(c41681s6, 5, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(67550);
        if (threadSummary != null) {
            c271918dA00.get();
            z = C2P5.A0G(threadSummary) ? false : true;
        }
        C196789Ox c196789Ox = new C196789Ox();
        C195139Im c195139Im = new C195139Im(c196789Ox, c41681s6, 0, 0);
        String[] strArr = {"capabilities", "fbUserSession", "item", "listener", "messageListClickListener", "shouldEnableButton", "theme"};
        c195139Im.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c195139Im.A02 = bitSetA1D;
        c195139Im.A01 = c196789Ox;
        c195139Im.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196789Ox.A00 = fbUserSession;
        bitSetA1D.set(1);
        c196789Ox.A04 = (AEC) interfaceC22329Ajq;
        bitSetA1D.set(2);
        c196789Ox.A01 = interfaceC187048r6;
        bitSetA1D.set(6);
        c196789Ox.A02 = interfaceC22326Ajn;
        bitSetA1D.set(4);
        c196789Ox.A06 = z;
        bitSetA1D.set(5);
        c196789Ox.A03 = new C21244ADz(threadKey, interfaceC165037nE, capabilities, z);
        bitSetA1D.set(3);
        c196789Ox.A05 = capabilities;
        AbstractC93744aC.A1G(c195139Im, bitSetA1D, strArr, 0, 7);
        C196789Ox c196789Ox2 = c195139Im.A01;
        C24750yX.A0C(c196789Ox2);
        return c196789Ox2;
    }
}
