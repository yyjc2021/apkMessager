package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomRelativeLayout;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import java.util.Random;

/* renamed from: X.SMl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56629SMl extends CustomRelativeLayout {
    public static final C28051Cd A0h;
    public static final Random A0i;
    public static final C865641e A0j;
    public double A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public View A09;
    public View A0A;
    public View A0B;
    public View A0C;
    public Animation A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C89744Gn A0I;
    public FbTextView A0J;
    public FbTextView A0K;
    public C113475Ty A0L;
    public C113475Ty A0M;
    public C113475Ty A0N;
    public C113475Ty A0O;
    public C113475Ty A0P;
    public C113475Ty A0Q;
    public AbstractC56277RzT A0R;
    public SimpleVariableTextLayoutView A0S;
    public Integer A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public float[] A0g;

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("youth_audio_recording_first_time_press");
        C24750yX.A0C(c4jcA06);
        A0h = (C28051Cd) c4jcA06;
        A0j = C865641e.A03(100.0d, 7.0d);
        A0i = new Random(1408665074L);
    }

    public static final C113475Ty A00(C56629SMl c56629SMl) {
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) C273418w.A0D(c56629SMl.A0H));
        c113475Ty.A09(A0j);
        return c113475Ty;
    }

    public static final void A01(TextView textView, C56629SMl c56629SMl, int i) {
        int i2 = i / 60;
        int i3 = i % 60;
        Integer numValueOf = Integer.valueOf(i2);
        Integer numValueOf2 = Integer.valueOf(i3);
        textView.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", numValueOf, numValueOf2));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i2 > 0) {
            sbA0k.append(c56629SMl.getResources().getString(2132018786));
            sbA0k.append(" ");
        }
        textView.setContentDescription(AnonymousClass001.A0e(c56629SMl.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120012, i3, numValueOf2), sbA0k));
    }

    public static final void A02(C56629SMl c56629SMl) {
        if (c56629SMl.A00 == 0.0d) {
            int width = c56629SMl.getWidth();
            int height = c56629SMl.getHeight();
            c56629SMl.A00 = (Math.sqrt((width * width) + (height * height)) / c56629SMl.A0S.getWidth()) + 1.0d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C56629SMl c56629SMl) {
        boolean z;
        if (c56629SMl.A0a) {
            z = ((int) (C273418w.A00(c56629SMl.A0F) - c56629SMl.A08)) <= 2000;
        }
        FbTextView fbTextView = c56629SMl.A0J;
        if (!z) {
            fbTextView.setTextColor(c56629SMl.A06);
            fbTextView.setVisibility(8);
            c56629SMl.A0B.setVisibility(0);
        } else {
            fbTextView.setTextColor(c56629SMl.A04);
            fbTextView.setText(c56629SMl.A0U);
            fbTextView.setVisibility(0);
            c56629SMl.A0B.setVisibility(8);
        }
    }

    public static final void A04(C56629SMl c56629SMl) {
        A06(c56629SMl);
        A07(c56629SMl);
        c56629SMl.A0B.setVisibility(0);
        FbTextView fbTextView = c56629SMl.A0J;
        fbTextView.setTextColor(c56629SMl.A06);
        fbTextView.setText(c56629SMl.A0Z);
        c56629SMl.A0K.setTextColor(c56629SMl.A05);
    }

    public static final void A05(C56629SMl c56629SMl) {
        String str;
        A06(c56629SMl);
        A08(c56629SMl);
        C113475Ty c113475Ty = c56629SMl.A0O;
        if (c113475Ty == null) {
            str = "timerSpring";
        } else {
            SimpleVariableTextLayoutView simpleVariableTextLayoutView = c56629SMl.A0S;
            c113475Ty.A07(simpleVariableTextLayoutView.getTop() + AbstractC36435HSq.A01(simpleVariableTextLayoutView.getHeight() - c56629SMl.A0B.getHeight()));
            C113475Ty c113475Ty2 = c56629SMl.A0N;
            if (c113475Ty2 != null) {
                c113475Ty2.A04();
                FbTextView fbTextView = c56629SMl.A0J;
                fbTextView.setVisibility(0);
                fbTextView.setTextColor(c56629SMl.A05);
                fbTextView.setText(c56629SMl.A0V);
                c56629SMl.A0K.setTextColor(c56629SMl.A06);
                c56629SMl.A0S.A09("");
                return;
            }
            str = "timerSizeSpring";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A06(C56629SMl c56629SMl) {
        UAL ual = (UAL) C273418w.A0D(c56629SMl.A0E);
        AbstractC56277RzT abstractC56277RzT = c56629SMl.A0R;
        if (abstractC56277RzT == null) {
            C24750yX.A0O("frameCallback");
            throw C0RU.createAndThrow();
        }
        ual.Cok(abstractC56277RzT);
    }

    public static final void A07(C56629SMl c56629SMl) {
        String str;
        A02(c56629SMl);
        c56629SMl.A0B.setVisibility(0);
        C113475Ty c113475Ty = c56629SMl.A0O;
        if (c113475Ty == null) {
            str = "timerSpring";
        } else {
            SimpleVariableTextLayoutView simpleVariableTextLayoutView = c56629SMl.A0S;
            c113475Ty.A07(simpleVariableTextLayoutView.getTop() + AbstractC36435HSq.A01(simpleVariableTextLayoutView.getHeight() - c56629SMl.A0B.getHeight()));
            C113475Ty c113475Ty2 = c56629SMl.A0N;
            if (c113475Ty2 == null) {
                str = "timerSizeSpring";
            } else {
                c113475Ty2.A04();
                c56629SMl.A0S.setVisibility(4);
                c56629SMl.A0A.setVisibility(0);
                C113475Ty c113475Ty3 = c56629SMl.A0M;
                str = "redSpring";
                if (c113475Ty3 != null) {
                    c113475Ty3.A05 = false;
                    c113475Ty3.A07(c56629SMl.A00);
                    c56629SMl.A0C.setVisibility(0);
                    C113475Ty c113475Ty4 = c56629SMl.A0Q;
                    if (c113475Ty4 != null) {
                        c113475Ty4.A04();
                        FbTextView fbTextView = c56629SMl.A0J;
                        fbTextView.setTextColor(c56629SMl.A06);
                        String str2 = c56629SMl.A0Z;
                        fbTextView.setText(str2);
                        fbTextView.setVisibility(0);
                        AbstractC49542Gf.A07(c56629SMl, str2);
                        return;
                    }
                    str = "whiteSpring";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A08(C56629SMl c56629SMl) {
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = c56629SMl.A0S;
        simpleVariableTextLayoutView.setVisibility(0);
        String str = c56629SMl.A0Y;
        if (str == null) {
            str = "";
        }
        simpleVariableTextLayoutView.A09(str);
        C113475Ty c113475Ty = c56629SMl.A0M;
        String str2 = "redSpring";
        if (c113475Ty != null) {
            c113475Ty.A05 = true;
            c113475Ty.A07(0.0d);
            C113475Ty c113475Ty2 = c56629SMl.A0Q;
            if (c113475Ty2 == null) {
                str2 = "whiteSpring";
            } else {
                c113475Ty2.A07(0.0d);
                C113475Ty c113475Ty3 = c56629SMl.A0O;
                if (c113475Ty3 == null) {
                    str2 = "timerSpring";
                } else {
                    c113475Ty3.A07(AbstractC36435HSq.A01(c56629SMl.A0S.getTop() - c56629SMl.A0B.getHeight()));
                    C113475Ty c113475Ty4 = c56629SMl.A0N;
                    if (c113475Ty4 != null) {
                        c113475Ty4.A07(0.0d);
                        A03(c56629SMl);
                        return;
                    }
                    str2 = "timerSizeSpring";
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static final boolean A09(MotionEvent motionEvent, View view, C56629SMl c56629SMl) {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getHitRect(rectA0Y);
        view.getLocationOnScreen(iArrA1Z);
        rectA0Y.offsetTo(iArrA1Z[0], iArrA1Z[1]);
        if (!c56629SMl.A0b) {
            return rectA0Y.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        D4T d4t = (D4T) C272118f.A01(83013);
        float[] fArr = c56629SMl.A0g;
        d4t.A00(motionEvent, view, fArr);
        return rectA0Y.contains((int) fArr[0], (int) fArr[1]);
    }

    public static final boolean A0A(C56629SMl c56629SMl) {
        Integer num = c56629SMl.A0T;
        return num == C0RG.A0N || num == C0RG.A0Y;
    }

    public final void A0E(double d) {
        C113475Ty c113475Ty = this.A0P;
        if (c113475Ty == null) {
            C24750yX.A0O("volumeIndicatorSpring");
            throw C0RU.createAndThrow();
        }
        double dNextDouble = d >= 250.0d ? 0.25d * (0.10000000149011612d + ((0.5d - A0i.nextDouble()) * 0.05000000074505806d)) : 0.0d;
        c113475Ty.A07(Math.min(Math.max(dNextDouble, 1.0d), Math.max(Math.min(dNextDouble, 1.0d), d / 12000.0d)));
    }
}
