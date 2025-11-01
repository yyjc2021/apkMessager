package p000X;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10980Si extends THR {
    public Set A00;
    public final long A01;
    public final C57093Sdk A02;
    public final boolean A05;
    public final boolean A06;
    public final /* synthetic */ C11000Sk A07;
    public final Set A04 = new LinkedHashSet();
    public final MutableState A03 = A00(A02(), AbstractC57379SmJ.A00());

    public C10980Si(C11000Sk c11000Sk, C57093Sdk c57093Sdk, long j, boolean z, boolean z2) {
        this.A07 = c11000Sk;
        this.A01 = j;
        this.A05 = z;
        this.A06 = z2;
        this.A02 = c57093Sdk;
    }

    public static final ParcelableSnapshotMutableState A00(U7U u7u, Object obj) {
        return new ParcelableSnapshotMutableState(u7u, obj);
    }

    private final UE0 A01() {
        return (UE0) this.A03.getValue();
    }

    public static final C58615TZo A02() {
        C58615TZo c58615TZo = C58615TZo.A00;
        C24750yX.A0K(c58615TZo, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy>");
        return c58615TZo;
    }

    private final void A03(UE0 ue0) {
        this.A03.D60(ue0);
    }

    @Override // p000X.THR
    public long A08() {
        return this.A01;
    }

    @Override // p000X.THR
    public U96 A09() {
        return this.A07.A0v();
    }

    @Override // p000X.THR
    public InterfaceC09530Lf A0B() {
        return this.A07.A08.A0B();
    }

    @Override // p000X.THR
    public void A0C() {
        C11000Sk c11000Sk = this.A07;
        c11000Sk.A00--;
    }

    @Override // p000X.THR
    public void A0D() {
        this.A07.A00++;
    }

    @Override // p000X.THR
    public void A0E(InterfaceC10960Sg interfaceC10960Sg) {
        C24750yX.A0K(interfaceC10960Sg, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
        this.A04.add(interfaceC10960Sg);
    }

    @Override // p000X.THR
    public void A0F(InterfaceC10960Sg interfaceC10960Sg) {
        Set<Set> set = this.A00;
        if (set != null) {
            for (Set set2 : set) {
                C24750yX.A0K(interfaceC10960Sg, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set2.remove(((C11000Sk) interfaceC10960Sg).A0I);
            }
        }
        C07260Aa.A00(this.A04).remove(interfaceC10960Sg);
    }

    @Override // p000X.THR
    public void A0G(InterfaceC60165UBv interfaceC60165UBv) {
        C11000Sk c11000Sk = this.A07;
        THR thr = c11000Sk.A08;
        thr.A0G(c11000Sk.A0v());
        thr.A0G(interfaceC60165UBv);
    }

    @Override // p000X.THR
    public void A0H(InterfaceC60165UBv interfaceC60165UBv) {
        this.A07.A08.A0H(interfaceC60165UBv);
    }

    @Override // p000X.THR
    public void A0I(InterfaceC60165UBv interfaceC60165UBv) {
        this.A07.A08.A0I(interfaceC60165UBv);
    }

    @Override // p000X.THR
    public void A0J(InterfaceC60165UBv interfaceC60165UBv, Function2 function2) {
        this.A07.A08.A0J(interfaceC60165UBv, function2);
    }

    @Override // p000X.THR
    public void A0K(Set set) {
        Set setA0x = this.A00;
        if (setA0x == null) {
            setA0x = AnonymousClass001.A0x();
            this.A00 = setA0x;
        }
        setA0x.add(set);
    }

    @Override // p000X.THR
    public boolean A0L() {
        return this.A07.A08.A0L();
    }

    @Override // p000X.THR
    public boolean A0M() {
        return this.A05;
    }

    @Override // p000X.THR
    public boolean A0N() {
        return this.A06;
    }

    public final Set A0O() {
        return this.A04;
    }

    public final void A0P() {
        Set<C11000Sk> set = this.A04;
        if (set.isEmpty()) {
            return;
        }
        Set set2 = this.A00;
        if (set2 != null) {
            for (C11000Sk c11000Sk : set) {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c11000Sk.A0I);
                }
            }
        }
        set.clear();
    }

    @Override // p000X.THR
    public UE0 A0A() {
        return A01();
    }

    public final void A0Q(UE0 ue0) {
        A03(ue0);
    }
}
