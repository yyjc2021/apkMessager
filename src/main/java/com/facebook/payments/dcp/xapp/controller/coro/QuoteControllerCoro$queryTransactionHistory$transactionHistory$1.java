package com.facebook.payments.dcp.xapp.controller.coro;

import org.json.JSONObject;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22714AqG;
import p000X.AnonymousClass001;
import p000X.BRR;
import p000X.BTP;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0PP;
import p000X.C104664vI;
import p000X.C28997Dkn;
import p000X.C29977E3s;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC162687jB;
import p000X.OYk;

/* loaded from: classes6.dex */
public final class QuoteControllerCoro$queryTransactionHistory$transactionHistory$1 implements InterfaceC162687jB {
    public final /* synthetic */ QuoteControllerCoro A00;
    public final /* synthetic */ BRR A01;

    public QuoteControllerCoro$queryTransactionHistory$transactionHistory$1(QuoteControllerCoro quoteControllerCoro, BRR brr) {
        this.A00 = quoteControllerCoro;
        this.A01 = brr;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    @Override // p000X.InterfaceC162687jB
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object CQF(BTP btp, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C28997Dkn c28997Dkn;
        if (C28997Dkn.A00(0, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (btp != null) {
                C104664vI c104664vI = this.A00.A02;
                BRR brr = this.A01;
                OYk oYk = (OYk) btp.A00;
                if (oYk != null) {
                    ((AbstractC22714AqG) c104664vI.A02).A00.A07.A00(oYk);
                }
                String str = btp.A02;
                if (str != null) {
                    String str2 = brr.A05;
                    JSONObject jSONObject = str2 == null ? new JSONObject() : new JSONObject(str2);
                    jSONObject.put("priority_sku", str);
                    brr.A05 = jSONObject.toString();
                }
                return btp.A01;
            }
            QuoteControllerCoro quoteControllerCoro = this.A00;
            BRR brr2 = this.A01;
            c28997Dkn.A01 = quoteControllerCoro;
            c28997Dkn.A02 = brr2;
            c28997Dkn.A00 = 1;
            C0PP c0ppA15 = AbstractC22357AkI.A15(c28997Dkn);
            quoteControllerCoro.A03.A02(quoteControllerCoro.A03(), brr2.A0A, brr2.A0B, new C29977E3s(c0ppA15, 26));
            objA00 = c0ppA15.A00();
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return objA00;
    }
}
