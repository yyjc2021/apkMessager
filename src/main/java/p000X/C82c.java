package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.82c */
/* loaded from: classes5.dex */
public final class C82c {
    public final C82a A00;

    public C82c(C82a c82a) {
        this.A00 = c82a;
    }

    public View.OnClickListener A00(ThreadKey threadKey, int i) {
        A7j a7j;
        long j;
        C82b c82b = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c82b.A06;
        c1ye.A05("messaging.threadview.banner.dismissbutton.ThreadViewBannerDismissButtonClickListenerInterfaceSpec", "getOnClickListener");
        try {
            try {
                try {
                    if (i == 995) {
                        if (C82b.A00(c82b)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.groupchatupgrades.dismissthreadviewbannerclicklistener.GroupChatUpgradeDismissThreadViewBannerClickListenerImplementation", "getOnClickListener");
                            a7j = new A7j(c82b.A01, threadKey, 2);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 18 && C82b.A01(c82b)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.banner.highlightssetting.dismissclicklistener.HighlightsSettingThreadViewBannerDismissButtonClickListenerImplementation", "getOnClickListener");
                        a7j = new A7j(c82b.A02, threadKey, 6);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return null;
                    return a7j;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public int[] A01() {
        C82b c82b = this.A00.A00;
        int[] iArr = c82b.A03;
        if (iArr != null) {
            return iArr;
        }
        int i = c82b.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(C82b.A00(c82b) ? 1 : 0);
            int i3 = A1N;
            if (C82b.A01(c82b)) {
                i3 = A1N + 1;
            }
            c82b.A00 = i3;
            i2 = i3;
        }
        int[] iArr2 = new int[i2];
        char c = 0;
        if (C82b.A00(c82b)) {
            iArr2[0] = 995;
            c = 1;
        }
        if (C82b.A01(c82b)) {
            iArr2[c] = 18;
        }
        c82b.A03 = iArr2;
        return iArr2;
    }
}
