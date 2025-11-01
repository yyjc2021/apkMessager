package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.GgU */
/* loaded from: classes7.dex */
public final class C34853GgU implements InterfaceC76313ew {
    public Fz4 A00;
    public final Context A02 = C18N.A0D();
    public final C273418w A01 = AbstractC165607oQ.A0J();

    @Override // p000X.InterfaceC76313ew
    public C4LW AJg(FbUserSession fbUserSession, C1081455w c1081455w) {
        boolean zA0V = C24750yX.A0V(fbUserSession, c1081455w);
        C84803wu c84803wu = (C84803wu) c1081455w.A01().A0N;
        C24750yX.A0C(c84803wu);
        Map map = (Map) ((C84783ws) c84803wu).A00.A00.A04().get(c84803wu.A00);
        if (map == null) {
            throw AnonymousClass001.A0O();
        }
        Object obj = map.get("target_id");
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = map.get(TraceFieldType.RequestID);
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        Object obj3 = map.get("should_be_blocked");
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.String");
        boolean z = Boolean.parseBoolean((String) obj3);
        AbstractC272018e.A05(100607);
        return new H8W(this, new C34447GSv(fbUserSession, this.A02), str, (String) obj, zA0V ? 1 : 0, z);
    }

    @Override // p000X.InterfaceC76313ew
    public Executor AnC() {
        return C273418w.A0E(this.A01);
    }

    @Override // p000X.InterfaceC76313ew
    public boolean Bl2(C1081455w c1081455w) {
        C24750yX.A0G(c1081455w, 0);
        return C24750yX.areEqual(c1081455w.A01().A0N.A05, C31416EmH.class);
    }
}
