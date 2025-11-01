package p000X;

import android.content.Context;
import android.view.WindowManager;

/* renamed from: X.Gfu */
/* loaded from: classes7.dex */
public class C34820Gfu implements OWE {
    public DialogC37896Hzm A00;
    public Integer A01;
    public boolean A02;
    public final Context A03;
    public final String A04;

    public C34820Gfu(Context context, int i) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A04 = context.getString(i);
    }

    public static void A01(Object obj) {
        ((C34820Gfu) obj).DDQ();
    }

    @Override // p000X.OWE
    public void ABM() {
        if (this.A00 == null) {
            Integer num = this.A01;
            Context context = this.A03;
            DialogC37896Hzm dialogC37896Hzm = num != null ? new DialogC37896Hzm(context, num.intValue()) : new DialogC37896Hzm(context);
            this.A00 = dialogC37896Hzm;
            dialogC37896Hzm.setCancelable(this.A02);
            DialogC37896Hzm dialogC37896Hzm2 = this.A00;
            C24750yX.A0F(dialogC37896Hzm2);
            dialogC37896Hzm2.A04(this.A04);
            DialogC37896Hzm dialogC37896Hzm3 = this.A00;
            if (dialogC37896Hzm3 == null) {
                throw AnonymousClass001.A0O();
            }
            C5ET.A00(dialogC37896Hzm3);
            try {
                DialogC37896Hzm dialogC37896Hzm4 = this.A00;
                C24750yX.A0F(dialogC37896Hzm4);
                dialogC37896Hzm4.show();
            } catch (WindowManager.BadTokenException unused) {
            }
        }
    }

    @Override // p000X.OWE
    public void DDQ() {
        DialogC37896Hzm dialogC37896Hzm = this.A00;
        if (dialogC37896Hzm == null || !dialogC37896Hzm.isShowing()) {
            return;
        }
        try {
            DialogC37896Hzm dialogC37896Hzm2 = this.A00;
            C24750yX.A0F(dialogC37896Hzm2);
            dialogC37896Hzm2.dismiss();
        } catch (IllegalArgumentException unused) {
        }
        this.A00 = null;
    }

    public C34820Gfu(Context context, String str) {
        C18P.A1I(context, str);
        this.A03 = context;
        this.A04 = str;
    }
}
