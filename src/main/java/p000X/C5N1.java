package p000X;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5N1, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5N1 {
    public static final C111905Mh A00 = C111905Mh.A01("k", "x", "y");

    public static C5N4 A00(C111875Me c111875Me, C7BF c7bf) {
        ArrayList arrayList = new ArrayList();
        if (c7bf.A0E() == C0RG.A00) {
            c7bf.A0I();
            while (c7bf.A0Q()) {
                boolean z = false;
                if (c7bf.A0E() == C0RG.A0C) {
                    z = true;
                }
                arrayList.add(new C5N3(c111875Me, AbstractC112045Mv.A01(c111875Me, C5N2.A00, c7bf, AbstractC111935Mk.A00(), z, false)));
            }
            c7bf.A0K();
            AbstractC112035Mu.A01(arrayList);
        } else {
            arrayList.add(new C112065Mx(AbstractC112055Mw.A02(c7bf, AbstractC111935Mk.A00())));
        }
        return new C5N4(arrayList);
    }

    public static InterfaceC164097lZ A01(C111875Me c111875Me, C7BF c7bf) throws EOFException {
        c7bf.A0J();
        C5N4 c5n4A00 = null;
        final C5N0 c5n0A01 = null;
        final C5N0 c5n0A012 = null;
        boolean z = false;
        while (c7bf.A0E() != C0RG.A0N) {
            int iA0D = c7bf.A0D(A00);
            if (iA0D == 0) {
                c5n4A00 = A00(c111875Me, c7bf);
            } else if (iA0D != 1) {
                if (iA0D != 2) {
                    c7bf.A0M();
                    c7bf.A0N();
                } else if (c7bf.A0E() != C0RG.A0j) {
                    c5n0A012 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                } else {
                    c7bf.A0N();
                    z = true;
                }
            } else if (c7bf.A0E() != C0RG.A0j) {
                c5n0A01 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
            } else {
                c7bf.A0N();
                z = true;
            }
        }
        c7bf.A0L();
        if (z) {
            c111875Me.A02("Lottie doesn't support expressions.");
        }
        return c5n4A00 == null ? new InterfaceC164097lZ(c5n0A01, c5n0A012) { // from class: X.5N8
            public final C5N0 A00;
            public final C5N0 A01;

            {
                this.A00 = c5n0A01;
                this.A01 = c5n0A012;
            }

            @Override // p000X.InterfaceC164097lZ
            public AbstractC50930OhC AJX() {
                return new C127715zy(new C127705zx(this.A00.A00), new C127705zx(this.A01.A00));
            }

            @Override // p000X.InterfaceC164097lZ
            public List Av9() {
                throw AnonymousClass001.A0q("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
            }

            @Override // p000X.InterfaceC164097lZ
            public boolean BbT() {
                return this.A00.BbT() && this.A01.BbT();
            }
        } : c5n4A00;
    }
}
