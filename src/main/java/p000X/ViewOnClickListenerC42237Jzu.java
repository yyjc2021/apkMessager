package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jzu */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42237Jzu implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2310$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public ViewOnClickListenerC42237Jzu(int i, int i2, Object obj, Object obj2) {
        this.f2310$t = i2;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0035  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        int i2;
        InterfaceC44115KrL interfaceC44115KrL;
        switch (this.f2310$t) {
            case 0:
                iA05 = C0DX.A05(-400022206);
                ILU ilu = (ILU) this.A02;
                C2JG c2jg = (C2JG) this.A01;
                Integer numValueOf = Integer.valueOf(this.A00);
                c2jg.A03(numValueOf);
                C44101wk c44101wk = ilu.A01.A00;
                if (c44101wk.A0V() != null) {
                    c44101wk.A0S(AbstractC22360AkL.A0S(numValueOf), "updateState:DogfoodingAssistantBottomSheetSection.updateSelectedIndexState");
                }
                i = -1604171323;
                break;
            case 1:
                iA05 = AbstractC165627oS.A09(view, -1044797571);
                C173998Ak c173998Ak = (C173998Ak) this.A02;
                C82c c82c = c173998Ak.A01;
                if (c82c != null) {
                    int i3 = this.A00;
                    View.OnClickListener onClickListenerA00 = c82c.A00((ThreadKey) this.A01, i3);
                    if (onClickListenerA00 != null) {
                        onClickListenerA00.onClick(view);
                    }
                    Function1 function1 = (Function1) c173998Ak.A06.get(Integer.valueOf(i3));
                    if (function1 != null) {
                        function1.invoke(null);
                    }
                    c173998Ak.A01(i3);
                    i = -1626105154;
                    break;
                } else {
                    C24750yX.A0O("dismissButtonClickListenerInterface");
                    throw C0RU.createAndThrow();
                }
            case 2:
                iA05 = C0DX.A05(1167287177);
                ((C37499Hru) this.A02).A03.invoke(this.A01, Integer.valueOf(this.A00));
                i = 1419278899;
                break;
            default:
                iA05 = C0DX.A05(-416093170);
                C37504Hrz c37504Hrz = (C37504Hrz) this.A02;
                C37607Htg c37607Htg = c37504Hrz.A03;
                String str = null;
                C37607Htg c37607Htg2 = (C37607Htg) this.A01;
                if (c37607Htg != null) {
                    boolean zEquals = c37607Htg.equals(c37607Htg2);
                    C37607Htg c37607Htg3 = c37504Hrz.A03;
                    if (zEquals) {
                        if (c37607Htg3 != null) {
                            AbstractC93754aD.A17(c37607Htg3.A00);
                        }
                        c37504Hrz.A03 = null;
                        c37504Hrz.A00 = -1;
                        interfaceC44115KrL = c37504Hrz.A02.A00.A01;
                        if (interfaceC44115KrL != null) {
                            ((AttachReceiptPhotoPickerActivity) interfaceC44115KrL).A00 = str;
                        }
                        i = -1837749355;
                        break;
                    } else {
                        if (c37607Htg3 != null) {
                            AbstractC93754aD.A17(c37607Htg3.A00);
                        }
                        c37504Hrz.A03 = c37607Htg2;
                        AbstractC36438HSt.A1A(c37607Htg2.A00);
                        i2 = this.A00;
                        c37504Hrz.A00 = i2;
                        if (i2 >= 0 && i2 < c37504Hrz.A04.size()) {
                            str = (String) c37504Hrz.A04.get(c37504Hrz.A00);
                        }
                        interfaceC44115KrL = c37504Hrz.A02.A00.A01;
                        if (interfaceC44115KrL != null) {
                        }
                        i = -1837749355;
                    }
                } else {
                    c37504Hrz.A03 = c37607Htg2;
                    AbstractC36438HSt.A1A(c37607Htg2.A00);
                    i2 = this.A00;
                    c37504Hrz.A00 = i2;
                    if (i2 >= 0) {
                        str = (String) c37504Hrz.A04.get(c37504Hrz.A00);
                    }
                    interfaceC44115KrL = c37504Hrz.A02.A00.A01;
                    if (interfaceC44115KrL != null) {
                    }
                    i = -1837749355;
                }
        }
        C0DX.A0B(i, iA05);
    }
}
