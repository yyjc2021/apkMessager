package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "")
/* renamed from: X.Ov3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51539Ov3 extends C4K7 implements InterfaceC56185Rxj {
    public List A00;
    public List A01;
    public boolean A02;
    public final InterfaceC56185Rxj A03;
    public final AbstractC872343z A04;

    /* JADX WARN: Multi-variable type inference failed */
    public C51539Ov3(InterfaceC56185Rxj interfaceC56185Rxj) {
        this.A03 = interfaceC56185Rxj;
        C17700kr c17700kr = C17700kr.A00;
        this.A01 = c17700kr;
        this.A00 = c17700kr;
        this.A04 = new C37530HsP(this);
        super.A0D(((C4K7) interfaceC56185Rxj).A00);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0E(C44C c44c) {
        C51546OvC c51546OvC = (C51546OvC) c44c;
        C24750yX.A0G(c51546OvC, 0);
        Object obj = this.A03;
        C44C c44c2 = c51546OvC.A00;
        if (c44c2 != null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<VH of com.facebook.widget.recyclerview.RecyclerViewAdapterWithHeadersAndFooters>");
            ((C4K7) obj).A0E(c44c2);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
        C51546OvC c51546OvC = (C51546OvC) c44c;
        C24750yX.A0G(c51546OvC, 0);
        Object obj = this.A03;
        C44C c44c2 = c51546OvC.A00;
        if (c44c2 != null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<VH of com.facebook.widget.recyclerview.RecyclerViewAdapterWithHeadersAndFooters>");
            ((C4K7) obj).A0F(c44c2);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ boolean A0G(C44C c44c) {
        return true;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0H(C44C c44c) {
        C51546OvC c51546OvC = (C51546OvC) c44c;
        C24750yX.A0G(c51546OvC, 0);
        Object obj = this.A03;
        C44C c44c2 = c51546OvC.A00;
        if (c44c2 != null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<VH of com.facebook.widget.recyclerview.RecyclerViewAdapterWithHeadersAndFooters>");
            ((C4K7) obj).A0H(c44c2);
        }
    }

    @Override // p000X.C4K7
    public void Bpl(RecyclerView recyclerView) {
        C24750yX.A0G(recyclerView, 0);
        this.A03.Bpl(recyclerView);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C44C c44c2;
        C51546OvC c51546OvC = (C51546OvC) c44c;
        C24750yX.A0G(c51546OvC, 0);
        int size = i - this.A01.size();
        if (size >= 0) {
            InterfaceC56185Rxj interfaceC56185Rxj = this.A03;
            if (size >= interfaceC56185Rxj.getItemCount() || (c44c2 = c51546OvC.A00) == null) {
                return;
            }
            interfaceC56185Rxj.Bro(c44c2, size);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C44C c44cByn;
        C51546OvC c51546OvC;
        int i2;
        List list;
        C24750yX.A0G(viewGroup, 0);
        if (i < 0) {
            if (i % 2 == 0) {
                i2 = ((-i) / 2) - 1;
                list = this.A00;
            } else {
                i2 = -((i + 1) / 2);
                list = this.A01;
            }
            View view = (View) list.get(i2);
            List list2 = C44C.A0J;
            C24750yX.A0G(view, 1);
            c51546OvC = new C51546OvC(view);
            c44cByn = null;
        } else {
            List list3 = C44C.A0J;
            c44cByn = this.A03.Byn(viewGroup, i);
            c51546OvC = new C51546OvC(c44cByn.A0I);
        }
        c51546OvC.A00 = c44cByn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51546OvC;
    }

    @Override // p000X.C4K7
    public void C0G(RecyclerView recyclerView) {
        C24750yX.A0G(recyclerView, 0);
        this.A03.C0G(recyclerView);
    }

    @Override // p000X.C4K7, p000X.InterfaceC55987Rto
    public void Cm8(AbstractC872343z abstractC872343z) {
        C24750yX.A0G(abstractC872343z, 0);
        super.Cm8(abstractC872343z);
        if (this.A02) {
            return;
        }
        this.A03.Cm8(this.A04);
        this.A02 = true;
    }

    @Override // p000X.C4K7, p000X.InterfaceC55987Rto
    public void DGo(AbstractC872343z abstractC872343z) {
        C24750yX.A0G(abstractC872343z, 0);
        super.DGo(abstractC872343z);
        if (!this.A02 || super.A01.A05()) {
            return;
        }
        this.A03.DGo(this.A04);
        this.A02 = false;
    }

    @Override // p000X.InterfaceC55744Rno
    public Object getItem(int i) {
        int size = this.A01.size();
        if (i < size) {
            return null;
        }
        InterfaceC56185Rxj interfaceC56185Rxj = this.A03;
        if (i < interfaceC56185Rxj.getItemCount() + size) {
            return interfaceC56185Rxj.getItem(i - size);
        }
        return null;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size() + this.A03.getItemCount() + this.A00.size();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        int itemCount;
        int size = this.A01.size();
        InterfaceC56185Rxj interfaceC56185Rxj = this.A03;
        int itemCount2 = interfaceC56185Rxj.getItemCount();
        if (i < size) {
            itemCount = (-1) - (i * 2);
        } else {
            int i2 = i - size;
            if (i2 < itemCount2) {
                return interfaceC56185Rxj.getItemId(i2);
            }
            itemCount = (((i - interfaceC56185Rxj.getItemCount()) - this.A01.size()) + 1) * (-2);
        }
        return itemCount;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        int size = this.A01.size();
        InterfaceC56185Rxj interfaceC56185Rxj = this.A03;
        int itemCount = interfaceC56185Rxj.getItemCount();
        if (i < size) {
            return (-1) - (i * 2);
        }
        int i2 = i - size;
        return i2 >= itemCount ? (((i - interfaceC56185Rxj.getItemCount()) - this.A01.size()) + 1) * (-2) : interfaceC56185Rxj.getItemViewType(i2);
    }
}
