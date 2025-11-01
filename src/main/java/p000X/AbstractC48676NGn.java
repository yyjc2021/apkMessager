package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlinx.datetime.DateTimePeriod$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = OIG.class)
/* renamed from: X.NGn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48676NGn {
    public static final DateTimePeriod$Companion Companion = new DateTimePeriod$Companion();

    private int A00() {
        return this instanceof C50390OQa ? ((C50390OQa) this).A00 : ((C50391OQb) this).A00;
    }

    private long A01() {
        if (this instanceof C50390OQa) {
            return ((C50390OQa) this).A02;
        }
        return 0L;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AbstractC48676NGn) {
                AbstractC48676NGn abstractC48676NGn = (AbstractC48676NGn) obj;
                if ((this instanceof C50390OQa ? ((C50390OQa) this).A01 : ((C50391OQb) this).A01) != (abstractC48676NGn instanceof C50390OQa ? ((C50390OQa) abstractC48676NGn).A01 : ((C50391OQb) abstractC48676NGn).A01) || A00() != abstractC48676NGn.A00() || A01() != abstractC48676NGn.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this instanceof C50390OQa ? ((C50390OQa) this).A01 : ((C50391OQb) this).A01) * 31) + A00()) * 31) + C18O.A00(A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        int i;
        int iA01;
        int iA00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i2 = this instanceof C50390OQa ? ((C50390OQa) this).A01 : ((C50391OQb) this).A01;
        if (i2 > 0 || (iA00 = A00()) > 0) {
            z = false;
        } else {
            long jA01 = A01();
            if (jA01 <= 0 && ((i2 | iA00) != 0 || jA01 != 0)) {
                z = true;
            }
        }
        if (z) {
            sbA0k.append('-');
            i = -1;
        } else {
            i = 1;
        }
        sbA0k.append('P');
        int i3 = i2 / 12;
        if (i3 != 0) {
            sbA0k.append(i3 * i);
            sbA0k.append('Y');
        }
        int i4 = i2 % 12;
        if (i4 != 0) {
            sbA0k.append(i4 * i);
            sbA0k.append('M');
        }
        int iA002 = A00();
        if (iA002 != 0) {
            sbA0k.append(iA002 * i);
            sbA0k.append('D');
        }
        boolean z2 = this instanceof C50391OQb;
        int iA012 = z2 ? 0 : (int) (A01() / 3600000000000L);
        String str = "";
        String str2 = "T";
        if (iA012 != 0) {
            sbA0k.append("T");
            sbA0k.append(iA012 * i);
            sbA0k.append('H');
            str2 = "";
        }
        if (z2 || (iA01 = (int) ((A01() % 3600000000000L) / 60000000000L)) == 0) {
            str = str2;
        } else {
            sbA0k.append(str2);
            sbA0k.append(iA01 * i);
            sbA0k.append('M');
        }
        if (!z2) {
            int iA013 = (int) ((A01() % 60000000000L) / 1000000000);
            int iA014 = (int) (A01() % 1000000000);
            if ((iA013 | iA014) != 0) {
                sbA0k.append(str);
                sbA0k.append(iA013 != 0 ? Integer.valueOf(iA013 * i) : iA014 * i < 0 ? "-0" : ConstantsKt.CAMERA_ID_FRONT);
                if (iA014 != 0) {
                    sbA0k.append('.');
                    sbA0k.append(AbstractC18130li.A0F(String.valueOf(Math.abs(iA014)), 9));
                }
                sbA0k.append('S');
            }
        }
        if (sbA0k.length() == 1) {
            sbA0k.append("0D");
        }
        return C24750yX.A03(sbA0k);
    }
}
