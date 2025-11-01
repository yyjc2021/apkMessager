package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.GgT */
/* loaded from: classes7.dex */
public final class C34852GgT implements InterfaceC76313ew {
    public final Context A01 = C18N.A0D();
    public final C273418w A00 = AbstractC165607oQ.A0J();

    @Override // p000X.InterfaceC76313ew
    public C4LW AJg(FbUserSession fbUserSession, C1081455w c1081455w) {
        String str;
        String str2;
        Long lA0g;
        Map map;
        C24750yX.A0G(fbUserSession, 0);
        C84803wu c84803wu = c1081455w != null ? (C84803wu) c1081455w.A01().A0N : null;
        Map map2 = null;
        Object obj = c84803wu != null ? ((C84783ws) c84803wu).A00.A00.A04().get(c84803wu.A00) : null;
        Object obj2 = (!(obj instanceof Map) || (map2 = (Map) obj) == null) ? null : map2.get("block_action");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        Object obj3 = map2 != null ? map2.get(AbstractC93724aA.A00(389)) : null;
        Object obj4 = (!(obj3 instanceof Map) || (map = (Map) obj3) == null) ? null : map.get(TraceFieldType.RequestID);
        if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
            str = "";
        }
        Object obj5 = map2 != null ? map2.get("target_id") : null;
        long jLongValue = (!(obj5 instanceof String) || (str2 = (String) obj5) == null || (lA0g = AbstractC18180ln.A0g(str2)) == null) ? -1L : lA0g.longValue();
        boolean zAreEqual = C24750yX.areEqual(obj2, "BLOCK");
        AbstractC272018e.A05(100607);
        return new H8N(new C34447GSv(fbUserSession, this.A01), this, str, jLongValue, zAreEqual);
    }

    @Override // p000X.InterfaceC76313ew
    public Executor AnC() {
        return C273418w.A0E(this.A00);
    }

    @Override // p000X.InterfaceC76313ew
    public boolean Bl2(C1081455w c1081455w) {
        C84783ws c84783ws;
        return C24750yX.areEqual((c1081455w == null || (c84783ws = c1081455w.A01().A0N) == null) ? null : c84783ws.A05, C31413EmE.class);
    }
}
