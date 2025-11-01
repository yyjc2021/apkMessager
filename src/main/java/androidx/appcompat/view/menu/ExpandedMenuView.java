package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C0DX;
import p000X.C1072451y;
import p000X.InterfaceC44199Ksh;
import p000X.InterfaceC44200Ksi;
import p000X.K2O;
import p000X.K2Q;

/* loaded from: classes8.dex */
public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, InterfaceC44199Ksh, InterfaceC44200Ksi {
    public static final int[] A01;
    public K2O A00;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842964;
        iArrA1Z[1] = 16843049;
        A01 = iArrA1Z;
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, A01, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c1072451yA0b.A01(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c1072451yA0b.A01(1));
        }
        typedArray.recycle();
    }

    @Override // p000X.InterfaceC44200Ksi
    public void BTu(K2O k2o) {
        this.A00 = k2o;
    }

    @Override // p000X.InterfaceC44199Ksh
    public boolean BUq(K2Q k2q) {
        return this.A00.A0I(k2q, null, 0);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1976257305);
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
        C0DX.A0C(-1898944034, iA06);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        BUq((K2Q) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
