package p000X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A5f {
    public C206819rQ A00;
    public A18 A01;
    public ThreadKey A02;
    public boolean A03;
    public boolean A04;
    public final View A05;
    public final Chronometer A06;
    public final FbUserSession A07;
    public final C273418w A08;
    public final InterfaceC187048r6 A09;
    public final VoiceVisualizer A0A;
    public final long A0B;
    public final C84583wT A0C;
    public final C126735xu A0D;

    public A5f(View view, FbUserSession fbUserSession) {
        C24750yX.A0G(view, 2);
        this.A07 = fbUserSession;
        this.A05 = view;
        Context context = view.getContext();
        InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) AbstractC165607oQ.A13(context, 65720);
        this.A09 = interfaceC187048r6;
        this.A0D = (C126735xu) AbstractC165607oQ.A13(context, 100106);
        this.A0C = (C84583wT) AbstractC272018e.A07(context, 67372);
        this.A08 = C273318u.A01(context, 69432);
        this.A0B = AnonymousClass001.A07(AbstractC272018e.A07(context, 66568));
        this.A0A = (VoiceVisualizer) view.findViewById(R.id._name_removed__res_0x7f0b0173);
        this.A06 = (Chronometer) view.findViewById(R.id._name_removed__res_0x7f0b0172);
        A02(this, interfaceC187048r6.BIk());
        View view2 = this.A05;
        view2.setClipToOutline(true);
        A06(false);
        C273418w.A0G(this.A08);
        if (C157327Zo.A00(this.A07)) {
            view2.setPadding(view2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004), view2.getPaddingTop(), view2.getPaddingRight(), view2.getPaddingBottom());
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.width = -1;
            view2.setLayoutParams(layoutParams);
        }
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b0170);
        C24750yX.A0K(viewRequireViewById, C18M.A00(14));
        LithoView lithoView = (LithoView) viewRequireViewById;
        C273418w.A0G(this.A08);
        if (!C157327Zo.A00(this.A07)) {
            lithoView.setVisibility(8);
        } else if (this.A01 == null) {
            C273318u.A05(AbstractC93734aB.A0B(this.A05), 147726);
            C208599vg c208599vg = new C208599vg(this);
            C24750yX.A0G(lithoView, 0);
            A18 a18 = new A18();
            a18.A01 = lithoView;
            a18.A02 = c208599vg;
            a18.A03 = (InterfaceC187048r6) AbstractC272018e.A07(AbstractC93734aB.A0B(lithoView), 65720);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = a18;
        }
        A01(this);
        Chronometer chronometer = this.A06;
        if (chronometer != null) {
            chronometer.setOnChronometerTickListener(A8N.A00);
        }
    }

    public static final C37251Hls A00() {
        return new C37251Hls();
    }

    public static final void A01(A5f a5f) {
        int iA03;
        A18 a18;
        InterfaceC187048r6 interfaceC187048r6 = a5f.A09;
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        if (a5f.A03) {
            AbstractC165617oR.A11(a5f.A05, migColorSchemeA0m.Ajl());
            a18 = a5f.A01;
            if (a18 == null) {
                return;
            } else {
                iA03 = migColorSchemeA0m.Ajl();
            }
        } else {
            if (a5f.A04) {
                AbstractC165617oR.A11(a5f.A05, interfaceC187048r6.AcU(EnumC84603wV.A02, C0RG.A01));
                return;
            }
            C126735xu c126735xu = a5f.A0D;
            ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
            C84583wT c84583wT = (C84583wT) C273418w.A0D(c126735xu.A00);
            EnumC84603wV enumC84603wV = EnumC84603wV.A02;
            iA03 = c84583wT.A03(migColorSchemeA0m, threadThemeInfoBIk);
            if (iA03 == 0) {
                iA03 = interfaceC187048r6.AcU(enumC84603wV, C0RG.A00);
            }
            a5f.A05.setBackgroundColor(iA03);
            a18 = a5f.A01;
            if (a18 == null) {
                return;
            }
        }
        FbUserSession fbUserSession = a5f.A07;
        if (a18.A00 != iA03) {
            a18.A00 = iA03;
            A18.A00(fbUserSession, a18);
        }
    }

    public static final void A02(A5f a5f, ThreadThemeInfo threadThemeInfo) {
        int i;
        VoiceVisualizer voiceVisualizer = a5f.A0A;
        if (voiceVisualizer != null) {
            int iBOW = a5f.A04 ? a5f.A09.BOW() : -1;
            if (threadThemeInfo != null && (i = threadThemeInfo.A0R) != 0) {
                iBOW = i;
            }
            voiceVisualizer.A03(iBOW);
        }
    }

    public final void A03(long j, long j2, boolean z) {
        long j3;
        if (z) {
            j3 = j;
        } else {
            j3 = j2 - j;
            if (j3 > this.A0B) {
                return;
            }
        }
        if (j == j2) {
            j3 = j2;
        }
        Chronometer chronometer = this.A06;
        if (chronometer != null) {
            chronometer.setText(C95v.A01(j3));
        }
        VoiceVisualizer voiceVisualizer = this.A0A;
        if (voiceVisualizer != null) {
            voiceVisualizer.A00 = j / j2;
            voiceVisualizer.postInvalidate();
        }
    }

    public final void A04(Integer num) {
        C9YV c9yv;
        int i;
        C24750yX.A0G(num, 0);
        A18 a18 = this.A01;
        if (a18 != null) {
            FbUserSession fbUserSession = this.A07;
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 0:
                    c9yv = C9YV.A06;
                    break;
                case 1:
                case 3:
                default:
                    c9yv = C9YV.A04;
                    break;
                case 2:
                    c9yv = C9YV.A02;
                    break;
                case 4:
                    c9yv = C9YV.A03;
                    break;
                case 5:
                    c9yv = C9YV.A05;
                    break;
            }
            a18.A04 = c9yv;
            A18.A00(fbUserSession, a18);
            LithoView lithoView = a18.A01;
            Context context = lithoView.getContext();
            if (iIntValue == 0) {
                i = 2132033532;
            } else if (iIntValue == 1 || iIntValue == 3) {
                i = 2132030956;
            } else if (iIntValue != 2) {
                return;
            } else {
                i = 2132030129;
            }
            AbstractC165607oQ.A1E(context, lithoView, i);
        }
    }

    public final void A05(List list) {
        VoiceVisualizer voiceVisualizer = this.A0A;
        if (voiceVisualizer != null) {
            AbstractC165627oS.A0I(voiceVisualizer).setDuration(150L).setListener(new C99K(this, list, 0)).start();
        }
    }

    @NeverInline
    public final void A06(boolean z) {
        this.A05.setOutlineProvider((!z || Build.VERSION.SDK_INT < 29) ? new C37253Hlu(z) : A00());
    }
}
