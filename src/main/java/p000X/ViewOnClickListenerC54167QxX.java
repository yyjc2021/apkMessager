package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.server.ZeroSmartUpsellButton;
import com.facebook.messaging.rtc.links.p066ui.sharesheet.VideoChatLinkFullShareSheetDialogFragment;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* renamed from: X.QxX */
/* loaded from: classes10.dex */
public final class ViewOnClickListenerC54167QxX implements View.OnClickListener {

    /* renamed from: $t */
    public final int f3143$t;
    public final Object A00;
    public final Object A01;

    public ViewOnClickListenerC54167QxX(Object obj, Object obj2, int i) {
        this.f3143$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01de  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int iA05;
        int i;
        C111455Kn c111455Kn;
        Context context;
        String strA00;
        switch (this.f3143$t) {
            case 0:
                iA05 = C0DX.A05(1574460096);
                ((QZQ) this.A00).A01.A1M((EnumC52191Pew) this.A01);
                i = 1017571656;
                break;
            case 1:
                iA05 = C0DX.A05(-1634682987);
                C51745P0c c51745P0c = (C51745P0c) this.A00;
                if (c51745P0c.A00 != null) {
                    ZeroSmartUpsellButton zeroSmartUpsellButton = (ZeroSmartUpsellButton) this.A01;
                    String str = zeroSmartUpsellButton.A01;
                    if (AbstractC29281Ij.A0A(str) || AbstractC29281Ij.A0A(c51745P0c.A00.A05)) {
                        i = -1598118698;
                        break;
                    } else {
                        String str2 = zeroSmartUpsellButton.A02;
                        if (!AbstractC29281Ij.A0A(str2)) {
                            Resources resources = ((QZQ) c51745P0c).A01.requireContext().getResources();
                            PromoDataModel promoDataModel = new PromoDataModel();
                            Integer num = C0RG.A01;
                            promoDataModel.A01 = num;
                            promoDataModel.A05 = str;
                            promoDataModel.A09 = str2;
                            promoDataModel.A02 = resources.getString(2132035048);
                            promoDataModel.A08 = c51745P0c.A00.A05;
                            promoDataModel.A00 = EnumC52191Pew.SMART_UPSELL;
                            promoDataModel.A03 = str2;
                            promoDataModel.A01 = num;
                            ((QZQ) c51745P0c).A01.requireArguments().putParcelable("promo_data_model", promoDataModel);
                            ((QZQ) c51745P0c).A01.A1M(EnumC52191Pew.BUY_CONFIRM);
                            i = 985445121;
                            break;
                        }
                    }
                }
                break;
            case 2:
                iA05 = C0DX.A05(-514351936);
                QPJ qpj = ((QZV) this.A01).A01;
                if (qpj != null) {
                    Object obj = this.A00;
                    WarpLog.Companion companion = WarpLog.Companion;
                    companion.m478d("Warp.WarpToggleButton", "Status indicator clicked");
                    if (obj.equals(P7Q.A00)) {
                        c111455Kn = (C111455Kn) C273418w.A0D(qpj.A01.A07);
                        context = qpj.A00;
                        strA00 = context.getPackageName();
                        C24750yX.A0C(strA00);
                    } else if (obj.equals(P7S.A00)) {
                        c111455Kn = (C111455Kn) C273418w.A0D(qpj.A01.A07);
                        context = qpj.A00;
                        strA00 = AnonymousClass000.A00(44);
                    } else if (obj.equals(P7R.A00)) {
                        AbstractC10200Or.A08(qpj.A00, new Intent("android.intent.action.VIEW", Uri.parse("stella://")));
                    } else {
                        companion.m478d("Warp.WarpToggleButton", "Received unknown StatusIndicatorState");
                    }
                    c111455Kn.A06(context, strA00);
                }
                i = 937512446;
                break;
            case 3:
                iA05 = C0DX.A05(1741488369);
                QFL qfl = (QFL) this.A00;
                if (qfl != null) {
                    C201569hP c201569hP = (C201569hP) this.A01;
                    C51643Owq c51643Owq = qfl.A00;
                    C6WT c6wt = c51643Owq.A02;
                    AnonymousClass066.A00(c51643Owq.A00);
                    c6wt.A05(c201569hP);
                    InterfaceC44599KzJ interfaceC44599KzJ = c51643Owq.A01;
                    if (interfaceC44599KzJ != null) {
                        interfaceC44599KzJ.AOh(null, C0RG.A0N);
                    }
                }
                i = -1073517251;
                break;
            case 4:
                iA05 = C0DX.A05(-1775118875);
                QFL qfl2 = (QFL) this.A00;
                if (qfl2 != null) {
                    C201569hP c201569hP2 = (C201569hP) this.A01;
                    C51643Owq c51643Owq2 = qfl2.A00;
                    C6WT c6wt2 = c51643Owq2.A02;
                    AnonymousClass066.A00(c51643Owq2.A00);
                    c6wt2.A04(c201569hP2);
                }
                i = -1993513150;
                break;
            default:
                iA05 = C0DX.A05(557947559);
                C52553PpM c52553PpM = (C52553PpM) view.getTag();
                C51538Ov2 c51538Ov2 = (C51538Ov2) this.A00;
                C53435QHe c53435QHe = c51538Ov2.A03;
                if (c53435QHe != null) {
                    ActivityInfo activityInfo = c52553PpM.A00;
                    QXK qxk = c53435QHe.A01;
                    Intent intent = QXK.A09;
                    QFB qfb = qxk.A06;
                    C24750yX.A0G(activityInfo, 0);
                    VideoChatLinkFullShareSheetDialogFragment videoChatLinkFullShareSheetDialogFragment = qfb.A00;
                    QIo qIo = videoChatLinkFullShareSheetDialogFragment.A01;
                    if (qIo != null) {
                        ((C8JM) qIo.A00.get()).A0D(qIo.A02, ((PackageItemInfo) activityInfo).packageName);
                        C273418w.A0G(qIo.A01.A02);
                    }
                    DialogC39082Ift dialogC39082Ift = videoChatLinkFullShareSheetDialogFragment.A00;
                    if (dialogC39082Ift != null) {
                        dialogC39082Ift.A04();
                    }
                    if (videoChatLinkFullShareSheetDialogFragment.isAdded() && !videoChatLinkFullShareSheetDialogFragment.isStateSaved()) {
                        videoChatLinkFullShareSheetDialogFragment.A0z();
                    }
                    String str3 = ((PackageItemInfo) activityInfo).packageName;
                    String str4 = ((PackageItemInfo) activityInfo).name;
                    Intent intentPutExtra = new Intent(QXK.A09).putExtra(AnonymousClass000.A00(58), qxk.A00.getPackageName().equals(str3) ? qxk.A08 : qxk.A07);
                    qxk.A04.dismiss();
                    ((C48293Myk) qxk.A05.get()).A00(qxk.A00, intentPutExtra, str3, str4);
                } else {
                    C48293Myk c48293Myk = c51538Ov2.A04;
                    Context context2 = c51538Ov2.A00;
                    Intent intent2 = c51538Ov2.A01;
                    ActivityInfo activityInfo2 = c52553PpM.A00;
                    c48293Myk.A00(context2, intent2, ((PackageItemInfo) activityInfo2).packageName, ((PackageItemInfo) activityInfo2).name);
                }
                i = -2098685755;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
