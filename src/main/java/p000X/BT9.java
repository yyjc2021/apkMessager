package p000X;

import android.view.View;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes6.dex */
public final class BT9 extends C0JW {

    /* renamed from: $t */
    public final int f1103$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT9(int i) {
        this(null, StringTreeSet.OFFSET_BASE_ENCODING);
        this.f1103$t = i;
    }

    public boolean equals(Object obj) {
        switch (this.f1103$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT9)) {
                    return false;
                }
                BT9 bt9 = (BT9) obj;
                return bt9.f1103$t == 0 && C24750yX.areEqual(this.A01, bt9.A01) && C24750yX.areEqual(this.A00, bt9.A00) && C24750yX.areEqual(this.A03, bt9.A03) && C24750yX.areEqual(this.A02, bt9.A02) && this.A05 == bt9.A05 && C24750yX.areEqual(this.A04, bt9.A04) && this.A06 == bt9.A06;
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT9)) {
                    return false;
                }
                BT9 bt92 = (BT9) obj;
                return bt92.f1103$t == 2 && C24750yX.areEqual(this.A04, bt92.A04) && this.A05 == bt92.A05 && this.A06 == bt92.A06 && C24750yX.areEqual(this.A00, bt92.A00) && C24750yX.areEqual(this.A01, bt92.A01) && C24750yX.areEqual(this.A02, bt92.A02) && C24750yX.areEqual(this.A03, bt92.A03);
        }
    }

    public int hashCode() {
        int iA03;
        int iA00;
        switch (this.f1103$t) {
            case 0:
                iA03 = (AbstractC56782gY.A01(((((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A05) + AbstractC93734aB.A02(this.A04)) * 31;
                iA00 = AbstractC56782gY.A02(this.A06);
                break;
            case 1:
            default:
                return super.hashCode();
            case 2:
                iA03 = AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A04), this.A05), this.A06))));
                iA00 = AnonymousClass001.A00(this.A03);
                break;
        }
        return iA03 + iA00;
    }

    public String toString() {
        if (2 - this.f1103$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlockUserViewModel(user=");
        sbA0k.append(this.A04);
        sbA0k.append(", isBlockOp=");
        sbA0k.append(this.A05);
        sbA0k.append(", isInProgress=");
        sbA0k.append(this.A06);
        sbA0k.append(", blockOperationClickListener=");
        sbA0k.append(this.A00);
        sbA0k.append(", learnMoreClickListener=");
        sbA0k.append(this.A01);
        sbA0k.append(", notReadyToBlockClickListener=");
        sbA0k.append(this.A02);
        sbA0k.append(ECE.A00(232));
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BT9(Boolean bool, int i) {
        Boolean bool2 = bool;
        this.f1103$t = 0;
        this((Summary) null, (i & 4) != 0 ? false : bool2, (Boolean) false, (Integer) null, (Map) null, false, false);
    }

    @NeverInline
    public BT9(Summary summary, Boolean bool, Boolean bool2, Integer num, Map map, boolean z, boolean z2) {
        this.f1103$t = 0;
        this.A01 = num;
        this.A00 = map;
        this.A03 = bool;
        this.A02 = bool2;
        this.A05 = z;
        this.A04 = summary;
        this.A06 = z2;
    }

    public BT9(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, ThreadSummary threadSummary, User user, boolean z, boolean z2) {
        this.f1103$t = 2;
        this.A04 = user;
        this.A05 = z;
        this.A06 = z2;
        this.A00 = onClickListener;
        this.A01 = onClickListener2;
        this.A02 = onClickListener3;
        this.A03 = threadSummary;
    }

    public BT9(View.OnClickListener onClickListener, UBW ubw, EnumC122555pn enumC122555pn, C27023CnZ c27023CnZ, InterfaceC36401HRb interfaceC36401HRb, boolean z) {
        this.f1103$t = 1;
        C24750yX.A0G(enumC122555pn, 7);
        this.A05 = false;
        this.A04 = ubw;
        this.A03 = onClickListener;
        this.A06 = z;
        this.A01 = interfaceC36401HRb;
        this.A00 = c27023CnZ;
        this.A02 = enumC122555pn;
    }
}
