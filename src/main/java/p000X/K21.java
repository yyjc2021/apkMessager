package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class K21 implements InterfaceC44602KzM, AdapterView.OnItemClickListener {
    public int A00;
    public Context A01;
    public LayoutInflater A02;
    public ExpandedMenuView A03;
    public C37279HmK A04;
    public K2O A05;
    public InterfaceC44406KwA A06;

    @Override // p000X.InterfaceC44602KzM
    public boolean AGl(K2Q k2q) {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean ASq(K2Q k2q) {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean AUu() {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public void BTd(Context context, K2O k2o) {
        if (this.A01 != null) {
            this.A01 = context;
            if (this.A02 == null) {
                this.A02 = LayoutInflater.from(context);
            }
        }
        this.A05 = k2o;
        C37279HmK c37279HmK = this.A04;
        if (c37279HmK != null) {
            AbstractC17590kg.A00(c37279HmK, -31315371);
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public void Bvy(K2O k2o, boolean z) {
        InterfaceC44406KwA interfaceC44406KwA = this.A06;
        if (interfaceC44406KwA != null) {
            interfaceC44406KwA.Bvy(k2o, z);
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean CXQ(SubMenuC37368Hor subMenuC37368Hor) {
        if (!subMenuC37368Hor.hasVisibleItems()) {
            return false;
        }
        DialogInterfaceOnClickListenerC42097JvQ dialogInterfaceOnClickListenerC42097JvQ = new DialogInterfaceOnClickListenerC42097JvQ();
        dialogInterfaceOnClickListenerC42097JvQ.A02 = subMenuC37368Hor;
        Context context = subMenuC37368Hor.A0M;
        HT8 ht8 = new HT8(context);
        C40243J6g c40243J6g = ht8.A00;
        Context context2 = c40243J6g.A03;
        K21 k21 = new K21();
        k21.A00 = C01932._name_removed__res_0x7f1e0028;
        k21.A01 = context2;
        k21.A02 = LayoutInflater.from(context2);
        dialogInterfaceOnClickListenerC42097JvQ.A01 = k21;
        k21.A06 = dialogInterfaceOnClickListenerC42097JvQ;
        subMenuC37368Hor.A08(context, k21);
        K21 k212 = dialogInterfaceOnClickListenerC42097JvQ.A01;
        C37279HmK c37279HmK = k212.A04;
        if (c37279HmK == null) {
            c37279HmK = new C37279HmK(k212);
            k212.A04 = c37279HmK;
        }
        c40243J6g.A0G = c37279HmK;
        c40243J6g.A07 = dialogInterfaceOnClickListenerC42097JvQ;
        View view = subMenuC37368Hor.A02;
        if (view != null) {
            c40243J6g.A0E = view;
        } else {
            c40243J6g.A0C = ((K2O) subMenuC37368Hor).A01;
            ht8.A0P(subMenuC37368Hor.A05);
        }
        c40243J6g.A0A = dialogInterfaceOnClickListenerC42097JvQ;
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = ht8.A0L();
        dialogInterfaceOnClickListenerC42097JvQ.A00 = dialogInterfaceC37358HogA0L;
        dialogInterfaceC37358HogA0L.setOnDismissListener(dialogInterfaceOnClickListenerC42097JvQ);
        WindowManager.LayoutParams attributes = dialogInterfaceOnClickListenerC42097JvQ.A00.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnClickListenerC42097JvQ.A00.show();
        InterfaceC44406KwA interfaceC44406KwA = this.A06;
        if (interfaceC44406KwA == null) {
            return true;
        }
        interfaceC44406KwA.CIQ(subMenuC37368Hor);
        return true;
    }

    @Override // p000X.InterfaceC44602KzM
    public void Cwo(InterfaceC44406KwA interfaceC44406KwA) {
        this.A06 = interfaceC44406KwA;
    }

    @Override // p000X.InterfaceC44602KzM
    public void DIW() {
        C37279HmK c37279HmK = this.A04;
        if (c37279HmK != null) {
            AbstractC17590kg.A00(c37279HmK, 397662761);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        K2O k2o = this.A05;
        C37279HmK c37279HmK = this.A04;
        K2O k2o2 = c37279HmK.A01.A05;
        k2o2.A05();
        ArrayList arrayList = k2o2.A08;
        int i2 = c37279HmK.A00;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        k2o.A0I(AbstractC36435HSq.A0n(arrayList, i), this, 0);
    }
}
