package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.replacement.event.EnterBulkDeleteEvent;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.7rx */
/* loaded from: classes5.dex */
public final class C167247rx {
    public final FbUserSession A00;
    public final C273418w A01;

    public C167247rx(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68558);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.4H5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ThreadKey threadKey, C4H5 c4h5, InterfaceC164647mX interfaceC164647mX, boolean z) {
        List list;
        ?? A07;
        Map mapA0E;
        C24750yX.A0I(interfaceC164647mX, threadKey);
        C24750yX.A0G(c4h5, 3);
        C5O2 c5o2Aid = ((C67G) C273418w.A0D(this.A01)).Aid(threadKey);
        C61Y c61y = c5o2Aid.A01;
        C24750yX.A0G(c61y, 2);
        if (interfaceC164647mX instanceof C7MC) {
            ImmutableList immutableList = ((C7MC) interfaceC164647mX).A00;
            A07 = AnonymousClass177.A1R(immutableList);
            Iterator it = immutableList.iterator();
            while (it.hasNext()) {
                A07.add(((AbstractC187088rA) ((InterfaceC164647mX) it.next())).A08);
            }
        } else if (interfaceC164647mX instanceof C79K) {
            List list2 = ((C79K) interfaceC164647mX).A01;
            boolean zIsEmpty = list2.isEmpty();
            A07 = list2;
            if (!zIsEmpty) {
                if (A07 == 0) {
                    A07 = C24750yX.A07(((AbstractC187088rA) interfaceC164647mX).A08);
                }
            }
        } else {
            GroupedMessageForwardMetadata groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) interfaceC164647mX.B09(C130796Dj.A00);
            if (groupedMessageForwardMetadata != null && (list = groupedMessageForwardMetadata.A01) != null) {
                A07 = AbstractC12100Xa.A0m(list);
                if (A07 == 0) {
                }
            }
            A07 = C24750yX.A07(((AbstractC187088rA) interfaceC164647mX).A08);
        }
        boolean zA00 = AbstractC204209mf.A00(interfaceC164647mX);
        boolean z2 = ((AbstractC187088rA) interfaceC164647mX).A0F;
        for (Object obj : A07) {
            C130516Cf c130516Cf = (C130516Cf) c5o2Aid.A02.get();
            if (c130516Cf == null) {
                c130516Cf = C130516Cf.A01;
            }
            C31771EsO c31771EsO = new C31771EsO(interfaceC164647mX, z, zA00, z2);
            LinkedHashMap linkedHashMapA0x = AbstractC165637oT.A0x(c130516Cf.A00);
            if (obj != null) {
                linkedHashMapA0x.put(obj, c31771EsO);
            }
            c61y.A00(new C130516Cf(C05A.A0A(linkedHashMapA0x)));
        }
        C130516Cf c130516Cf2 = (C130516Cf) c5o2Aid.A02.get();
        if (c130516Cf2 == null || (mapA0E = c130516Cf2.A00) == null) {
            mapA0E = C05A.A0E();
        }
        int i = 0;
        if (!mapA0E.isEmpty()) {
            Iterator itA12 = AnonymousClass001.A12(mapA0E);
            while (itA12.hasNext()) {
                if (((C31771EsO) AnonymousClass001.A13(itA12).getValue()).A02) {
                    i++;
                }
            }
        }
        EnterBulkDeleteEvent enterBulkDeleteEvent = new EnterBulkDeleteEvent();
        enterBulkDeleteEvent.A00 = i;
        enterBulkDeleteEvent.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(enterBulkDeleteEvent);
    }
}
