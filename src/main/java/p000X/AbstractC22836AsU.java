package p000X;

import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewManager;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.cdsavatareditor.richavatarretextureview.impl.AvatarRetextureSparkPreviewController;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.AsU */
/* loaded from: classes6.dex */
public abstract class AbstractC22836AsU extends AbstractC89014Dc implements C4E5 {
    public HTZ A00;
    public final long A01;
    public final boolean A02;

    public AbstractC22836AsU(C118825ig c118825ig, HTZ htz) {
        super(C0RG.A01);
        this.A01 = htz.A04;
        this.A00 = htz;
        this.A02 = !HYL.A0A(c118825ig);
        C49452Fw[] c49452FwArr = {new C49452Fw(new C22845Asd(c118825ig, this), htz), new C49452Fw(new C22846Ase(c118825ig, this), this.A00)};
        int i = 0;
        do {
            A0I(c49452FwArr[i]);
            i++;
        } while (i < 2);
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A01;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this;
    }

    public View A0O(Context context) {
        if (this instanceof CHa) {
            C24750yX.A0G(context, 0);
            C23218AzC c23218AzC = new C23218AzC(context, null);
            c23218AzC.addView(new C36590Ha1(context), new FrameLayout.LayoutParams(-1, -1));
            CHa.A05(context, c23218AzC);
            return c23218AzC;
        }
        if (this instanceof CHS) {
            return AbstractC22364AkP.A0D(context);
        }
        if (this instanceof CHZ) {
            C24750yX.A0G(context, 0);
            return new C36585HZv(context);
        }
        if (this instanceof CHX) {
            C24750yX.A0G(context, 0);
            return new ProgressBar(context);
        }
        if (this instanceof CHW) {
            C24750yX.A0G(context, 0);
            return new Aw1(context);
        }
        if (this instanceof CHY) {
            FrameLayout frameLayoutA0D = AbstractC22364AkP.A0D(context);
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
            frameLayoutA08.setLayoutParams(new FrameLayout.LayoutParams(-1, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS));
            frameLayoutA0D.addView(frameLayoutA08);
            return frameLayoutA0D;
        }
        if (this instanceof CHT) {
            C24750yX.A0G(context, 0);
            HTZ htz = ((CHT) this).A05;
            return new P45(context, htz.Ap7(36, 0.1f), htz.Ap7(35, 5.0f));
        }
        if (this instanceof CHV) {
            C24750yX.A0G(context, 0);
            return new View(context);
        }
        if (this instanceof CHR) {
            C24750yX.A0G(context, 0);
            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e06e0, (ViewGroup) null);
            C24750yX.A0C(viewInflate);
            return viewInflate;
        }
        if (this instanceof MEM) {
            return AbstractC22364AkP.A0D(context);
        }
        C24750yX.A0G(context, 0);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(context);
        CHQ chq = new CHQ(context);
        coordinatorLayout.addView(chq);
        chq.setLayoutParams(new C43461va(-2, -2));
        CHU.A05(context, coordinatorLayout);
        return coordinatorLayout;
    }

    public Object A0P(View view, C118825ig c118825ig, HTZ htz) {
        String str;
        if (!(this instanceof CHW)) {
            return null;
        }
        Aw1 aw1 = (Aw1) view;
        int iA04 = AbstractC93754aD.A04(aw1, htz, 0);
        String strA0G = htz.A0G();
        if (strA0G != null && (str = (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b025a)) != null) {
            Map map = AbstractC26625Cgq.A00;
            Object linkedList = map.get(strA0G);
            if (linkedList == null) {
                linkedList = new LinkedList();
                map.put(strA0G, linkedList);
            }
            Queue queue = (Queue) linkedList;
            C26095CRo c26095CRo = new C26095CRo();
            c26095CRo.A01 = str;
            c26095CRo.A00 = aw1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            queue.add(c26095CRo);
            while (queue.size() > iA04) {
                queue.poll();
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:336:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        EnumC56719STc enumC56719STc;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Bitmap bitmapA05;
        RectF rectF;
        RectF rectF2;
        if (this instanceof CHU) {
            ViewGroup viewGroup4 = (ViewGroup) view;
            boolean zA1a = AbstractC22361AkM.A1a(viewGroup4, c118825ig, htz);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            CZD czd = (CZD) obj;
            View childAt = viewGroup4.getChildAt(0);
            C24750yX.A0K(childAt, "null cannot be cast to non-null type com.instagram.common.bloks.ResizingBloksRenderTreeHostView");
            CHQ chq = (CHQ) childAt;
            View childAt2 = viewGroup4.getChildAt(zA1a ? 1 : 0);
            C24750yX.A0K(childAt2, "null cannot be cast to non-null type com.instagram.common.bloks.ResizingBloksRenderTreeHostView");
            CHQ chq2 = (CHQ) childAt2;
            C36667HbG c36667HbG = czd.A04;
            int iA01 = c36667HbG.A01.A01();
            chq.A0a(c36667HbG, c118825ig);
            chq2.A0a(czd.A03, c118825ig);
            BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(chq2);
            C24750yX.A0C(bottomSheetBehaviorA02);
            List list = czd.A05;
            Object objA06 = HYL.A06(htz, c118825ig);
            if (objA06 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C26708CiH c26708CiH = (C26708CiH) objA06;
            CHK chk = new CHK(c26708CiH, czd, chq, chq2, list, iA01);
            bottomSheetBehaviorA02.A0G(chk);
            int i = 3;
            int i2 = list.size() < 3 ? 0 : 1;
            bottomSheetBehaviorA02.A0O = AbstractC165627oS.A1W(list.size(), zA1a ? 1 : 0);
            bottomSheetBehaviorA02.A0I(false);
            float fA06 = AbstractC93754aD.A06(list, i2);
            int i3 = czd.A02;
            bottomSheetBehaviorA02.A09(fA06 / i3);
            int iA06 = i3 - AbstractC93754aD.A06(list, AbstractC22353AkE.A05(list, zA1a ? 1 : 0));
            if (iA06 < 0) {
                throw AnonymousClass001.A0L("offset must be greater than or equal to 0");
            }
            bottomSheetBehaviorA02.A05 = iA06;
            bottomSheetBehaviorA02.A0H(false);
            bottomSheetBehaviorA02.A0D(AbstractC93754aD.A06(list, 0), false);
            if (c26708CiH.A00 == -1) {
                int i4 = czd.A00;
                if (list.size() < 3) {
                    bottomSheetBehaviorA02.A0B(i4 == 0 ? 6 : 3);
                }
                if (list.size() == 3) {
                    if (i4 == 0) {
                        i = 4;
                    } else if (i4 == zA1a) {
                        i = 6;
                    }
                    bottomSheetBehaviorA02.A0B(i);
                }
                c26708CiH.A00 = bottomSheetBehaviorA02.A0G;
            }
            return chk;
        }
        if (this instanceof CHa) {
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view;
            AbstractC93764aE.A13(swipeRefreshLayout, c118825ig, htz);
            C2IB c2ib = (C2IB) obj;
            C28536DcQ c28536DcQ = (C28536DcQ) HYL.A06(htz, c118825ig);
            if (c28536DcQ == null) {
                throw AnonymousClass001.A0T("PTR container defines a controller but none was found");
            }
            c28536DcQ.A00 = swipeRefreshLayout;
            swipeRefreshLayout.A0C = new DH1(c118825ig, htz, c28536DcQ);
            swipeRefreshLayout.A08(c28536DcQ.A01);
            int childCount = swipeRefreshLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt3 = swipeRefreshLayout.getChildAt(i5);
                if (childAt3 instanceof AbstractC36581HZq) {
                    ((AbstractC36581HZq) childAt3).D40(c2ib);
                    return null;
                }
            }
            throw AnonymousClass001.A0P("SwipeRefreshLayout does not contain RenderTreeHostView child");
        }
        if (this instanceof CHS) {
            CHS chs = (CHS) this;
            C24750yX.A0I(view, c118825ig);
            C24750yX.A0G(htz, 2);
            Object objA062 = HYL.A06(htz, c118825ig);
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(chs.A00);
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43337Kde(chs, lifecycleScope, c118825ig, view, htz, objA062, null, 2), lifecycleScope, 2);
            return null;
        }
        if (this instanceof CHZ) {
            CHZ chz = (CHZ) this;
            AbstractC93754aD.A1K(view, htz);
            C27298CsD c27298CsD = (C27298CsD) AbstractC22353AkE.A0s(chz.A01, chz.A00);
            c27298CsD.A00 = view;
            CX8 cx8 = (CX8) c27298CsD.A04.getValue();
            boolean z = htz.getBoolean(44, false);
            boolean zIsShowing = cx8.A00.isShowing();
            if (z) {
                if (zIsShowing) {
                    C2IB c2ibA01 = ((D4X) cx8.A03.getValue()).A01(view, htz);
                    if (c2ibA01 != null) {
                        C23059AwH c23059AwH = cx8.A00;
                        View contentView = c23059AwH.getContentView();
                        C24750yX.A0K(contentView, "null cannot be cast to non-null type com.facebook.rendercore.RenderTreeHostView");
                        ((AbstractC36581HZq) contentView).D40(c2ibA01);
                        CZA cza = cx8.A01;
                        if (cza != null && (rectF2 = cza.A02) != null) {
                            c23059AwH.update((int) rectF2.left, (int) rectF2.top, -1, -1);
                        }
                    }
                } else {
                    CZA cza2 = cx8.A01;
                    if (cza2 != null && (rectF = cza2.A02) != null) {
                        cx8.A00.A01(view, (int) rectF.left, (int) rectF.top);
                    }
                }
            } else if (zIsShowing) {
                cx8.A00();
            }
            cx8.A04 = false;
            return null;
        }
        if (this instanceof CHX) {
            return null;
        }
        if (this instanceof CHW) {
            Aw1 aw1 = (Aw1) view;
            AbstractC93764aE.A13(aw1, c118825ig, htz);
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rendercore.RenderResult<kotlin.Any, com.instagram.common.bloks.BloksContext>");
            C36667HbG c36667HbG2 = (C36667HbG) obj;
            HTZ htzA08 = htz.A08();
            if (htzA08 == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0G(c36667HbG2, 0);
            aw1.A02 = c36667HbG2;
            aw1.A03 = c118825ig;
            aw1.A04 = htzA08;
            aw1.A08.A0a(c36667HbG2, c118825ig);
        } else {
            if (!(this instanceof CHY)) {
                if (this instanceof CHT) {
                    CHT cht = (CHT) this;
                    P45 p45 = (P45) view;
                    C24750yX.A0G(p45, 0);
                    C27832D8p c27832D8p = cht.A01;
                    int childCount2 = p45.getChildCount();
                    for (int i6 = 0; i6 < childCount2; i6++) {
                        View childAt4 = p45.getChildAt(i6);
                        C24750yX.A0C(childAt4);
                        C27832D8p.A01(childAt4, c27832D8p);
                    }
                    c27832D8p.A00 = p45;
                    p45.setOnHierarchyChangeListener(cht.A03);
                    D2Z d2z = cht.A02;
                    C24750yX.A0G(d2z, 0);
                    p45.A06.add(d2z);
                    return null;
                }
                if (this instanceof CHV) {
                    return null;
                }
                if (this instanceof CHR) {
                    C24750yX.A0G(view, 0);
                    D3E d3e = ((CHR) this).A00;
                    d3e.A00 = view;
                    D3E.A00(d3e);
                    ((C8HU) AbstractC29061Hl.A06(AbstractC165637oT.A0G(d3e.A02.A00), 66018)).A09(d3e.A01);
                    return null;
                }
                ViewGroup viewGroup5 = (ViewGroup) view;
                C18O.A1K(viewGroup5, 0, c118825ig);
                C24750yX.A0G(htz, 2);
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rendercore.RenderResult<kotlin.Any, com.instagram.common.bloks.BloksContext>");
                C36667HbG c36667HbGA03 = (C36667HbG) obj;
                C27381Ctx c27381Ctx = ((MEM) this).A00;
                if (c27381Ctx.A08 == null) {
                    c27381Ctx.A08 = viewGroup5;
                }
                float fAp7 = htz.Ap7(41, 0.0f);
                C24750yX.A0G(c36667HbGA03, 0);
                C36590Ha1 c36590Ha1 = c27381Ctx.A0E;
                if (c36590Ha1 == null) {
                    c36590Ha1 = new C36590Ha1(c27381Ctx.A02);
                    c27381Ctx.A0E = c36590Ha1;
                }
                if (fAp7 > 0.0f) {
                    FrameLayout frameLayout = c27381Ctx.A09;
                    if (frameLayout.isLaidOut()) {
                        C36653Hb2 c36653Hb2 = C36667HbG.A04;
                        C36667HbG c36667HbG3 = c27381Ctx.A0C;
                        Context context = c118825ig.A00;
                        C24750yX.A0C(context);
                        C49632Go c49632GoA01 = c36653Hb2.A01(context, c36667HbG3, c118825ig, AbstractC36654Hb3.A00(c27381Ctx.A0D), c36667HbGA03.A01.A00);
                        InterfaceC89304El interfaceC89304El = c36667HbGA03.A00;
                        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                        c36667HbGA03 = c36653Hb2.A03(c49632GoA01, interfaceC89304El, null, AbstractC49552Gg.A00(View.MeasureSpec.makeMeasureSpec(frameLayout.getWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(frameLayout.getHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING)));
                    }
                }
                c27381Ctx.A0C = c36667HbGA03;
                c36590Ha1.D40(c36667HbGA03.A01);
                if (fAp7 < 0.0f) {
                    EnumC56719STc enumC56719STc2 = c27381Ctx.A0B;
                    enumC56719STc = EnumC56719STc.A03;
                    if (enumC56719STc2 != enumC56719STc) {
                        if (enumC56719STc2 == EnumC56719STc.A05) {
                            C36590Ha1 c36590Ha12 = c27381Ctx.A0E;
                            if (c36590Ha12 != null) {
                                if (c36590Ha12.getParent() == null && (viewGroup2 = c27381Ctx.A08) != null) {
                                    viewGroup2.addView(c36590Ha12);
                                }
                                c36590Ha12.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC27933DFg(c27381Ctx, c36590Ha12, 0));
                            }
                        } else {
                            Activity activity = c27381Ctx.A01;
                            D9T.A02(activity, c27381Ctx.A0G);
                            D9T.A01(activity, c27381Ctx.A0F);
                            ViewGroupOverlay overlay = c27381Ctx.A07.getOverlay();
                            ImageView imageView = c27381Ctx.A0A;
                            overlay.remove(imageView);
                            imageView.setImageBitmap(null);
                            c27381Ctx.A03 = null;
                            c27381Ctx.A0C = null;
                            if (c27381Ctx.A0H) {
                                ((ViewManager) AbstractC22360AkL.A0o(c27381Ctx.A02)).removeView(c27381Ctx.A09);
                                c27381Ctx.A0H = false;
                            }
                            C36590Ha1 c36590Ha13 = c27381Ctx.A0E;
                            if (c36590Ha13 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ViewGroup.LayoutParams layoutParams = c36590Ha13.getLayoutParams();
                            ViewParent parent = c36590Ha13.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                viewGroup.removeView(c36590Ha13);
                            }
                            ViewGroup viewGroup6 = c27381Ctx.A08;
                            if (viewGroup6 != null) {
                                viewGroup6.addView(c36590Ha13, layoutParams);
                            }
                        }
                        c27381Ctx.A0B = enumC56719STc;
                    }
                } else if (fAp7 > 1.0f) {
                    EnumC56719STc enumC56719STc3 = c27381Ctx.A0B;
                    enumC56719STc = EnumC56719STc.A02;
                    if (enumC56719STc3 != enumC56719STc) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams2.gravity = 17;
                        C27381Ctx.A00(c27381Ctx);
                        ViewGroupOverlay overlay2 = c27381Ctx.A07.getOverlay();
                        ImageView imageView2 = c27381Ctx.A0A;
                        overlay2.remove(imageView2);
                        imageView2.setImageBitmap(null);
                        c27381Ctx.A03 = null;
                        C36590Ha1 c36590Ha14 = c27381Ctx.A0E;
                        if (c36590Ha14 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ViewParent parent2 = c36590Ha14.getParent();
                        if ((parent2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent2) != null) {
                            viewGroup3.removeView(c36590Ha14);
                        }
                        FrameLayout frameLayout2 = c27381Ctx.A09;
                        frameLayout2.addView(c36590Ha14, layoutParams2);
                        frameLayout2.setBackgroundColor(-16777216);
                        c27381Ctx.A0B = enumC56719STc;
                    }
                } else {
                    if (fAp7 != 0.0f) {
                        if (fAp7 != 1.0f) {
                            C36590Ha1 c36590Ha15 = c27381Ctx.A0E;
                            if (c36590Ha15 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            EnumC56719STc enumC56719STc4 = c27381Ctx.A0B;
                            enumC56719STc = EnumC56719STc.A04;
                            if (enumC56719STc4 != enumC56719STc && enumC56719STc4.A00(fAp7) == enumC56719STc) {
                                Activity activity2 = c27381Ctx.A01;
                                EnumC56719STc enumC56719STc5 = EnumC56719STc.A02;
                                boolean zA1W = C18O.A1W(enumC56719STc4, enumC56719STc5);
                                C24750yX.A0G(activity2, 0);
                                try {
                                    bitmapA05 = MEM.A05(activity2, c36590Ha15, zA1W);
                                } catch (OutOfMemoryError unused) {
                                    bitmapA05 = null;
                                }
                                c27381Ctx.A03 = bitmapA05;
                                EnumC56719STc enumC56719STc6 = c27381Ctx.A0B;
                                if (enumC56719STc6 == EnumC56719STc.A03) {
                                    c27381Ctx.A06 = c36590Ha15.getLayoutParams();
                                    ViewGroup viewGroup7 = c27381Ctx.A08;
                                    if (viewGroup7 != null) {
                                        viewGroup7.removeView(c36590Ha15);
                                    }
                                } else if (enumC56719STc6 == enumC56719STc5) {
                                    c27381Ctx.A09.removeView(c36590Ha15);
                                    activity2.setRequestedOrientation(c27381Ctx.A00);
                                }
                                ViewGroup viewGroup8 = c27381Ctx.A07;
                                viewGroup8.getOverlay().clear();
                                ImageView imageView3 = c27381Ctx.A0A;
                                imageView3.setImageBitmap(c27381Ctx.A03);
                                viewGroup8.getOverlay().add(imageView3);
                            }
                            if (c27381Ctx.A03 != null) {
                                RectF rectF3 = c27381Ctx.A05;
                                RectF rectF4 = c27381Ctx.A04;
                                RectF rectF5 = D9T.A00;
                                AbstractC22357AkI.A1T(rectF3, rectF4, 2);
                                float f = rectF3.left;
                                float f2 = f + ((rectF4.left - f) * fAp7);
                                float f3 = rectF3.top;
                                float f4 = f3 + ((rectF4.top - f3) * fAp7);
                                float f5 = rectF3.right;
                                float f6 = f5 + ((rectF4.right - f5) * fAp7);
                                float f7 = rectF3.bottom;
                                float f8 = f7 + ((rectF4.bottom - f7) * fAp7);
                                RectF rectF6 = D9T.A00;
                                rectF6.set(f2, f4, f6, f8);
                                C41651JlA.A02.A00(c27381Ctx.A0A, C09670Ly.A01(rectF6.left), C09670Ly.A01(rectF6.top), C09670Ly.A01(rectF6.right), C09670Ly.A01(rectF6.bottom));
                            }
                            Object objEvaluate = new ArgbEvaluator().evaluate(fAp7, 0, -16777216);
                            C24750yX.A0K(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                            int iA012 = AnonymousClass001.A01(objEvaluate);
                            C27381Ctx.A00(c27381Ctx);
                            c27381Ctx.A09.setBackgroundColor(iA012);
                        }
                    }
                    c27381Ctx.A0B = enumC56719STc;
                }
                boolean z2 = !htz.getBoolean(38, false);
                boolean z3 = !htz.getBoolean(36, false);
                if (c27381Ctx.A0B == EnumC56719STc.A03) {
                    return null;
                }
                Activity activity3 = c27381Ctx.A01;
                D9T.A02(activity3, z2);
                D9T.A01(activity3, z3);
                return null;
            }
            FrameLayout frameLayout3 = (FrameLayout) view;
            AbstractC93764aE.A13(frameLayout3, c118825ig, htz);
            MigColorScheme migColorSchemeA00 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig);
            C272118f.A01(68768);
            String strA0k = C18N.A1X(C1CO.A03(), 72342736917111871L) ? C18O.A0k(C1CO.A03(), 72905686870589924L) : htz.A0G();
            if (strA0k == null || strA0k.length() == 0) {
                C24881Bmw c24881Bmw = new C24881Bmw();
                c24881Bmw.A00 = migColorSchemeA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass001.A09().post(new RunnableC28841Dhe(frameLayout3, c24881Bmw, c118825ig, htz));
            } else {
                FbUserSession fbUserSessionA0K = C18P.A0K();
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSessionA0K, 81924);
                DTJ dtj = new DTJ(frameLayout3, fbUserSessionA0K, c118825ig, htz, migColorSchemeA00, strA0k, 0);
                long jA0B = C18N.A0B(AbstractC93734aB.A0o(fbUserSessionA0K, 0), 72624211893749325L);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, dtj);
                C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new DT5(mailboxFutureImplA06, mailboxFeature, strA0k, 5, jA0B));
            }
        }
        return C0Es.A00;
    }

    public void A0R(View view, C118825ig c118825ig, HTZ htz) {
        if (this instanceof CHa) {
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view;
            C24750yX.A0G(swipeRefreshLayout, 0);
            int childCount = swipeRefreshLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = swipeRefreshLayout.getChildAt(i);
                if (childAt instanceof AbstractC36581HZq) {
                    ((AbstractC36581HZq) childAt).D40(null);
                    swipeRefreshLayout.A08(false);
                    return;
                }
            }
            throw AnonymousClass001.A0P("SwipeRefreshLayout does not contain RenderTreeHostView child");
        }
        if (this instanceof CHS) {
            CHS chs = (CHS) this;
            ViewGroup viewGroup = (ViewGroup) view;
            AbstractC93764aE.A13(viewGroup, c118825ig, htz);
            AvatarRetextureSparkPreviewController avatarRetextureSparkPreviewController = (AvatarRetextureSparkPreviewController) HYL.A06(htz, c118825ig);
            if (avatarRetextureSparkPreviewController != null) {
                LifecycleOwner lifecycleOwner = chs.A00;
                C24750yX.A0G(lifecycleOwner, 0);
                Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                C54189Qxv c54189Qxv = avatarRetextureSparkPreviewController.A02;
                lifecycle.removeObserver(c54189Qxv);
                c54189Qxv.A00();
            }
            viewGroup.removeAllViews();
            return;
        }
        if (this instanceof CHZ) {
            CHZ chz = (CHZ) this;
            C27298CsD c27298CsD = (C27298CsD) AbstractC22353AkE.A0s(chz.A01, chz.A00);
            ((CX8) c27298CsD.A04.getValue()).A00();
            ((CX8) c27298CsD.A04.getValue()).A04 = false;
            return;
        }
        if (this instanceof CHW) {
            Aw1 aw1 = (Aw1) view;
            AbstractC93754aD.A1K(aw1, htz);
            String strA0G = htz.A0G();
            if (strA0G != null) {
                Collection collection = (Collection) AbstractC26625Cgq.A00.get(strA0G);
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((C26095CRo) it.next()).A00 == aw1) {
                                it.remove();
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                aw1.A02 = null;
                aw1.A01 = null;
                aw1.A03 = null;
                aw1.A04 = null;
                aw1.A08.A0a(null, null);
                return;
            }
            return;
        }
        if (this instanceof MEM) {
            C27381Ctx c27381Ctx = ((MEM) this).A00;
            FrameLayout frameLayout = c27381Ctx.A09;
            if (frameLayout.getWindowToken() != null) {
                ((ViewManager) AbstractC22360AkL.A0o(c27381Ctx.A02)).removeView(frameLayout);
                c27381Ctx.A0H = false;
            }
            C36590Ha1 c36590Ha1 = c27381Ctx.A0E;
            if (c36590Ha1 != null) {
                c36590Ha1.D40(null);
            }
            ViewGroup viewGroup2 = c27381Ctx.A08;
            if (viewGroup2 != null) {
                viewGroup2.removeView(c27381Ctx.A0E);
            }
            c27381Ctx.A0E = null;
            c27381Ctx.A0B = EnumC56719STc.A05;
            Activity activity = c27381Ctx.A01;
            D9T.A02(activity, c27381Ctx.A0G);
            D9T.A01(activity, c27381Ctx.A0F);
            return;
        }
        if (this instanceof CHU) {
            ViewGroup viewGroup3 = (ViewGroup) view;
            boolean zA1a = AbstractC22361AkM.A1a(viewGroup3, c118825ig, htz);
            View childAt2 = viewGroup3.getChildAt(0);
            C24750yX.A0K(childAt2, "null cannot be cast to non-null type com.instagram.common.bloks.ResizingBloksRenderTreeHostView");
            CHQ chq = (CHQ) childAt2;
            View childAt3 = viewGroup3.getChildAt(zA1a ? 1 : 0);
            C24750yX.A0K(childAt3, "null cannot be cast to non-null type com.instagram.common.bloks.ResizingBloksRenderTreeHostView");
            CHQ chq2 = (CHQ) childAt3;
            chq.A0a(null, null);
            chq2.A0a(null, null);
            chq.A01 = 0;
            chq.A00 = 0;
            CHQ.A00(chq);
            chq2.A01 = 0;
            chq2.A00 = 0;
            CHQ.A00(chq2);
            Object objA06 = HYL.A06(htz, c118825ig);
            if (objA06 == null) {
                throw AnonymousClass001.A0O();
            }
            ((C26708CiH) objA06).A00 = -1;
        }
    }

    public void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        if (this instanceof CHU) {
            ViewGroup viewGroup = (ViewGroup) view;
            C24750yX.A0G(viewGroup, 0);
            if (obj != null) {
                View childAt = viewGroup.getChildAt(1);
                C24750yX.A0K(childAt, "null cannot be cast to non-null type com.instagram.common.bloks.ResizingBloksRenderTreeHostView");
                BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(childAt);
                C24750yX.A0C(bottomSheetBehaviorA02);
                bottomSheetBehaviorA02.A0l.remove(obj);
                return;
            }
            return;
        }
        if (this instanceof CHa) {
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view;
            C24750yX.A0G(swipeRefreshLayout, 0);
            swipeRefreshLayout.A0C = null;
            return;
        }
        if (this instanceof CHS) {
            return;
        }
        if (this instanceof CHZ) {
            CHZ chz = (CHZ) this;
            ((C27298CsD) AbstractC22353AkE.A0s(chz.A01, chz.A00)).A00 = null;
            return;
        }
        if ((this instanceof CHX) || (this instanceof CHW)) {
            return;
        }
        if (this instanceof CHY) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            C24750yX.A0G(viewGroup2, 0);
            viewGroup2.removeAllViews();
            return;
        }
        if (!(this instanceof CHT)) {
            if ((this instanceof CHV) || !(this instanceof CHR)) {
                return;
            }
            D3E d3e = ((CHR) this).A00;
            d3e.A00 = null;
            ((C8HU) AbstractC29061Hl.A06(AbstractC165637oT.A0G(d3e.A02.A00), 66018)).A0A(d3e.A01);
            return;
        }
        CHT cht = (CHT) this;
        P45 p45 = (P45) view;
        C24750yX.A0G(p45, 0);
        cht.A01.A00 = null;
        p45.setOnHierarchyChangeListener(null);
        D2Z d2z = cht.A02;
        C24750yX.A0G(d2z, 0);
        p45.A06.remove(d2z);
    }

    public boolean A0T(HTZ htz, HTZ htz2, Object obj, Object obj2) {
        boolean zEquals;
        if (this instanceof CHU) {
            zEquals = C24750yX.areEqual(obj, obj2);
        } else {
            if (this instanceof CHa) {
                return AbstractC93744aC.A1X(obj, obj2);
            }
            if (!(this instanceof CHY)) {
                return this.A02;
            }
            AbstractC93754aD.A1K(htz, htz2);
            zEquals = htz.equals(htz2);
        }
        return !zEquals;
    }

    @Override // p000X.C4E5
    public /* synthetic */ boolean ADZ() {
        return false;
    }

    @Override // p000X.C4E5
    public /* synthetic */ Object B6a() {
        return getClass();
    }

    @Override // p000X.C4E5
    public /* synthetic */ AbstractC63052tF B6b() {
        return this instanceof CHW ? C1G9.A00 : C49382Fo.A00;
    }

    @Override // p000X.C4E5
    public /* synthetic */ C2K3 Byd(int i) {
        return C2K4.A00(this, i);
    }

    @Override // p000X.C4E5
    public /* synthetic */ int Chd() {
        return 3;
    }
}
