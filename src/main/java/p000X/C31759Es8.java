package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Es8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31759Es8 extends C0JW {
    public static final C31759Es8 A02;
    public C5O9 A00;
    public Capabilities A01;

    static {
        C31759Es8 c31759Es8 = new C31759Es8();
        c31759Es8.A00 = null;
        c31759Es8.A01 = Capabilities.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c31759Es8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C5O9 A00() {
        ECS ecs;
        C5O9 c5o9 = this.A00;
        if (c5o9 == 0 || !(c5o9 instanceof ECS) || (ecs = (ECS) c5o9) == null || C18N.A04(ecs) <= 0) {
            return null;
        }
        return c5o9;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31759Es8) && C24750yX.areEqual(this.A00, ((C31759Es8) obj).A00));
    }

    public int hashCode() {
        C5O9 c5o9 = this.A00;
        if (c5o9 != null) {
            return c5o9.hashCode();
        }
        return 0;
    }
}
