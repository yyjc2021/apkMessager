package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24593BiI extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public InterfaceC187048r6 A02;
    public ThreadKey A03;
    public InterfaceC165037nE A04;
    public ImmutableList A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator<E> it = this.A05.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            QuickReplyItem quickReplyItem = (QuickReplyItem) next;
            FbUserSession fbUserSession = this.A01;
            InterfaceC187048r6 interfaceC187048r6 = this.A02;
            ThreadKey threadKey = this.A03;
            C24750yX.A0F(quickReplyItem);
            InterfaceC165037nE interfaceC165037nE = this.A04;
            C0X0 c0x0 = this.A00;
            AbstractC22363AkO.A1U(fbUserSession, interfaceC187048r6, threadKey, quickReplyItem);
            AbstractC22360AkL.A1P(interfaceC165037nE, c0x0);
            C24670BjX c24670BjX = new C24670BjX();
            c24670BjX.A02 = fbUserSession;
            c24670BjX.A03 = interfaceC187048r6;
            c24670BjX.A05 = threadKey;
            c24670BjX.A04 = quickReplyItem;
            c24670BjX.A00 = i;
            c24670BjX.A06 = interfaceC165037nE;
            c24670BjX.A01 = c0x0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24670BjX);
            i = i2;
        }
        return C2H5.A0P(c41681s6, c2h4A0V, c28u);
    }
}
