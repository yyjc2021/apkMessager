package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.N6e */
/* loaded from: classes9.dex */
public abstract class AbstractC48464N6e {
    public static final FragmentActivity A00(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            throw AnonymousClass001.A0P("Context is not a FragmentActivity");
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R);
    }

    public static final C47870Mpf A01(Context context) {
        C47870Mpf c47870Mpf = AbstractC31971Xk.A00(context) ? ((Nf9) AbstractC29061Hl.A06(AbstractC93764aE.A08(context), 132569)).A00 : ((LLq) new ViewModelProvider(A00(context), C48901Ncx.A00).get(LLq.class)).A00;
        C24750yX.A0C(c47870Mpf);
        return c47870Mpf;
    }
}
