package p000X;

import android.graphics.Point;
import android.util.Pair;
import java.util.List;
import java.util.Set;

/* renamed from: X.2Gl */
/* loaded from: classes2.dex */
public final class C49602Gl implements C4D3 {
    public Point A00 = new Point(0, 0);
    public C41681s6 A01;
    public InterfaceC44806L6l A02;
    public InterfaceC44806L6l A03;
    public C4BD A04;
    public C20H A05;
    public boolean A06;
    public List A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final C466223j A0B;
    public final C49592Gk A0C;
    public final Set A0D;
    public final boolean A0E;

    public C49602Gl(C41681s6 c41681s6, InterfaceC44806L6l interfaceC44806L6l, C466223j c466223j, C4BD c4bd, C20H c20h, C49592Gk c49592Gk, Set set, int i, int i2, int i3, boolean z) {
        this.A0A = i;
        this.A0B = c466223j;
        this.A08 = i2;
        this.A09 = i3;
        this.A0E = z;
        this.A0C = c49592Gk;
        this.A0D = set;
        this.A05 = c20h;
        this.A04 = c4bd;
        this.A01 = c41681s6;
        this.A03 = interfaceC44806L6l;
    }

    @Override // p000X.C4D3
    public C466223j Acy() {
        return this.A0B;
    }

    @Override // p000X.C4D3
    public List Amr() {
        return this.A07;
    }

    @Override // p000X.C4D3
    public int Avs() {
        return this.A08;
    }

    @Override // p000X.C4D3
    public int BBE() {
        return this.A09;
    }

    @Override // p000X.C4D3
    public int BL1() {
        return this.A0A;
    }

    @Override // p000X.C4D3
    public C20H BL3() {
        C20H c20h = this.A05;
        if (c20h != null) {
            return c20h;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.C4D3
    public boolean BUy() {
        return this.A0E;
    }

    @Override // p000X.C4D3
    public boolean BXu() {
        C4BD c4bd = this.A04;
        return c4bd != null && c4bd.A08;
    }

    @Override // p000X.C4D3
    public void ClP(C89744Gn c89744Gn, String str) {
        C24750yX.A0I(str, c89744Gn);
        List listA0t = this.A07;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
        }
        this.A07 = listA0t;
        listA0t.add(new Pair(str, c89744Gn));
    }
}
