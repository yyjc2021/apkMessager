package p000X;

import android.graphics.Typeface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import dalvik.annotation.optimization.NeverInline;
import java.util.UUID;

/* renamed from: X.8r6 */
/* loaded from: classes5.dex */
public interface InterfaceC187048r6 extends InterfaceC22259Aif {
    @NeverInline
    static void A00(InterfaceC187048r6 interfaceC187048r6, C2HE c2he) {
        c2he.A2p(interfaceC187048r6.B0P());
    }

    void A6K(InterfaceC162357ib interfaceC162357ib);

    String Aaj();

    ThreadCustomization AiP();

    String Ars();

    MigColorScheme B0P();

    ThreadKey BIw();

    Typeface BLa();

    void Cot(InterfaceC162357ib interfaceC162357ib);

    void Crx();

    void CxP(ThreadViewColorScheme threadViewColorScheme);

    void Cy9(ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo);

    void CyA(ThreadKey threadKey, ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo);

    UUID DKB();
}
