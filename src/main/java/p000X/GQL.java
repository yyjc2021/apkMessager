package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GQL {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Context A08;
    public Context A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public BetterTextView A0D;
    public Map A0E;

    public static int A00(GQL gql, G5U g5u, int i) {
        int lineCount = gql.A0D.getLayout().getLineCount();
        int i2 = gql.A04;
        int iFloor = (int) Math.floor(i / i2);
        int i3 = gql.A06;
        if (lineCount > iFloor) {
            g5u.A01 = i3;
            return iFloor;
        }
        g5u.A01 = (i + i3) - (i2 * lineCount);
        return lineCount;
    }

    public static IFC A01(GQL gql) {
        C0M4 c0m4 = gql.A0C;
        return new IFC(((HTD) c0m4.get()).A07(), ((HTD) c0m4.get()).A05() - C43411vV.A00(gql.A09.getResources()), 0);
    }

    private boolean A02(G5U g5u, String str, int i, int i2) {
        int i3 = this.A04;
        int textSize = (int) this.A0D.getTextSize();
        this.A0D.setTextSize(0, i);
        this.A04 = this.A0D.getLineHeight();
        int i4 = this.A01;
        this.A0D.setText(str);
        this.A0D.measure(View.MeasureSpec.makeMeasureSpec(i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(0, 0));
        int lineCount = this.A0D.getLayout().getLineCount();
        if (lineCount <= ((int) Math.floor(i2 / this.A04))) {
            g5u.A02 = lineCount;
            return true;
        }
        this.A04 = i3;
        this.A0D.setTextSize(0, textSize);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized G5U A03(View view, FbUserSession fbUserSession, SingleMontageAd singleMontageAd, int i) {
        G5U g5u;
        int measuredHeight;
        int i2;
        int measuredHeight2;
        if (view == null || singleMontageAd == null) {
            g5u = new G5U(0, -1);
        } else {
            String strA0k = AbstractC10760Rg.A0k(singleMontageAd.A0A, "_", ECH.A0H(singleMontageAd, i).A06);
            Map map = this.A0E;
            if (map.isEmpty() || !map.containsKey(strA0k)) {
                ImmutableList immutableList = singleMontageAd.A04;
                MontageAdsVideo montageAdsVideo = ((MontageAdsMediaInfo) immutableList.get(i)).A05;
                MontageAdsMediaInfo montageAdsMediaInfo = (MontageAdsMediaInfo) immutableList.get(i);
                int i3 = montageAdsVideo != null ? montageAdsMediaInfo.A05.A01 : montageAdsMediaInfo.A04.A00;
                ImmutableList immutableList2 = singleMontageAd.A04;
                MontageAdsVideo montageAdsVideo2 = ((MontageAdsMediaInfo) immutableList2.get(i)).A05;
                MontageAdsMediaInfo montageAdsMediaInfo2 = (MontageAdsMediaInfo) immutableList2.get(i);
                int i4 = montageAdsVideo2 != null ? montageAdsMediaInfo2.A05.A02 : montageAdsMediaInfo2.A04.A01;
                IFC ifcA01 = A01(this);
                int i5 = ifcA01.A00;
                double d = i4 / i3;
                int i6 = ifcA01.A01;
                double d2 = i6 / i5;
                int i7 = (int) ((i6 / i4) * i3);
                int i8 = (i5 - i7) / 2;
                if (i8 < 0) {
                    i8 = 0;
                }
                G5U g5u2 = new G5U(i8, 0);
                String str = singleMontageAd.A09;
                if (TextUtils.isEmpty(str) || d <= d2 || Math.abs(d - 0.5625d) <= 0.01d) {
                    g5u2.A08 = false;
                    this.A0E.put(AbstractC10760Rg.A0k(singleMontageAd.A0A, "_", ECH.A0H(singleMontageAd, i).A06), g5u2);
                } else {
                    g5u2.A04 = this.A03;
                    if (ECH.A0H(singleMontageAd, i).A03 != null) {
                        i5 = A01(this).A00 - this.A02;
                    }
                    this.A01 = i6 - (this.A00 * 2);
                    Context context = view.getContext();
                    ViewStub viewStub = new ViewStub(context);
                    viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e04c3);
                    ViewGroup viewGroup = (ViewGroup) view;
                    viewGroup.addView(viewStub);
                    BetterTextView betterTextView = (BetterTextView) viewStub.inflate();
                    this.A0D = betterTextView;
                    this.A04 = betterTextView.getLineHeight();
                    int i9 = this.A01;
                    this.A0D.setText(str);
                    this.A0D.measure(View.MeasureSpec.makeMeasureSpec(i9, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (singleMontageAd.A0F) {
                        int i10 = this.A01;
                        ViewStub viewStub2 = new ViewStub(context);
                        Resources resources = context.getResources();
                        viewStub2.setLayoutResource(C01932._name_removed__res_0x7f1e04c2);
                        viewGroup.addView(viewStub2);
                        TextView textView = (TextView) viewStub2.inflate();
                        textView.setText(resources.getString(2132026972));
                        textView.measure(View.MeasureSpec.makeMeasureSpec(i10, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(0, 0));
                        measuredHeight = textView.getMeasuredHeight();
                        viewGroup.removeView(textView);
                    } else {
                        measuredHeight = 0;
                    }
                    int i11 = i5 - this.A07;
                    int i12 = (i11 - i7) - measuredHeight;
                    int i13 = this.A05;
                    int i14 = i13 * 2;
                    if (i12 < i14) {
                        i2 = 0;
                    } else {
                        i2 = 3;
                        if (d < 1.0d) {
                            i2 = 2;
                        }
                    }
                    int i15 = i11 - i14;
                    int i16 = i12 - (i2 * i13);
                    int i17 = this.A04;
                    if (i16 < i17) {
                        int i18 = (i5 - i13) - i17;
                        g5u2.A03 = i18;
                        C125665vm c125665vmA0H = ((HTL) this.A0A.get()).A0H(this.A08, fbUserSession, singleMontageAd, i);
                        BetterTextView betterTextView2 = this.A0D;
                        c125665vmA0H.A0C = betterTextView2;
                        betterTextView2.setHighlightColor(0);
                        c125665vmA0H.A0O = false;
                        c125665vmA0H.A01 = betterTextView2.getLineHeight();
                        c125665vmA0H.A03(singleMontageAd.A09, 0, A00(this, g5u2, i15), this.A0D.getLayout().getLineCount(), true);
                        c125665vmA0H.A02(g5u2.A01, i18, this.A06);
                        g5u2.A06 = c125665vmA0H;
                    } else {
                        int iMin = Math.min(i16 / i17, 8);
                        int lineCount = this.A0D.getLayout().getLineCount();
                        boolean zA1W = AbstractC165627oS.A1W(lineCount, iMin);
                        C125665vm c125665vmA0H2 = ((HTL) this.A0A.get()).A0H(this.A09, fbUserSession, singleMontageAd, i);
                        BetterTextView betterTextView3 = this.A0D;
                        c125665vmA0H2.A0C = betterTextView3;
                        betterTextView3.setHighlightColor(0);
                        c125665vmA0H2.A0O = false;
                        c125665vmA0H2.A01 = betterTextView3.getLineHeight();
                        if (zA1W) {
                            int iA00 = A00(this, g5u2, i15);
                            c125665vmA0H2.A03(singleMontageAd.A09, iMin, iA00, lineCount, false);
                            g5u2.A06 = c125665vmA0H2;
                            int i19 = c125665vmA0H2.A02;
                            measuredHeight2 = this.A04 * i19;
                            g5u2.A02 = Math.min(iA00, i19);
                        } else {
                            g5u2.A07 = true;
                            String str2 = singleMontageAd.A09;
                            int dimensionPixelSize = this.A08.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900c9);
                            if (!A02(g5u2, str2, dimensionPixelSize, i16)) {
                                int i20 = this.A03;
                                int i21 = i20;
                                while (i20 + 1 < dimensionPixelSize) {
                                    i21 = ((dimensionPixelSize - i20) / 2) + i20;
                                    if (A02(g5u2, str2, i21, i16)) {
                                        i20 = i21;
                                    } else {
                                        dimensionPixelSize = i21;
                                    }
                                }
                                dimensionPixelSize = i21;
                            }
                            g5u2.A04 = dimensionPixelSize;
                            measuredHeight2 = this.A0D.getMeasuredHeight();
                        }
                        int i22 = i12 - measuredHeight2;
                        int i23 = this.A07 + (i2 == 3 ? i22 / i2 : 0);
                        int i24 = i23 + i7 + (i2 != 0 ? i22 / i2 : 0);
                        g5u2.A05 = i23;
                        g5u2.A03 = i24;
                        g5u2.A00 = measuredHeight2 + i24;
                        if (zA1W) {
                            Preconditions.checkNotNull(g5u2.A06);
                            g5u2.A06.A02(g5u2.A01, i24, this.A06);
                        }
                    }
                    this.A0E.put(AbstractC10760Rg.A0k(singleMontageAd.A0A, "_", ECH.A0H(singleMontageAd, i).A06), g5u2);
                    viewGroup.removeView(this.A0D);
                    this.A0D = null;
                }
                GQH gqh = (GQH) this.A0B.get();
                String str3 = singleMontageAd.A08;
                int i25 = g5u2.A04;
                boolean z = g5u2.A08;
                boolean z2 = !g5u2.A07;
                int i26 = g5u2.A02;
                C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(1803));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A0K("caption_font_size", Float.valueOf(i25));
                    ECF.A1N(c62112rgA0A, str3);
                    c62112rgA0A.A5N("is_caption_shown", Boolean.valueOf(z));
                    c62112rgA0A.A5N("is_caption_truncated", Boolean.valueOf(z2));
                    c62112rgA0A.A0K("media_aspect_ratio", Float.valueOf((float) d));
                    c62112rgA0A.A69("number_of_displayed_caption_lines", Integer.valueOf(i26));
                    GQH.A01(c62112rgA0A, gqh);
                }
            }
            g5u = (!map.containsKey(strA0k) || map.get(strA0k) == null) ? new G5U(0, -1) : (G5U) map.get(strA0k);
        }
        return g5u;
    }
}
