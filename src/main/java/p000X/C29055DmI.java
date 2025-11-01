package p000X;

import java.util.List;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmI */
/* loaded from: classes6.dex */
public final class C29055DmI extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f1475$t;
    public Object A00;
    public boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29055DmI(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.f1475$t = i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0002. Please report as an issue. */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zA1U;
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        boolean zA1U2;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i2;
        C29055DmI c29055DmI;
        switch (this.f1475$t) {
            case 0:
                zA1U2 = AnonymousClass001.A1U(obj);
                interfaceC09350Kg2 = (InterfaceC09350Kg) obj3;
                i2 = 0;
                c29055DmI = new C29055DmI(i2, interfaceC09350Kg2);
                c29055DmI.A01 = zA1U2;
                c29055DmI.A00 = obj2;
                break;
            case 1:
                zA1U2 = AnonymousClass001.A1U(obj);
                interfaceC09350Kg2 = (InterfaceC09350Kg) obj3;
                i2 = 1;
                c29055DmI = new C29055DmI(i2, interfaceC09350Kg2);
                c29055DmI.A01 = zA1U2;
                c29055DmI.A00 = obj2;
                break;
            case 2:
                zA1U = AnonymousClass001.A1U(obj2);
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 2;
                c29055DmI = new C29055DmI(i, interfaceC09350Kg);
                c29055DmI.A00 = obj;
                c29055DmI.A01 = zA1U;
                break;
            case 3:
                zA1U = AnonymousClass001.A1U(obj2);
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 3;
                c29055DmI = new C29055DmI(i, interfaceC09350Kg);
                c29055DmI.A00 = obj;
                c29055DmI.A01 = zA1U;
                break;
            case 4:
                zA1U = AnonymousClass001.A1U(obj2);
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 4;
                c29055DmI = new C29055DmI(i, interfaceC09350Kg);
                c29055DmI.A00 = obj;
                c29055DmI.A01 = zA1U;
                break;
            default:
                zA1U = AnonymousClass001.A1U(obj2);
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 5;
                c29055DmI = new C29055DmI(i, interfaceC09350Kg);
                c29055DmI.A00 = obj;
                c29055DmI.A01 = zA1U;
                break;
        }
        return c29055DmI.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        List list;
        boolean z;
        int i;
        switch (this.f1475$t) {
            case 0:
                C0AX.A01(obj);
                return new BTN(this.A01, (List) this.A00, 3);
            case 1:
                C0AX.A01(obj);
                boolean z2 = this.A01;
                return C18N.A17(Boolean.valueOf(z2), this.A00);
            case 2:
                C0AX.A01(obj);
                return AbstractC22357AkI.A13(this.A00, this.A01);
            case 3:
                C0AX.A01(obj);
                list = (List) this.A00;
                z = this.A01;
                i = 8;
                break;
            case 4:
                C0AX.A01(obj);
                list = (List) this.A00;
                z = this.A01;
                i = 15;
                break;
            default:
                C0AX.A01(obj);
                List list2 = (List) this.A00;
                boolean z3 = this.A01;
                C24750yX.A0G(list2, 1);
                C26126CSx c26126CSx = new C26126CSx();
                c26126CSx.A00 = list2;
                c26126CSx.A01 = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26126CSx;
        }
        return new BTN(list, i, z);
    }
}
