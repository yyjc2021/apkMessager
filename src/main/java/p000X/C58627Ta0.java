package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ta0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58627Ta0 implements U7Y {
    public final /* synthetic */ C42121sv A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Function0 A02;

    public C58627Ta0(C42121sv c42121sv, String str, Function0 function0) {
        this.A00 = c42121sv;
        this.A01 = str;
        this.A02 = function0;
    }

    @Override // p000X.U7Y
    public void DGl() {
        C42121sv c42121sv = this.A00;
        String str = this.A01;
        List list = (List) c42121sv.A0A(str);
        if (list != null) {
            list.remove(this.A02);
            if (list.isEmpty()) {
                return;
            }
            c42121sv.A0E(str, list);
        }
    }
}
