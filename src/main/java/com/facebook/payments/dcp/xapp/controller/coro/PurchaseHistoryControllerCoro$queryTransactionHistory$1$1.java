package com.facebook.payments.dcp.xapp.controller.coro;

import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C155817Qt;
import p000X.C23000AvB;
import p000X.EnumC46557MFk;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC162687jB;
import p000X.NGU;

/* loaded from: classes6.dex */
public final class PurchaseHistoryControllerCoro$queryTransactionHistory$1$1 implements InterfaceC162687jB {
    public final /* synthetic */ NGU A00;
    public final /* synthetic */ EnumC46557MFk A01;
    public final /* synthetic */ PurchaseHistoryControllerCoro A02;
    public final /* synthetic */ Function1 A03;

    public PurchaseHistoryControllerCoro$queryTransactionHistory$1$1(NGU ngu, EnumC46557MFk enumC46557MFk, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, Function1 function1) {
        this.A03 = function1;
        this.A02 = purchaseHistoryControllerCoro;
        this.A00 = ngu;
        this.A01 = enumC46557MFk;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    @Override // p000X.InterfaceC162687jB
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object CQF(C155817Qt c155817Qt, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(9, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 9);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (c155817Qt != null) {
                this.A03.invoke(c155817Qt);
            } else {
                PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = this.A02;
                NGU ngu = this.A00;
                EnumC46557MFk enumC46557MFk = this.A01;
                Function1 function1 = this.A03;
                c23000AvB.A00 = 1;
                if (purchaseHistoryControllerCoro.A01(ngu, enumC46557MFk, c23000AvB, function1) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
