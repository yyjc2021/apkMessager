package p000X;

import com.facebook.quicksilver.QuicksilverActivity;

/* renamed from: X.MzC */
/* loaded from: classes9.dex */
public final class C48318MzC {
    public final /* synthetic */ QuicksilverActivity A00;
    public final /* synthetic */ Runnable A01;

    public C48318MzC(QuicksilverActivity quicksilverActivity, Runnable runnable) {
        this.A00 = quicksilverActivity;
        this.A01 = runnable;
    }

    public void A00() {
        QuicksilverActivity quicksilverActivity = this.A00;
        DialogC37896Hzm dialogC37896Hzm = quicksilverActivity.A02;
        if (dialogC37896Hzm != null) {
            dialogC37896Hzm.dismiss();
        }
        AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(quicksilverActivity, 49494), 2132023034);
        quicksilverActivity.finish();
        quicksilverActivity.A0J = false;
    }
}
