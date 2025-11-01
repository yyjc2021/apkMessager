package p000X;

import android.content.Context;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202009iF {
    public static final DialogC39082Ift A00(Context context, boolean z, boolean z2) {
        boolean zA1U = AnonymousClass001.A1U(C272118f.A01(98454));
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context, 0);
        dialogC39082Ift.A05(0.2f);
        C196629Oh c196629Oh = new C196629Oh(context, null);
        c196629Oh.A07 = true;
        Context contextA0B = AbstractC93734aB.A0B(c196629Oh);
        c196629Oh.A01 = (C9RZ) AbstractC272018e.A07(contextA0B, 148555);
        c196629Oh.A03 = (MigColorScheme) AbstractC272018e.A07(contextA0B, 66204);
        c196629Oh.A04 = AbstractC93754aD.A0Y(contextA0B);
        c196629Oh.A02 = (C8BV) AbstractC272018e.A05(68171);
        c196629Oh.A00 = new C26732Cif();
        C41681s6 c41681s6 = ((LithoView) c196629Oh).A0A;
        if (c41681s6 != null) {
            AbstractC165627oS.A1J(new AnonymousClass209(c41681s6), c196629Oh, true);
        }
        c196629Oh.A05 = z;
        c196629Oh.A06 = zA1U;
        c196629Oh.A07 = z2;
        dialogC39082Ift.setContentView(c196629Oh);
        return dialogC39082Ift;
    }
}
