package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Ht */
/* loaded from: classes2.dex */
public final class C29131Ht {
    public final C0M4 A03 = new C271818c(65687);
    public final C0M4 A02 = new C271818c(67424);
    public long A00 = 0;
    public boolean A01 = false;
    public volatile String A04 = "";

    public static void A00(C29131Ht c29131Ht, String str) {
        if (c29131Ht.A00 != 0) {
            ((UserFlowLogger) c29131Ht.A03.get()).flowMarkPoint(c29131Ht.A00, str);
            A01(c29131Ht, str);
        }
    }

    @NeverInline
    public static void A01(C29131Ht c29131Ht, String str) {
        c29131Ht.A04 = str;
        ((UserFlowLogger) c29131Ht.A03.get()).flowAnnotateWithCrucialData(c29131Ht.A00, "last_known_account_switch_state", str);
    }

    public void A02(String str) {
        if (this.A00 == 0 || this.A01) {
            return;
        }
        C0M4 c0m4 = this.A03;
        ((UserFlowLogger) c0m4.get()).flowAnnotate(this.A00, "inbox_state", str);
        A01(this, "inbox_load_success");
        ((UserFlowLogger) c0m4.get()).flowEndSuccess(this.A00);
        this.A00 = 0L;
    }
}
