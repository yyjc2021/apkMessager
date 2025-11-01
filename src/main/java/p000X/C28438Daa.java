package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Daa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28438Daa implements InterfaceC30531Og {
    public C144826pS A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final InterfaceC90084Ig A07;
    public final E97 A08;
    public final C144886pY A09;

    public C28438Daa(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        AbstractC22363AkO.A1U(context, fbUserSession, threadKey, interfaceC90084Ig);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A06 = threadKey;
        this.A07 = interfaceC90084Ig;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 68329);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68870);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68535);
        this.A09 = ((C144876pX) C1C7.A05(fbUserSession, 83153)).A00(threadKey);
        this.A08 = new C28500Dbq(this);
    }

    private final void A00(C144826pS c144826pS) {
        if (c144826pS != null) {
            C144916pb c144916pb = (C144916pb) C273418w.A0D(this.A04);
            String strA0r = AbstractC22360AkL.A0r(this.A01.getResources(), c144826pS.A00, R.plurals._name_removed__res_0x7f120084);
            C24750yX.A0C(strA0r);
            c144916pb.A04(new BRE(EnumC34131dQ.A40, "summarize_thread", strA0r, new C22371AkX(30, c144826pS, this), C29483DtM.A00, 70));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C144826pS c144826pS;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -397510512:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged")) {
                    OnMessageListViewPortChanged onMessageListViewPortChanged = (OnMessageListViewPortChanged) interfaceC872644c;
                    C24750yX.A0G(onMessageListViewPortChanged, 0);
                    c144826pS = this.A00;
                    if (c144826pS == null || !C18N.A1X(AbstractC165617oR.A0Q(this.A03), 72343462766454744L)) {
                        return;
                    }
                    List list = onMessageListViewPortChanged.A03;
                    int i = onMessageListViewPortChanged.A00;
                    int i2 = onMessageListViewPortChanged.A01 + 1;
                    if (list.isEmpty() || i < 0 || i2 < 0 || i >= list.size() || i2 >= list.size() || i > i2) {
                        return;
                    }
                    long j = ((AbstractC187088rA) ((InterfaceC164647mX) list.get(i2))).A02;
                    long j2 = c144826pS.A01;
                    if (j < j2 && ((AbstractC187088rA) ((InterfaceC164647mX) list.get(i))).A02 > j2) {
                        ((C144916pb) C273418w.A0D(this.A04)).A05("summarize_thread", false);
                        return;
                    }
                }
                throw C18P.A0c(str);
            case -177085933:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected")) {
                    OnUnreadMessageDetected onUnreadMessageDetected = (OnUnreadMessageDetected) interfaceC872644c;
                    C24750yX.A0G(onUnreadMessageDetected, 0);
                    C144826pS c144826pS2 = onUnreadMessageDetected.A01;
                    if (c144826pS2.A00 != 0) {
                        if (((C2AU) C273418w.A0D(this.A05)).A03(this.A06, null, c144826pS2.A01, c144826pS2.A06, zA0Q)) {
                            this.A00 = c144826pS2;
                            this.A09.A00(this.A08);
                            c144826pS = this.A00;
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                throw C18P.A0c(str);
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    if (this.A00 != null) {
                        List list2 = onNewMessagesRendered.A00;
                        C144826pS c144826pS3 = null;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((AbstractC187088rA) ((InterfaceC164647mX) it.next())).A0F) {
                                    this.A00 = null;
                                    ((C144916pb) C273418w.A0D(this.A04)).A05("summarize_thread", zA0Q);
                                    return;
                                }
                            }
                        }
                        C144826pS c144826pS4 = this.A00;
                        if (c144826pS4 != null) {
                            int size = c144826pS4.A00 + list2.size();
                            long j3 = c144826pS4.A01;
                            boolean z = c144826pS4.A07;
                            List list3 = c144826pS4.A05;
                            String str2 = c144826pS4.A04;
                            BTS bts = c144826pS4.A02;
                            Integer num = c144826pS4.A03;
                            boolean z2 = c144826pS4.A06;
                            C24750yX.A0G(list3, 3);
                            c144826pS3 = new C144826pS(bts, num, str2, list3, size, j3, z, z2);
                        }
                        this.A00 = c144826pS3;
                        if (c144826pS3 != null) {
                            A00(c144826pS3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    this.A00 = null;
                    C144886pY c144886pY = this.A09;
                    E97 e97 = this.A08;
                    C24750yX.A0G(e97, 0);
                    AbstractC11850Vz.A08(c144886pY.A00, new C186558qE(e97, 8));
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        A00(c144826pS);
    }
}
