package p000X;

import android.content.Context;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Asa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22842Asa extends AbstractC89014Dc implements C4E5 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Rect A04;
    public C4FK A05;
    public AbstractC36968HgI A06;
    public C27051Co2 A07;
    public List A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;
    public final AbstractC22866Asy A0C;
    public final AbstractC36820Hdo A0D;
    public final long A0E;
    public static final InterfaceC89214Ea A0F = new C22852Ask();
    public static final InterfaceC89214Ea A0M = new C22851Asj();
    public static final InterfaceC89214Ea A0Q = new C22849Ash();
    public static final InterfaceC89214Ea A0R = new C22854Asm();
    public static final InterfaceC89214Ea A0K = new C22853Asl();
    public static final InterfaceC89214Ea A0J = new C22855Asn();
    public static final InterfaceC89214Ea A0L = new C22847Asf();
    public static final InterfaceC89214Ea A0G = new C22857Asp();
    public static final InterfaceC89214Ea A0O = new C22856Aso();
    public static final InterfaceC89214Ea A0H = new C22858Asq();
    public static final InterfaceC89214Ea A0P = new C22859Asr();
    public static final InterfaceC89214Ea A0I = new C22861Ast();
    public static final InterfaceC89214Ea A0N = new C22860Ass();

    public C22842Asa(AbstractC22866Asy abstractC22866Asy, AbstractC36820Hdo abstractC36820Hdo, long j) {
        super(C0RG.A01);
        this.A00 = 0;
        this.A02 = 0;
        this.A0B = true;
        this.A0A = true;
        this.A0E = j;
        this.A0D = abstractC36820Hdo;
        this.A0C = abstractC22866Asy;
        C49452Fw[] c49452FwArr = {new C49452Fw(A0M, this), new C49452Fw(A0F, this), new C49452Fw(A0Q, this), new C49452Fw(A0R, this), new C49452Fw(A0K, this), new C49452Fw(A0J, this), new C49452Fw(A0L, this), new C49452Fw(A0G, this), new C49452Fw(A0O, this), new C49452Fw(A0H, this), new C49452Fw(A0P, this), new C49452Fw(A0I, this), new C49452Fw(A0N, this)};
        int i = 0;
        do {
            A0I(c49452FwArr[i]);
            i++;
        } while (i < 13);
    }

    @Override // p000X.AbstractC89014Dc
    public boolean A0J() {
        return true;
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A0E;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this;
    }

    public void A0O(AbstractC89334Eq abstractC89334Eq) {
        List arrayList = this.A09;
        if (arrayList == null) {
            arrayList = new ArrayList(4);
            this.A09 = arrayList;
        }
        arrayList.add(abstractC89334Eq);
    }

    @Override // p000X.C4E5
    public /* synthetic */ boolean ADZ() {
        return false;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return new C4BM(context);
    }

    @Override // p000X.C4E5
    public /* synthetic */ Object B6a() {
        return getClass();
    }

    @Override // p000X.C4E5
    public /* synthetic */ AbstractC63052tF B6b() {
        return C49382Fo.A00;
    }

    @Override // p000X.C4E5
    public /* synthetic */ C2K3 Byd(int i) {
        return C2K4.A00(this, i);
    }

    @Override // p000X.C4E5
    public /* synthetic */ int Chd() {
        return 3;
    }
}
