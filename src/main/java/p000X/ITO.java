package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITO extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44355KvI A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass713 A06;

    public ITO() {
        super("CountdownTimerComponent");
        this.A01 = 0;
        this.A02 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1932591986:
                C41625Jkg c41625Jkg = ((C38733IWw) AbstractC165617oR.A0K(c89744Gn.A00.A00)).A01;
                C24750yX.A0G(c41625Jkg, 1);
                c41625Jkg.A03.set(false);
                C41625Jkg.A00(c41625Jkg);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 27043910:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s6, 0);
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22361AkM.A0H(0, true), "updateState:CountdownTimerComponent.updateIsExpired");
                    return null;
                }
                return null;
            case 1803022739:
                C41625Jkg c41625Jkg2 = ((C38733IWw) AbstractC165617oR.A0K(c89744Gn.A00.A00)).A01;
                C24750yX.A0G(c41625Jkg2, 1);
                c41625Jkg2.A03.set(true);
                C41625Jkg.A01(c41625Jkg2);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d6  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C38733IWw c38733IWw = (C38733IWw) AbstractC165617oR.A0K(c41681s6);
        InterfaceC164647mX interfaceC164647mX = this.A05;
        AnonymousClass713 anonymousClass713 = this.A06;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        InterfaceC44355KvI interfaceC44355KvI = this.A04;
        C45441zC c45441zC = c38733IWw.A00;
        boolean z = c38733IWw.A02;
        C41625Jkg c41625Jkg = c38733IWw.A01;
        C24750yX.A0J(interfaceC164647mX, anonymousClass713);
        AbstractC93744aC.A1L(c45441zC, 8, c41625Jkg);
        InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) c41625Jkg.A05.getAndSet(interfaceC164647mX);
        if (!interfaceC164647mX.equals(interfaceC164647mX2)) {
            if (c41625Jkg.A03.get()) {
                if (interfaceC164647mX2 != null) {
                    AnonymousClass713 anonymousClass7132 = c41625Jkg.A01;
                    if (anonymousClass7132.A01(interfaceC164647mX) != anonymousClass7132.A01(interfaceC164647mX2)) {
                        C41625Jkg.A01(c41625Jkg);
                    }
                }
            } else if (!c41625Jkg.A01.A01(interfaceC164647mX)) {
                c41625Jkg.A02.execute(new KVS(interfaceC164647mX, c41625Jkg));
            }
        }
        if (z || anonymousClass713.A01(interfaceC164647mX)) {
            return AbstractC22352AkD.A0P();
        }
        c41625Jkg.A06.set(c41681s6.A0E(ITO.class, "CountdownTimerComponent", 27043910));
        C38643ITj c38643ITj = new C38643ITj();
        IJ7 ij7 = new IJ7(c38643ITj, c41681s6, 0, 0);
        ij7.A03 = new String[]{"maxTextSize", "secondsRemaining"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ij7.A02 = bitSetA1D;
        ij7.A01 = c38643ITj;
        ij7.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38643ITj.A03 = interfaceC44355KvI;
        c38643ITj.A02 = c45441zC;
        bitSetA1D.set(1);
        c38643ITj.A00 = i;
        bitSetA1D.set(0);
        c38643ITj.A01 = i2;
        ij7.A0p(36.0f);
        ij7.A0a(i + i3);
        ij7.A20(AnonymousClass277.BOTTOM, i3);
        ij7.A1l(c41681s6.A0C(ITO.class, "CountdownTimerComponent"));
        ij7.A1f(c41681s6.A09(ITO.class, "CountdownTimerComponent"));
        AbstractC88894Cm.A05(ij7.A02, ij7.A03, 2);
        C38643ITj c38643ITj2 = ij7.A01;
        c38643ITj2.A04 = new C45441zC[]{c38643ITj2.A02};
        ij7.A0D();
        return c38643ITj2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38733IWw();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38733IWw c38733IWw = (C38733IWw) abstractC64162vT;
        InterfaceC164647mX interfaceC164647mX = this.A05;
        AnonymousClass713 anonymousClass713 = this.A06;
        C18P.A1K(interfaceC164647mX, anonymousClass713);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
        C45441zC c45441zC = new C45441zC(C18O.A0Z());
        boolean zA02 = anonymousClass713.A02(interfaceC164647mX);
        C24750yX.A0G(scheduledExecutorService, 2);
        C41625Jkg c41625Jkg = new C41625Jkg();
        c41625Jkg.A01 = anonymousClass713;
        c41625Jkg.A02 = scheduledExecutorService;
        c41625Jkg.A00 = c45441zC;
        c41625Jkg.A05 = new AtomicReference();
        c41625Jkg.A04 = new AtomicReference();
        c41625Jkg.A03 = AbstractC93744aC.A10();
        c41625Jkg.A06 = new AtomicReference();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38733IWw.A00 = c45441zC;
        c38733IWw.A01 = c41625Jkg;
        c38733IWw.A02 = zA02;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A05, this.A06, this.A03, Integer.valueOf(this.A01), this.A04, Integer.valueOf(this.A02)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        ITO ito = (ITO) super.makeShallowCopy();
        ito.A03 = AbstractC93754aD.A0R(ito.A03);
        return ito;
    }
}
