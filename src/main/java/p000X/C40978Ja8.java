package p000X;

import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ja8 */
/* loaded from: classes8.dex */
public final class C40978Ja8 {
    public int A00;
    public int A01;
    public C45I A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public InterfaceC76673fl A07;
    public ImmutableList A08;

    public static Fragment A00(GDPRConsentsActivity gDPRConsentsActivity) {
        C0X0 c0x0BH4 = gDPRConsentsActivity.BH4();
        C40978Ja8 c40978Ja8 = gDPRConsentsActivity.A02;
        C06D.A02(c40978Ja8);
        return c0x0BH4.A0a(c40978Ja8.A02());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C58462jc A01() {
        if (!A04()) {
            return null;
        }
        this.A00 = -1;
        this.A01++;
        if (A04()) {
            K4Q k4q = (K4Q) this.A04.get();
            ImmutableList immutableList = this.A08;
            Preconditions.checkNotNull(immutableList);
            new Handler().post(new KUB(k4q, AbstractC36435HSq.A0r(AbstractC165607oQ.A0G(immutableList, this.A01 + 1), -1230951122)));
        }
        ImmutableList immutableList2 = this.A08;
        Preconditions.checkNotNull(immutableList2);
        return (C58462jc) immutableList2.get(this.A01);
    }

    public String A02() {
        int i = this.A01;
        int i2 = this.A00;
        if (i == -1) {
            return "gdpr_";
        }
        StringBuilder sbA0n = AnonymousClass001.A0n("gdpr_consent_");
        if (i2 == -1) {
            sbA0n.append(i);
        } else {
            sbA0n.append(i);
            sbA0n.append("_checkup_");
            sbA0n.append(i2);
        }
        return sbA0n.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A03() {
        int i;
        ImmutableList immutableList = this.A08;
        return immutableList != null && (i = this.A01) >= 0 && i < immutableList.size() && this.A00 + 1 < ((C58462jc) this.A08.get(this.A01)).A1K(-746436398, 1055088658).size();
    }

    public boolean A04() {
        ImmutableList immutableList = this.A08;
        return immutableList != null && this.A01 + 1 < immutableList.size();
    }
}
