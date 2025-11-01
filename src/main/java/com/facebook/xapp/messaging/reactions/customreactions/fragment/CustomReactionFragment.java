package com.facebook.xapp.messaging.reactions.customreactions.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import p000X.A2C;
import p000X.A7l;
import p000X.A8F;
import p000X.ALF;
import p000X.AbstractC07270Ab;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC42681u7;
import p000X.AbstractC45222La6;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTN;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0VW;
import p000X.C146636st;
import p000X.C165697oZ;
import p000X.C169537w7;
import p000X.C187118rD;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1ZJ;
import p000X.C201289gp;
import p000X.C206569qw;
import p000X.C206589qy;
import p000X.C206599qz;
import p000X.C23132Axj;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28464DbF;
import p000X.C36497HVq;
import p000X.C47g;
import p000X.C4AO;
import p000X.C64X;
import p000X.CHJ;
import p000X.HTD;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC22056Aes;
import p000X.InterfaceC22057Aet;
import p000X.InterfaceC22207Ahi;
import p000X.InterfaceC22284Aj4;
import p000X.InterfaceC22346Ak7;
import p000X.InterfaceC77103i2;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class CustomReactionFragment extends AbstractC48312Ay {
    public BTN A00;
    public C165697oZ A01;
    public InterfaceC22284Aj4 A02;
    public InterfaceC22207Ahi A03;
    public A2C A04;
    public C23132Axj A05;
    public C169537w7 A06;
    public C146636st A07;
    public InterfaceC22056Aes A08;
    public InterfaceC22057Aet A09;
    public InterfaceC22346Ak7 A0A;
    public boolean A0B;
    public boolean A0C;
    public FbUserSession A0D;
    public C1ZJ A0E;
    public final C206599qz A0F = new C206599qz(this);

    @NeverInline
    public final A2C A1R() {
        A2C a2c = this.A04;
        if (a2c != null) {
            return a2c;
        }
        C24750yX.A0O("customReactionController");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final void A1S() {
        super.A10();
        A1R().A02();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(746578846);
        super.onCreate(bundle);
        this.A0D = C18P.A0L(this);
        A0q(2, C01942._name_removed__res_0x7f1f0716);
        if (this.A00 != null) {
            InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
            this.A0E = (C1ZJ) C272118f.A01(68586);
            FbUserSession fbUserSession = this.A0D;
            if (fbUserSession != null) {
                C201289gp c201289gp = (C201289gp) C1C7.A05(fbUserSession, 69490);
                FbUserSession fbUserSession2 = this.A0D;
                if (fbUserSession2 == null) {
                    C24750yX.A0O("fbUserSession");
                } else {
                    C169537w7 c169537w7 = this.A06;
                    if (c169537w7 == null) {
                        C24750yX.A0O("customRecentEmojisManager");
                    } else {
                        C146636st c146636st = this.A07;
                        if (c146636st != null) {
                            C165697oZ c165697oZ = this.A01;
                            C18O.A1O(c201289gp, 3, interfaceC77103i2A0x);
                            ReactionsRepository reactionsRepository = new ReactionsRepository();
                            reactionsRepository.A00 = fbUserSession2;
                            reactionsRepository.A04 = c169537w7;
                            reactionsRepository.A03 = c201289gp;
                            reactionsRepository.A05 = c146636st;
                            reactionsRepository.A01 = c165697oZ;
                            reactionsRepository.A02 = interfaceC77103i2A0x;
                            C0VW c0vwA00 = AbstractC07270Ab.A00(ImmutableList.m410of());
                            reactionsRepository.A08 = c0vwA00;
                            reactionsRepository.A07 = c0vwA00;
                            reactionsRepository.A06 = C18N.A0c();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C23132Axj c23132Axj = new C23132Axj();
                            c23132Axj.A00 = reactionsRepository;
                            c23132Axj.A01 = reactionsRepository.A07;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A05 = c23132Axj;
                            FbUserSession fbUserSession3 = this.A0D;
                            if (fbUserSession3 != null) {
                                BTN btn = this.A00;
                                String str = "customReactionsParam";
                                if (btn != null) {
                                    Set set = (Set) btn.A00;
                                    boolean z = btn.A01;
                                    InterfaceC22207Ahi interfaceC22207Ahi = this.A03;
                                    if (interfaceC22207Ahi == null) {
                                        str = "customColorStrategy";
                                    } else {
                                        InterfaceC22056Aes interfaceC22056Aes = this.A08;
                                        if (interfaceC22056Aes == null) {
                                            str = "emojiClickListener";
                                        } else {
                                            InterfaceC22346Ak7 interfaceC22346Ak7 = this.A0A;
                                            if (interfaceC22346Ak7 == null) {
                                                str = "customReactionsManager";
                                            } else {
                                                C146636st c146636st2 = this.A07;
                                                if (c146636st2 != null) {
                                                    InterfaceC22057Aet interfaceC22057Aet = this.A09;
                                                    if (interfaceC22057Aet == null) {
                                                        str = "customReactionTrayUpdateListener";
                                                    } else {
                                                        C169537w7 c169537w72 = this.A06;
                                                        if (c169537w72 != null) {
                                                            InterfaceC22284Aj4 interfaceC22284Aj4 = this.A02;
                                                            if (interfaceC22284Aj4 == null) {
                                                                str = "loggingHelper";
                                                            } else {
                                                                boolean z2 = this.A0C;
                                                                boolean z3 = this.A0B;
                                                                C1ZJ c1zj = this.A0E;
                                                                if (c1zj == null) {
                                                                    str = "m4aTouchResponsivenessConfig";
                                                                } else {
                                                                    C165697oZ c165697oZ2 = this.A01;
                                                                    C24750yX.A0G(set, 2);
                                                                    A2C a2c = new A2C();
                                                                    a2c.A03 = fbUserSession3;
                                                                    a2c.A0O = set;
                                                                    a2c.A0Z = z;
                                                                    a2c.A08 = interfaceC22207Ahi;
                                                                    a2c.A0F = interfaceC22056Aes;
                                                                    a2c.A0H = interfaceC22346Ak7;
                                                                    a2c.A0D = c146636st2;
                                                                    a2c.A0G = interfaceC22057Aet;
                                                                    a2c.A0C = c169537w72;
                                                                    a2c.A07 = interfaceC22284Aj4;
                                                                    a2c.A0A = c23132Axj;
                                                                    a2c.A0X = z2;
                                                                    a2c.A0T = z3;
                                                                    a2c.A0I = c1zj;
                                                                    a2c.A06 = c165697oZ2;
                                                                    a2c.A0K = AnonymousClass001.A0t();
                                                                    a2c.A0M = AnonymousClass001.A0t();
                                                                    a2c.A0N = AnonymousClass001.A0t();
                                                                    a2c.A0L = AnonymousClass001.A0t();
                                                                    a2c.A02 = new A8F(a2c, 2);
                                                                    a2c.A0E = new ALF(a2c);
                                                                    a2c.A09 = new C206569qw(a2c);
                                                                    a2c.A0P = C187118rD.A00(a2c, 1);
                                                                    a2c.A0Q = C187118rD.A00(a2c, 2);
                                                                    a2c.A0R = C187118rD.A00(a2c, 3);
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    this.A04 = a2c;
                                                                    i = 1933166449;
                                                                }
                                                            }
                                                        }
                                                        C24750yX.A0O("customRecentEmojisManager");
                                                    }
                                                }
                                                C24750yX.A0O("customSearchEmojisManager");
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(str);
                            }
                        } else {
                            C24750yX.A0O("customSearchEmojisManager");
                        }
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        A10();
        i = -953299570;
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e3  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        String str;
        int iA02 = C0DX.A02(-2140364624);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e016d, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        View viewRequireViewById = viewGroup3.requireViewById(R.id._name_removed__res_0x7f0b0697);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        viewRequireViewById.animate().setInterpolator(new PathInterpolator(0.14f, 1.0f, 0.34f, 1.0f)).setDuration(400L);
        viewGroup3.setOnClickListener(new A7l(this, viewRequireViewById, 19));
        A2C a2cA1R = A1R();
        Context contextA0B = AbstractC93734aB.A0B(viewRequireViewById);
        float fA00 = C0CS.A00(contextA0B, 12.0f);
        float[] fArr = {fA00, fA00, fA00, fA00, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC165637oT.A1U(fArr, 0.0f);
        viewRequireViewById.setBackground(new C64X(fArr, a2cA1R.A08.B8m(contextA0B)));
        A2C a2cA1R2 = A1R();
        View viewRequireViewById2 = viewGroup3.requireViewById(R.id._name_removed__res_0x7f0b0626);
        String strA00 = C18M.A00(14);
        C24750yX.A0K(viewRequireViewById2, strA00);
        LithoView lithoView = (LithoView) viewRequireViewById2;
        C24750yX.A0G(lithoView, 0);
        a2cA1R2.A05 = lithoView;
        a2cA1R2.A0H.B8q(new C28464DbF(a2cA1R2, 2));
        if (a2cA1R2.A0U) {
            View viewRequireViewById3 = viewGroup3.requireViewById(R.id._name_removed__res_0x7f0b0795);
            C24750yX.A0K(viewRequireViewById3, "null cannot be cast to non-null type android.view.ViewStub");
            View viewInflate2 = ((ViewStub) viewRequireViewById3).inflate();
            C24750yX.A0K(viewInflate2, strA00);
            LithoView lithoView2 = (LithoView) viewInflate2;
            AbstractC42681u7.A02(null, null, new C36497HVq(lithoView2, this, (InterfaceC09350Kg) null, 5), LifecycleOwnerKt.getLifecycleScope(this), 3);
            A2C a2cA1R3 = A1R();
            if (this.A0E != null) {
                str = "m4aTouchResponsivenessConfig";
            } else {
                if (this.A0D != null) {
                    A2C.A00(lithoView2, a2cA1R3, "", C18N.A1X(C1CO.A08(), 36325549195418213L));
                    HTD htd = (HTD) C272118f.A01(67301);
                    Context context = getContext();
                    Object systemService = context != null ? context.getSystemService("input_method") : null;
                    C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
                    A2C a2cA1R4 = A1R();
                    int iA05 = htd.A05();
                    C24750yX.A0G(systemService, 2);
                    a2cA1R4.A01 = viewGroup3;
                    View viewRequireViewById4 = viewGroup3.requireViewById(R.id._name_removed__res_0x7f0b0697);
                    C24750yX.A0C(viewRequireViewById4);
                    BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(viewRequireViewById4);
                    a2cA1R4.A0J = bottomSheetBehaviorA02;
                    if (bottomSheetBehaviorA02 != null) {
                        bottomSheetBehaviorA02.A0D((int) (iA05 * 0.8f), true);
                    }
                    BottomSheetBehavior bottomSheetBehavior = a2cA1R4.A0J;
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.A0I(true);
                    }
                    BottomSheetBehavior bottomSheetBehavior2 = a2cA1R4.A0J;
                    if (bottomSheetBehavior2 != null) {
                        bottomSheetBehavior2.A0B(5);
                    }
                    BottomSheetBehavior bottomSheetBehavior3 = a2cA1R4.A0J;
                    if (bottomSheetBehavior3 != null) {
                        bottomSheetBehavior3.A0G(new CHJ(systemService, a2cA1R4, 2));
                    }
                    if (!a2cA1R4.A0S && (viewGroup2 = a2cA1R4.A01) != null) {
                        viewGroup2.getViewTreeObserver().addOnGlobalLayoutListener(a2cA1R4.A02);
                        a2cA1R4.A0S = true;
                    }
                    View viewRequireViewById5 = viewGroup3.requireViewById(R.id._name_removed__res_0x7f0b09b7);
                    C24750yX.A0C(viewRequireViewById5);
                    viewRequireViewById5.setBackground(new C64X(C0CS.A00(r1, 2.0f), a2cA1R4.A08.BCm(AbstractC93734aB.A0B(viewRequireViewById5))));
                    A1R().A0B = new C206589qy(this);
                    C0DX.A08(1379824499, iA02);
                    return viewGroup3;
                }
                str = "fbUserSession";
            }
        } else {
            LithoView lithoView3 = a2cA1R2.A05;
            if (lithoView3 == null) {
                str = "customReactionsTrayContainerView";
            } else {
                lithoView3.setVisibility(8);
                View viewRequireViewById32 = viewGroup3.requireViewById(R.id._name_removed__res_0x7f0b0795);
                C24750yX.A0K(viewRequireViewById32, "null cannot be cast to non-null type android.view.ViewStub");
                View viewInflate22 = ((ViewStub) viewRequireViewById32).inflate();
                C24750yX.A0K(viewInflate22, strA00);
                LithoView lithoView22 = (LithoView) viewInflate22;
                AbstractC42681u7.A02(null, null, new C36497HVq(lithoView22, this, (InterfaceC09350Kg) null, 5), LifecycleOwnerKt.getLifecycleScope(this), 3);
                A2C a2cA1R32 = A1R();
                if (this.A0E != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2116188257);
        super.onDestroy();
        if (this.A04 != null) {
            A1R().A02();
            A2C a2cA1R = A1R();
            ViewGroup viewGroup = a2cA1R.A01;
            if (viewGroup != null) {
                viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(a2cA1R.A02);
                a2cA1R.A0S = false;
            }
            C169537w7 c169537w7 = a2cA1R.A0C;
            C47g c47g = c169537w7.A00;
            if (c47g != null) {
                c47g.A01();
            }
            AbstractC45222La6 abstractC45222La6 = c169537w7.A01;
            if (abstractC45222La6 != null) {
                abstractC45222La6.dispose();
            }
            C4AO c4ao = a2cA1R.A0D.A00;
            if (c4ao != null) {
                c4ao.cancel();
            }
        }
        C23132Axj c23132Axj = this.A05;
        if (c23132Axj != null) {
            ReactionsRepository reactionsRepository = c23132Axj.A00;
            C169537w7 c169537w72 = reactionsRepository.A04;
            C47g c47g2 = c169537w72.A00;
            if (c47g2 != null) {
                c47g2.A01();
            }
            AbstractC45222La6 abstractC45222La62 = c169537w72.A01;
            if (abstractC45222La62 != null) {
                abstractC45222La62.dispose();
            }
            C4AO c4ao2 = reactionsRepository.A05.A00;
            if (c4ao2 != null) {
                c4ao2.cancel();
            }
        }
        C0DX.A08(-473279825, iA02);
    }
}
