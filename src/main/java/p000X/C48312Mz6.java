package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mz6 */
/* loaded from: classes9.dex */
public final class C48312Mz6 {
    public Context A00;
    public InterfaceC76673fl A01;

    public static final C48312Mz6 A00(C45U c45u) {
        C48312Mz6 c48312Mz6 = new C48312Mz6();
        c48312Mz6.A00 = FbInjector.A00();
        c48312Mz6.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48312Mz6;
    }

    public SpannableString A01(InterfaceC44299KuK interfaceC44299KuK, int i) {
        Object objA09 = AbstractC272018e.A09(this.A01, 66203);
        Context context = this.A00;
        C0DK c0dkA0M = AbstractC44812L6r.A0M(context);
        c0dkA0M.A03(AbstractC93744aC.A0l(context.getResources(), context.getResources().getString(2132018603), i));
        c0dkA0M.A06(new C37178Hjw(2, objA09, interfaceC44299KuK, this), "[[learn_more_link]]", ECG.A0v(context, 2132029721), 33);
        return c0dkA0M.A00();
    }
}
