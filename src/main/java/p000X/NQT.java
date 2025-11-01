package p000X;

import android.content.DialogInterface;
import com.facebook.payments.auth.model.NuxFollowUpAction;

/* loaded from: classes9.dex */
public final class NQT implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f2793$t;
    public final Object A00;
    public final Object A01;

    public NQT(Object obj, Object obj2, int i) {
        this.f2793$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f2793$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                MjL.A00.post(new RunnableC50075OBn((C36624HaZ) this.A00, interfaceC44543KyP));
                break;
            case 1:
                ((DialogInterface.OnClickListener) this.A01).onClick(dialogInterface, -2);
                break;
            default:
                dialogInterface.dismiss();
                ((C48108Mts) this.A00).A02.A00((NuxFollowUpAction) this.A01);
                break;
        }
    }
}
