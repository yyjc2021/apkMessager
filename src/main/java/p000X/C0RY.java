package p000X;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0RY, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0RY {
    public Function0 A00;
    public boolean A01;
    public final CopyOnWriteArrayList A02 = new CopyOnWriteArrayList();

    public abstract void A02();

    public void A00() {
    }

    public void A01() {
    }

    public final void A04(boolean z) {
        this.A01 = z;
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C0RY(boolean z) {
        this.A01 = z;
    }

    public void A03(C0RH c0rh) {
    }
}
