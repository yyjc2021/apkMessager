package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rsys.call.gen.CallModel;

/* loaded from: classes5.dex */
public final class AAZ implements InterfaceC44421KwP {
    public final /* synthetic */ C1917591s A00;
    public final /* synthetic */ String A01;

    public AAZ(C1917591s c1917591s, String str) {
        this.A00 = c1917591s;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCN(String str, Throwable th) {
        C24750yX.A0G(str, 0);
        C1917591s c1917591s = this.A00;
        if (str.equals(c1917591s.A01)) {
            C133746Pz c133746Pz = (C133746Pz) C273418w.A0D(c1917591s.A09);
            C152387Av c152387Av = new C152387Av(2132032471);
            c152387Av.A00 = 48;
            c133746Pz.A01(c152387Av);
            c1917591s.A01 = null;
        }
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCq(EffectItem effectItem) {
        AbstractC186988qx abstractC186988qx;
        CallModel callModelA01;
        C24750yX.A0G(effectItem, 0);
        String str = ((BaseItem) effectItem).A09;
        C1917591s c1917591s = this.A00;
        if (C24750yX.areEqual(str, c1917591s.A01)) {
            String str2 = this.A01;
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null && (abstractC186988qx = AbstractC165607oQ.A0u(c80113nmA00).A00) != null && (callModelA01 = C8QN.A01(abstractC186988qx)) != null && C8R2.A0K(callModelA01)) {
                if (((C8BV) C273418w.A0D(c1917591s.A07)).A01(c1917591s.A04, C0RG.A00)) {
                    C8MG c8mg = (C8MG) C273418w.A0D(c1917591s.A08);
                    Context context = c1917591s.A03;
                    C24750yX.A0B(context);
                    Intent intentA00 = c8mg.A00(context, C8MK.A03, c80113nmA00.A04).A00();
                    intentA00.putExtra("APPLY_EFFECT_ID", ((BaseItem) effectItem).A09);
                    intentA00.putExtra("EFFECT_CRYPTO_HASH", str2);
                    intentA00.putExtra("EFFECT_TRIGGER", "TEST_APPLICATION");
                    AbstractC10200Or.A09(context, intentA00);
                }
            }
            AbstractC165627oS.A0O(c1917591s.A06).A0B(effectItem, !AnonymousClass001.A1O(str2.length()));
            c1917591s.A01 = null;
        }
    }
}
