package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class HTQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2106$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HTQ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, boolean z, boolean z2) {
        super(0);
        this.f2106$t = i;
        this.A04 = obj;
        this.A00 = obj2;
        this.A06 = z;
        this.A01 = obj3;
        this.A02 = obj4;
        this.A05 = z2;
        this.A03 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws JSONException {
        Function1 function1;
        Object c39547Iqo;
        if (this.f2106$t == 0) {
            C140626hx c140626hx = (C140626hx) this.A04;
            C62082rd c62082rdAo0 = c140626hx.Ao0();
            InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
            FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
            InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
            InterfaceC22151Agb interfaceC22151Agb = (InterfaceC22151Agb) ((C0K4) this.A00).getValue();
            boolean zBDt = c140626hx.BDt();
            boolean z = this.A06;
            InterfaceC22189AhI interfaceC22189AhI = (InterfaceC22189AhI) this.A01;
            InterfaceC22076AfC interfaceC22076AfC = (InterfaceC22076AfC) this.A02;
            return new C188748v0(c62082rdAo0, fbUserSessionAo4, c140626hx.Ad1(), interfaceC22348Ak9Af7, interfaceC22151Agb, interfaceC22189AhI, interfaceC22076AfC, interfaceC147926v3AyX, (C08Q) this.A03, zBDt, z, this.A05);
        }
        Object obj = this.A01;
        if (obj instanceof KNF) {
            ((C2JG) this.A03).A02();
            JH3.A00((R7F) this.A02);
            return null;
        }
        boolean z2 = obj instanceof KNE;
        if (z2 && !this.A06 && C24750yX.areEqual(this.A00, C42838KNj.A00)) {
            AbstractC22352AkD.A1T(this.A03);
            R7F r7f = (R7F) this.A02;
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("type", "memu_start_detector");
            if (r7f == null) {
                return null;
            }
            ((QN8) r7f.A00.A02.getValue()).A00(jSONObjectA15);
            return null;
        }
        if ((z2 && this.A05) || C24750yX.areEqual(obj, new KND())) {
            function1 = ((IRF) this.A04).A04;
            c39547Iqo = C39558Iqz.A00;
        } else {
            if (!(obj instanceof KNG)) {
                return null;
            }
            JH3.A00((R7F) this.A02);
            function1 = ((IRF) this.A04).A04;
            c39547Iqo = new C39547Iqo();
        }
        function1.invoke(c39547Iqo);
        return null;
    }
}
