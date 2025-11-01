package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView;

/* renamed from: X.74L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74L implements InterfaceC30531Og {
    public final int A00 = R.id._name_removed__res_0x7f0b0f02;
    public final C143916ny A01;

    public C74L(InterfaceC165507o6 interfaceC165507o6) {
        this.A01 = interfaceC165507o6.BLg();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C143916ny c143916ny;
        ViewGroup viewGroup;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case 120335550:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                    C143916ny c143916ny2 = this.A01;
                    ((C1CI) c143916ny2.A03.A00.get()).A01();
                    c143916ny2.A02 = true;
                    return;
                }
                throw C18P.A0c(str);
            case 728810746:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroyView")) {
                    c143916ny = this.A01;
                    ((C1CI) c143916ny.A03.A00.get()).A01();
                    S3Y s3y = c143916ny.A01;
                    if (s3y != null) {
                        s3y.A00();
                    }
                    ViewGroup viewGroup2 = c143916ny.A00;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(c143916ny.A01);
                    }
                    viewGroup = null;
                    c143916ny.A01 = null;
                    break;
                }
                throw C18P.A0c(str);
            case 763992870:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
                    OnCreateView onCreateView = (OnCreateView) interfaceC872644c;
                    C24750yX.A0G(onCreateView, 0);
                    c143916ny = this.A01;
                    View viewRequireViewById = onCreateView.A00.requireViewById(R.id._name_removed__res_0x7f0b0f02);
                    C24750yX.A0C(viewRequireViewById);
                    viewGroup = (ViewGroup) viewRequireViewById;
                    C24750yX.A0G(viewGroup, 0);
                    ((C1CI) c143916ny.A03.A00.get()).A01();
                    break;
                }
                throw C18P.A0c(str);
            case 875530260:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                    C143916ny c143916ny3 = this.A01;
                    ((C1CI) c143916ny3.A03.A00.get()).A01();
                    c143916ny3.A02 = false;
                    S3Y s3y2 = c143916ny3.A01;
                    if (s3y2 != null) {
                        s3y2.A00();
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        c143916ny.A00 = viewGroup;
    }
}
