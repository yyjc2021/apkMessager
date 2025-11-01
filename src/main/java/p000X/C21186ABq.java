package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.groupsremediation.plugins.groupblockeemessagesread.GroupBlockeeMessagesReadLogging;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.ABq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21186ABq implements InterfaceC21949Ad8 {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ GroupBlockeeMessagesReadLogging A01;

    public C21186ABq(ThreadKey threadKey, GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging) {
        this.A01 = groupBlockeeMessagesReadLogging;
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC21949Ad8
    public final void CQH(C177968Xu c177968Xu) {
        Set setA0x;
        if (c177968Xu != null) {
            ImmutableList immutableList = c177968Xu.A00.A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((User) next).A02() != C2MA.NOT_BLOCKED) {
                    arrayListA0t.add(next);
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(C18N.A0Z(it2).A0n.f3830id);
            }
            setA0x = AbstractC12100Xa.A0x(arrayListA1R);
        } else {
            setA0x = C18170lm.A00;
        }
        long size = setA0x.size();
        if (size > 0) {
            GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging = this.A01;
            Map map = groupBlockeeMessagesReadLogging.A09;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (setA0x.contains(((C03R) entryA13.getKey()).first)) {
                    AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                }
            }
            C209259xE c209259xE = (C209259xE) C273418w.A0D(groupBlockeeMessagesReadLogging.A05);
            ThreadKey threadKey = this.A00;
            long jA0G = AbstractC12100Xa.A0G(linkedHashMapA10.values());
            long size2 = linkedHashMapA10.keySet().size();
            FbUserSession fbUserSession = groupBlockeeMessagesReadLogging.A02;
            if (threadKey.A1L() || threadKey.A1P() || threadKey.A17() || threadKey.A18()) {
                EnumC32520FNw enumC32520FNw = threadKey.A17() ? EnumC32520FNw.CMSG : EnumC32520FNw.DEFAULT;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1888));
                if (c62112rgA0A.isSampled()) {
                    AbstractC165637oT.A19(c62112rgA0A, threadKey);
                    c62112rgA0A.A6X("blockees_in_thread", Long.valueOf(size));
                    c62112rgA0A.A6X("total_blockee_messages_seen", Long.valueOf(jA0G));
                    c62112rgA0A.A6X("unique_blockee_messages_seen", Long.valueOf(size2));
                    c62112rgA0A.A5q(((GBl) C273418w.A0D(c209259xE.A00)).A01(fbUserSession, threadKey).A00(), Property.SYMBOL_Z_ORDER_SOURCE);
                    c62112rgA0A.A5q(enumC32520FNw, AbstractC76793hO.A00(1));
                    c62112rgA0A.Beo();
                }
            }
        }
        GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging2 = this.A01;
        groupBlockeeMessagesReadLogging2.A01 = false;
        groupBlockeeMessagesReadLogging2.A00 = false;
        groupBlockeeMessagesReadLogging2.A09.clear();
    }
}
