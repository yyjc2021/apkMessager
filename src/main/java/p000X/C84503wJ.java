package p000X;

import android.content.res.Resources;
import com.facebook.messaging.composer.OneLineComposerView;

/* renamed from: X.3wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84503wJ implements InterfaceC90424Jx {
    public final C273418w A00 = C273518x.A00(67668);
    public final C84493wI A01;

    public C84503wJ(C84493wI c84493wI) {
        this.A01 = c84493wI;
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        if (c476527w != null) {
            c476527w.A00(38);
        }
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) throws Resources.NotFoundException {
        C137306c4 c137306c4;
        if (c4gi != null) {
            int iAVp = c4gi.AVp();
            if (Integer.valueOf(iAVp) == null || iAVp != 38) {
                return;
            }
            OneLineComposerView oneLineComposerView = this.A01.A00;
            if (oneLineComposerView.A0S.A00() == null || (c137306c4 = oneLineComposerView.A0c) == null || !C137306c4.A00(c137306c4)) {
                return;
            }
            String[] strArr = C137306c4.A06;
            final C137316c5 c137316c5 = c137306c4.A04;
            c137316c5.getClass();
            if (C137306c4.A01(c137306c4, new Runnable() { // from class: X.4Xa
                public static final String __redex_internal_original_name = "MediaClipsComposerButtonsController$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    c137316c5.A02();
                }
            }, strArr)) {
                return;
            }
            c137316c5.A02();
        }
    }
}
