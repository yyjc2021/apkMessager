package com.facebook.video.plugins;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36482HUz;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass899;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C115545c3;
import p000X.C119055j4;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40690JOh;
import p000X.C40874JWa;
import p000X.C40885JWo;
import p000X.C45801zo;
import p000X.C51072OjZ;
import p000X.C6I3;
import p000X.C6IC;
import p000X.C6J9;
import p000X.C77173i9;
import p000X.C7Lo;
import p000X.ECK;
import p000X.EnumC39804IvB;
import p000X.EnumC41571rt;
import p000X.InterfaceC44138Kri;
import p000X.InterfaceC44344Kv5;
import p000X.J5M;
import p000X.JFW;
import p000X.JXN;
import p000X.K06;
import p000X.L6Q;
import p000X.ViewOnClickListenerC42193JzC;
import p000X.ViewOnClickListenerC42195JzE;
import p000X.ViewOnClickListenerC42229Jzm;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class VideoQualityPlugin extends C7Lo implements InterfaceC44344Kv5, InterfaceC44138Kri {
    public View A00;
    public View A01;
    public FbTextView A02;
    public FbTextView A03;
    public VideoPlayerParams A04;
    public K06 A05;
    public InterfaceC44344Kv5 A06;
    public Integer A07;
    public Integer A08;
    public boolean A09;
    public C40874JWa A0A;
    public JXN A0B;
    public ImageView A0C;
    public FbTextView A0D;
    public final int A0E;
    public final int A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final ViewOnClickListenerC42229Jzm A0K;
    public final C40690JOh A0L;
    public final boolean A0M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoQualityPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C273318u.A01(context, 65552);
        this.A07 = C0RG.A00;
        this.A0J = C273318u.A00(148472);
        this.A0H = C273518x.A00(147580);
        this.A0I = C273518x.A00(66680);
        this.A0G = C273518x.A00(66520);
        this.A0M = C18O.A1U(AbstractC165607oQ.A08(this).getDisplayMetrics().densityDpi, 240);
        this.A0K = new ViewOnClickListenerC42229Jzm(this);
        this.A0L = new C40690JOh(this);
        Context context2 = getContext();
        this.A0F = AbstractC22353AkE.A03(context2, EnumC41571rt.A1O);
        this.A0E = context2.getColor(C01872._name_removed__res_0x7f1800e5);
        this.A06 = this;
        AbstractC93754aD.A13(context);
        A01(this);
    }

    private final View A00() {
        int iIntValue = this.A07.intValue();
        if (iIntValue == 1) {
            return this.A02;
        }
        if (iIntValue == 4) {
            return this.A03;
        }
        if (iIntValue == 2) {
            return this.A00;
        }
        if (iIntValue == 3) {
            return this.A01;
        }
        if (iIntValue == 0) {
            return null;
        }
        throw C18N.A16();
    }

    public static final void A01(VideoQualityPlugin videoQualityPlugin) {
        FbTextView fbTextView = (FbTextView) AbstractC36482HUz.A04(videoQualityPlugin.A06, R.id._name_removed__res_0x7f0b1307);
        videoQualityPlugin.A02 = fbTextView;
        if (fbTextView != null) {
            fbTextView.setOnClickListener(videoQualityPlugin.A0K);
            videoQualityPlugin.A06.D6V(videoQualityPlugin.A0L);
        }
        View viewA04 = AbstractC36482HUz.A04(videoQualityPlugin.A06, R.id._name_removed__res_0x7f0b0a72);
        videoQualityPlugin.A00 = viewA04;
        FbTextView fbTextView2 = (FbTextView) AbstractC36482HUz.A04(videoQualityPlugin.A06, R.id._name_removed__res_0x7f0b0a74);
        videoQualityPlugin.A0D = fbTextView2;
        ImageView imageView = (ImageView) AbstractC36482HUz.A04(videoQualityPlugin.A06, R.id._name_removed__res_0x7f0b0a73);
        videoQualityPlugin.A0C = imageView;
        if (fbTextView2 != null) {
            fbTextView2.setVisibility(0);
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (viewA04 != null && imageView != null && fbTextView2 != null) {
            C40874JWa c40874JWa = new C40874JWa();
            c40874JWa.A00 = imageView;
            c40874JWa.A02 = fbTextView2;
            c40874JWa.A01 = (C45801zo) C272118f.A01(67699);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            videoQualityPlugin.A0A = c40874JWa;
        }
        videoQualityPlugin.A03 = (FbTextView) AbstractC36482HUz.A04(videoQualityPlugin.A06, R.id._name_removed__res_0x7f0b1308);
        videoQualityPlugin.A01 = AbstractC36482HUz.A04(videoQualityPlugin.A06, R.id._name_removed__res_0x7f0b1309);
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "VideoQualityPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01ff  */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) {
        Integer num;
        String strA00;
        Drawable drawable;
        K06 k06;
        VideoPlayerParams videoPlayerParams;
        boolean zA1V;
        C24750yX.A0G(c6j9, 0);
        VideoPlayerParams videoPlayerParams2 = c6j9.A03;
        this.A04 = videoPlayerParams2;
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        VideoPlayerParams videoPlayerParams3 = this.A04;
        if (videoPlayerParams3 == null) {
            num = C0RG.A00;
        } else if (videoPlayerParams3.A1a || videoPlayerParams3.A2A) {
            num = C0RG.A0N;
        } else if (this.A09) {
            VideoDataSource videoDataSource = videoPlayerParams3.A0a;
            if (this.A0M && videoDataSource != null && videoDataSource.A06 != null) {
                num = C0RG.A01;
            }
        }
        this.A07 = num;
        if (A00() == null) {
            this.A07 = C0RG.A00;
        } else {
            Integer num2 = this.A07;
            if (num2 == C0RG.A0N || num2 == C0RG.A0C || num2 == C0RG.A0Y) {
                VideoPlayerParams videoPlayerParams4 = this.A04;
                if (videoPlayerParams4 != null && !((C51072OjZ) C273418w.A0D(this.A0H)).A07(videoPlayerParams4.A0u) && (videoPlayerParams = this.A04) != null) {
                    if (!videoPlayerParams.A1U) {
                        if (videoPlayerParams.A1M) {
                            C119055j4 c119055j4 = (C119055j4) C273418w.A0D(this.A0G);
                            if (c119055j4.A0B) {
                                zA1V = c119055j4.A0A;
                            } else {
                                zA1V = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140317790691L);
                                c119055j4.A0A = zA1V;
                                c119055j4.A0B = true;
                            }
                            if (!zA1V) {
                                if (videoPlayerParams.A1M && ((videoPlayerParams.A0Z == null || videoPlayerParams.A1a) && !videoPlayerParams.A1a)) {
                                }
                            }
                        }
                    }
                }
            }
        }
        int iA0D = AbstractC36437HSs.A0D(this.A02);
        View view = this.A00;
        if (view != null) {
            view.setVisibility(iA0D);
        }
        FbTextView fbTextView = this.A03;
        if (fbTextView != null) {
            fbTextView.setVisibility(iA0D);
        }
        View view2 = this.A01;
        if (view2 != null) {
            view2.setVisibility(iA0D);
        }
        Integer num3 = this.A07;
        if (num3 != C0RG.A00) {
            if ((num3 == C0RG.A0N || num3 == C0RG.A0C || num3 == C0RG.A0Y) && z) {
                L6Q l6q = ((AbstractC36482HUz) this).A08;
                AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
                if (l6q != null || anonymousClass899 != null) {
                    String str = videoPlayerParams2.A0u;
                    PlayerOrigin playerOrigin = ((AbstractC36482HUz) this).A03;
                    boolean z2 = videoPlayerParams2.A1i;
                    C77173i9 c77173i9 = videoPlayerParams2.A0d;
                    J5M j5m = new J5M();
                    j5m.A02 = str;
                    j5m.A00 = playerOrigin;
                    j5m.A03 = z2;
                    j5m.A01 = c77173i9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Context context = getContext();
                    FbTextView fbTextView2 = this.A03;
                    C40874JWa c40874JWa = this.A0A;
                    C6IC c6ic = ((AbstractC36482HUz) this).A06;
                    Integer num4 = this.A08;
                    if (num4 != null) {
                        switch (num4.intValue()) {
                            case 1:
                                strA00 = "FULLSCREEN";
                                break;
                            case 2:
                                strA00 = "SOCIAL_PLAYER";
                                break;
                            case 3:
                                strA00 = AbstractC165597oP.A00(139);
                                break;
                            default:
                                strA00 = "CHANNELS";
                                break;
                        }
                    } else {
                        strA00 = "";
                    }
                    Resources resourcesA08 = AbstractC165607oQ.A08(this);
                    JXN jxn = new JXN();
                    jxn.A05 = l6q;
                    jxn.A06 = anonymousClass899;
                    jxn.A01 = fbTextView2;
                    jxn.A08 = j5m;
                    jxn.A07 = c40874JWa;
                    jxn.A04 = c6ic;
                    jxn.A0B = strA00;
                    jxn.A00 = resourcesA08;
                    jxn.A0C = "base";
                    jxn.A03 = (C115545c3) C272118f.A01(66680);
                    jxn.A02 = (JFW) AbstractC272018e.A05(148472);
                    jxn.A09 = (C40885JWo) C272118f.A01(99111);
                    jxn.A0A = "AUTO";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0B = jxn;
                    View viewA00 = A00();
                    if (viewA00 != null && (drawable = viewA00.getContext().getDrawable(C01903.fb_ic_checkmark_24)) != null) {
                        C24750yX.A0C(context);
                        C0M4 c0m4 = this.A0J.A00;
                        this.A05 = new K06(context, drawable, this, jxn, C18N.A1X(C1CO.A09(c0m4), 36310881882277508L));
                        VideoPlayerParams videoPlayerParams5 = this.A04;
                        if (videoPlayerParams5 != null) {
                            boolean z3 = true;
                            if (!videoPlayerParams5.A1d) {
                                z3 = false;
                                C6IC c6ic2 = ((AbstractC36482HUz) this).A06;
                                if (z3 || c6ic2 == null) {
                                    k06 = this.A05;
                                } else {
                                    c0m4.get();
                                    boolean zA0C = C1CO.A0C(36310881882277508L);
                                    ViewOnClickListenerC42195JzE viewOnClickListenerC42195JzE = new ViewOnClickListenerC42195JzE();
                                    viewOnClickListenerC42195JzE.A01 = fbUserSession;
                                    viewOnClickListenerC42195JzE.A00 = context;
                                    viewOnClickListenerC42195JzE.A05 = jxn;
                                    viewOnClickListenerC42195JzE.A04 = new K06(context, drawable, this, jxn, zA0C);
                                    ViewOnClickListenerC42193JzC viewOnClickListenerC42193JzC = new ViewOnClickListenerC42193JzC();
                                    viewOnClickListenerC42193JzC.A00 = context;
                                    viewOnClickListenerC42193JzC.A02 = c6ic2;
                                    viewOnClickListenerC42193JzC.A01 = C273518x.A00(65663);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    viewOnClickListenerC42195JzE.A03 = viewOnClickListenerC42193JzC;
                                    viewOnClickListenerC42195JzE.A02 = C273518x.A00(65663);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    k06 = viewOnClickListenerC42195JzE;
                                }
                                viewA00.setOnClickListener(k06);
                            } else {
                                L6Q l6q2 = ((AbstractC36482HUz) this).A08;
                                if ((l6q2 != null ? l6q2.B6N() : null) != C6I3.A09) {
                                }
                                C6IC c6ic22 = ((AbstractC36482HUz) this).A06;
                                if (z3) {
                                    k06 = this.A05;
                                    viewA00.setOnClickListener(k06);
                                }
                            }
                        }
                    }
                    C40874JWa c40874JWa2 = jxn.A07;
                    if (c40874JWa2 != null) {
                        c40874JWa2.A01(EnumC39804IvB.A02.toString());
                    }
                }
            }
            View viewA002 = A00();
            if (viewA002 != null) {
                viewA002.setVisibility(0);
            }
        }
    }

    @Override // p000X.InterfaceC44344Kv5
    public void D6V(C40690JOh c40690JOh) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoQualityPlugin(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ VideoQualityPlugin(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoQualityPlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
