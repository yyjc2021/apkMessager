package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.google.common.base.Preconditions;
import java.util.Collections;

/* renamed from: X.41s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C867041s {
    public final /* synthetic */ OneLineComposerView A00;

    public /* synthetic */ C867041s(OneLineComposerView oneLineComposerView) {
        this.A00 = oneLineComposerView;
    }

    public final void A00() {
        OneLineComposerView oneLineComposerView = this.A00;
        String strA01 = AbstractC182408iA.A01(oneLineComposerView.getContext());
        String str = oneLineComposerView.A0Z.A0P.A01().A00;
        if (str == null || strA01 == null || str.indexOf(strA01) == -1) {
            return;
        }
        oneLineComposerView.A1J.get();
        FbUserSession fbUserSession = oneLineComposerView.A0B;
        Preconditions.checkNotNull(fbUserSession);
        C24750yX.A0G(fbUserSession, 0);
        if (C34781ei.A0d(fbUserSession) || !C18N.A1X(C1CO.A08(), 36324475452544615L)) {
            return;
        }
        oneLineComposerView.A0Z.A0P.A02();
        String[] strArrSplit = str.split(strA01, -1);
        for (int i = 0; i < strArrSplit.length; i++) {
            if (i > 0) {
                OneLineComposerView.A09(C2ON.A0J, oneLineComposerView, Collections.singletonList(new BTO(C0RG.A0j, strA01)), true);
            }
            oneLineComposerView.A0Z.A0P.A04(strArrSplit[i]);
        }
    }
}
