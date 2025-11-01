package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class ALA implements InterfaceC22284Aj4 {
    public final C273418w A00 = C273318u.A00(83048);
    public final ThreadKey A01;
    public final InterfaceC22284Aj4 A02;

    @NeverInline
    public ALA(ThreadKey threadKey, InterfaceC22284Aj4 interfaceC22284Aj4) {
        this.A01 = threadKey;
        this.A02 = interfaceC22284Aj4;
    }

    @Override // p000X.InterfaceC22284Aj4
    public Map AVW(boolean z, boolean z2, boolean z3) {
        return this.A02.AVW(z, z2, z3);
    }

    @Override // p000X.InterfaceC22284Aj4
    public Map AVX(InterfaceC164647mX interfaceC164647mX) {
        Map mapAVX;
        if (interfaceC164647mX == null || (mapAVX = this.A02.AVX(interfaceC164647mX)) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapAVX);
        AM5 am5 = AM5.A00;
        C9IL c9il = (C9IL) interfaceC164647mX.B09(am5);
        linkedHashMap.put("community_id", String.valueOf(c9il != null ? c9il.A01 : null));
        C9IL c9il2 = (C9IL) interfaceC164647mX.B09(am5);
        linkedHashMap.put("group_id", String.valueOf(c9il2 != null ? c9il2.A00 : null));
        String str = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("recipient_id", str);
        return linkedHashMap;
    }

    @Override // p000X.InterfaceC22284Aj4
    public Map AVY(String str, String str2, boolean z) {
        return this.A02.AVY(str, str2, z);
    }

    @Override // p000X.InterfaceC22284Aj4
    public void Bg7(String str, String str2, String str3, String str4, Map map) {
        String strA0c;
        String strA0c2;
        String strA0c3 = null;
        this.A02.Bg7(str, str2, null, null, map);
        if (C24750yX.areEqual(str2, "enter_reaction_tray")) {
            C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(this.A00);
            if (map != null) {
                strA0c = AnonymousClass001.A0c("community_id", map);
                strA0c2 = AnonymousClass001.A0c("group_id", map);
            } else {
                strA0c = null;
                strA0c2 = null;
            }
            String strA0g = C18O.A0g(this.A01);
            if (map != null) {
                strA0c3 = AnonymousClass001.A0c("recipient_id", map);
            }
            c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0c, strA0c2, strA0g, strA0c3, AbstractC93724aA.A00(1343), "thread_view", AbstractC93724aA.A00(1544), null, null, null));
        }
    }

    @Override // p000X.InterfaceC22284Aj4
    public void Bg8(String str, String str2, String str3, String str4, Map map, Map map2) {
        this.A02.Bg8(str, str2, null, null, map, map2);
    }
}
