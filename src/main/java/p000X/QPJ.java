package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QPJ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C51240OoF A01;

    public QPJ(Context context, C51240OoF c51240OoF) {
        this.A01 = c51240OoF;
        this.A00 = context;
    }

    public void A00() {
        WarpLog.Companion.m478d("Warp.WarpToggleButton", "Mobile button clicked");
        this.A01.A03.invoke();
    }

    public void A01() throws Resources.NotFoundException {
        SUPToggleState updatedStatusIndicatorAttributes;
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("Warp.WarpToggleButton", "SupButton clicked");
        C0M4 c0m4 = AbstractC53322QCe.A00.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C0M4 c0m42 = AbstractC53322QCe.A01.A00;
        if (fbSharedPreferences.Ac7(((GC3) c0m42.get()).A00(), false)) {
            C51240OoF c51240OoF = this.A01;
            SUPToggleState sUPToggleState = c51240OoF.A00;
            if (sUPToggleState instanceof P7G) {
                P7G p7g = (P7G) sUPToggleState;
                if (!p7g.A01 && ((AbstractC52479Po3) p7g.A00.A00).A01 != C0RG.A0C && (updatedStatusIndicatorAttributes = sUPToggleState.getUpdatedStatusIndicatorAttributes(null, null, null, AnonymousClass001.A0K(), null)) != null) {
                    c51240OoF.A05(updatedStatusIndicatorAttributes);
                    C51240OoF.A02(c51240OoF);
                }
            }
            c51240OoF.A09.A06.invoke();
            return;
        }
        C18P.A0U(c0m4).putBoolean(((GC3) c0m42.get()).A00(), true).commitImmediately();
        companion.m478d("Warp.WarpToggleButton", "NUX bottom sheet shown");
        C51240OoF c51240OoF2 = this.A01;
        QZV qzv = c51240OoF2.A08;
        Context context = this.A00;
        C30379EKm c30379EKm = new C30379EKm(c51240OoF2, 17);
        SUPToggleState sUPToggleState2 = c51240OoF2.A00;
        C52699Prr c52699Prr = qzv.A00;
        if (c52699Prr == null) {
            c52699Prr = new C52699Prr();
            c52699Prr.A00 = context;
            c52699Prr.A08 = c30379EKm;
            C273418w c273418wA00 = C273518x.A00(16710);
            c52699Prr.A02 = c273418wA00;
            List listA1H = AbstractC16250gj.A1H(new C51286OpT((Object) Integer.valueOf(R.string._name_removed__res_0x7f14019f), ((C45761zk) C273418w.A0D(c273418wA00)).A04(EnumC34131dQ.A4n), R.string._name_removed__res_0x7f14019e, 7), new C51286OpT((Object) Integer.valueOf(R.string._name_removed__res_0x7f14019c), C01892.glasses_icon, R.string._name_removed__res_0x7f14019d, 7), new C51286OpT((Object) Integer.valueOf(R.string._name_removed__res_0x7f1401a0), ((C45761zk) C273418w.A0D(c52699Prr.A02)).A04(EnumC34131dQ.A30), R.string._name_removed__res_0x7f1401a1, 7));
            c52699Prr.A07 = listA1H;
            C51286OpT c51286OpT = new C51286OpT((Object) Integer.valueOf(C01872._name_removed__res_0x7f180003), C01872._name_removed__res_0x7f1803a7, C01872._name_removed__res_0x7f1803a7, 6);
            c52699Prr.A03 = c51286OpT;
            C41681s6 c41681s6 = new C41681s6(AbstractC41929Jru.A01(context));
            c52699Prr.A04 = c41681s6;
            C51392OsM c51392OsM = new C51392OsM(context, null, 0);
            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e037d, c51392OsM);
            C24750yX.A0C(viewInflate);
            c51392OsM.A02 = viewInflate;
            c51392OsM.A03 = (RelativeLayout) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b0c5a);
            Resources resources = c51392OsM.getResources();
            c51392OsM.A00 = (int) resources.getDimension(C01882._name_removed__res_0x7f19000e);
            c51392OsM.A01 = (int) resources.getDimension(C01882._name_removed__res_0x7f19001b);
            RecyclerView recyclerView = (RecyclerView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b15df);
            c51392OsM.A04 = recyclerView;
            if (recyclerView != null) {
                C51535Ouz c51535Ouz = new C51535Ouz();
                c51535Ouz.A00 = context;
                c51535Ouz.A02 = listA1H;
                c51535Ouz.A01 = c51286OpT;
                c51535Ouz.A03 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                recyclerView.A19(c51535Ouz);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52699Prr.A06 = c51392OsM;
            Context context2 = c52699Prr.A00;
            Activity activityA04 = C0DE.A04(context2);
            if (activityA04 == null) {
                C24750yX.A0K(context2, C18M.A00(2));
                activityA04 = (Activity) context2;
            }
            JRN jrn = new JRN(null, null, AbstractC93744aC.A0k(context.getResources(), R.string._name_removed__res_0x7f14019b));
            Integer num = C0RG.A00;
            c52699Prr.A01 = new C41892JrD(activityA04, c51392OsM, null, jrn, null, null, c41681s6, num, null, "", null, null, null, 0, false, true);
            LithoView lithoView = new LithoView(context);
            c52699Prr.A05 = lithoView;
            lithoView.A10(new C38567IQi(null, null, EnumC39762IuV.A02, EnumC39829Iva.A02, num, AbstractC93744aC.A0k(context.getResources(), R.string._name_removed__res_0x7f14019a), new C22439Ald(c52699Prr, 0), true));
            c51392OsM.A03.addView(lithoView);
            ViewGroup.LayoutParams layoutParams = lithoView.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC36434HSp.A00(7));
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            ((ViewGroup.LayoutParams) layoutParams2).width = -1;
            layoutParams2.addRule(3, R.id._name_removed__res_0x7f0b15df);
            layoutParams2.addRule(14);
            int i = c51392OsM.A00;
            layoutParams2.setMargins(i, c51392OsM.A01, i, i);
            lithoView.setLayoutParams(layoutParams2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qzv.A00 = c52699Prr;
        }
        if (sUPToggleState2 instanceof P7E) {
            C41892JrD c41892JrD = c52699Prr.A01;
            if (c41892JrD.A00.A05()) {
                return;
            }
            c41892JrD.A03();
        }
    }
}
