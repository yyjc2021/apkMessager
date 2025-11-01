package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fig.deprecated.button.FigButton;
import com.facebook.orca.R;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.p093ui.MediaGridTextLayoutParams;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJG extends ArrayAdapter {
    public InterfaceC76673fl A00;
    public C48043Msd A01;

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return ((SimpleCartItem) getItem(i)).A02.ordinal();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        C46381Lz1 c46381Lz1;
        C46381Lz1 c46381Lz12;
        int i2;
        int i3;
        AbstractC36437HSs.A1Q(this.A00);
        C48043Msd c48043Msd = this.A01;
        SimpleCartItem simpleCartItem = (SimpleCartItem) getItem(i);
        int iOrdinal = simpleCartItem.A02.ordinal();
        if (iOrdinal == 1) {
            String str = simpleCartItem.A08;
            boolean zA0A = AbstractC29281Ij.A0A(str);
            Resources resources = viewGroup.getResources();
            String string = zA0A ? resources.getString(2132030259) : AbstractC93744aC.A0l(resources, str, 2132030258);
            if (view == null) {
                CallerContext callerContext = C46381Lz1.A06;
                c46381Lz1 = new C46381Lz1(viewGroup.getContext());
            } else {
                c46381Lz1 = (C46381Lz1) view;
            }
            c46381Lz1.A00(simpleCartItem, string);
            return c46381Lz1;
        }
        if (iOrdinal == 0) {
            if (view == null) {
                CallerContext callerContext2 = C46381Lz1.A06;
                c46381Lz12 = new C46381Lz1(viewGroup.getContext());
            } else {
                c46381Lz12 = (C46381Lz1) view;
            }
            c46381Lz12.A00(simpleCartItem, null);
            String string2 = viewGroup.getResources().getString(2132030260);
            ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT = new ViewOnClickListenerC48816NbT(c48043Msd, simpleCartItem, 25);
            FigButton figButton = c46381Lz12.A04;
            figButton.setText(string2);
            figButton.setOnClickListener(viewOnClickListenerC48816NbT);
            figButton.setVisibility(0);
            return c46381Lz12;
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            throw AnonymousClass001.A0p();
        }
        C38969IdQ c38969IdQ = view == null ? new C38969IdQ(viewGroup.getContext()) : (C38969IdQ) view;
        Resources resources2 = viewGroup.getResources();
        int i4 = simpleCartItem.A00;
        Integer numValueOf = Integer.valueOf(i4);
        C183928l4 c183928l4 = c48043Msd.A01;
        String quantityString = resources2.getQuantityString(R.plurals._name_removed__res_0x7f12001a, i4, numValueOf, c183928l4.A00(simpleCartItem.A03));
        String str2 = simpleCartItem.A08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA00 = c183928l4.A00(simpleCartItem.A00());
        String str3 = simpleCartItem.A05;
        ImmutableList immutableListM411of = str3 != null ? ImmutableList.m411of((Object) str3) : null;
        MediaGridTextLayoutParams mediaGridTextLayoutParams = new MediaGridTextLayoutParams();
        if (immutableListM411of == null) {
            immutableListM411of = ImmutableList.m410of();
        }
        mediaGridTextLayoutParams.A00 = immutableListM411of;
        mediaGridTextLayoutParams.A04 = str2;
        mediaGridTextLayoutParams.A05 = strA00;
        mediaGridTextLayoutParams.A03 = quantityString;
        mediaGridTextLayoutParams.A02 = null;
        mediaGridTextLayoutParams.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38969IdQ.A00(mediaGridTextLayoutParams);
        String string3 = resources2.getString(2132030261);
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT2 = new ViewOnClickListenerC48816NbT(c48043Msd, simpleCartItem, 26);
        FigButton figButton2 = c38969IdQ.A02;
        if (AbstractC29281Ij.A0A(string3)) {
            i2 = 8;
        } else {
            figButton2.setText(string3);
            figButton2.setOnClickListener(viewOnClickListenerC48816NbT2);
            i2 = 0;
        }
        figButton2.setVisibility(i2);
        String string4 = resources2.getString(2132030263);
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT3 = new ViewOnClickListenerC48816NbT(c48043Msd, simpleCartItem, 27);
        FigButton figButton3 = c38969IdQ.A03;
        if (AbstractC29281Ij.A0A(string4)) {
            i3 = 8;
        } else {
            figButton3.setText(string4);
            figButton3.setOnClickListener(viewOnClickListenerC48816NbT3);
            i3 = 0;
        }
        figButton3.setVisibility(i3);
        return c38969IdQ;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return MHQ.values().length;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return ((SimpleCartItem) getItem(i)).A02.mSelectable;
    }
}
