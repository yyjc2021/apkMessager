package p000X;

import android.widget.TextView;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class EIH implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerPageFragment$18";
    public final /* synthetic */ EGJ A00;

    public EIH(EGJ egj) {
        this.A00 = egj;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String strA0U;
        ContentAppAttribution contentAppAttribution;
        int length;
        MontageViewerFragment montageViewerFragment;
        String quantityString;
        TextView textView;
        int i;
        AnimatedMediaPreprocessData animatedMediaPreprocessData;
        EGJ egj = this.A00;
        MontageCard montageCard = egj.A0T;
        if (montageCard == null) {
            Preconditions.checkNotNull(montageCard);
            throw C0RU.createAndThrow();
        }
        EGJ.A0k(egj);
        MontageCard montageCard2 = egj.A0T;
        if (montageCard2.A02 == 3) {
            egj.A0C.setVisibility(8);
        } else if (!EGJ.A0s(montageCard2, egj)) {
            long j = egj.A0T.A05;
            boolean z = egj.A0v;
            C78543ks c78543ks = (C78543ks) egj.A1o.get();
            if (z) {
                strA0U = c78543ks.A0U(C0RG.A0K, egj.A0T.A05);
            } else {
                strA0U = c78543ks.A0U(C0RG.A0M, j);
                if (C18P.A0D(egj.A1O) - egj.A0T.A05 <= 60000) {
                    strA0U = egj.getString(2132027368);
                }
                MontageCard montageCard3 = egj.A0T;
                if (montageCard3 != null && (contentAppAttribution = montageCard3.A00) != null && contentAppAttribution.A08 != null && !AbstractC29281Ij.A0A(contentAppAttribution.A06)) {
                    strA0U = AbstractC10760Rg.A0k(strA0U, " \u00b7 ", egj.A0T.A00.A06);
                }
            }
            egj.A0C.setText(strA0U);
            if (strA0U != null && (length = strA0U.length()) != 0 && (montageViewerFragment = egj.A0V) != null && !montageViewerFragment.A0n && !egj.mRemoving && !egj.mDetached) {
                if (strA0U.equalsIgnoreCase(egj.getString(2132027368))) {
                    egj.A0C.setContentDescription(strA0U);
                } else {
                    try {
                        int i2 = Integer.parseInt(strA0U.replaceAll("\\D", ""));
                        if (strA0U.codePointAt(length - 1) == 109) {
                            quantityString = AbstractC93744aC.A05(egj).getQuantityString(R.plurals._name_removed__res_0x7f12008b, i2, Integer.valueOf(i2));
                        } else if (strA0U.codePointAt(length - 1) == 104) {
                            quantityString = AbstractC93744aC.A05(egj).getQuantityString(R.plurals._name_removed__res_0x7f12008a, i2, Integer.valueOf(i2));
                        }
                        egj.A0C.setContentDescription(quantityString);
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        } else if (!C18N.A1X(AbstractC93734aB.A0o(egj.A0E, 0), 72341422656920455L)) {
            MontageCard montageCard4 = egj.A0T;
            if (montageCard4 == null || montageCard4.A02().isEmpty() || (animatedMediaPreprocessData = AbstractC93734aB.A0r(montageCard4.A02(), 0).A0N) == null || !AbstractC36434HSp.A00(18).equals(animatedMediaPreprocessData.A04) || !C0DB.A00(egj.A0T.A02()) || !C0RG.A01.equals(((HRG) ECG.A0t(egj.A0H)).BFW(AbstractC93734aB.A0r(egj.A0T.A02(), 0)).A02)) {
                textView = egj.A0C;
                i = 2132027387;
            } else {
                textView = egj.A0C;
                i = 2132027354;
            }
            textView.setText(i);
            egj.A0C.setVisibility(0);
        }
        egj.A0D.setVisibility(0);
        egj.A0C.setVisibility(0);
        MontageCard montageCard5 = egj.A0T;
        if (montageCard5 == null || EIF.A02(montageCard5.A0J)) {
            if (egj.A09 != null && C18N.A1X(egj.A23, 72341633110121824L)) {
                egj.A09.setOnClickListener(new EII(egj));
            }
            egj.A0D.setOnClickListener(new EII(egj));
            egj.A0l.setOnClickListener(new EII(egj));
            egj.A0C.setOnClickListener(new EII(egj));
        }
    }
}
