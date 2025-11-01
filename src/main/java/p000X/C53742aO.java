package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.facebook.inject.FbInjector;

/* renamed from: X.2aO */
/* loaded from: classes2.dex */
public final class C53742aO {
    public final C53772aR A00;
    public final C53782aS A01;
    public final InterfaceC77103i2 A02;

    public C53742aO() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C53772aR c53772aR = (C53772aR) AbstractC272018e.A05(65556);
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
        this.A01 = new C53782aS(contextA00);
        this.A00 = c53772aR;
        this.A02 = interfaceC77103i2;
    }

    public static final C53072Yi A00(Context context, C53072Yi c53072Yi, boolean z) {
        Resources resources = new C53782aS(context).A00;
        String str = c53072Yi.A00;
        if (str != null) {
            C53072Yi c53072YiA00 = C53072Yi.A00(resources.getString(2132034233, str));
            if (z) {
                str = c53072YiA00.A00;
                if (str != null) {
                    c53072YiA00 = C53072Yi.A00(resources.getString(2132034236, str));
                }
                AnonymousClass066.A00(str);
            }
            String str2 = c53072YiA00.A00;
            if (str2 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                return C53072Yi.A00(sb.toString());
            }
            AnonymousClass066.A00(str2);
        } else {
            AnonymousClass066.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public final C53792aT A01(C53792aT c53792aT, int i) {
        CharSequence charSequence = c53792aT.A00;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequence);
            InterfaceC77103i2 interfaceC77103i2 = this.A02;
            if (interfaceC77103i2 != null) {
                C24750yX.A0F(spannableStringBuilderValueOf);
                interfaceC77103i2.A7c(spannableStringBuilderValueOf, i);
            }
            if (spannableStringBuilderValueOf != null) {
                return new C53792aT(spannableStringBuilderValueOf);
            }
            AnonymousClass066.A00(spannableStringBuilderValueOf);
        } else {
            AnonymousClass066.A00(charSequence);
        }
        throw C0RU.createAndThrow();
    }

    public final C53072Yi A02(int i) {
        C53072Yi c53072YiA00 = C53072Yi.A00(this.A00.A00.A00());
        C53072Yi c53072YiA002 = C53072Yi.A00(this.A01.A00.getString(2132034234, AnonymousClass001.A1Z(i)));
        String str = c53072YiA00.A00;
        if (str != null) {
            String str2 = c53072YiA002.A00;
            if (str2 != null) {
                return C53072Yi.A00(AbstractC10760Rg.A0Z(str, str2));
            }
            AnonymousClass066.A00(str2);
        } else {
            AnonymousClass066.A00(str);
        }
        throw C0RU.createAndThrow();
    }
}
