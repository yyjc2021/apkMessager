package p000X;

import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JXy {
    public C273418w A00;
    public C273418w A01;
    public Set A02;
    public boolean A03;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "e2ee";
            case 1:
                return "first_load";
            case 2:
                return "surface";
            default:
                return "revision_id";
        }
    }

    public final void A01() {
        if (this.A03) {
            C273418w.A0C(this.A01).markerEnd(413403486, (short) 2);
            this.A03 = false;
        }
    }

    public final synchronized void A02(boolean z, Integer num) {
        String strA0r;
        C24750yX.A0G(num, 0);
        if (this.A03) {
            C273418w.A0C(this.A01).markerEnd(413403486, (short) 4);
        }
        C273418w.A0C(this.A01).markerStart(413403486, true);
        int iIntValue = num.intValue();
        String strA00 = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? AbstractC22351AkC.A00(21) : "suggested_tab_open" : "stax_avatar_sticker_tray" : "stax_suggested_tab";
        C273418w.A0C(this.A01).markerAnnotate(413403486, A00(C0RG.A00), z);
        C273418w.A0C(this.A01).markerAnnotate(413403486, A00(C0RG.A0C), strA00);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
        String strA002 = A00(C0RG.A01);
        Set set = this.A02;
        quickPerformanceLoggerA0C.markerAnnotate(413403486, strA002, !set.contains(strA00));
        QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(this.A01);
        String strA003 = A00(C0RG.A0N);
        C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A00)).A00;
        if (c141366jS == null || (strA0r = AbstractC165617oR.A0r(c141366jS.A02)) == null) {
            strA0r = "";
        }
        quickPerformanceLoggerA0C2.markerAnnotate(413403486, strA003, strA0r);
        set.add(strA00);
        this.A03 = true;
    }
}
