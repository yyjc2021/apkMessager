package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186828qg extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f466$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186828qg(String str, Object obj, int i) {
        super(0);
        this.f466$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f466$t) {
            case 0:
                String str = this.A01;
                C183598kV c183598kV = (C183598kV) this.A00;
                if (!C24750yX.areEqual(str, c183598kV.A00)) {
                    C29673DwS c29673DwS = new C29673DwS(c183598kV, 12);
                    if (!C24750yX.areEqual(c183598kV.A00, "")) {
                        c29673DwS.invoke();
                    }
                }
                if (!c183598kV.A02) {
                    AbstractC202279ig.A00(C273418w.A03(c183598kV.A03), "thread_opened", "not_applicable", "not_applicable", Long.parseLong(str));
                    c183598kV.A00 = str;
                    c183598kV.A02 = true;
                }
                return C0Es.A00;
            case 1:
                C176178Kg c176178Kg = (C176178Kg) this.A00;
                ViewStub viewStub = (ViewStub) ((View) ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg))).getRootView().findViewById(R.id._name_removed__res_0x7f0b06b1);
                if (viewStub == null) {
                    return null;
                }
                String str2 = this.A01;
                return new C207429sv(AbstractC165627oS.A0o(c176178Kg.A0D), C43961wV.A00(viewStub), str2);
            case 2:
                C176128Kb c176128Kb = (C176128Kb) this.A00;
                Context context = c176128Kb.A06;
                C273318u.A05(context, 164100);
                return new C98W(context, c176128Kb.A07, this.A01);
            default:
                StringBuilder sb = new StringBuilder();
                sb.append(this.A01);
                sb.append(", ");
                sb.append(this.A00);
                return sb.toString();
        }
    }
}
