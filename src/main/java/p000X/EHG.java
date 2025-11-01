package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EHG implements InterfaceC30115E9b {
    public final /* synthetic */ EGJ A00;

    public EHG(EGJ egj) {
        this.A00 = egj;
    }

    @Override // p000X.InterfaceC30115E9b
    public void BvW(Sticker sticker) {
        MontageViewerFragment montageViewerFragment;
        MontageBucket montageBucket;
        String str;
        UserKey userKey;
        Context contextRequireContext;
        int i;
        EGJ egj = this.A00;
        FhG fhG = egj.A0c;
        if (fhG != null) {
            EHS ehs = (EHS) fhG;
            switch (ehs.f1662$t) {
                case 1:
                    montageViewerFragment = (MontageViewerFragment) ehs.A00;
                    C30294EGz c30294EGz = montageViewerFragment.A0E;
                    if (c30294EGz != null && c30294EGz.A03 != null && montageViewerFragment.getContext() != null) {
                        montageBucket = montageViewerFragment.A0E.A03;
                        MontageCard montageCardA0r = ECF.A0r(montageBucket);
                        str = montageCardA0r == null ? null : montageCardA0r.A0G;
                        userKey = montageBucket.A02;
                        if (str != null && userKey != null) {
                            contextRequireContext = montageViewerFragment.requireContext();
                            i = 0;
                            MontageViewerFragment.A0K(contextRequireContext, new C35197Gmi(contextRequireContext, ehs, sticker, userKey, str, i), montageViewerFragment, userKey, montageBucket.A05);
                            break;
                        }
                    }
                    break;
                case 3:
                    montageViewerFragment = (MontageViewerFragment) ehs.A00;
                    C30294EGz c30294EGz2 = montageViewerFragment.A0E;
                    if (c30294EGz2 != null && c30294EGz2.A03 != null && montageViewerFragment.getContext() != null) {
                        montageBucket = montageViewerFragment.A0E.A03;
                        MontageCard montageCardA0r2 = ECF.A0r(montageBucket);
                        str = montageCardA0r2 == null ? null : montageCardA0r2.A0G;
                        userKey = montageBucket.A02;
                        if (str != null && userKey != null) {
                            contextRequireContext = montageViewerFragment.requireContext();
                            i = 1;
                            MontageViewerFragment.A0K(contextRequireContext, new C35197Gmi(contextRequireContext, ehs, sticker, userKey, str, i), montageViewerFragment, userKey, montageBucket.A05);
                            break;
                        }
                    }
                    break;
            }
            egj.A0o.A04();
            ViewGroup viewGroup = (ViewGroup) egj.A0o.A01();
            C24750yX.A0G(sticker, 0);
            Uri uri = sticker.A08;
            Context context = viewGroup.getContext();
            AbstractC165637oT.A12(context);
            EOM eom = new EOM(context, null, 0);
            eom.A05 = C273318u.A00(82889);
            eom.A08 = Collections.synchronizedList(AnonymousClass001.A0t());
            eom.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190095);
            eom.A01 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
            eom.A04 = new RectF();
            eom.A03 = new Paint(1);
            eom.A07 = AnonymousClass001.A0t();
            Integer num = C0RG.A00;
            eom.A06 = num;
            EOM.A00(eom, num);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22356AkH.A15(eom, -1);
            eom.setHapticFeedbackEnabled(true);
            eom.performHapticFeedback(1);
            eom.A09 = new C22398Aky(3, eom, viewGroup);
            viewGroup.addView(eom);
            C24750yX.A0G(uri, 0);
            List listA07 = C24750yX.A07(uri);
            if (!eom.A0A) {
                Iterator it = listA07.iterator();
                while (it.hasNext()) {
                    C2CD c2cdA04 = C2F8.A01((Uri) it.next()).A04();
                    BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(eom.A05);
                    C24750yX.A0F(c2cdA04);
                    CallerContext callerContext = EOM.A0C;
                    C24750yX.A0D(callerContext);
                    bitmapUtil.A06(callerContext, new IE9(eom, listA07, 0), c2cdA04);
                }
            }
            egj.A1b();
        }
    }

    @Override // p000X.InterfaceC30115E9b
    public void CO4() {
        C30318EHz c30318EHz;
        EGJ egj = this.A00;
        MontageViewerFragment montageViewerFragment = egj.A0V;
        if (montageViewerFragment == null || !montageViewerFragment.A0V.A06() || (c30318EHz = egj.A0i) == null) {
            return;
        }
        if (egj.A0e != null) {
            c30318EHz.A01();
            return;
        }
        C43961wV c43961wV = c30318EHz.A09;
        if (c43961wV != null) {
            c43961wV.A03();
        }
    }
}
