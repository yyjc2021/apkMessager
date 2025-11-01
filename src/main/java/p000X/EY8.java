package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EY8 extends EY9 {
    public int A00;
    public InterfaceC36424HSe A01;
    public HashMap A06;
    public boolean A07;
    public final C34807Gfe A08;
    public final InterfaceC12750aj A09;
    public final C34808Gff A0A;
    public ImmutableList A03 = ImmutableList.m410of();
    public ImmutableList A02 = ImmutableList.m410of();
    public ImmutableList A05 = ImmutableList.m410of();
    public ImmutableList A04 = ImmutableList.m410of();

    public EY8(C34808Gff c34808Gff, C34807Gfe c34807Gfe, InterfaceC12750aj interfaceC12750aj) {
        this.A0A = c34808Gff;
        this.A08 = c34807Gfe;
        this.A09 = interfaceC12750aj;
    }

    @Override // android.widget.Adapter
    /* renamed from: A00 */
    public InterfaceC36419HRz getItem(int i) {
        return i == this.A05.size() ? AbstractC33506Fql.A00 : (InterfaceC36419HRz) this.A05.get(i);
    }

    public static void A01(EY8 ey8) {
        if (!ey8.A07) {
            ey8.A06 = null;
            return;
        }
        HashMap map = ey8.A06;
        if (map == null) {
            ey8.A06 = AnonymousClass001.A0w();
        } else {
            map.clear();
        }
        FSF fsf = null;
        for (int i = 0; i < ey8.A05.size(); i++) {
            E e = ey8.A05.get(i);
            if (e instanceof C34806Gfd) {
                int i2 = fsf != null ? fsf.A00 + 1 : 0;
                fsf = new FSF();
                fsf.A00 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (fsf == null) {
                    fsf = HRM.A00;
                }
                ey8.A06.put(e, fsf);
            }
        }
    }

    @Override // p000X.HMO
    public void ClI(C34381GKv c34381GKv, CharSequence charSequence) {
        ImmutableList immutableListA01;
        int i;
        int i2;
        Preconditions.checkNotNull(c34381GKv);
        int iIntValue = c34381GKv.A03.intValue();
        if (iIntValue == 0) {
            immutableListA01 = c34381GKv.A01();
        } else {
            if (iIntValue == 1) {
                this.A05 = this.A03;
                A01(this);
                if (getCount() > 0) {
                    i2 = 1285052784;
                    AbstractC17590kg.A00(this, i2);
                } else {
                    i = -1970536569;
                    AbstractC17590kg.A01(this, i);
                }
            }
            immutableListA01 = ImmutableList.m410of();
        }
        this.A02 = immutableListA01;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(this.A04);
        this.A05 = C1C4.A02(builder, immutableListA01);
        A01(this);
        if (getCount() > 0) {
            i2 = -1949308199;
            AbstractC17590kg.A00(this, i2);
        } else {
            i = 798774609;
            AbstractC17590kg.A01(this, i);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000d  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getCount() {
        boolean z;
        InterfaceC36424HSe interfaceC36424HSe = this.A01;
        if (interfaceC36424HSe != null) {
            z = interfaceC36424HSe.BFO() == C0RG.A00;
        }
        int size = this.A05.size();
        return z ? size + 1 : size;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        InterfaceC36419HRz item = getItem(i);
        FL1 fl1 = (FL1) item.A3e(this.A0A, null);
        if (fl1 != null) {
            return fl1.ordinal();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1D(item, "Unknown object type ", sbA0k);
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        InterfaceC36419HRz item = getItem(i);
        View view2 = (View) item.A3e(this.A08, view);
        if (view2 != null) {
            return view2;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1D(item, "Unknown object type ", sbA0k);
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return FL1.values().length;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        InterfaceC36419HRz item = getItem(i);
        if ((item instanceof C34806Gfd) || item == AbstractC33506Fql.A00) {
            return false;
        }
        if (item instanceof EYC) {
            return ((EYC) item).A00;
        }
        return true;
    }
}
