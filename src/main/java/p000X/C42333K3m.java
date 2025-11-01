package p000X;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.K3m, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42333K3m implements InterfaceC44211Kst {
    public final Set A00;

    public C42333K3m(InterfaceC44211Kst... interfaceC44211KstArr) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        this.A00 = hashSetA0x;
        hashSetA0x.addAll(Arrays.asList(interfaceC44211KstArr));
    }

    @Override // p000X.InterfaceC44211Kst
    public void Beq(EnumC39814IvL enumC39814IvL, String str, String str2, Throwable th) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44211Kst) it.next()).Beq(enumC39814IvL, str, str2, th);
        }
    }
}
