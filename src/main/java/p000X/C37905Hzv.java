package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.fig.bottomsheet.FigAuxiliaryView;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbCheckBox;
import com.facebook.resources.p103ui.FbTextView;

@Deprecated
/* renamed from: X.Hzv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37905Hzv extends AbstractMenuC37525HsK implements CallerContextable {
    public static final CallerContext A07 = CallerContext.A06(C37905Hzv.class);
    public static final String __redex_internal_original_name = "FigBottomSheetAdapter";
    public float A00;
    public Context A01;
    public View.OnClickListener A02;
    public View A03;
    public RecyclerView A04;
    public Integer A05;
    public boolean A06;

    public static void A00(MenuItem menuItem, C37603Htc c37603Htc, C37905Hzv c37905Hzv) {
        Drawable icon = menuItem.getIcon();
        GlyphView glyphView = c37603Htc.A01;
        if (icon != null) {
            glyphView.setVisibility(0);
            glyphView.setImageDrawable(menuItem.getIcon());
        } else {
            glyphView.setVisibility(8);
        }
        if (!c37905Hzv.A06 && !(menuItem instanceof AbstractC37944I1o)) {
            glyphView.A00(AbstractC22353AkE.A03(((AbstractMenuC37525HsK) c37905Hzv).A03, EnumC41571rt.A1x));
        }
        if (!TextUtils.isEmpty(menuItem.getTitle())) {
            c37603Htc.A03.setText(menuItem.getTitle());
        }
        c37603Htc.A0I.setOnClickListener(c37905Hzv.A02);
        boolean zIsCheckable = menuItem.isCheckable();
        FigAuxiliaryView figAuxiliaryView = c37603Htc.A02;
        figAuxiliaryView.setVisibility(zIsCheckable ? 0 : 8);
        if (zIsCheckable && (menuItem instanceof C37906Hzw)) {
            View view = c37603Htc.A00;
            if (figAuxiliaryView.A00 != 0) {
                figAuxiliaryView.removeAllViews();
                figAuxiliaryView.addView(new FbCheckBox(figAuxiliaryView.getContext()));
                figAuxiliaryView.A00 = 0;
            }
            CompoundButton compoundButton = (CompoundButton) figAuxiliaryView.getChildAt(0);
            int iA00 = AbstractC41163JdD.A00();
            compoundButton.setId(iA00);
            view.setId(AbstractC41163JdD.A00());
            view.setLabelFor(iA00);
            compoundButton.setChecked(menuItem.isChecked());
            compoundButton.setEnabled(menuItem.isEnabled());
            int[][] iArr = {AbstractC36435HSq.A1a(-16842910), AbstractC36435HSq.A1a(R.attr.state_checked), AbstractC36435HSq.A1a(-16842912)};
            Context context = ((AbstractMenuC37525HsK) c37905Hzv).A03;
            EnumC41571rt enumC41571rt = EnumC41571rt.A0e;
            C41611rx c41611rx = C41601rw.A02;
            compoundButton.setButtonTintList(new ColorStateList(iArr, new int[]{c41611rx.A03(context, enumC41571rt), c41611rx.A03(context, EnumC41571rt.A01), c41611rx.A03(context, EnumC41571rt.A20)}));
            compoundButton.setClickable(false);
        }
        boolean zIsEnabled = menuItem.isEnabled();
        FbTextView fbTextView = c37603Htc.A03;
        int i = C01942._name_removed__res_0x7f1f0187;
        if (zIsEnabled) {
            i = C01942._name_removed__res_0x7f1f0186;
        }
        fbTextView.setTextAppearance(i);
        if (!(menuItem instanceof AbstractC37944I1o)) {
            Context context2 = ((AbstractMenuC37525HsK) c37905Hzv).A03;
            glyphView.A00(context2.getColor(AbstractC41929Jru.A00(context2, zIsEnabled ? EnumC41571rt.A1x : EnumC41571rt.A0c)));
        }
        c37603Htc.A00.setEnabled(zIsEnabled);
    }

    @Deprecated
    public void A0S(View view) {
        Integer num = this.A05;
        if (num != C0RG.A00 && num != C0RG.A01) {
            throw AnonymousClass001.A0q("Bottom-sheet has a non-custom title");
        }
        this.A05 = C0RG.A01;
        this.A00 = -2.0f;
        this.A03 = view;
        ECG.A1A(view, -1, -2);
    }

    @Override // p000X.C4K7
    public void Bpl(RecyclerView recyclerView) {
        this.A04 = recyclerView;
    }

    @Override // p000X.C4K7
    public void C0G(RecyclerView recyclerView) {
        this.A04 = null;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Integer num = this.A05;
        Integer num2 = C0RG.A00;
        if (i == AbstractC93744aC.A1X(num, num2) || i == getItemCount() - 1) {
            return 4;
        }
        Integer num3 = this.A05;
        if (num3 == num2 || i != 0) {
            return 0;
        }
        return num3 == C0RG.A01 ? 3 : 2;
    }
}
