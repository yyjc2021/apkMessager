package p000X;

import android.content.Context;
import android.os.Looper;

/* loaded from: classes9.dex */
public final class O0S implements InterfaceC163837l8 {

    /* renamed from: $t */
    public final int f2964$t;
    public final Object A00;
    public final Object A01;

    public O0S(Context context, InterfaceC44480KxM interfaceC44480KxM, int i) {
        this.f2964$t = i;
        this.A01 = context;
        this.A00 = interfaceC44480KxM;
    }

    private void A00(AbstractC36793HdN abstractC36793HdN) {
        C24750yX.A0G(abstractC36793HdN, 0);
        if (abstractC36793HdN instanceof C39371Ins) {
            ODL odl = new ODL((Context) this.A01, ((C39371Ins) abstractC36793HdN).A00, (InterfaceC44480KxM) this.A00);
            if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                odl.run();
            } else {
                LEC.A00.post(odl);
            }
            InterfaceC164817mo interfaceC164817mo = GPN.A01;
            if (interfaceC164817mo != null) {
                interfaceC164817mo.Cp7(this);
            }
            InterfaceC164817mo interfaceC164817mo2 = GPN.A01;
            if (interfaceC164817mo2 != null) {
                interfaceC164817mo2.destroy();
            }
        }
    }

    private void A01(AbstractC36793HdN abstractC36793HdN) {
        C24750yX.A0G(abstractC36793HdN, 0);
        if (abstractC36793HdN instanceof C39371Ins) {
            ODM odm = new ODM((Context) this.A01, ((C39371Ins) abstractC36793HdN).A00, (InterfaceC44480KxM) this.A00);
            if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                odm.run();
            } else {
                LEC.A00.post(odm);
            }
            InterfaceC164817mo interfaceC164817mo = GPN.A00;
            if (interfaceC164817mo != null) {
                interfaceC164817mo.Cp7(this);
            }
            InterfaceC164817mo interfaceC164817mo2 = GPN.A00;
            if (interfaceC164817mo2 != null) {
                interfaceC164817mo2.destroy();
            }
        }
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClC(Object obj) {
        AbstractC36793HdN abstractC36793HdN = (AbstractC36793HdN) obj;
        if (this.f2964$t != 0) {
            A01(abstractC36793HdN);
        } else {
            A00(abstractC36793HdN);
        }
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClG(Object obj) {
        AbstractC36793HdN abstractC36793HdN = (AbstractC36793HdN) obj;
        if (this.f2964$t != 0) {
            if (abstractC36793HdN != null) {
                A01(abstractC36793HdN);
            }
        } else if (abstractC36793HdN != null) {
            A00(abstractC36793HdN);
        }
    }
}
