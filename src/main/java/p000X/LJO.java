package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.facebook.browser.lite.chrome.widgets.menu.MenuItemNavigationView;
import com.facebook.browser.lite.chrome.widgets.menu.MenuItemTextView;
import com.facebook.browser.lite.chrome.widgets.menu.lite.LEMenuItemTopItemView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class LJO extends BaseAdapter implements ListAdapter {
    public Context A00;
    public OTE A01;
    public ArrayList A02;
    public boolean A03;

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A02.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.A02.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0102 A[PHI: r0 r12
      0x0102: PHI (r0v60 android.view.View) = (r0v54 android.view.View), (r0v69 android.view.View) binds: [B:45:0x00fe, B:21:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r12v9 android.view.View) = (r12v18 android.view.View), (r12v19 android.view.View) binds: [B:45:0x00fe, B:21:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0016  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        EnumC41571rt enumC41571rt;
        int i2;
        View viewRequireViewById;
        View view2;
        View view3;
        View view4;
        NLh nLh = (NLh) getItem(i);
        Context context = this.A00;
        AbstractC44812L6r.A1F(context);
        String str = nLh.A02;
        switch (str.hashCode()) {
            case -476447627:
                if (str.equals("fb_browser_footer")) {
                    View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00d5, viewGroup, false);
                    TextView textViewA0B = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b08df);
                    int i3 = nLh.A01;
                    if (i3 > 0) {
                        Pattern pattern = AbstractC48728NNx.A01;
                        textViewA0B.setTextAppearance(i3);
                    }
                    view2 = viewInflate;
                    if (AbstractC47077Mbv.A00(context)) {
                        C24750yX.A0G(context, 0);
                        C41601rw c41601rwA0e = AbstractC36437HSs.A0e(context);
                        viewInflate.setBackgroundColor(c41601rwA0e.A00(EnumC41571rt.A29));
                        AbstractC44812L6r.A1L(textViewA0B, c41601rwA0e);
                        return viewInflate;
                    }
                } else {
                    boolean z = view instanceof MenuItemTextView;
                    View viewInflate2 = view;
                    if (!z) {
                        viewInflate2 = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00d6, viewGroup, false);
                    }
                    OTE ote = this.A01;
                    boolean z2 = (this.A03 || this.A02.get(getCount() - 1) == nLh) ? false : true;
                    TextView textViewA0B2 = AbstractC165607oQ.A0B(viewInflate2, R.id._name_removed__res_0x7f0b1719);
                    textViewA0B2.setText(nLh.A03);
                    int i4 = nLh.A00;
                    i2 = 0;
                    if (i4 > 0) {
                        textViewA0B2.setCompoundDrawablesWithIntrinsicBounds(i4, 0, 0, 0);
                    }
                    int i5 = nLh.A01;
                    if (i5 > 0) {
                        Pattern pattern2 = AbstractC48728NNx.A01;
                        textViewA0B2.setTextAppearance(i5);
                    }
                    viewInflate2.setOnClickListener(new ViewOnClickListenerC48817NbU(3, ote, viewInflate2, nLh));
                    View viewFindViewById = viewInflate2.findViewById(R.id._name_removed__res_0x7f0b0de3);
                    view2 = viewInflate2;
                    if (viewFindViewById != null) {
                        viewRequireViewById = viewInflate2.requireViewById(R.id._name_removed__res_0x7f0b0de3);
                        view4 = viewInflate2;
                        view3 = viewInflate2;
                        if (!z2) {
                            i2 = 8;
                            view4 = view3;
                        }
                        viewRequireViewById.setVisibility(i2);
                        view2 = view4;
                    }
                }
                return view2;
            case -45951473:
                if (str.equals("le_top_menu")) {
                    boolean z3 = view instanceof LEMenuItemTopItemView;
                    View viewInflate3 = view;
                    if (!z3) {
                        viewInflate3 = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00d8, viewGroup, false);
                    }
                    LEMenuItemTopItemView lEMenuItemTopItemView = (LEMenuItemTopItemView) viewInflate3;
                    OTE ote2 = this.A01;
                    Context context2 = lEMenuItemTopItemView.getContext();
                    C24750yX.A0G(context2, 0);
                    C41601rw c41601rwA0e2 = AbstractC36437HSs.A0e(context2);
                    ArrayList arrayList = nLh.A04;
                    LEMenuItemTopItemView.A00((ImageButton) lEMenuItemTopItemView.requireViewById(R.id._name_removed__res_0x7f0b096c), (NLh) arrayList.get(0), ote2, lEMenuItemTopItemView, c41601rwA0e2);
                    LEMenuItemTopItemView.A00((ImageButton) lEMenuItemTopItemView.requireViewById(R.id._name_removed__res_0x7f0b030c), (NLh) arrayList.get(1), ote2, lEMenuItemTopItemView, c41601rwA0e2);
                    LEMenuItemTopItemView.A00((ImageButton) lEMenuItemTopItemView.requireViewById(R.id._name_removed__res_0x7f0b0314), (NLh) arrayList.get(2), ote2, lEMenuItemTopItemView, c41601rwA0e2);
                    NLh nLh2 = (NLh) arrayList.get(3);
                    ImageButton imageButton = (ImageButton) lEMenuItemTopItemView.requireViewById(R.id._name_removed__res_0x7f0b0313);
                    LEMenuItemTopItemView.A00(imageButton, nLh2, ote2, lEMenuItemTopItemView, c41601rwA0e2);
                    if ((nLh2 instanceof LUO) && ((LUO) nLh2).A00) {
                        imageButton.setImageResource(C01892.fb_ic_bookmark_filled_24);
                        AbstractC44811L6q.A0s(context2, imageButton, C01872._name_removed__res_0x7f180031);
                        view2 = lEMenuItemTopItemView;
                        if (AbstractC47077Mbv.A00(context2)) {
                            enumC41571rt = EnumC41571rt.A2I;
                            imageButton.setColorFilter(c41601rwA0e2.A00(enumC41571rt));
                            return lEMenuItemTopItemView;
                        }
                    } else {
                        imageButton.setImageResource(C01892.fb_ic_bookmark_outline_24);
                        AbstractC44811L6q.A0s(context2, imageButton, C01872._name_removed__res_0x7f180230);
                        view2 = lEMenuItemTopItemView;
                        if (AbstractC47077Mbv.A00(context2)) {
                            enumC41571rt = EnumC41571rt.A1U;
                            imageButton.setColorFilter(c41601rwA0e2.A00(enumC41571rt));
                            return lEMenuItemTopItemView;
                        }
                    }
                }
                return view2;
            case 1862666772:
                if (str.equals("navigation")) {
                    boolean z4 = view instanceof MenuItemNavigationView;
                    View viewInflate4 = view;
                    if (!z4) {
                        viewInflate4 = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00d7, viewGroup, false);
                    }
                    MenuItemNavigationView menuItemNavigationView = (MenuItemNavigationView) viewInflate4;
                    OTE ote3 = this.A01;
                    boolean z5 = !(this.A02.get(getCount() - 1) == nLh);
                    ArrayList arrayList2 = nLh.A04;
                    i2 = 0;
                    NLh nLh3 = (NLh) arrayList2.get(0);
                    ImageButton imageButton2 = (ImageButton) menuItemNavigationView.requireViewById(R.id._name_removed__res_0x7f0b096b);
                    imageButton2.setEnabled(nLh3.A05);
                    if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                        imageButton2.setScaleX(-1.0f);
                    }
                    if (nLh3.A05) {
                        ViewOnClickListenerC48817NbU.A00(imageButton2, ote3, menuItemNavigationView, nLh3, 2);
                    }
                    NLh nLh4 = (NLh) arrayList2.get(1);
                    ImageButton imageButton3 = (ImageButton) menuItemNavigationView.requireViewById(R.id._name_removed__res_0x7f0b096c);
                    imageButton3.setEnabled(nLh4.A05);
                    if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                        imageButton3.setScaleX(-1.0f);
                    }
                    if (nLh4.A05) {
                        ViewOnClickListenerC48817NbU.A00(imageButton3, ote3, menuItemNavigationView, nLh4, 2);
                    }
                    viewRequireViewById = menuItemNavigationView.requireViewById(R.id._name_removed__res_0x7f0b0de3);
                    view4 = menuItemNavigationView;
                    view3 = menuItemNavigationView;
                    if (!z5) {
                    }
                    viewRequireViewById.setVisibility(i2);
                    view2 = view4;
                }
                return view2;
        }
    }
}
