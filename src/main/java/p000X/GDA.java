package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.common.stringformat.StringFormatUtil;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes7.dex */
public abstract class GDA {
    public final C104384un A00 = new C104384un();

    public Intent A01(Context context, String str) {
        if (this instanceof EXu) {
            if (AbstractC18140lj.A0d(str, EXu.A00, false)) {
                return new Intent("android.intent.action.VIEW", C0C4.A04(str));
            }
            return null;
        }
        try {
            AnonymousClass536 anonymousClass536A02 = this.A00.A02(str.replaceAll("v\\d+\\.\\d+\\/", ""));
            if (anonymousClass536A02 != null) {
                return ((HMM) anonymousClass536A02.A01).ACc(context, anonymousClass536A02.A00);
            }
        } catch (FQD unused) {
        }
        return null;
    }

    public void A02(HMM hmm, String str) {
        try {
            this.A00.A03(str, hmm);
        } catch (C36178HHr e) {
            C18960nH.A08(getClass(), "Invalid uri template: %s", e, str);
        }
    }

    public void A03(String str, String str2) {
        try {
            C104384un c104384un = this.A00;
            C34769Gf0 c34769Gf0 = new C34769Gf0();
            c34769Gf0.A00 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c104384un.A03(str, c34769Gf0);
        } catch (C36178HHr e) {
            C18960nH.A05(getClass(), StringFormatUtil.formatStrLocaleSafe("Invalid uri template: %s", str), e);
        }
    }
}
