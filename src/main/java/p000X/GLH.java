package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.service.model.NewMessageResult;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class GLH {
    public final NewMessageResult A00;
    public final Exception A01;
    public final Integer A02;
    public final Integer A03;
    public final int A04;
    public final String A05;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLH(NewMessageResult newMessageResult, Exception exc, Integer num, Integer num2, String str, int i) {
        int iIntValue = num.intValue();
        boolean z = false;
        if (iIntValue == 0 || iIntValue == 1) {
            Preconditions.checkState(AbstractC93744aC.A1X(num2, C0RG.A00));
            if (newMessageResult == null) {
                z = true;
            }
        } else {
            Preconditions.checkState(C18O.A1W(num2, C0RG.A00));
            if (exc == null) {
            }
        }
        Preconditions.checkState(z);
        this.A03 = num;
        this.A02 = num2;
        this.A04 = i;
        this.A01 = exc;
        this.A00 = newMessageResult;
        this.A05 = str;
    }

    public static GLH A00(Exception exc, int i) {
        return new GLH(null, exc, C0RG.A01, C0RG.A08, null, i);
    }

    public int A01() {
        Preconditions.checkState(C18O.A1W(this.A03, C0RG.A01));
        return this.A04;
    }

    public String A02() {
        Preconditions.checkState(C18O.A1W(this.A03, C0RG.A01));
        Integer num = this.A02;
        if (num == C0RG.A08) {
            return StringFormatUtil.formatStrLocaleSafe(GFm.A01(num), this.A01);
        }
        Integer num2 = C0RG.A0B;
        String strA01 = GFm.A01(num);
        return num == num2 ? StringFormatUtil.formatStrLocaleSafe("%s %s", strA01, this.A05) : strA01;
    }

    public String A03() {
        Preconditions.checkState(C18O.A1W(this.A03, C0RG.A01));
        return this.A05;
    }
}
