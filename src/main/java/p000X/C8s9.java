package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.8s9 */
/* loaded from: classes5.dex */
public final class C8s9 implements InterfaceC162647j4 {

    /* renamed from: $t */
    public final int f511$t;
    public final Object A00;

    public C8s9(Object obj, int i) {
        this.f511$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162647j4
    public /* bridge */ /* synthetic */ void CEz(Object obj) {
        ThreadKey threadKey;
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        switch (this.f511$t) {
            case 0:
                Message message = (Message) obj;
                C24750yX.A0G(message, 0);
                FbUserSession fbUserSession = C19p.A07;
                C6XR c6xr = (C6XR) this.A00;
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c6xr.A00.A00.get());
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                Set<InterfaceC22100Afi> setA02 = C28231Dh.A02(contextA00, 231);
                C24750yX.A0C(setA02);
                for (InterfaceC22100Afi interfaceC22100Afi : setA02) {
                    if (interfaceC22100Afi.D89(message)) {
                        interfaceC22100Afi.BhX(fbUserSessionA06, message);
                    }
                }
                C6XS c6xs = c6xr.A01;
                if (c6xs.D89(message)) {
                    c6xs.BhX(fbUserSessionA06, message);
                    break;
                }
                break;
            case 1:
                Message message2 = (Message) obj;
                C24750yX.A0G(message2, 0);
                C6XO c6xo = (C6XO) this.A00;
                ThreadKey threadKey2 = c6xo.A00;
                if (threadKey2 == null || ((threadKey = message2.A0V) != null && !threadKey2.equals(threadKey))) {
                    c6xo.A06.clear();
                    c6xo.A00 = message2.A0V;
                }
                ImmutableList immutableList = C2A7.A06;
                if ((message2.A0D != null && C2A7.A0W(message2)) || "GAME".equals(C8ZG.A01(message2))) {
                    c6xo.A06.add(message2);
                }
                Handler handler = c6xo.A02;
                handler.removeCallbacksAndMessages(null);
                handler.postDelayed(c6xo.A05, 500L);
                break;
            case 2:
                Message message3 = (Message) obj;
                C24750yX.A0G(message3, 0);
                C6XU c6xu = (C6XU) this.A00;
                String str = message3.A1f;
                if (str != null) {
                    if (!C2A7.A0D(message3) || ((Attachment) message3.A10.get(0)).A0C == null) {
                        C6XU.A01(message3.A0V, c6xu, str);
                        break;
                    }
                }
                break;
            case 3:
                Message message4 = (Message) obj;
                C24750yX.A0G(message4, 0);
                InterfaceC22304AjR interfaceC22304AjR = message4.A09;
                if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (immutableListBGY = c118265hNBG0.BGY()) != null && !immutableListBGY.isEmpty()) {
                    C6XT c6xt = (C6XT) this.A00;
                    C4GG it = immutableListBGY.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        ImmutableMap immutableMap = c6xt.A01;
                        if (immutableMap.containsKey(next)) {
                            C0M4 c0m4 = (C0M4) immutableMap.get(next);
                            if (c0m4 != null) {
                                c0m4.get();
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                ImmutableList immutableList2 = C2A7.A06;
                C2A9 c2a9 = C2A9.A03;
                break;
        }
    }
}
