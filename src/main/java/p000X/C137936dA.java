package p000X;

import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.google.common.base.Preconditions;

/* renamed from: X.6dA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137936dA {
    public int A00 = 0;
    public final /* synthetic */ C136646ar A01;

    public C137936dA(C136646ar c136646ar) {
        this.A01 = c136646ar;
    }

    public void A00() {
        if (Build.VERSION.SDK_INT >= 34) {
            C136646ar c136646ar = this.A01;
            if (AbstractC93744aC.A1S(c136646ar)) {
                C24K c24k = (C24K) c136646ar.A11.get();
                FbUserSession fbUserSession = c136646ar.A00;
                Preconditions.checkNotNull(fbUserSession);
                C24750yX.A0G(fbUserSession, 0);
                C24K.A00(AnonymousClass001.A08("com.facebook.orca.chatheads.FGS_WITHOUT_WHILE_IN_USE_PERMISSIONS"), c24k);
            }
        }
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A01.A0B;
        final C865541d c865541d = oneLineComposerView.A0Z;
        c865541d.A04 = C865541d.A00(c865541d.A0N.A04, new InterfaceC93354Yv() { // from class: X.4Wf
            @Override // p000X.InterfaceC93354Yv
            public void Bp8() {
                ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = c865541d.A0N;
                composerBarEditorActionBarContainerView.A04.removeAllViews();
                composerBarEditorActionBarContainerView.A04.setVisibility(8);
                composerBarEditorActionBarContainerView.A08.setVisibility(0);
                FbLinearLayout fbLinearLayout = composerBarEditorActionBarContainerView.A0B;
                if (fbLinearLayout != null) {
                    fbLinearLayout.setVisibility(0);
                }
            }
        }, 0);
        Integer num = oneLineComposerView.A0r;
        if (num == C0RG.A0u || num == C0RG.A15) {
            oneLineComposerView.CxV(C0RG.A0C);
        }
        oneLineComposerView.DJ6();
    }

    public void A01() {
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A01.A0B;
        oneLineComposerView.A0J.get();
        FbUserSession fbUserSession = oneLineComposerView.A0B;
        Preconditions.checkNotNull(fbUserSession);
        if (C157327Zo.A00(fbUserSession)) {
            int iA01 = OneLineComposerView.A01(oneLineComposerView);
            oneLineComposerView.CxV(C0RG.A0u);
            oneLineComposerView.A0Z.A07(oneLineComposerView.A0Y.A04.getWidth() - iA01);
            oneLineComposerView.DJ6();
        }
    }
}
