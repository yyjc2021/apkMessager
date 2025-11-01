package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.TextView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.fbui.widget.text.BadgeTextView;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbCheckedTextView;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes8.dex */
public final class I0C extends ImageBlockLayout implements Checkable {
    public static final int[] A0A;
    public static final int[] A0B;
    public static final String __redex_internal_original_name = "PopoverListItemView";
    public GlyphView A00;
    public BadgeTextView A01;
    public FbCheckedTextView A02;
    public FbTextView A03;
    public FbTextView A04;
    public boolean A05;
    public boolean A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842911;
        iArrA1Z[1] = 16842912;
        A0A = iArrA1Z;
        A0B = new int[]{R.attr.state_checkable};
    }

    public /* synthetic */ I0C(Context context) {
        super(context, null, com.facebook.orca.R.attr._name_removed__res_0x7f040ab5);
        this.A06 = true;
        if (super.A06 != 16) {
            super.A06 = 16;
            requestLayout();
        }
        setContentView(C01932._name_removed__res_0x7f1e0212);
        this.A01 = (BadgeTextView) AbstractC07540Bh.A02(this, com.facebook.orca.R.id._name_removed__res_0x7f0b083a);
        this.A03 = AbstractC36436HSr.A0j(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0837);
        this.A04 = AbstractC36436HSr.A0j(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0839);
        this.A00 = (GlyphView) AbstractC07540Bh.A02(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0838);
        this.A02 = (FbCheckedTextView) AbstractC07540Bh.A02(this, com.facebook.orca.R.id._name_removed__res_0x7f0b083b);
    }

    public static final void A00(TextView textView, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0I(MenuItem menuItem) {
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState;
        FbTextView fbTextView;
        CharSequence contentDescription;
        BadgeTextView badgeTextView = this.A01;
        if (badgeTextView == null) {
            C24750yX.A0O("title");
        } else {
            A00(badgeTextView, menuItem.getTitle());
            if (!menuItem.isEnabled()) {
                AbstractC36436HSr.A10(getContext(), badgeTextView, EnumC41571rt.A0e, C41601rw.A02);
            }
            boolean z = menuItem instanceof MenuItemC42184Jz3;
            this.A06 = z;
            if (!z || (contentDescription = ((MenuItemC42184Jz3) menuItem).getContentDescription()) == null || contentDescription.length() == 0) {
                CharSequence contentDescription2 = menuItem instanceof C0TU ? ((C0TU) menuItem).getContentDescription() : menuItem.getContentDescription();
                CharSequence title = (contentDescription2 == null || contentDescription2.length() == 0) ? menuItem.getTitle() : menuItem instanceof C0TU ? ((C0TU) menuItem).getContentDescription() : menuItem.getContentDescription();
                setContentDescription(title);
                setFocusable(!menuItem.isEnabled());
                boolean zIsCheckable = menuItem.isCheckable();
                this.A08 = zIsCheckable;
                String str = "description";
                String str2 = "titleWithCheckbox";
                if (z) {
                    MenuItemC42184Jz3 menuItemC42184Jz3 = (MenuItemC42184Jz3) menuItem;
                    this.A07 = menuItemC42184Jz3.A09;
                    FbCheckedTextView fbCheckedTextView = this.A02;
                    if (zIsCheckable) {
                        if (fbCheckedTextView != null) {
                            A00(fbCheckedTextView, menuItemC42184Jz3.getTitle());
                            fbCheckedTextView.setCheckMarkDrawable(C01903.fbui_radio_light);
                            badgeTextView.setVisibility(8);
                            fbCheckedTextView.setPadding(0, 0, 0, 0);
                            fbTextView = this.A03;
                            if (fbTextView != null) {
                                A00(fbTextView, menuItemC42184Jz3.A07);
                                SpannableString spannableString = menuItemC42184Jz3.A02;
                                str2 = "link";
                                FbTextView fbTextView2 = this.A04;
                                if (spannableString != null) {
                                    if (fbTextView2 != null) {
                                        A00(fbTextView2, spannableString);
                                        K0A.A02(fbTextView2, this, menuItem, 18);
                                        if (!this.A08) {
                                            badgeTextView.A03(null);
                                        }
                                        Drawable icon = menuItem.getIcon();
                                        drawableNewDrawable = (icon == null || (constantState = icon.getConstantState()) == null) ? null : constantState.newDrawable();
                                        str = "icon";
                                        GlyphView glyphView = this.A00;
                                        if (drawableNewDrawable != null) {
                                            if (glyphView != null) {
                                                glyphView.setVisibility(8);
                                                glyphView.setImageDrawable(null);
                                                this.A09 = menuItem.isChecked();
                                                setEnabled(menuItem.isEnabled());
                                                return;
                                            }
                                        } else if (glyphView != null) {
                                            glyphView.setVisibility(0);
                                            glyphView.setImageDrawable(drawableNewDrawable);
                                            if (!menuItem.isEnabled()) {
                                                glyphView.A00(AbstractC22353AkE.A03(getContext(), EnumC41571rt.A0c));
                                            }
                                            glyphView.invalidate();
                                            this.A09 = menuItem.isChecked();
                                            setEnabled(menuItem.isEnabled());
                                            return;
                                        }
                                    }
                                } else if (fbTextView2 != null) {
                                    fbTextView2.setVisibility(8);
                                    if (!this.A08) {
                                    }
                                    Drawable icon2 = menuItem.getIcon();
                                    if (icon2 == null) {
                                        str = "icon";
                                        GlyphView glyphView2 = this.A00;
                                        if (drawableNewDrawable != null) {
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        }
                        C24750yX.A0O(str2);
                    } else {
                        if (fbCheckedTextView != null) {
                            fbCheckedTextView.setVisibility(8);
                            fbTextView = this.A03;
                            if (fbTextView != null) {
                            }
                            C24750yX.A0O(str);
                        }
                        C24750yX.A0O(str2);
                    }
                } else {
                    FbTextView fbTextView3 = this.A03;
                    if (fbTextView3 != null) {
                        fbTextView3.setVisibility(8);
                        FbCheckedTextView fbCheckedTextView2 = this.A02;
                        if (fbCheckedTextView2 != null) {
                            fbCheckedTextView2.setVisibility(8);
                            Drawable icon22 = menuItem.getIcon();
                            if (icon22 == null) {
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O(str);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.A09;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.A08) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i);
            C24750yX.A0C(iArrOnCreateDrawableState);
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(i + 2);
        View.mergeDrawableStates(iArrOnCreateDrawableState2, this.A09 ? A0A : A0B);
        FbCheckedTextView fbCheckedTextView = this.A02;
        if (fbCheckedTextView == null) {
            C24750yX.A0O("titleWithCheckbox");
            throw C0RU.createAndThrow();
        }
        if (fbCheckedTextView.getVisibility() == 0) {
            fbCheckedTextView.setChecked(this.A09);
        }
        C24750yX.A0F(iArrOnCreateDrawableState2);
        return iArrOnCreateDrawableState2;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Integer num;
        C24750yX.A0G(accessibilityNodeInfo, 0);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.A06 || (num = this.A07) == null) {
            num = C0RG.A01;
        }
        C2KC.A02(accessibilityNodeInfo, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        FbTextView fbTextView;
        super.onMeasure(i, i2);
        if (this.A05) {
            return;
        }
        BadgeTextView badgeTextView = this.A01;
        String str = "title";
        if (badgeTextView != null) {
            if (badgeTextView.getVisibility() != 0) {
                FbCheckedTextView fbCheckedTextView = this.A02;
                str = "titleWithCheckbox";
                if (fbCheckedTextView != null) {
                    if (fbCheckedTextView.getVisibility() != 0) {
                        return;
                    }
                    Layout layout = fbCheckedTextView.getLayout();
                    if (layout == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (layout.getLineCount() <= 1) {
                        return;
                    }
                    fbTextView = this.A03;
                    if (fbTextView == null) {
                        fbTextView.setVisibility(8);
                        super.onMeasure(i, i2);
                        return;
                    }
                    str = "description";
                }
            } else {
                Layout layout2 = badgeTextView.getLayout();
                if (layout2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (layout2.getLineCount() > 1) {
                    fbTextView = this.A03;
                    if (fbTextView == null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.A09 = z;
        refreshDrawableState();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.A09 = !this.A09;
        refreshDrawableState();
    }
}
