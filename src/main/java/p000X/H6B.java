package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.plugins.threadsettings.videocalling.titlebar.RtcVideoTitleBarButton;
import com.facebook.messaging.rtc.plugins.threadsettings.voip.titlebar.RtcVoipTitleBarButton;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6B implements HOV {
    public final C273418w A00;
    public final HRZ A01;
    public final C32819Fcg A02;

    public H6B(HRZ hrz, C32819Fcg c32819Fcg) {
        this.A02 = c32819Fcg;
        this.A01 = hrz;
        this.A00 = AbstractC29061Hl.A02(c32819Fcg.A03, 81932);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    @Override // p000X.HOV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        boolean z;
        FYC fyc;
        long j;
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        GE9 ge9 = (GE9) C273418w.A0D(this.A00);
        C32819Fcg c32819Fcg = this.A02;
        ThreadKey threadKey = c32819Fcg.A08.A01;
        C24750yX.A0G(threadKey, 0);
        if (GE9.A00(threadKey, ge9)) {
            z = C18N.A1X(ge9.A00, 72343359687894924L);
        }
        if (!z) {
            return C17700kr.A00;
        }
        GJI gji = ((C33682Ftk) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_titlebar_TitleBarItemInterfaceSpec", "All", new Object[]{c32819Fcg.A00, c32819Fcg.A03, threadKey, c31753Es0.A00, c31753Es0.A01, this.A01, c31753Es0.A03})).A00;
        String[] strArr = gji.A0C;
        if (strArr == null) {
            int i = gji.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(GJI.A01(gji) ? 1 : 0);
                int i3 = A1N;
                if (GJI.A00(gji)) {
                    i3 = A1N + 1;
                }
                gji.A00 = i3;
                i2 = i3;
            }
            strArr = new String[i2];
            char c = 0;
            if (GJI.A01(gji)) {
                strArr[0] = "rtc_voip";
                c = 1;
            }
            if (GJI.A00(gji)) {
                strArr[c] = "rtc_video";
            }
            gji.A0C = strArr;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (String str : strArr) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gji.A06;
            c1ye.A05("messaging.threadsettings.titlebar.TitleBarItemInterfaceSpec", "getTitleBarButtonItem");
            try {
                if (str.equals("rtc_voip") && GJI.A01(gji)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.threadsettings.voip.titlebar.RtcVoipTitleBarButton", "getTitleBarButtonItem");
                    try {
                        try {
                            RtcVoipTitleBarButton rtcVoipTitleBarButton = gji.A08;
                            Context context = rtcVoipTitleBarButton.A00;
                            String strA0t = C18N.A0t(context, 2132034381);
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5X;
                            ViewOnClickListenerC34497GaV viewOnClickListenerC34497GaV = new ViewOnClickListenerC34497GaV(context, rtcVoipTitleBarButton.A01, rtcVoipTitleBarButton.A02, rtcVoipTitleBarButton.A03, rtcVoipTitleBarButton.A04, rtcVoipTitleBarButton.A05);
                            fyc = new FYC();
                            fyc.A02 = strA0t;
                            fyc.A01 = enumC34131dQ;
                            fyc.A00 = viewOnClickListenerC34497GaV;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } else if (str.equals("rtc_video") && GJI.A00(gji)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.threadsettings.videocalling.titlebar.RtcVideoTitleBarButton", "getTitleBarButtonItem");
                    RtcVideoTitleBarButton rtcVideoTitleBarButton = gji.A07;
                    Context context2 = rtcVideoTitleBarButton.A00;
                    String strA0t2 = C18N.A0t(context2, 2132034390);
                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1U;
                    ViewOnClickListenerC34496GaU viewOnClickListenerC34496GaU = new ViewOnClickListenerC34496GaU(context2, rtcVideoTitleBarButton.A01, rtcVideoTitleBarButton.A02, rtcVideoTitleBarButton.A03, rtcVideoTitleBarButton.A04, rtcVideoTitleBarButton.A05);
                    fyc = new FYC();
                    fyc.A02 = strA0t2;
                    fyc.A01 = enumC34131dQ2;
                    fyc.A00 = viewOnClickListenerC34496GaU;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else {
                    c1ye.A00();
                    fyc = null;
                }
                if (fyc != null) {
                    arrayListA0t.add(fyc);
                }
            } finally {
                c1ye.A00();
            }
        }
        return arrayListA0t;
    }
}
