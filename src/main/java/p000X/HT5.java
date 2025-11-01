package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HT5 {
    public C41972Jsm A00;
    public C40945JZa A01;
    public J1E A02;
    public J1F A03;
    public J1G A04;
    public J1H A05;
    public Integer A06;
    public Integer A07;
    public boolean A08;

    public HT5() {
        C41972Jsm c41972Jsm = new C41972Jsm(null, null, C43707Kjp.A00, C43708Kjq.A00);
        this.A05 = null;
        this.A02 = null;
        this.A01 = null;
        this.A07 = null;
        this.A06 = null;
        this.A03 = null;
        this.A04 = null;
        this.A00 = c41972Jsm;
        this.A08 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C40945JZa A00(C0WC c0wc) {
        return ((HT5) c0wc.getValue()).A01;
    }

    public static /* synthetic */ HT5 A01(C40945JZa c40945JZa, J1E j1e, J1F j1f, J1G j1g, J1H j1h, HT5 ht5, Integer num, Integer num2, int i) {
        if ((i & 1) != 0) {
            j1h = ht5.A05;
        }
        if ((i & 2) != 0) {
            j1e = ht5.A02;
        }
        if ((i & 4) != 0) {
            c40945JZa = ht5.A01;
        }
        if ((i & 8) != 0) {
            num = ht5.A07;
        }
        if ((i & 16) != 0) {
            num2 = ht5.A06;
        }
        if ((i & 32) != 0) {
            j1f = ht5.A03;
        }
        if ((i & 64) != 0) {
            j1g = ht5.A04;
        }
        C41972Jsm c41972Jsm = ht5.A00;
        boolean z = ht5.A08;
        C24750yX.A0G(c41972Jsm, 7);
        HT5 ht52 = new HT5();
        ht52.A05 = j1h;
        ht52.A02 = j1e;
        ht52.A01 = c40945JZa;
        ht52.A07 = num;
        ht52.A06 = num2;
        ht52.A03 = j1f;
        ht52.A04 = j1g;
        ht52.A00 = c41972Jsm;
        ht52.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ht52;
    }

    public static List A04(C0WC c0wc) {
        J1H j1h = ((HT5) c0wc.getValue()).A05;
        C24750yX.A0K(j1h, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.TaskManagementState.Active");
        return ((C39685ItD) j1h).A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HT5) {
                HT5 ht5 = (HT5) obj;
                if (!C24750yX.areEqual(this.A05, ht5.A05) || !C24750yX.areEqual(this.A02, ht5.A02) || !C24750yX.areEqual(this.A01, ht5.A01) || !C24750yX.areEqual(this.A07, ht5.A07) || !C24750yX.areEqual(this.A06, ht5.A06) || !C24750yX.areEqual(this.A03, ht5.A03) || !C24750yX.areEqual(this.A04, ht5.A04) || !C24750yX.areEqual(this.A00, ht5.A00) || this.A08 != ht5.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, ((((((((((((AnonymousClass001.A00(this.A05) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A04)) * 31), this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TaskUIState(taskManagementState=");
        sbA0k.append(this.A05);
        sbA0k.append(", fddTaskConfirmationState=");
        sbA0k.append(this.A02);
        sbA0k.append(", inProgressTask=");
        sbA0k.append(this.A01);
        sbA0k.append(", editTaskIndex=");
        sbA0k.append(this.A07);
        sbA0k.append(", deleteTaskIndex=");
        sbA0k.append(this.A06);
        sbA0k.append(", promptContent=");
        sbA0k.append(this.A03);
        sbA0k.append(", taskEditState=");
        sbA0k.append(this.A04);
        sbA0k.append(", errorInfo=");
        sbA0k.append(this.A00);
        sbA0k.append(", showTaskEditSheet=");
        return AbstractC36440HSv.A0i(sbA0k, this.A08);
    }
}
