package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC1072351x;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C1072451y;
import p000X.ECF;
import p000X.ECH;
import p000X.InterfaceC44407KwB;
import p000X.K2O;
import p000X.K2Q;

/* loaded from: classes8.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC44407KwB, AbsListView.SelectionBoundsAdjuster {
    public LayoutInflater A00;
    public CheckBox A01;
    public ImageView A02;
    public ImageView A03;
    public ImageView A04;
    public LinearLayout A05;
    public RadioButton A06;
    public TextView A07;
    public TextView A08;
    public K2Q A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public int A0D;
    public Context A0E;
    public Drawable A0F;
    public Drawable A0G;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(getContext(), attributeSet, AbstractC1072351x.A0H, i, 0);
        this.A0F = c1072451yA0b.A01(5);
        TypedArray typedArray = c1072451yA0b.A02;
        this.A0D = typedArray.getResourceId(1, -1);
        this.A0C = typedArray.getBoolean(7, false);
        this.A0E = context;
        this.A0G = c1072451yA0b.A01(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, com.facebook.orca.R.attr._name_removed__res_0x7f040334, 0);
        this.A0B = typedArrayObtainStyledAttributes.hasValue(0);
        typedArray.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // p000X.InterfaceC44407KwB
    public K2Q Aud() {
        return this.A09;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[PHI: r2
      0x00a2: PHI (r2v8 boolean) = (r2v7 boolean), (r2v9 boolean) binds: [B:36:0x007d, B:38:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00eb  */
    @Override // p000X.InterfaceC44407KwB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BTx(K2Q k2q) throws Resources.NotFoundException {
        int i;
        TextView textView;
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        int i2;
        int i3;
        String string;
        this.A09 = k2q;
        setVisibility(AbstractC165627oS.A01(k2q.isVisible() ? 1 : 0));
        CharSequence title = k2q.getTitle();
        TextView textView2 = this.A08;
        if (title != null) {
            textView2.setText(title);
            if (this.A08.getVisibility() != 0) {
                textView = this.A08;
                i = 0;
                textView.setVisibility(i);
            }
        } else {
            i = 8;
            if (textView2.getVisibility() != 8) {
                textView = this.A08;
                textView.setVisibility(i);
            }
        }
        boolean zIsCheckable = k2q.isCheckable();
        if (zIsCheckable || this.A06 != null || this.A01 != null) {
            if ((this.A09.A03 & 4) != 0) {
                if (this.A06 == null) {
                    LayoutInflater layoutInflaterA06 = this.A00;
                    if (layoutInflaterA06 == null) {
                        layoutInflaterA06 = ECH.A06(this);
                        this.A00 = layoutInflaterA06;
                    }
                    RadioButton radioButton = (RadioButton) ECF.A0C(layoutInflaterA06, this, C01932._name_removed__res_0x7f1e0029);
                    this.A06 = radioButton;
                    LinearLayout linearLayout = this.A05;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.A06;
                compoundButton3 = this.A01;
                compoundButton2 = compoundButton3;
            } else {
                if (this.A01 == null) {
                    LayoutInflater layoutInflaterA062 = this.A00;
                    if (layoutInflaterA062 == null) {
                        layoutInflaterA062 = ECH.A06(this);
                        this.A00 = layoutInflaterA062;
                    }
                    CheckBox checkBox = (CheckBox) ECF.A0C(layoutInflaterA062, this, C01932._name_removed__res_0x7f1e0026);
                    this.A01 = checkBox;
                    LinearLayout linearLayout2 = this.A05;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.A01;
                compoundButton2 = compoundButton;
                compoundButton3 = this.A06;
            }
            if (zIsCheckable) {
                compoundButton.setChecked(this.A09.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (compoundButton3 != null && compoundButton3.getVisibility() != 8) {
                    compoundButton3.setVisibility(8);
                }
            } else {
                if (compoundButton2 != null) {
                    compoundButton2.setVisibility(8);
                }
                RadioButton radioButton2 = this.A06;
                if (radioButton2 != null) {
                    radioButton2.setVisibility(8);
                }
            }
        }
        K2O k2o = k2q.A0G;
        if (k2o.A0G()) {
            if ((k2o.A0F() ? k2q.A00 : k2q.A01) != 0) {
                K2Q k2q2 = this.A09;
                K2O k2o2 = k2q2.A0G;
                if (k2o2.A0G()) {
                    boolean zA0F = k2o2.A0F();
                    if ((zA0F ? k2q2.A00 : k2q2.A01) != 0) {
                        i2 = 0;
                        TextView textView3 = this.A07;
                        char c = zA0F ? k2q2.A00 : k2q2.A01;
                        if (c == 0) {
                            string = "";
                        } else {
                            Context context = k2o2.A0M;
                            Resources resources = context.getResources();
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                sbA0k.append(resources.getString(2132017738));
                            }
                            int i4 = k2o2.A0F() ? k2q2.A08 : k2q2.A09;
                            String string2 = resources.getString(2132017734);
                            if ((i4 & 65536) == 65536) {
                                sbA0k.append(string2);
                            }
                            String string3 = resources.getString(2132017730);
                            if ((i4 & 4096) == 4096) {
                                sbA0k.append(string3);
                            }
                            String string4 = resources.getString(2132017729);
                            if ((i4 & 2) == 2) {
                                sbA0k.append(string4);
                            }
                            String string5 = resources.getString(2132017735);
                            if ((i4 & 1) == 1) {
                                sbA0k.append(string5);
                            }
                            String string6 = resources.getString(2132017737);
                            if ((i4 & 4) == 4) {
                                sbA0k.append(string6);
                            }
                            String string7 = resources.getString(2132017733);
                            if ((i4 & 8) == 8) {
                                sbA0k.append(string7);
                            }
                            if (c == '\b') {
                                i3 = 2132017731;
                            } else if (c == '\n') {
                                i3 = 2132017732;
                            } else if (c != ' ') {
                                sbA0k.append(c);
                                string = sbA0k.toString();
                            } else {
                                i3 = 2132017736;
                            }
                            sbA0k.append(resources.getString(i3));
                            string = sbA0k.toString();
                        }
                        textView3.setText(string);
                    }
                }
            }
        } else {
            i2 = 8;
        }
        if (this.A07.getVisibility() != i2) {
            this.A07.setVisibility(i2);
        }
        Drawable icon = k2q.getIcon();
        boolean z = true;
        if (!this.A0A) {
            z = false;
            if (this.A0C) {
                if (this.A03 != null) {
                    if (icon == null || this.A0C) {
                        ImageView imageView = this.A03;
                        if (!z) {
                            icon = null;
                        }
                        imageView.setImageDrawable(icon);
                        if (this.A03.getVisibility() != 0) {
                            this.A03.setVisibility(0);
                        }
                    } else {
                        this.A03.setVisibility(8);
                    }
                } else if (icon != null || this.A0C) {
                    LayoutInflater layoutInflaterA063 = this.A00;
                    if (layoutInflaterA063 == null) {
                        layoutInflaterA063 = ECH.A06(this);
                        this.A00 = layoutInflaterA063;
                    }
                    ImageView imageView2 = (ImageView) layoutInflaterA063.inflate(C01932._name_removed__res_0x7f1e0027, (ViewGroup) this, false);
                    this.A03 = imageView2;
                    LinearLayout linearLayout3 = this.A05;
                    if (linearLayout3 != null) {
                        linearLayout3.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                    if (icon == null) {
                        ImageView imageView3 = this.A03;
                        if (!z) {
                        }
                        imageView3.setImageDrawable(icon);
                        if (this.A03.getVisibility() != 0) {
                        }
                    }
                }
            }
        }
        setEnabled(k2q.isEnabled());
        boolean zHasSubMenu = k2q.hasSubMenu();
        ImageView imageView4 = this.A04;
        if (imageView4 != null) {
            imageView4.setVisibility(AbstractC165627oS.A01(zHasSubMenu ? 1 : 0));
        }
        setContentDescription(k2q.getContentDescription());
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.A02;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        rect.top += AbstractC36437HSs.A0G(AbstractC36435HSq.A0i(this.A02), this.A02.getHeight());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-955915171);
        super.onFinishInflate();
        setBackground(this.A0F);
        TextView textViewA0D = ECF.A0D(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1707);
        this.A08 = textViewA0D;
        int i = this.A0D;
        if (i != -1) {
            textViewA0D.setTextAppearance(this.A0E, i);
        }
        this.A07 = ECF.A0D(this, com.facebook.orca.R.id._name_removed__res_0x7f0b1489);
        ImageView imageViewA0k = AbstractC36435HSq.A0k(this, com.facebook.orca.R.id._name_removed__res_0x7f0b15bc);
        this.A04 = imageViewA0k;
        if (imageViewA0k != null) {
            imageViewA0k.setImageDrawable(this.A0G);
        }
        this.A02 = AbstractC36435HSq.A0k(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0992);
        this.A05 = (LinearLayout) findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0588);
        C0DX.A0C(-1280611747, iA06);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.A03 != null && this.A0C) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = this.A03.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0408c8);
    }
}
