package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.base.Preconditions;
import java.util.Set;

/* renamed from: X.6c4 */
/* loaded from: classes4.dex */
public final class C137306c4 {
    public static final String[] A06 = {"android.permission.RECORD_AUDIO"};
    public C137526cQ A00;
    public C137916d8 A01;
    public InterfaceC165107nL A02;
    public final C137336c7 A03;
    public final C137316c5 A04;
    public final C137326c6 A05;

    public C137306c4(Context context, FbUserSession fbUserSession, C867441w c867441w, C867341v c867341v) {
        C4MP c4mp = (C4MP) AbstractC272018e.A05(155);
        C4MP c4mp2 = (C4MP) AbstractC272018e.A05(156);
        C4MP c4mp3 = (C4MP) AbstractC272018e.A05(154);
        AbstractC272018e.A0F(c4mp);
        try {
            C137316c5 c137316c5 = new C137316c5(fbUserSession, context);
            AbstractC272018e.A0D();
            this.A04 = c137316c5;
            AbstractC272018e.A0F(c4mp2);
            C137326c6 c137326c6 = new C137326c6(context, fbUserSession, c867341v);
            AbstractC272018e.A0D();
            this.A05 = c137326c6;
            AbstractC272018e.A0F(c4mp3);
            C137336c7 c137336c7 = new AbstractC187838sf(context, fbUserSession, c867441w) { // from class: X.6c7
                public final C867441w A00;
                public final FbUserSession A01;
                public final C0M4 A02 = new C271918d(67873);

                public C137336c7(Context context2, FbUserSession fbUserSession2, C867441w c867441w2) {
                    super(context2);
                    this.A02 = new C271918d(67873);
                    this.A01 = fbUserSession2;
                    this.A00 = c867441w2;
                }

                @Override // p000X.AbstractC187838sf
                public void A01() {
                    C867441w c867441w2 = this.A00;
                    c867441w2.A02(super.A01);
                    C137916d8 c137916d8A00 = A00();
                    if (c137916d8A00 != null) {
                        c137916d8A00.A09(super.A01);
                    }
                    FbFrameLayout fbFrameLayout = c867441w2.A06;
                    fbFrameLayout.announceForAccessibility(fbFrameLayout.getContext().getText(2132017756));
                }

                @Override // p000X.AbstractC187838sf
                public void A02() {
                    super.A01 = false;
                    C867441w c867441w2 = this.A00;
                    c867441w2.A02(false);
                    OneLineComposerView oneLineComposerView = c867441w2.A05.A00;
                    Set set = OneLineComposerView.A1Z;
                    C137916d8 c137916d8A00 = oneLineComposerView.A0S.A00();
                    if (c137916d8A00 != null) {
                        FbUserSession fbUserSession2 = oneLineComposerView.A0B;
                        Preconditions.checkNotNull(fbUserSession2);
                        c137916d8A00.A07(fbUserSession2, true);
                    }
                    C137916d8 c137916d8A002 = A00();
                    if (c137916d8A002 != null) {
                        c137916d8A002.A09(false);
                    }
                }

                @Override // p000X.AbstractC187838sf
                public boolean A03() {
                    C0M4 c0m4 = this.A02;
                    c0m4.get();
                    InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(this.A01, 0);
                    C1DO c1do = C1DO.A0A;
                    return (C18N.A1V(c1do, interfaceC90164IoA0B, 36321645069092597L) && C18N.A1V(c1do, C1CO.A09(c0m4), 36321645069747963L)) ? false : true;
                }

                @Override // p000X.AbstractC187838sf
                public boolean A04(View view, int i) {
                    int width = view.getRootView().getWidth();
                    return i > width - (width / 4);
                }
            };
            AbstractC272018e.A0D();
            this.A03 = c137336c7;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static boolean A00(C137306c4 c137306c4) {
        C137526cQ c137526cQ;
        C137916d8 c137916d8A00 = c137306c4.A01;
        if (c137916d8A00 == null && (c137526cQ = c137306c4.A00) != null) {
            c137916d8A00 = c137526cQ.A00();
            c137306c4.A01 = c137916d8A00;
        }
        if (c137916d8A00 != null) {
            return !c137916d8A00.A0H;
        }
        return false;
    }

    public static boolean A01(final C137306c4 c137306c4, Runnable runnable, String[] strArr) {
        if (c137306c4.A02.BRi(strArr)) {
            return false;
        }
        c137306c4.A02.AHf(A00(c137306c4) ? new C92T(c137306c4, runnable, 0) : new AbstractC21295AGb() { // from class: X.9Uf
        }, strArr);
        return true;
    }
}
