package p000X;

import com.facebook.base.activity.FbFragmentActivity;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class OBQ implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksCaaRegShowNux$evaluate$1";
    public final /* synthetic */ FbFragmentActivity A00;
    public final /* synthetic */ C273418w A01;

    public OBQ(FbFragmentActivity fbFragmentActivity, C273418w c273418w) {
        this.A00 = fbFragmentActivity;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA04 = ((C46391LzJ) C273418w.A0D(this.A01)).A04(TimeUnit.MILLISECONDS);
        FbFragmentActivity fbFragmentActivity = this.A00;
        if (zA04) {
            fbFragmentActivity.A5G(new LWE(fbFragmentActivity, 3));
        } else {
            fbFragmentActivity.finish();
        }
    }
}
