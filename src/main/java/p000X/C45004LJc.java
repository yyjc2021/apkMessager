package p000X;

import android.view.View;
import android.widget.LinearLayout;
import com.facebook.browser.lite.extensions.bondishareablecomponent.BondiFiveStarRatingDisplay;
import com.facebook.browser.lite.extensions.moreinfo.MoreInfoContactRow;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;

/* renamed from: X.LJc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45004LJc extends LinearLayout {
    public View A00;
    public View A01;
    public View A02;
    public View A03;
    public View A04;
    public BondiFiveStarRatingDisplay A05;
    public MoreInfoContactRow A06;
    public MoreInfoContactRow A07;
    public MoreInfoContactRow A08;
    public MoreInfoContactRow A09;
    public MoreInfoContactRow A0A;
    public MoreInfoContactRow A0B;
    public MoreInfoContactRow A0C;
    public MoreInfoContactRow A0D;
    public GlyphButton A0E;
    public FbTextView A0F;
    public FbTextView A0G;
    public FbTextView A0H;
    public FbTextView A0I;
    public FbTextView A0J;
    public FbTextView A0K;
    public FbTextView A0L;
    public FbTextView A0M;
    public FbTextView A0N;
    public FbImageView A0O;
    public String A0P;
    public View[] A0Q;

    public static final String A00(FbTextView fbTextView) {
        return fbTextView.getVisibility() != 0 ? "" : fbTextView.getText().toString();
    }

    public static final void A01(C45004LJc c45004LJc) {
        FbTextView fbTextView;
        MoreInfoContactRow moreInfoContactRow;
        MoreInfoContactRow moreInfoContactRow2;
        MoreInfoContactRow moreInfoContactRow3;
        FbTextView fbTextView2 = c45004LJc.A0L;
        int i = 8;
        int i2 = ((fbTextView2 == null || fbTextView2.getVisibility() != 0) && ((fbTextView = c45004LJc.A0M) == null || fbTextView.getVisibility() != 0)) ? 8 : 0;
        FbTextView fbTextView3 = c45004LJc.A0F;
        if (fbTextView3 != null) {
            fbTextView3.setVisibility(i2);
        }
        View view = c45004LJc.A00;
        if (view != null) {
            view.setVisibility(i2);
        }
        FbTextView fbTextView4 = c45004LJc.A0N;
        boolean zA09 = AbstractC29281Ij.A09(fbTextView4 != null ? fbTextView4.getText() : null);
        int iA01 = AbstractC165627oS.A01(zA09 ? 1 : 0);
        for (View view2 : c45004LJc.A0Q) {
            view2.setVisibility(iA01);
        }
        View view3 = c45004LJc.A02;
        if (view3 != null) {
            view3.setVisibility(zA09 ? 8 : 0);
        }
        MoreInfoContactRow moreInfoContactRow4 = c45004LJc.A09;
        if ((moreInfoContactRow4 != null && moreInfoContactRow4.getVisibility() == 0) || (((moreInfoContactRow = c45004LJc.A0A) != null && moreInfoContactRow.getVisibility() == 0) || (((moreInfoContactRow2 = c45004LJc.A0B) != null && moreInfoContactRow2.getVisibility() == 0) || ((moreInfoContactRow3 = c45004LJc.A0C) != null && moreInfoContactRow3.getVisibility() == 0)))) {
            i = 0;
        }
        View view4 = c45004LJc.A04;
        if (view4 != null) {
            view4.setVisibility(i);
        }
        View view5 = c45004LJc.A03;
        if (view5 != null) {
            view5.setVisibility(i);
        }
        A02(c45004LJc);
        c45004LJc.invalidate();
    }

    public static final void A02(C45004LJc c45004LJc) {
        GlyphButton glyphButton = c45004LJc.A0E;
        String string = (glyphButton == null || glyphButton.getVisibility() != 0) ? "" : c45004LJc.getResources().getString(R.string._name_removed__res_0x7f140016);
        C24750yX.A0F(string);
        FbTextView fbTextView = c45004LJc.A0N;
        String strA00 = fbTextView != null ? A00(fbTextView) : null;
        FbTextView fbTextView2 = c45004LJc.A0G;
        String strA002 = fbTextView2 != null ? A00(fbTextView2) : null;
        FbTextView fbTextView3 = c45004LJc.A0I;
        String strA003 = fbTextView3 != null ? A00(fbTextView3) : null;
        View view = c45004LJc.A02;
        if (view != null) {
            view.setContentDescription(AbstractC10760Rg.A12(strA00, ". ", string, strA002, strA003));
        }
        String strA0k = AbstractC93744aC.A0k(c45004LJc.getResources(), R.string._name_removed__res_0x7f140015);
        FbTextView fbTextView4 = c45004LJc.A0L;
        String strA004 = fbTextView4 != null ? A00(fbTextView4) : null;
        FbTextView fbTextView5 = c45004LJc.A0M;
        String strA005 = fbTextView5 != null ? A00(fbTextView5) : null;
        View view2 = c45004LJc.A01;
        if (view2 != null) {
            view2.setContentDescription(AbstractC10760Rg.A0x(strA0k, ". ", strA004, strA005));
        }
    }
}
