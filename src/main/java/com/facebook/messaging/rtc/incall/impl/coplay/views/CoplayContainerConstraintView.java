package com.facebook.messaging.rtc.incall.impl.coplay.views;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewprocess.QuicksilverMainProcessWebView;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC10200Or;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44809L6o;
import p000X.AbstractC47357Mgm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BOD;
import p000X.BOE;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C176248Ks;
import p000X.C176878Pi;
import p000X.C18N;
import p000X.C18O;
import p000X.C194669Gg;
import p000X.C194739Gn;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1GB;
import p000X.C206039py;
import p000X.C21231ADm;
import p000X.C22539AnJ;
import p000X.C23060AwI;
import p000X.C24022BXv;
import p000X.C24130Bap;
import p000X.C24131Baq;
import p000X.C24750yX;
import p000X.C25191Brw;
import p000X.C25218BsV;
import p000X.C25287Bto;
import p000X.C26818Ck3;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27402CuP;
import p000X.C27792D4l;
import p000X.C28231Dh;
import p000X.C28308DUc;
import p000X.C29931Lm;
import p000X.C2AG;
import p000X.C41681s6;
import p000X.C41804Jnv;
import p000X.C4EC;
import p000X.C4K0;
import p000X.C8IE;
import p000X.C8J7;
import p000X.C8QA;
import p000X.CO3;
import p000X.CO6;
import p000X.Cn4;
import p000X.DDE;
import p000X.DFI;
import p000X.DFY;
import p000X.DUY;
import p000X.EnumC26023CNx;
import p000X.InterfaceC21878Abx;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC30182EBy;
import p000X.InterfaceC90164Io;
import p000X.M16;
import p000X.MJ1;
import p000X.NP2;
import p000X.NR6;
import p000X.NzB;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CoplayContainerConstraintView extends ConstraintLayout implements C4EC, InterfaceC30182EBy, InterfaceC21878Abx {
    public Space A00;
    public CoplayE2eeDisclaimerLabelView A01;
    public CoplayErrorView A02;
    public CoplayNonJoinerView A03;
    public CoplayPlayerView A04;
    public boolean A05;
    public LithoView A06;
    public LithoView A07;
    public final FbUserSession A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C176248Ks A0D;
    public final C206039py A0E;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayContainerConstraintView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(FbUserSession fbUserSession, C194739Gn c194739Gn, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        BOE boeA0w;
        if (z3) {
            z7 = ((C8IE) C273418w.A0D(this.A0A)).A0F;
        }
        if (z || !z2) {
            z8 = true;
        } else {
            C273418w.A0G(this.A0A);
            if (!z4 || z5) {
                z8 = false;
            }
        }
        C194669Gg c194669GgA0w = c194739Gn.A0w();
        String strA0l = (c194669GgA0w == null || (boeA0w = c194669GgA0w.A0w()) == null) ? null : boeA0w.A0l();
        C176248Ks c176248Ks = this.A0D;
        long j = C25218BsV.A07;
        AbstractC22360AkL.A1P(c176248Ks, fbUserSession);
        C25218BsV c25218BsV = new C25218BsV();
        c25218BsV.A02 = strA0l;
        c25218BsV.A04 = z8;
        c25218BsV.A03 = z3;
        c25218BsV.A06 = z7;
        c25218BsV.A05 = z6;
        c25218BsV.A01 = c176248Ks;
        c25218BsV.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z7) {
            LithoView lithoView = this.A07;
            if (lithoView != null) {
                lithoView.A10(c25218BsV);
                lithoView.setVisibility(0);
            }
            LithoView lithoView2 = this.A06;
            if (lithoView2 != null) {
                lithoView2.setVisibility(8);
                return;
            }
            return;
        }
        LithoView lithoView3 = this.A06;
        if (lithoView3 != null) {
            lithoView3.A10(c25218BsV);
        }
        LithoView lithoView4 = this.A07;
        if (lithoView4 != null) {
            lithoView4.setVisibility(8);
        }
        if (lithoView3 != null) {
            lithoView3.setVisibility(0);
        }
    }

    private final boolean A01(C21231ADm c21231ADm) {
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        BOD bodA0w;
        C194739Gn c194739Gn = c21231ADm.A05;
        return !(c194739Gn == null || (c194669GgA0w = c194739Gn.A0w()) == null || (boeA0w = c194669GgA0w.A0w()) == null || (bodA0w = boeA0w.A0w()) == null || !bodA0w.getBooleanValue(296874887)) || ((C8IE) C273418w.A0D(this.A0A)).A0P;
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x052c  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C194739Gn c194739Gn;
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        FbUserSession fbUserSession;
        NR6 nr6;
        QuicksilverMainProcessWebView quicksilverMainProcessWebView;
        BOE boeA0w2;
        int i;
        CoplayE2eeDisclaimerLabelView coplayE2eeDisclaimerLabelView;
        C21231ADm c21231ADm = (C21231ADm) interfaceC21880Abz;
        C24750yX.A0G(c21231ADm, 0);
        if (this.A05 || (c194739Gn = c21231ADm.A05) == null || (c194669GgA0w = c194739Gn.A0w()) == null || (boeA0w = c194669GgA0w.A0w()) == null || boeA0w.A0m() == null) {
            return;
        }
        int i2 = c21231ADm.A01;
        if (i2 == 2) {
            C0M4 c0m4 = this.A0A.A00;
            if (((C8IE) c0m4.get()).A0O && ((C8IE) c0m4.get()).A0F) {
                Space space = this.A00;
                if (space != null) {
                    space.setVisibility(0);
                }
            } else {
                Space space2 = this.A00;
                if (space2 != null && space2.getVisibility() == 0) {
                    space2.setVisibility(8);
                }
            }
        }
        if (c21231ADm.A0E) {
            fbUserSession = this.A08;
            CoplayErrorView coplayErrorView = this.A02;
            if (coplayErrorView != null) {
                C176248Ks c176248Ks = this.A0D;
                C18O.A1K(fbUserSession, 0, c176248Ks);
                LithoView lithoView = coplayErrorView.A00;
                if (lithoView != null) {
                    coplayErrorView.setVisibility(0);
                    C24131Baq c24131Baq = new C24131Baq();
                    c24131Baq.A00 = fbUserSession;
                    c24131Baq.A01 = c176248Ks;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c24131Baq);
                }
            }
        } else {
            boolean z = c21231ADm.A0F;
            fbUserSession = this.A08;
            if (!z) {
                boolean z2 = c21231ADm.A0A;
                boolean zA1P = AnonymousClass001.A1P(i2, 2);
                boolean z3 = c21231ADm.A0G;
                A00(fbUserSession, c194739Gn, z2, true, zA1P, z3, c21231ADm.A0H, A01(c21231ADm));
                boolean z4 = c21231ADm.A0D;
                if (getWidth() > 0 && getHeight() > 0) {
                    CoplayE2eeDisclaimerLabelView coplayE2eeDisclaimerLabelView2 = this.A01;
                    if (z4) {
                        if (coplayE2eeDisclaimerLabelView2 == null || coplayE2eeDisclaimerLabelView2.getVisibility() != 0) {
                            C27792D4l c27792D4lA03 = ((C22539AnJ) C273418w.A0D(this.A09)).A03(fbUserSession);
                            c27792D4lA03.A00 = CO3.A03;
                            c27792D4lA03.A01();
                        }
                        if (coplayE2eeDisclaimerLabelView2 != null) {
                            i = 0;
                            coplayE2eeDisclaimerLabelView2.setVisibility(i);
                        }
                    } else if (coplayE2eeDisclaimerLabelView2 != null) {
                        i = 8;
                        coplayE2eeDisclaimerLabelView2.setVisibility(i);
                    }
                }
                Rect rectA00 = c21231ADm.A00();
                C24750yX.A0C(rectA00);
                boolean z5 = i2 == 2;
                if (getWidth() > 0 && getHeight() > 0 && Build.VERSION.SDK_INT >= 30) {
                    C273418w.A0G(this.A0A);
                    setPadding(getPaddingLeft(), z5 ? rectA00.top : 0, getPaddingRight(), getPaddingBottom());
                }
                AbstractC93754aD.A17(this.A03);
                CoplayPlayerView coplayPlayerView = this.A04;
                if (coplayPlayerView != null) {
                    C24750yX.A0G(fbUserSession, 0);
                    CoplayProgressView coplayProgressView = coplayPlayerView.A04;
                    if (coplayProgressView != null) {
                        boolean zA1O = AnonymousClass001.A1O(coplayProgressView.getVisibility());
                        coplayProgressView.setVisibility(z3 ? 0 : 8);
                        if (zA1O && coplayProgressView.getVisibility() == 8) {
                            C27792D4l c27792D4lA032 = ((C22539AnJ) C273418w.A0D(coplayPlayerView.A0A)).A03(fbUserSession);
                            c27792D4lA032.A01 = EnumC26023CNx.A06;
                            c27792D4lA032.A00 = CO3.A0I;
                            c27792D4lA032.A01();
                        }
                    }
                    if (c21231ADm.A09) {
                        coplayPlayerView.removeView(coplayPlayerView.A05);
                        QuicksilverMainProcessWebView quicksilverMainProcessWebView2 = coplayPlayerView.A05;
                        if (quicksilverMainProcessWebView2 != null) {
                            quicksilverMainProcessWebView2.destroy();
                        }
                        LithoView lithoView2 = coplayPlayerView.A02;
                        if (lithoView2 != null) {
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(coplayPlayerView.getContext());
                            C25287Bto c25287Bto = new C25287Bto();
                            C24022BXv c24022BXv = new C24022BXv(c25287Bto, c41681s6A0L, 0, 0);
                            String[] strArr = {"clickListener", "fbUserSession"};
                            c24022BXv.A03 = strArr;
                            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                            c24022BXv.A02 = bitSetA1D;
                            c24022BXv.A01 = c25287Bto;
                            c24022BXv.A00 = c41681s6A0L;
                            bitSetA1D.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25287Bto.A01 = fbUserSession;
                            bitSetA1D.set(1);
                            c25287Bto.A00 = DFI.A01(fbUserSession, coplayPlayerView, 57);
                            AbstractC93744aC.A1G(c24022BXv, bitSetA1D, strArr, 0, 2);
                            lithoView2.A10(c24022BXv.A01);
                            lithoView2.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (z3 && coplayProgressView != null) {
                        coplayProgressView.setProgress(c21231ADm.A02);
                    }
                    C194669Gg c194669GgA0w2 = c194739Gn.A0w();
                    BOE boeA0w3 = c194669GgA0w2 != null ? c194669GgA0w2.A0w() : null;
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67894);
                    AtomicBoolean atomicBoolean = coplayPlayerView.A0C;
                    if (atomicBoolean.get() || boeA0w3 == null || boeA0w3.A0m() == null) {
                        return;
                    }
                    if (coplayProgressView != null) {
                        int intValue = c194739Gn.getIntValue(397421);
                        int intValue2 = c194739Gn.getIntValue(64265883);
                        if (boeA0w3.A0w() != null) {
                            BOD bodA0w = boeA0w3.A0w();
                            coplayProgressView.A02 = bodA0w != null ? bodA0w.A0t(-737588058) : null;
                            coplayProgressView.A03 = boeA0w3.A0l();
                        }
                        C24750yX.A0C(boeA0w3.A0Z(1130870184));
                        Object obj = "";
                        if (AbstractC93764aE.A0R(boeA0w3, 1130870184).size() > 1) {
                            obj = AbstractC93764aE.A0R(boeA0w3, 1130870184).get(1);
                        } else {
                            if (!AbstractC93764aE.A0R(boeA0w3, 1130870184).isEmpty()) {
                                obj = AbstractC93764aE.A0R(boeA0w3, 1130870184).get(0);
                            }
                            coplayProgressView.A04 = coplayProgressView.getContext().getString(2132032082, Integer.valueOf(intValue), Integer.valueOf(intValue2), obj);
                            CoplayProgressView.A00(coplayProgressView);
                        }
                        C24750yX.A0C(obj);
                        coplayProgressView.A04 = coplayProgressView.getContext().getString(2132032082, Integer.valueOf(intValue), Integer.valueOf(intValue2), obj);
                        CoplayProgressView.A00(coplayProgressView);
                    }
                    c29931LmA0L.get();
                    if (coplayProgressView != null) {
                        coplayProgressView.setOnTouchListener(new DFY(coplayPlayerView, 6));
                        LithoView lithoView3 = coplayProgressView.A00;
                        if (lithoView3 != null) {
                            lithoView3.setVisibility(4);
                        }
                    }
                    synchronized (coplayPlayerView) {
                        String strA0m = null;
                        C194669Gg c194669GgA0w3 = c194739Gn.A0w();
                        if (c194669GgA0w3 != null && (boeA0w2 = c194669GgA0w3.A0w()) != null) {
                            strA0m = boeA0w2.A0m();
                        }
                        if (c194739Gn.A0m() != null && strA0m != null) {
                            C0M4 c0m42 = coplayPlayerView.A0A.A00;
                            C27792D4l c27792D4lA033 = ((C22539AnJ) c0m42.get()).A03(fbUserSession);
                            c27792D4lA033.A01 = EnumC26023CNx.A06;
                            c27792D4lA033.A00 = CO3.A0L;
                            c27792D4lA033.A01();
                            C273418w.A0G(coplayPlayerView.A09);
                            Integer num = C0RG.A0j;
                            Integer num2 = C0RG.A0Y;
                            Integer num3 = C0RG.A0E;
                            AbstractC22360AkL.A0x(1, 2, num, num2, num3);
                            Context context = coplayPlayerView.getContext();
                            Intent intentA0E = C18N.A0E(context, QuicksilverWebviewService.class);
                            intentA0E.putExtra(AbstractC44809L6o.A00(530), new QuicksilverIntentExtras(MJ1.GENERIC, null, null, null, null, null, null, c194739Gn.A0m(), (String) ((C26818Ck3) C273418w.A0D(coplayPlayerView.A0B)).A00.getValue(), null, null, null, AbstractC44809L6o.A00(236), null, strA0m, null, null, "COPLAY", null, null, null, AbstractC47357Mgm.A00(num3, num2), -1, false, false, true, false, false, false, false));
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            if (coplayPlayerView.A05 != null) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                if (mobileConfigUnsafeContext.Ac4(36318883405183683L)) {
                                    coplayPlayerView.getId();
                                    String strBGU = mobileConfigUnsafeContext.BGU(C1DO.A0A, 36881833358918950L);
                                    C24750yX.A0C(strBGU);
                                    if (AbstractC18130li.A0V(strBGU, strA0m, false) && (quicksilverMainProcessWebView = coplayPlayerView.A05) != null) {
                                        quicksilverMainProcessWebView.setRendererPriorityPolicy(0, true);
                                    }
                                }
                            }
                            try {
                                AbstractC10200Or.A00(context, intentA0E);
                            } catch (Exception e) {
                                C24750yX.A0C(context);
                                ((NP2) C28231Dh.A01(context, 132782)).A0L(AbstractC44809L6o.A00(579), "Webview service start exception", e);
                                C27792D4l c27792D4lA02 = ((C22539AnJ) c0m42.get()).A02(CO6.A0C, fbUserSession);
                                c27792D4lA02.A03 = strA0m;
                                c27792D4lA02.A04 = c194739Gn.A0m();
                                c27792D4lA02.A01();
                            }
                            QuicksilverMainProcessWebView quicksilverMainProcessWebView3 = coplayPlayerView.A05;
                            if (quicksilverMainProcessWebView3 != null) {
                                coplayPlayerView.A06 = new NzB(quicksilverMainProcessWebView3);
                            }
                            int i3 = C18N.A1X(interfaceC90164IoA08, 36318883405642437L) ? 512 : 520;
                            NzB nzB = coplayPlayerView.A06;
                            if (nzB != null && (nr6 = nzB.A02) != null) {
                                C18O.A0M().A0C(context, new Intent().setClassName(context, "com.facebook.quicksilver.webviewservice.QuicksilverWebviewService"), nr6, i3);
                            }
                            atomicBoolean.set(true);
                            NzB nzB2 = coplayPlayerView.A06;
                            if (nzB2 != null) {
                                C28308DUc c28308DUc = new C28308DUc(fbUserSession, coplayPlayerView);
                                nzB2.A02.A00 = c28308DUc;
                                nzB2.A01 = c28308DUc;
                            }
                        }
                    }
                    CoplayPlayerView.A00(fbUserSession, c194739Gn, coplayPlayerView);
                    C29931Lm c29931Lm = new C29931Lm(fbUserSession, 67894);
                    LithoView lithoView4 = coplayPlayerView.A01;
                    if (lithoView4 != null) {
                        c29931Lm.get();
                        if (C18N.A1X(C1CO.A08(), 36313544762268980L)) {
                            Context context2 = coplayPlayerView.getContext();
                            C1GB c1gbA00 = ((C27402CuP) C28231Dh.A01(AbstractC22353AkE.A08(context2), 115102)).A00(AbstractC22352AkD.A0L(context2), new DUY(coplayPlayerView));
                            lithoView4.setVisibility(0);
                            lithoView4.A10(c1gbA00);
                        }
                    }
                    C176248Ks c176248Ks2 = coplayPlayerView.A03;
                    if (c176248Ks2 != null) {
                        c176248Ks2.A0R = true;
                        c176248Ks2.A0U = false;
                        c176248Ks2.A00 = 0;
                        C176248Ks.A03(c176248Ks2);
                        Context contextA0B = AbstractC93734aB.A0B(coplayPlayerView);
                        C8QA c8qaA02 = C176248Ks.A02(c176248Ks2);
                        if (((C8IE) C273418w.A0D(c8qaA02.A0C)).A01() && !c8qaA02.A06 && c8qaA02.A04 != C0RG.A01) {
                            C23060AwI c23060AwI = new C23060AwI(contextA0B, null, 0);
                            LayoutInflater.from(contextA0B).inflate(C01932._name_removed__res_0x7f1e0159, c23060AwI);
                            c23060AwI.A00 = AbstractC22352AkD.A0R(c23060AwI, R.id._name_removed__res_0x7f0b05bb);
                            FbUserSession fbUserSession2 = c176248Ks2.A04;
                            Cn4 cn4 = c176248Ks2.A0K;
                            C24750yX.A0G(fbUserSession2, 0);
                            C24750yX.A0G(cn4, 1);
                            c23060AwI.setVisibility(0);
                            LithoView lithoView5 = c23060AwI.A00;
                            if (lithoView5 != null) {
                                C24130Bap c24130Bap = new C24130Bap();
                                c24130Bap.A00 = fbUserSession2;
                                c24130Bap.A01 = cn4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView5.A11(c24130Bap);
                            }
                            c176248Ks2.A0O = false;
                            C41804Jnv c41804Jnv = new C41804Jnv(contextA0B, 2);
                            c41804Jnv.A09(c23060AwI);
                            c41804Jnv.A08(new DDE(contextA0B, c176248Ks2, 28), contextA0B.getString(2132021018));
                            c41804Jnv.A01();
                            C176248Ks.A02(c176248Ks2).A06 = true;
                        }
                        ((C8J7) C273418w.A0D(c176248Ks2.A05)).A0A(C0RG.A01);
                        return;
                    }
                    return;
                }
                return;
            }
            CoplayNonJoinerView coplayNonJoinerView = this.A03;
            if (coplayNonJoinerView != null) {
                C176248Ks c176248Ks3 = this.A0D;
                C18O.A1K(fbUserSession, 0, c176248Ks3);
                LithoView lithoView6 = coplayNonJoinerView.A00;
                if (lithoView6 != null) {
                    coplayNonJoinerView.setVisibility(0);
                    C29931Lm c29931LmA0L2 = AbstractC93734aB.A0L(fbUserSession, 67894);
                    MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(coplayNonJoinerView.getContext(), 66204);
                    Integer num4 = c21231ADm.A06;
                    BOE boe = c21231ADm.A04;
                    List list = c21231ADm.A07;
                    boolean z6 = c21231ADm.A0B;
                    if (c21231ADm.A0C) {
                        boolean z7 = ((C8IE) c29931LmA0L2.get()).A0G;
                        C24750yX.A0G(migColorSchemeA0Z, 2);
                        C25191Brw c25191Brw = new C25191Brw();
                        c25191Brw.A00 = fbUserSession;
                        c25191Brw.A05 = migColorSchemeA0Z;
                        c25191Brw.A04 = coplayNonJoinerView;
                        c25191Brw.A06 = num4;
                        c25191Brw.A01 = boe;
                        c25191Brw.A02 = c194739Gn;
                        c25191Brw.A07 = list;
                        c25191Brw.A03 = c176248Ks3;
                        c25191Brw.A09 = z6;
                        c25191Brw.A08 = z7;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView6.A10(c25191Brw);
                    }
                }
            }
            CoplayPlayerView coplayPlayerView2 = this.A04;
            if (coplayPlayerView2 != null) {
                coplayPlayerView2.A03();
            }
        }
        A00(fbUserSession, c194739Gn, c21231ADm.A0A, false, AnonymousClass001.A1P(i2, 2), c21231ADm.A0G, c21231ADm.A0H, A01(c21231ADm));
        if (getWidth() <= 0 || getHeight() <= 0 || (coplayE2eeDisclaimerLabelView = this.A01) == null) {
            return;
        }
        coplayE2eeDisclaimerLabelView.setVisibility(8);
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        CO6 co6;
        C24750yX.A0G(c4k0, 0);
        int iOrdinal = c4k0.ordinal();
        if (iOrdinal == 0) {
            co6 = CO6.A0I;
        } else if (iOrdinal == 1) {
            co6 = CO6.A0J;
        } else if (iOrdinal == 2) {
            co6 = CO6.A0L;
        } else if (iOrdinal != 3) {
            return;
        } else {
            co6 = CO6.A0K;
        }
        C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(this.A09)).A02(co6, this.A08);
        c27792D4lA02.A01 = EnumC26023CNx.A06;
        c27792D4lA02.A05 = new Throwable(String.valueOf(c4k0.mSuggestedTrimRatio));
        c27792D4lA02.A01();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(476929438);
        super.onAttachedToWindow();
        this.A0D.A0Z(this);
        C0DX.A0C(-1390667599, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1853309663);
        this.A0D.A0X();
        C176878Pi c176878Pi = (C176878Pi) C273418w.A0D(this.A0B);
        C206039py c206039py = this.A0E;
        C24750yX.A0G(c206039py, 0);
        c176878Pi.A01.remove(c206039py);
        super.onDetachedFromWindow();
        C0DX.A0C(-1207920972, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayContainerConstraintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoplayContainerConstraintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "CoplayContainerConstraintView");
        this.A08 = fbUserSessionA01;
        this.A09 = C273318u.A00(83310);
        this.A0C = C273518x.A00(65879);
        this.A0A = AbstractC29061Hl.A02(fbUserSessionA01, 67894);
        this.A0B = AbstractC29061Hl.A02(fbUserSessionA01, 68446);
        C206039py c206039py = new C206039py(this);
        this.A0E = c206039py;
        C176248Ks c176248Ks = (C176248Ks) AbstractC29061Hl.A06(fbUserSessionA01, 69155);
        this.A0D = c176248Ks;
        ((C2AG) C273418w.A0D(this.A0C)).CmS(this);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0157, this);
        this.A01 = (CoplayE2eeDisclaimerLabelView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05bc);
        this.A02 = (CoplayErrorView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05bd);
        this.A03 = (CoplayNonJoinerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05be);
        this.A04 = (CoplayPlayerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05bf);
        this.A00 = (Space) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0454);
        ((C176878Pi) C273418w.A0D(this.A0B)).A01.add(c206039py);
        LithoView lithoView = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0924);
        this.A06 = lithoView;
        if (lithoView != null) {
            long j = C25218BsV.A07;
            AbstractC22360AkL.A1P(c176248Ks, fbUserSessionA01);
            C25218BsV c25218BsV = new C25218BsV();
            c25218BsV.A02 = null;
            c25218BsV.A04 = true;
            c25218BsV.A03 = false;
            c25218BsV.A06 = false;
            c25218BsV.A05 = false;
            c25218BsV.A01 = c176248Ks;
            c25218BsV.A00 = fbUserSessionA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c25218BsV);
        }
        LithoView lithoView2 = this.A06;
        if (lithoView2 != null) {
            lithoView2.setVisibility(0);
        }
        this.A07 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0925);
        CoplayPlayerView coplayPlayerView = this.A04;
        if (coplayPlayerView != null) {
            coplayPlayerView.A03 = c176248Ks;
            QuicksilverMainProcessWebView quicksilverMainProcessWebView = coplayPlayerView.A05;
            if (quicksilverMainProcessWebView != null) {
                ((M16) quicksilverMainProcessWebView).A01 = c176248Ks;
            }
        }
    }

    public /* synthetic */ CoplayContainerConstraintView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
