package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Cyl */
/* loaded from: classes6.dex */
public final class C27620Cyl {
    public final /* synthetic */ C23378B5z A00;

    public C27620Cyl(C23378B5z c23378B5z) {
        this.A00 = c23378B5z;
    }

    public void A00(ThreadViewParams threadViewParams) {
        C4CP c4cp = this.A00.A02;
        if (c4cp != null) {
            c4cp.Cg8(threadViewParams);
        }
    }

    public void A01(String str) {
        C24750yX.A0G(str, 0);
        C23378B5z c23378B5z = this.A00;
        Context context = c23378B5z.getContext();
        if (context != null) {
            C93834aM c93834aM = (C93834aM) AbstractC272018e.A07(context, 67082);
            View viewRequireView = c23378B5z.requireView();
            MigColorScheme migColorScheme = c23378B5z.A04;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            c93834aM.A03(viewRequireView, migColorScheme, str);
        }
    }

    public void A02(String str, int i) {
        JewelDataProvider jewelDataProvider = this.A00.A01;
        if (jewelDataProvider == null) {
            C24750yX.A0O("jewelDataProvider");
            throw C0RU.createAndThrow();
        }
        if (i != -1) {
            ((AnonymousClass531) C273418w.A0D(jewelDataProvider.A0G)).A09(str, i);
        }
    }
}
