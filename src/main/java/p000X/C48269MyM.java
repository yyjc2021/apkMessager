package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.MyM */
/* loaded from: classes9.dex */
public final class C48269MyM {
    public final Context A00 = FbInjector.A00();

    public final MKS A00() {
        Integer num;
        Context context = this.A00;
        C24750yX.A0B(context);
        AbstractC93754aD.A13(context);
        AbstractC44810L6p.A1I(AbstractC272018e.A07(context, 65552));
        Object objA00 = AbstractC47590Mku.A01.A00(context, AbstractC47590Mku.A00);
        C24750yX.A0C(objA00);
        String string = ((C056302e) objA00).A00("BizAppBizAppLoginType").getString("login_type", "FB");
        C24750yX.A0C(string);
        if (string.equals("IG")) {
            num = C0RG.A00;
        } else if (string.equals("FB")) {
            num = C0RG.A01;
        } else {
            if (!string.equals("MWA")) {
                throw AnonymousClass001.A0L(string);
            }
            num = C0RG.A0C;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return MKS.FACEBOOK;
        }
        if (iIntValue == 0) {
            return MKS.INSTAGRAM;
        }
        if (iIntValue == 2) {
            return MKS.MANAGED_META_ACCOUNT;
        }
        throw C18N.A16();
    }
}
