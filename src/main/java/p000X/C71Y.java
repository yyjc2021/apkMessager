package p000X;

import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.71Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71Y implements InterfaceC163917lH {
    public final FrameLayout A00;
    public final LifecycleOwner A01;
    public final EB6 A02;
    public final C71Z A03;
    public final Integer A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final boolean A07;
    public final C41681s6 A08;
    public final C141166iz A09;
    public final InterfaceC22548AnS A0A;
    public final C1510271a A0B;
    public final InterfaceC30156EAq A0C;
    public final C146366sS A0D;
    public final Integer A0E;
    public final List A0F;

    public C71Y(FrameLayout frameLayout, LifecycleOwner lifecycleOwner, C41681s6 c41681s6, C141166iz c141166iz, InterfaceC22548AnS interfaceC22548AnS, EB6 eb6, InterfaceC30156EAq interfaceC30156EAq, C146366sS c146366sS, Integer num, Integer num2, List list, boolean z) {
        C24750yX.A0G(interfaceC30156EAq, 1);
        C24750yX.A0G(c41681s6, 3);
        C24750yX.A0G(frameLayout, 4);
        C24750yX.A0G(lifecycleOwner, 5);
        C24750yX.A0G(list, 6);
        this.A0C = interfaceC30156EAq;
        this.A0A = interfaceC22548AnS;
        this.A08 = c41681s6;
        this.A00 = frameLayout;
        this.A01 = lifecycleOwner;
        this.A0F = list;
        this.A09 = c141166iz;
        this.A0E = num;
        this.A0D = c146366sS;
        this.A07 = z;
        this.A02 = eb6;
        this.A04 = num2;
        C71Z c71z = new C71Z();
        this.A03 = c71z;
        this.A0B = new C1510271a(c71z);
        this.A05 = AnonymousClass016.A01(new C186628qL(this, 17));
        this.A06 = AnonymousClass016.A01(new C186628qL(this, 18));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ef  */
    @Override // p000X.InterfaceC163917lH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        Object next;
        C1513172d c1513172d;
        C1GB c479929i;
        C146366sS c146366sS;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(interfaceC1518978u, 1);
        C24750yX.A0G(capabilities, 2);
        AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
        Iterator it = this.A0F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((InterfaceC164367m2) next).BV2(interfaceC1518978u)) {
                    break;
                }
            }
        }
        InterfaceC164367m2 interfaceC164367m2 = (InterfaceC164367m2) next;
        if (interfaceC164367m2 == null) {
            ((C1513172d) this.A05.getValue()).A03(this.A00, interfaceC1518978u);
            return;
        }
        AbstractC93754aD.A14(c137236bs.A00);
        AJB ajb = new AJB(c137236bs);
        InterfaceC30156EAq interfaceC30156EAq = this.A0C;
        interfaceC30156EAq.DI3(interfaceC1518978u);
        C0K4 c0k4 = this.A05;
        ((C1513172d) c0k4.getValue()).A05(new C22612AoW(interfaceC30156EAq.Aqt(), interfaceC30156EAq.Aap()));
        C141166iz c141166iz = this.A09;
        if (c141166iz == null || !c141166iz.A00()) {
            C1GB c1gbAKY = interfaceC164367m2.AKY(this.A08, interfaceC1518978u, ajb);
            C1513172d c1513172d2 = (C1513172d) c0k4.getValue();
            if (c1gbAKY != null) {
                c1513172d2.A03.A01 = AnonymousClass001.A01(this.A06.getValue());
                ((C1513172d) c0k4.getValue()).A06(c1gbAKY);
                ((C1513172d) c0k4.getValue()).A04(interfaceC164367m2.AJq(this.A0B, this.A08, capabilities, interfaceC1518978u, ajb));
                c146366sS = this.A0D;
                if (c146366sS != null) {
                    c146366sS.A00 = (C1513172d) c0k4.getValue();
                }
                ((C1513172d) c0k4.getValue()).A03.A07 = new DZT(ajb, this);
                ((C1513172d) c0k4.getValue()).A02(this.A00, interfaceC1518978u);
            }
            c1513172d2.A03.A01 = 0;
            c1513172d = (C1513172d) c0k4.getValue();
            c479929i = new C479929i();
        } else {
            Integer num = this.A0E;
            if (num == null) {
                throw AnonymousClass002.A05(num, "Cannot render redesigned drawer with search icon ", AnonymousClass001.A0k());
            }
            ((C1513172d) c0k4.getValue()).A03.A01 = AnonymousClass001.A01(this.A06.getValue());
            C1513272e c1513272e = ((C1513172d) c0k4.getValue()).A03;
            c1513272e.A02 = c1513272e.A01;
            c1513172d = (C1513172d) c0k4.getValue();
            int iAap = interfaceC30156EAq.Aap();
            ImmutableList immutableList = anonymousClass704.A01;
            C24750yX.A0C(immutableList);
            int i = anonymousClass704.A00;
            InterfaceC22548AnS interfaceC22548AnS = this.A0A;
            c479929i = new C25130Bqx(ajb, immutableList, i, interfaceC22548AnS.CsH(C0RG.A0Q), interfaceC22548AnS.CsH(C0RG.A0u), iAap, interfaceC22548AnS.CsH(C0RG.A0R), interfaceC22548AnS.CsH(C0RG.A0j), num.intValue());
        }
        c1513172d.A06(c479929i);
        ((C1513172d) c0k4.getValue()).A04(interfaceC164367m2.AJq(this.A0B, this.A08, capabilities, interfaceC1518978u, ajb));
        c146366sS = this.A0D;
        if (c146366sS != null) {
        }
        ((C1513172d) c0k4.getValue()).A03.A07 = new DZT(ajb, this);
        ((C1513172d) c0k4.getValue()).A02(this.A00, interfaceC1518978u);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
