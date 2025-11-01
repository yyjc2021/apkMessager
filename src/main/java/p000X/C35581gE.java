package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35581gE {
    public static final C35581gE A05;
    public final C33901cz A00;
    public final ImmutableList A01;
    public final C0K4 A02;
    public final boolean A03;
    public final C0K4 A04;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        A05 = new C35581gE(c33901cz, immutableListM410of, false);
    }

    public C35581gE(C33901cz c33901cz, ImmutableList immutableList, boolean z) {
        C24750yX.A0G(immutableList, 1);
        this.A01 = immutableList;
        this.A00 = c33901cz;
        this.A03 = z;
        this.A04 = AnonymousClass016.A01(new C2r6(this, 48));
        this.A02 = AnonymousClass016.A01(new C2r6(this, 47));
    }

    public final ImmutableList A00() {
        return (ImmutableList) this.A04.getValue();
    }

    public final boolean A01() {
        ImmutableList immutableList = this.A01;
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (((InterfaceC877646s) it.next()).BRH()) {
                    return true;
                }
            }
        }
        return false;
    }

    public String toString() {
        return (String) this.A02.getValue();
    }
}
