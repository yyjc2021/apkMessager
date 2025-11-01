package p000X;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.606, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass606 implements InterfaceC56115RwF, InterfaceC55614Rlb, InterfaceC165247nc {
    public boolean A00;
    public final C5MC A01;
    public final Path A02 = new Path();
    public final AnonymousClass607 A03 = new AnonymousClass607();
    public final AnonymousClass601 A04;
    public final String A05;
    public final boolean A06;

    public AnonymousClass606(C5MC c5mc, C5NJ c5nj, AbstractC50929OhB abstractC50929OhB) {
        this.A05 = c5nj.A02;
        this.A06 = c5nj.A03;
        this.A01 = c5mc;
        AnonymousClass601 anonymousClass601 = new AnonymousClass601(c5nj.A01.A00);
        this.A04 = anonymousClass601;
        abstractC50929OhB.A0A(anonymousClass601);
        anonymousClass601.A0B(this);
    }

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        if (obj == InterfaceC127285z9.A02) {
            this.A04.A0C(c50936OhI);
        }
    }

    @Override // p000X.InterfaceC56115RwF
    public Path B4p() {
        if (this.A00 && ((AbstractC50930OhC) this.A04).A02 == null) {
            return this.A02;
        }
        Path path = this.A02;
        path.reset();
        if (this.A06) {
            this.A00 = true;
        } else {
            Path path2 = (Path) this.A04.A06();
            if (path2 != null) {
                path.set(path2);
                path.setFillType(Path.FillType.EVEN_ODD);
                this.A03.A00(path);
                this.A00 = true;
            }
        }
        return path;
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A00 = false;
        this.A01.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        C5NB.A02(this, c127275z8, c127275z82, list, i);
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        ArrayList arrayListA0t = null;
        for (int i = 0; i < list.size(); i++) {
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list.get(i);
            if ((interfaceC163437kS instanceof C60D) && ((C60D) interfaceC163437kS).A03 == C0RG.A00) {
                C60D c60d = (C60D) interfaceC163437kS;
                this.A03.A00.add(c60d);
                c60d.A04.add(this);
            } else if (interfaceC163437kS instanceof C60E) {
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                arrayListA0t.add(interfaceC163437kS);
            }
        }
        this.A04.A02 = arrayListA0t;
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A05;
    }
}
