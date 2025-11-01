package p000X;

import android.view.View;

/* renamed from: X.946, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass946 implements View.OnLongClickListener {

    /* renamed from: $t */
    public final int f639$t;
    public final Object A00;
    public final Object A01;

    public AnonymousClass946(Object obj, Object obj2, int i) {
        this.f639$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (this.f639$t != 0) {
            return ((InterfaceC22326Ajn) this.A01).CDR(null, view, (C181488gO) this.A00);
        }
        C180188dd c180188dd = ((C180058dK) this.A01).A03;
        if (c180188dd == null) {
            return false;
        }
        c180188dd.A00();
        return true;
    }
}
