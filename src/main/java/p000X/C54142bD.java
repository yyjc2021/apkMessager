package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54142bD {
    public final List A00 = new ArrayList();

    public final void A00(C4M4 c4m4) {
        C24750yX.A0G(c4m4, 0);
        List list = this.A00;
        synchronized (list) {
            list.add(c4m4);
        }
    }
}
