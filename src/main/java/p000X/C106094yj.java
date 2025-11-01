package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.4yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106094yj {
    public static final ArrayList A02 = new ArrayList();
    public Set A00;
    public final C106104yk A01 = new C106104yk();

    public C106094yj() {
        Set hashSet;
        ArrayList arrayList = A02;
        synchronized (arrayList) {
            hashSet = !arrayList.isEmpty() ? (Set) arrayList.remove(arrayList.size() - 1) : new HashSet();
        }
        this.A00 = hashSet;
    }

    public static void A00(C106094yj c106094yj, Enum r3) {
        Set set = c106094yj.A00;
        if (set == null) {
            throw AnonymousClass001.A0P("Can't modify state after build.  Create a new builder.");
        }
        Class<?> cls = r3.getClass();
        if (set.contains(cls)) {
            throw AbstractC10760Rg.A04(cls.getSimpleName(), "has been set up. More than one value is not allowed from the same state type");
        }
        c106094yj.A00.add(cls);
        c106094yj.A01.A01.add(r3);
    }

    public C106134yn A01() {
        if (!this.A00.contains(EnumC106114yl.class)) {
            A00(this, EnumC106114yl.BACKGROUND);
        }
        ArrayList arrayList = A02;
        synchronized (arrayList) {
            this.A00.clear();
            arrayList.add(this.A00);
            this.A00 = null;
        }
        return new C106134yn(this.A01);
    }

    public void A02(EnumC106114yl enumC106114yl) {
        A00(this, enumC106114yl);
    }

    public void A03(AnonymousClass513 anonymousClass513) {
        A00(this, anonymousClass513);
    }

    public void A04(EnumC106204yu enumC106204yu) {
        A00(this, enumC106204yu);
    }

    public void A05(EnumC106214yv enumC106214yv) {
        A00(this, enumC106214yv);
    }
}
