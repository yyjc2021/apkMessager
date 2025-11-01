package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.location.Address;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.facebook.fbui.widget.contentview.ContentView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LJF extends ArrayAdapter {
    public int A00;
    public Drawable A01;
    public C45801zo A02;
    public ImmutableList A03;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            return 0;
        }
        return immutableList.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        ImmutableList immutableList = this.A03;
        C06D.A02(immutableList);
        String addressLine = ((Address) immutableList.get(i)).getAddressLine(1);
        return addressLine == null ? "" : addressLine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        ContentView contentView = (ContentView) view;
        ContentView contentView2 = contentView;
        if (contentView == null) {
            contentView2 = (ContentView) ECF.A0C(LayoutInflater.from(getContext()), viewGroup, C01932._name_removed__res_0x7f1e0051);
        }
        C06D.A02(this.A03);
        contentView2.A05.A0B(((Address) this.A03.get(i)).getThoroughfare());
        contentView2.requestLayout();
        contentView2.invalidate();
        contentView2.A04.A0B(AbstractC10760Rg.A12(((Address) this.A03.get(i)).getLocality(), ", ", ((Address) this.A03.get(i)).getAdminArea(), " ", ((Address) this.A03.get(i)).getPostalCode()));
        contentView2.requestLayout();
        contentView2.invalidate();
        Drawable drawable = this.A01;
        Drawable drawable2 = drawable;
        if (drawable == null) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Context context = getContext();
            EnumC41571rt enumC41571rt = EnumC41571rt.A1A;
            C41611rx c41611rx = C41601rw.A02;
            shapeDrawable.setColorFilter(c41611rx.A03(context, enumC41571rt), PorterDuff.Mode.SRC);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.A02.A01(C01903.fb_ic_pin_24, c41611rx.A01(getContext()))});
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
            layerDrawable.setLayerInset(1, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            this.A01 = layerDrawable;
            drawable2 = layerDrawable;
        }
        contentView2.A0H(drawable2);
        return contentView2;
    }
}
