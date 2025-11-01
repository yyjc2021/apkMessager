package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41875Jqv {
    public Context A00;
    public Object A01;

    public C41875Jqv() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C40289J8k A00(C41875Jqv c41875Jqv, String str, C03R c03r, Function0 function0) {
        C40127J1q c40127J1qA00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(c41875Jqv.A00);
        C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6A0L);
        I10 i10A00 = AbstractC40385JCc.A00(c41681s6A0L);
        i10A00.A04.A02 = str;
        if (c03r != null) {
            String str2 = (String) c03r.first;
            Object obj = c03r.second;
            C24750yX.A0G(c41681s6A0L, 0);
            I0W i0w = new I0W(c41681s6A0L);
            C24750yX.A0G(str2, 0);
            ((I16) i0w).A05 = str2;
            ((I16) i0w).A04 = str2;
            ((I16) i0w).A03 = AbstractC165607oQ.A0b(new C43985Koc(obj, 49));
            c40127J1qA00 = AbstractC40387JCe.A00(i0w);
        } else {
            c40127J1qA00 = null;
        }
        i10A00.A03 = c40127J1qA00;
        c41693JluA00.A00 = i10A00;
        c41693JluA00.A02 = new C49346NmW(function0, 0);
        return c41693JluA00.A01(CallerContext.A0B("FBAutofillToastLauncher"));
    }

    public static final void A01(NG9 ng9, C41875Jqv c41875Jqv, String str, C03R c03r, Function0 function0, Function0 function02, Function1 function1) {
        N7R.A00(new RunnableC43130KZa(ng9, c41875Jqv, str, c03r, function0, function02, function1));
    }

    public final void A02(NG9 ng9) {
        Context context = ng9.A00;
        A01(ng9, this, C18N.A0t(context, R.string._name_removed__res_0x7f1401d8), C18N.A17(context.getString(R.string._name_removed__res_0x7f1401e0), new L73(38, this, ng9)), new L72(ng9, 33), new L72(ng9, 34), new L9C(this, 42));
    }
}
