package p000X;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TyJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59827TyJ implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3440$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C59827TyJ(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f3440$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (this.f3440$t != 0) {
            NOC noc = (NOC) this.A00;
            return NOC.A01((C46095Lq4) this.A02, (C46115Lqi) this.A01, noc, (InterfaceC09350Kg) obj, this.A03);
        }
        MutableState mutableState = (MutableState) this.A00;
        List list = (List) this.A01;
        List list2 = (List) this.A02;
        AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
        abstractC58758TcA.A00 = true;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((TZO) list.get(i)).A01(abstractC58758TcA);
        }
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((TZO) list2.get(i2)).A01(abstractC58758TcA);
        }
        C0Es c0Es = C0Es.A00;
        abstractC58758TcA.A00 = false;
        mutableState.getValue();
        return c0Es;
    }
}
