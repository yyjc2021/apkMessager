package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29716Dx9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1534$t;
    public final int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29716Dx9(Object obj, String str, int i, int i2) {
        super(1);
        this.f1534$t = i2;
        this.A00 = i;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object obj2;
        if (this.f1534$t != 0) {
            return this.A00 % 2 == 0 ? this.A02 : ((C183328jv) this.A01).A00;
        }
        Bs6 bs6 = (Bs6) this.A01;
        int[] iArr = Bs6.A0D;
        List list = bs6.A06;
        if (list != null && (obj2 = list.get(this.A00)) != null) {
            String str = this.A02;
            D8F d8f = bs6.A03;
            long jA0A = AbstractC22360AkL.A0A(bs6.A05);
            C2ON c2on = bs6.A00;
            C24750yX.A0G(str, 2);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
            if (c62112rgA0A.isSampled()) {
                AbstractC22361AkM.A1A(c62112rgA0A, "remix_creation_screen_suggestion_pill_clicked", jA0A);
                c62112rgA0A.A5q(c2on, "entrypoint");
                AbstractC22363AkO.A1G(c62112rgA0A, "suggestion_text", str);
            }
            bs6.A09.invoke(obj2);
        }
        return C0Es.A00;
    }
}
