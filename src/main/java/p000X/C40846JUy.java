package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JUy */
/* loaded from: classes8.dex */
public final class C40846JUy {
    public void A00(View view, View view2, Function1 function1) {
        int i;
        C24750yX.A0G(view2, 1);
        Integer num = C0RG.A00;
        C42764KKl c42764KKl = C42764KKl.A00;
        C41626Jkh c41626Jkh = new C41626Jkh(null, c42764KKl, null, null, null, num, null);
        function1.invoke(c41626Jkh);
        Context contextA0B = AbstractC93734aB.A0B(view2);
        C93834aM c93834aM = (C93834aM) AbstractC272018e.A07(contextA0B, 67082);
        C271918d c271918dA0i = AbstractC36437HSs.A0i(contextA0B);
        InterfaceC44162Ks6 interfaceC44162Ks6 = c41626Jkh.A01;
        if (C24750yX.areEqual(interfaceC44162Ks6, C42763KKk.A00)) {
            i = -2;
        } else if (C24750yX.areEqual(interfaceC44162Ks6, C42765KKm.A00)) {
            i = -1;
        } else {
            if (!C24750yX.areEqual(interfaceC44162Ks6, c42764KKl)) {
                throw C18N.A16();
            }
            i = 0;
        }
        MigColorScheme migColorScheme = (MigColorScheme) c271918dA0i.get();
        CharSequence charSequence = c41626Jkh.A03;
        if (charSequence == null) {
            charSequence = "";
        }
        c93834aM.A00(new K07(c41626Jkh, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), view2, view, migColorScheme, null, charSequence, c41626Jkh.A02, i, 1, false);
    }
}
