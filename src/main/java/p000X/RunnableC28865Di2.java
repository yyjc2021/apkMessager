package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Di2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28865Di2 implements Runnable {
    public static final String __redex_internal_original_name = "FakeOEMStoreDownloadServiceHelper$start$sendEventRunnable$2$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ AbstractC52805Pth A01;
    public final /* synthetic */ C0CN A02;
    public final /* synthetic */ EnumC52192Pex[] A03;

    @NeverInline
    public RunnableC28865Di2(Handler handler, AbstractC52805Pth abstractC52805Pth, C0CN c0cn, EnumC52192Pex[] enumC52192PexArr) {
        this.A01 = abstractC52805Pth;
        this.A03 = enumC52192PexArr;
        this.A02 = c0cn;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC52805Pth abstractC52805Pth = this.A01;
        EnumC52192Pex[] enumC52192PexArr = this.A03;
        C0CN c0cn = this.A02;
        abstractC52805Pth.A01(enumC52192PexArr[c0cn.element]);
        int i = c0cn.element + 1;
        c0cn.element = i;
        if (i < enumC52192PexArr.length) {
            this.A00.postDelayed(this, 1000L);
        }
    }
}
