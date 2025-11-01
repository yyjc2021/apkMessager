package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.util.Iterator;

/* renamed from: X.3Jz */
/* loaded from: classes2.dex */
public final class C3Jz {
    public final C2L6 A00 = C37991kY.A00().A0H();

    public JSONObjectImpl A00() {
        C2L6 c2l6 = this.A00;
        C24750yX.A0G(c2l6, 1);
        JSONObjectImpl jSONObjectImpl = new JSONObjectImpl();
        jSONObjectImpl.nodeInner = c2l6;
        return jSONObjectImpl;
    }

    public void A01(JSONObjectImpl jSONObjectImpl, String str) {
        C24750yX.A0G(str, 0);
        this.A00.A0i(jSONObjectImpl.nodeInner, str);
    }

    public void A02(C30441Nv c30441Nv, String str) {
        C77173i9 c77173i9 = new C77173i9(C37991kY.A00()._deserializationConfig._nodeFactory);
        Iterator it = c30441Nv.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C3CX c3cx = (C3CX) it.next();
            C24750yX.A0K(c3cx, "null cannot be cast to non-null type com.facebook.zero.sdk.json.JSONNodeImpl");
            c77173i9.A0h(c3cx.A00);
        }
        this.A00.A0i(c77173i9, str);
    }

    public /* bridge */ /* synthetic */ void A03(Long l, String str) {
        long jLongValue = l.longValue();
        C24750yX.A0G(str, 0);
        this.A00.A0o(str, jLongValue);
    }

    public /* bridge */ /* synthetic */ void A04(String str, Boolean bool) {
        this.A00.A0s(str, bool.booleanValue());
    }

    public void A05(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A00.A0r(str, str2);
    }
}
