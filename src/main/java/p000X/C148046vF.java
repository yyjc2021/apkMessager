package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148046vF extends AbstractC187958sr {
    public final List A00;
    public final AtomicBoolean A01;

    public C148046vF(List list) {
        this.A00 = new ArrayList(list);
        this.A01 = new AtomicBoolean(false);
    }

    @Override // p000X.AbstractC187958sr
    public AbstractC187088rA A02(Capabilities capabilities, AbstractC187088rA abstractC187088rA, String str) {
        C24750yX.A0G(abstractC187088rA, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(capabilities, 2);
        this.A01.compareAndSet(false, true);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            abstractC187088rA = ((AbstractC187958sr) it.next()).A02(capabilities, abstractC187088rA, str);
        }
        return abstractC187088rA;
    }

    public C148046vF() {
        this(C17700kr.A00);
    }
}
