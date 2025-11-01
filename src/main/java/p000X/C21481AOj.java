package p000X;

import java.util.List;

/* renamed from: X.AOj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21481AOj implements InterfaceC44492KxZ {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C92Q A01;
    public final /* synthetic */ C9AM A02;
    public final /* synthetic */ Integer A03;

    public C21481AOj(C92Q c92q, C9AM c9am, Integer num, int i) {
        this.A02 = c9am;
        this.A01 = c92q;
        this.A00 = i;
        this.A03 = num;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        JYZ jyz = (JYZ) obj;
        C24750yX.A0G(jyz, 0);
        List list = jyz.A00;
        if (list.isEmpty()) {
            return;
        }
        C40969JZy c40969JZy = (C40969JZy) AbstractC12100Xa.A0U(list);
        C9AM c9am = this.A02;
        C92Q c92q = this.A01;
        int i = this.A00;
        AbstractC93754aD.A0I(c9am.A0G).post(new AVX(c92q, c92q.A01(), null, c9am, this.A03, c40969JZy.A06, i));
    }
}
