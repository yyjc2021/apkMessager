package p000X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.Window;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videoinput.api.gen.VideoInputApi;
import com.facebook.rsys.videoinput.api.gen.VideoInputStream;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.JrA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41889JrA {
    public static final C41889JrA A0C = new C41889JrA();
    public Window A00;
    public VideoInputStream A01;
    public AnonymousClass469 A02;
    public InterfaceC44391Kvu A03;
    public C4D0 A05;
    public JSM A06;
    public final C0WC A0A;
    public final C0WF A0B;
    public String A04 = "";
    public final Handler A07 = AnonymousClass001.A09();
    public final Runnable A09 = new RunnableC42997KTx(this);
    public final Object A08 = AnonymousClass001.A0S();

    public C41889JrA() {
        C0VW c0vwA10 = AbstractC22352AkD.A10(EnumC39747IuG.A02);
        this.A0A = c0vwA10;
        this.A0B = c0vwA10;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009c A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0019, B:9:0x0023, B:11:0x003a, B:13:0x0045, B:15:0x0057, B:17:0x0064, B:19:0x0082, B:20:0x008b, B:21:0x008c, B:22:0x009c), top: B:28:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Window window, AnonymousClass469 anonymousClass469, C41889JrA c41889JrA, String str, C4D0 c4d0) {
        C24750yX.A0J(anonymousClass469, c4d0);
        synchronized (c41889JrA.A08) {
            if (!C24750yX.areEqual(c41889JrA.A04, str)) {
                c41889JrA.A01();
                c41889JrA.A00 = window;
                c41889JrA.A04 = str;
                c41889JrA.A02 = anonymousClass469;
                c41889JrA.A05 = c4d0;
            }
            C0WC c0wc = c41889JrA.A0A;
            if (c0wc.getValue() == EnumC39747IuG.A02) {
                c0wc.D60(EnumC39747IuG.A03);
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                JSM jsm = new JSM();
                jsm.A00 = config;
                jsm.A01 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41889JrA.A06 = jsm;
                C40259J6x c40259J6x = new C40259J6x();
                c40259J6x.A00 = jsm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41889JrA.A03 = c40259J6x.A00();
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(c41889JrA.A04);
                if (interfaceC186928qq != null) {
                    InterfaceC881448s interfaceC881448s = VideoInputApi.CONVERTER;
                    C24750yX.A0D(interfaceC881448s);
                    VideoInputApi videoInputApi = (VideoInputApi) interfaceC186928qq.AZE(interfaceC881448s);
                    if (videoInputApi != null) {
                        interfaceC186928qq.A6P(new C22686Apm(c41889JrA, 2));
                        ListenableFuture listenableFutureRequestVideoInputStream = videoInputApi.requestVideoInputStream(new StreamInfo(1, null));
                        KJX kjxA01 = KJX.A01(c41889JrA, 42);
                        AnonymousClass469 anonymousClass4692 = c41889JrA.A02;
                        if (anonymousClass4692 == null) {
                            C24750yX.A0O("backgroundExecutorService");
                            throw C0RU.createAndThrow();
                        }
                        C1E6.A0E(kjxA01, listenableFutureRequestVideoInputStream, anonymousClass4692);
                        Handler handler = c41889JrA.A07;
                        Runnable runnable = c41889JrA.A09;
                        handler.removeCallbacks(runnable);
                        handler.postDelayed(runnable, 0L);
                    } else {
                        c41889JrA.A01();
                    }
                }
            }
        }
    }

    public final void A01() {
        synchronized (this.A08) {
            C0WC c0wc = this.A0A;
            Object value = c0wc.getValue();
            EnumC39747IuG enumC39747IuG = EnumC39747IuG.A02;
            if (value != enumC39747IuG) {
                c0wc.D60(enumC39747IuG);
                this.A07.removeCallbacks(this.A09);
                try {
                    VideoInputStream videoInputStream = this.A01;
                    if (videoInputStream != null) {
                        videoInputStream.enable(false);
                    }
                    this.A01 = null;
                    JSM jsm = this.A06;
                    if (jsm == null) {
                        C24750yX.A0O("bitmapPool");
                        throw C0RU.createAndThrow();
                    }
                    jsm.A02 = true;
                    Map map = jsm.A01;
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        List list = (List) C18P.A0g(itA12);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((Bitmap) it.next()).recycle();
                        }
                        list.clear();
                    }
                    map.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
