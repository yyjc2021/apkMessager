package com.facebook.messaging.audio.composer;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomRelativeLayout;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import java.util.Random;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC49542Gf;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56277RzT;
import p000X.AbstractC57782Sv4;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C114775aW;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C56620SLv;
import p000X.C57453Snh;
import p000X.C865641e;
import p000X.InterfaceC17960lN;
import p000X.SLP;
import p000X.SLQ;
import p000X.SLR;
import p000X.SLS;
import p000X.SLX;
import p000X.SLb;
import p000X.TEW;
import p000X.TXx;
import p000X.UAL;

/* loaded from: classes11.dex */
public final class AudioComposerContentView extends CustomRelativeLayout {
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
    public C57453Snh A0E;
    public InterfaceC17960lN A0F;
    public TEW A0G;
    public C114775aW A0H;
    public FbSharedPreferences A0I;
    public FbTextView A0J;
    public FbTextView A0K;
    public C113475Ty A0L;
    public C113475Ty A0M;
    public C113475Ty A0N;
    public C113475Ty A0O;
    public C113475Ty A0P;
    public C113475Ty A0Q;
    public UAL A0R;
    public AbstractC56277RzT A0S;
    public SimpleVariableTextLayoutView A0T;
    public Integer A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public C113465Tw A0d;
    public String A0e;
    public String A0f;
    public static final C865641e A0h = C865641e.A03(100.0d, 7.0d);
    public static final Random A0g = new Random(1408665074);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioComposerContentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0U = C0RG.A00;
        A02();
    }

    private final float A00() {
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = this.A0T;
        String str = "redRecordButton";
        if (simpleVariableTextLayoutView != null) {
            float top = simpleVariableTextLayoutView.getTop();
            SimpleVariableTextLayoutView simpleVariableTextLayoutView2 = this.A0T;
            if (simpleVariableTextLayoutView2 != null) {
                int height = simpleVariableTextLayoutView2.getHeight();
                View view = this.A0B;
                if (view != null) {
                    return top + AbstractC36435HSq.A01(height - view.getHeight());
                }
                str = "timerViewContainer";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final C113475Ty A01() {
        C113465Tw c113465Tw = this.A0d;
        if (c113465Tw == null) {
            C24750yX.A0O("springSystem");
            throw C0RU.createAndThrow();
        }
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(A0h);
        return c113475Ty;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02() {
        String str;
        String str2;
        C113475Ty c113475Ty;
        Resources resources = getResources();
        this.A02 = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070054);
        this.A01 = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070053);
        A0D(C01932._name_removed__res_0x7f1e0552);
        this.A0F = (InterfaceC17960lN) C272118f.A01(131160);
        this.A0R = (UAL) C272118f.A01(114689);
        this.A0d = (C113465Tw) AbstractC272018e.A05(49282);
        this.A0I = (FbSharedPreferences) C272118f.A01(65663);
        this.A0H = (C114775aW) C272118f.A01(68226);
        this.A0E = (C57453Snh) C272118f.A01(163935);
        this.A0J = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0174);
        this.A0K = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b018a);
        this.A0B = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0189);
        this.A0T = (SimpleVariableTextLayoutView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0171);
        this.A0C = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0187);
        this.A0A = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12ca);
        this.A09 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b018c);
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = this.A0T;
        if (simpleVariableTextLayoutView != null) {
            simpleVariableTextLayoutView.setOnTouchListener(new TXx(fbUserSessionA0G, this));
            this.A0S = new C56620SLv(this, 0);
            this.A0X = context.getString(2132018790);
            this.A0V = context.getString(2132018791);
            this.A0f = context.getString(2132018771);
            this.A0W = context.getString(2132018795);
            this.A0e = context.getString(2132018794);
            this.A05 = context.getColor(C01872._name_removed__res_0x7f180039);
            this.A06 = context.getColor(C01872._name_removed__res_0x7f180025);
            this.A04 = context.getColor(C01872._name_removed__res_0x7f180038);
            this.A0M = A01();
            this.A0Q = A01();
            this.A0L = A01();
            this.A0P = A01();
            this.A0O = A01();
            this.A0N = A01();
            if (this.A0E != null) {
                str = "recordButtonSpring";
                str2 = "timerSizeSpring";
                if (AbstractC57782Sv4.A00) {
                    c113475Ty = this.A0N;
                    if (c113475Ty != null) {
                        AbstractC56224RyX.A1E(c113475Ty);
                        C113475Ty c113475Ty2 = this.A0L;
                        if (c113475Ty2 != null) {
                            c113475Ty2.A03();
                            c113475Ty2.A02();
                            this.A0D = AnimationUtils.loadAnimation(context, android.R.anim.fade_in);
                            FbTextView fbTextView = this.A0K;
                            if (fbTextView == null) {
                                str2 = "timerView";
                            } else {
                                A03(fbTextView, this, 0);
                                FbTextView fbTextView2 = this.A0J;
                                if (fbTextView2 != null) {
                                    A03(fbTextView2, this, 0);
                                    return;
                                }
                                str2 = "hintView";
                            }
                        }
                    }
                } else {
                    C113475Ty c113475Ty3 = this.A0M;
                    if (c113475Ty3 == null) {
                        str = "redSpring";
                    } else {
                        c113475Ty3.A0A(new SLP(this));
                        C113475Ty c113475Ty4 = this.A0Q;
                        if (c113475Ty4 == null) {
                            str = "whiteSpring";
                        } else {
                            c113475Ty4.A0A(new SLS(this));
                            C113475Ty c113475Ty5 = this.A0L;
                            if (c113475Ty5 != null) {
                                c113475Ty5.A0A(new SLX(fbUserSessionA0G, this));
                                C113475Ty c113475Ty6 = this.A0P;
                                if (c113475Ty6 == null) {
                                    str = "volumeIndicatorSpring";
                                } else {
                                    c113475Ty6.A0A(new SLR(this));
                                    C113475Ty c113475Ty7 = this.A0O;
                                    if (c113475Ty7 == null) {
                                        str = "timerSpring";
                                    } else {
                                        c113475Ty7.A0A(new SLb(this));
                                        C113475Ty c113475Ty8 = this.A0N;
                                        if (c113475Ty8 != null) {
                                            c113475Ty8.A0A(new SLQ(this));
                                            c113475Ty = this.A0N;
                                            if (c113475Ty != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "correctnessTestConfig";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        str2 = "redRecordButton";
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static final void A03(TextView textView, AudioComposerContentView audioComposerContentView, int i) {
        int i2 = i / 60;
        int i3 = i % 60;
        Integer numValueOf = Integer.valueOf(i2);
        Integer numValueOf2 = Integer.valueOf(i3);
        textView.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", numValueOf, numValueOf2));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i2 > 0) {
            sbA0k.append(audioComposerContentView.getResources().getString(2132018786));
            sbA0k.append(" ");
        }
        textView.setContentDescription(AnonymousClass001.A0e(audioComposerContentView.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120012, i3, numValueOf2), sbA0k));
    }

    public static final void A04(AudioComposerContentView audioComposerContentView) {
        if (audioComposerContentView.A00 == 0.0d) {
            int width = audioComposerContentView.getWidth();
            int height = audioComposerContentView.getHeight();
            double dSqrt = Math.sqrt((width * width) + (height * height));
            if (audioComposerContentView.A0T == null) {
                C24750yX.A0O("redRecordButton");
                throw C0RU.createAndThrow();
            }
            audioComposerContentView.A00 = (dSqrt / r0.getWidth()) + 1.0d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(AudioComposerContentView audioComposerContentView) {
        boolean z;
        String str;
        if (audioComposerContentView.A0Y) {
            InterfaceC17960lN interfaceC17960lN = audioComposerContentView.A0F;
            if (interfaceC17960lN == null) {
                str = "clock";
                C24750yX.A0O(str);
            } else {
                int iNow = (int) (interfaceC17960lN.now() - audioComposerContentView.A08);
                z = true;
                if (iNow > 2000) {
                }
                String str2 = "timerViewContainer";
                str = "hintView";
                FbTextView fbTextView = audioComposerContentView.A0J;
                if (z) {
                }
            }
        } else {
            z = false;
            String str22 = "timerViewContainer";
            str = "hintView";
            FbTextView fbTextView2 = audioComposerContentView.A0J;
            if (z) {
                if (fbTextView2 != null) {
                    fbTextView2.setTextColor(audioComposerContentView.A06);
                    FbTextView fbTextView3 = audioComposerContentView.A0J;
                    if (fbTextView3 != null) {
                        fbTextView3.setVisibility(8);
                        View view = audioComposerContentView.A0B;
                        if (view != null) {
                            view.setVisibility(0);
                            return;
                        }
                        C24750yX.A0O(str22);
                    }
                }
                C24750yX.A0O(str);
            } else {
                if (fbTextView2 != null) {
                    fbTextView2.setTextColor(audioComposerContentView.A04);
                    FbTextView fbTextView4 = audioComposerContentView.A0J;
                    if (fbTextView4 != null) {
                        String str3 = audioComposerContentView.A0e;
                        if (str3 == null) {
                            str22 = "firstNuxString";
                        } else {
                            fbTextView4.setText(str3);
                            FbTextView fbTextView5 = audioComposerContentView.A0J;
                            if (fbTextView5 != null) {
                                fbTextView5.setVisibility(0);
                                View view2 = audioComposerContentView.A0B;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O(str22);
                    }
                }
                C24750yX.A0O(str);
            }
        }
        throw C0RU.createAndThrow();
    }

    public static final void A06(AudioComposerContentView audioComposerContentView) {
        audioComposerContentView.A0U = C0RG.A00;
        TEW tew = audioComposerContentView.A0G;
        if (tew == null) {
            throw AnonymousClass001.A0O();
        }
        tew.A00();
        C113475Ty c113475Ty = audioComposerContentView.A0L;
        if (c113475Ty == null) {
            C24750yX.A0O("recordButtonSpring");
            throw C0RU.createAndThrow();
        }
        c113475Ty.A03();
        c113475Ty.A02();
    }

    public static final void A07(AudioComposerContentView audioComposerContentView) {
        String str;
        A09(audioComposerContentView);
        A0A(audioComposerContentView);
        View view = audioComposerContentView.A0B;
        if (view != null) {
            view.setVisibility(0);
            FbTextView fbTextView = audioComposerContentView.A0J;
            String str2 = "hintView";
            if (fbTextView != null) {
                fbTextView.setTextColor(audioComposerContentView.A06);
                FbTextView fbTextView2 = audioComposerContentView.A0J;
                if (fbTextView2 != null) {
                    String str3 = audioComposerContentView.A0f;
                    if (str3 == null) {
                        str2 = "releaseHintString";
                    } else {
                        fbTextView2.setText(str3);
                        FbTextView fbTextView3 = audioComposerContentView.A0K;
                        if (fbTextView3 != null) {
                            fbTextView3.setTextColor(audioComposerContentView.A05);
                            return;
                        }
                        str = "timerView";
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "timerViewContainer";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A08(AudioComposerContentView audioComposerContentView) {
        String str;
        A09(audioComposerContentView);
        A0B(audioComposerContentView);
        C113475Ty c113475Ty = audioComposerContentView.A0O;
        if (c113475Ty == null) {
            str = "timerSpring";
        } else {
            c113475Ty.A07(audioComposerContentView.A00());
            C113475Ty c113475Ty2 = audioComposerContentView.A0N;
            if (c113475Ty2 != null) {
                c113475Ty2.A04();
                FbTextView fbTextView = audioComposerContentView.A0J;
                String str2 = "hintView";
                if (fbTextView != null) {
                    fbTextView.setVisibility(0);
                    FbTextView fbTextView2 = audioComposerContentView.A0J;
                    if (fbTextView2 != null) {
                        fbTextView2.setTextColor(audioComposerContentView.A05);
                        FbTextView fbTextView3 = audioComposerContentView.A0J;
                        if (fbTextView3 != null) {
                            String str3 = audioComposerContentView.A0V;
                            if (str3 == null) {
                                str2 = "maxLengthString";
                            } else {
                                fbTextView3.setText(str3);
                                FbTextView fbTextView4 = audioComposerContentView.A0K;
                                if (fbTextView4 == null) {
                                    str = "timerView";
                                } else {
                                    fbTextView4.setTextColor(audioComposerContentView.A06);
                                    C114775aW c114775aW = audioComposerContentView.A0H;
                                    if (c114775aW == null) {
                                        str = "messengerSoundUtil";
                                    } else {
                                        c114775aW.A0C(AbstractC165597oP.A00(233));
                                        SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
                                        if (simpleVariableTextLayoutView != null) {
                                            simpleVariableTextLayoutView.A09("");
                                            return;
                                        }
                                        str = "redRecordButton";
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            str = "timerSizeSpring";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A09(AudioComposerContentView audioComposerContentView) {
        String str;
        UAL ual = audioComposerContentView.A0R;
        if (ual == null) {
            str = "choreographer";
        } else {
            AbstractC56277RzT abstractC56277RzT = audioComposerContentView.A0S;
            if (abstractC56277RzT != null) {
                ual.Cok(abstractC56277RzT);
                return;
            }
            str = "frameCallback";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0A(AudioComposerContentView audioComposerContentView) {
        String str;
        if (audioComposerContentView.A0E == null) {
            str = "correctnessTestConfig";
        } else {
            if (AbstractC57782Sv4.A00) {
                return;
            }
            A04(audioComposerContentView);
            View view = audioComposerContentView.A0B;
            if (view == null) {
                str = "timerViewContainer";
            } else {
                view.setVisibility(0);
                C113475Ty c113475Ty = audioComposerContentView.A0O;
                if (c113475Ty == null) {
                    str = "timerSpring";
                } else {
                    c113475Ty.A07(audioComposerContentView.A00());
                    C113475Ty c113475Ty2 = audioComposerContentView.A0N;
                    if (c113475Ty2 == null) {
                        str = "timerSizeSpring";
                    } else {
                        c113475Ty2.A04();
                        SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
                        if (simpleVariableTextLayoutView == null) {
                            str = "redRecordButton";
                        } else {
                            simpleVariableTextLayoutView.setVisibility(4);
                            View view2 = audioComposerContentView.A0A;
                            if (view2 != null) {
                                view2.setVisibility(0);
                                C113475Ty c113475Ty3 = audioComposerContentView.A0M;
                                String str2 = "redSpring";
                                if (c113475Ty3 != null) {
                                    c113475Ty3.A05 = false;
                                    c113475Ty3.A07(audioComposerContentView.A00);
                                    View view3 = audioComposerContentView.A0C;
                                    if (view3 == null) {
                                        str = "whiteRecordButton";
                                    } else {
                                        view3.setVisibility(0);
                                        C113475Ty c113475Ty4 = audioComposerContentView.A0Q;
                                        if (c113475Ty4 == null) {
                                            str = "whiteSpring";
                                        } else {
                                            c113475Ty4.A04();
                                            FbTextView fbTextView = audioComposerContentView.A0J;
                                            str = "hintView";
                                            if (fbTextView != null) {
                                                fbTextView.setTextColor(audioComposerContentView.A06);
                                                FbTextView fbTextView2 = audioComposerContentView.A0J;
                                                if (fbTextView2 != null) {
                                                    String str3 = audioComposerContentView.A0f;
                                                    str2 = "releaseHintString";
                                                    if (str3 != null) {
                                                        fbTextView2.setText(str3);
                                                        FbTextView fbTextView3 = audioComposerContentView.A0J;
                                                        if (fbTextView3 != null) {
                                                            fbTextView3.setVisibility(0);
                                                            String str4 = audioComposerContentView.A0f;
                                                            if (str4 != null) {
                                                                AbstractC49542Gf.A07(audioComposerContentView, str4);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(str2);
                                throw C0RU.createAndThrow();
                            }
                            str = "redBackgroundAnimation";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0B(AudioComposerContentView audioComposerContentView) {
        String str;
        if (audioComposerContentView.A0E != null) {
            if (AbstractC57782Sv4.A00) {
                return;
            }
            SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
            String str2 = "redRecordButton";
            if (simpleVariableTextLayoutView != null) {
                simpleVariableTextLayoutView.setVisibility(0);
                SimpleVariableTextLayoutView simpleVariableTextLayoutView2 = audioComposerContentView.A0T;
                if (simpleVariableTextLayoutView2 != null) {
                    String str3 = audioComposerContentView.A0X;
                    if (str3 == null) {
                        str2 = "recordButtonString";
                    } else {
                        simpleVariableTextLayoutView2.A09(str3);
                        C113475Ty c113475Ty = audioComposerContentView.A0M;
                        str2 = "redSpring";
                        if (c113475Ty != null) {
                            c113475Ty.A05 = true;
                            c113475Ty.A07(0.0d);
                            C113475Ty c113475Ty2 = audioComposerContentView.A0Q;
                            if (c113475Ty2 == null) {
                                str = "whiteSpring";
                            } else {
                                c113475Ty2.A07(0.0d);
                                C113475Ty c113475Ty3 = audioComposerContentView.A0O;
                                if (c113475Ty3 == null) {
                                    str = "timerSpring";
                                } else {
                                    SimpleVariableTextLayoutView simpleVariableTextLayoutView3 = audioComposerContentView.A0T;
                                    if (simpleVariableTextLayoutView3 == null) {
                                        str2 = "redRecordButton";
                                    } else {
                                        int top = simpleVariableTextLayoutView3.getTop();
                                        if (audioComposerContentView.A0B == null) {
                                            str2 = "timerViewContainer";
                                        } else {
                                            c113475Ty3.A07(AbstractC36435HSq.A01(top - r0.getHeight()));
                                            C113475Ty c113475Ty4 = audioComposerContentView.A0N;
                                            if (c113475Ty4 != null) {
                                                c113475Ty4.A07(0.0d);
                                                A05(audioComposerContentView);
                                                return;
                                            }
                                            str = "timerSizeSpring";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "correctnessTestConfig";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final boolean A0C(AudioComposerContentView audioComposerContentView) {
        Integer num = audioComposerContentView.A0U;
        return num == C0RG.A0N || num == C0RG.A0Y;
    }

    public final void A0E(double d) {
        C113475Ty c113475Ty = this.A0P;
        if (c113475Ty == null) {
            C24750yX.A0O("volumeIndicatorSpring");
            throw C0RU.createAndThrow();
        }
        double dNextDouble = d >= 250.0d ? 0.25d * (0.10000000149011612d + ((0.5d - A0g.nextDouble()) * 0.05000000074505806d)) : 0.0d;
        c113475Ty.A07(Math.min(Math.max(dNextDouble, 1.0d), Math.max(Math.min(dNextDouble, 1.0d), d / 12000.0d)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioComposerContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0U = C0RG.A00;
        A02();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioComposerContentView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0U = C0RG.A00;
        A02();
    }
}
