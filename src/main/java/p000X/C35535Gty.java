package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation;

/* renamed from: X.Gty, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35535Gty implements HO1 {

    /* renamed from: $t */
    public final int f1916$t;
    public final Object A00;

    public C35535Gty(Object obj, int i) {
        this.f1916$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HO1
    public final void DBq(Intent intent) {
        C070909i c070909iA0M;
        Context context;
        switch (this.f1916$t) {
            case 0:
                AbstractC10200Or.A09(((ViewMembersGroupPromptAccessoryImplementation) this.A00).A00, intent);
                return;
            case 1:
                AbstractC22364AkP.A0k(intent);
                c070909iA0M = C18O.A0M();
                context = ((Fragment) this.A00).getContext();
                break;
            case 2:
                AbstractC22364AkP.A0k(intent);
                c070909iA0M = C18O.A0M();
                context = ((C137236bs) this.A00).A00.getApplicationContext();
                break;
            case 3:
                AbstractC22364AkP.A0k(intent);
                c070909iA0M = C18O.A0M();
                context = (Context) this.A00;
                break;
            default:
                AbstractC10200Or.A04(intent, ((C134296Sd) this.A00).A00, 101);
                return;
        }
        c070909iA0M.A0B(context, intent);
    }
}
