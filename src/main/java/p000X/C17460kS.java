package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.0kS */
/* loaded from: classes.dex */
public final class C17460kS extends AbstractC09230Jo {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A02 = AtomicIntegerFieldUpdater.newUpdater(C17460kS.class, "consumed$volatile");
    public final boolean A00;
    public final C4CZ A01;
    public volatile /* synthetic */ int consumed$volatile;

    public /* synthetic */ C17460kS(C4CZ c4cz, boolean z) {
        this(C0RG.A00, C0AR.A00, c4cz, -3, z);
    }

    @Override // p000X.AbstractC09230Jo
    public Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        Object objA01 = AbstractC07450Ay.A01(interfaceC09350Kg, this.A01, new C0BA(c4ky), this.A00);
        return objA01 != C0AY.A02 ? C0Es.A00 : objA01;
    }

    @Override // p000X.AbstractC09230Jo
    public C4CZ A07(C4D0 c4d0) {
        if (!this.A00 || A02.getAndSet(this, 1) == 0) {
            return super.A00 == -3 ? this.A01 : super.A07(c4d0);
        }
        throw AnonymousClass001.A0P("ReceiveChannel.consumeAsFlow can be collected just once");
    }

    @Override // p000X.AbstractC09230Jo
    public InterfaceC17500kW A08() {
        return new C17460kS(this.A01, this.A00);
    }

    @Override // p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return new C17460kS(num, interfaceC09530Lf, this.A01, i, this.A00);
    }

    @Override // p000X.AbstractC09230Jo, p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        Object objA03;
        if (super.A00 == -3) {
            boolean z = this.A00;
            if (z && A02.getAndSet(this, 1) != 0) {
                throw AnonymousClass001.A0P("ReceiveChannel.consumeAsFlow can be collected just once");
            }
            objA03 = AbstractC07450Ay.A01(interfaceC09350Kg, this.A01, interfaceC17470kT, z);
        } else {
            objA03 = AbstractC09230Jo.A03(interfaceC09350Kg, interfaceC17470kT, this);
        }
        return objA03 != C0AY.A02 ? C0Es.A00 : objA03;
    }

    @Override // p000X.AbstractC09230Jo
    public String A06() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("channel=");
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }

    public C17460kS(Integer num, InterfaceC09530Lf interfaceC09530Lf, C4CZ c4cz, int i, boolean z) {
        super(num, interfaceC09530Lf, i);
        this.A01 = c4cz;
        this.A00 = z;
        this.consumed$volatile = 0;
    }
}
