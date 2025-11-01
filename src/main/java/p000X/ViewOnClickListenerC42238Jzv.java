package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.TextView;
import com.facebook.payments.p2m.buyershipping.AddShippingAddressActivity;
import com.facebook.quicksilver.views.common.QuicksilverShareMenuDialogFragment;

/* renamed from: X.Jzv */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42238Jzv implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2311$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public ViewOnClickListenerC42238Jzv(Object obj, Object obj2, String str, int i) {
        this.f2311$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        Intent launchIntentForPackage;
        switch (this.f2311$t) {
            case 0:
                iA05 = C0DX.A05(-2134880477);
                C41955JsQ.A01((C41955JsQ) this.A00, this.A02);
                i = -38285153;
                break;
            case 1:
                iA05 = C0DX.A05(1014631698);
                ((A53) C273418w.A0D(((C37503Hry) this.A01).A01)).A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "app_opened");
                String str = this.A02;
                Context contextA0B = AbstractC93734aB.A0B(((C37608Hth) this.A00).A04);
                PackageManager packageManager = contextA0B.getPackageManager();
                if (packageManager != null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage(str)) != null) {
                    AbstractC10200Or.A0B(contextA0B, launchIntentForPackage);
                }
                i = -1545235594;
                break;
            case 2:
                iA05 = C0DX.A05(-1700919647);
                Context context = (Context) this.A00;
                C24750yX.A0F(context);
                String str2 = this.A02;
                C24750yX.A0F(str2);
                Intent intentA0E = C18N.A0E(context, AddShippingAddressActivity.class);
                if (str2.length() != 0) {
                    intentA0E.putExtra("invoice_id", str2);
                }
                AbstractC22359AkK.A16(context, intentA0E);
                ((C09Z) this.A01).A0z();
                i = 766434195;
                break;
            default:
                iA05 = C0DX.A05(-14290339);
                Object systemService = view.getContext().getSystemService("clipboard");
                C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("", this.A02));
                TextView textView = (TextView) this.A00;
                QuicksilverShareMenuDialogFragment quicksilverShareMenuDialogFragment = (QuicksilverShareMenuDialogFragment) this.A01;
                textView.setText(quicksilverShareMenuDialogFragment.getString(2132023031));
                View.OnTouchListener onTouchListener = QuicksilverShareMenuDialogFragment.A06;
                ((NP2) C273418w.A0D(quicksilverShareMenuDialogFragment.A05)).A0A(EnumC46668MKu.A0r);
                i = 990516630;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
