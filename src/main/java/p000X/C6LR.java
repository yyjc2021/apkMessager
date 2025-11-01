package p000X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6LR */
/* loaded from: classes4.dex */
public final class C6LR implements InterfaceC165097nK {
    public static final List A01 = new ArrayList(50);
    public final Handler A00;

    public C6LR(Handler handler) {
        this.A00 = handler;
    }

    public static C132736Ma A00() {
        C132736Ma c132736Ma;
        List list = A01;
        synchronized (list) {
            c132736Ma = list.isEmpty() ? new C132736Ma() : (C132736Ma) list.remove(list.size() - 1);
        }
        return c132736Ma;
    }

    @Override // p000X.InterfaceC165097nK
    public C132736Ma Bmx(int i) {
        C132736Ma c132736MaA00 = A00();
        c132736MaA00.A00 = this.A00.obtainMessage(i);
        c132736MaA00.A01 = this;
        return c132736MaA00;
    }

    @Override // p000X.InterfaceC165097nK
    public C132736Ma Bmy(int i, int i2, int i3) {
        C132736Ma c132736MaA00 = A00();
        c132736MaA00.A00 = this.A00.obtainMessage(i, i2, i3);
        c132736MaA00.A01 = this;
        return c132736MaA00;
    }

    @Override // p000X.InterfaceC165097nK
    public C132736Ma Bmz(Object obj, int i) {
        C132736Ma c132736MaA00 = A00();
        c132736MaA00.A00 = this.A00.obtainMessage(i, obj);
        c132736MaA00.A01 = this;
        return c132736MaA00;
    }
}
