package p000X;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.fbui.popover.PopoverViewFlipper;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.cameracore.view.CameraRingView;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.orca.R$color.C01872;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Preconditions;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class HU3 implements InterfaceC164477mF {
    @Override // p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        if (this instanceof C39028If0) {
            InterfaceC44415KwJ interfaceC44415KwJ = ((C39028If0) this).A00.A01;
            if (interfaceC44415KwJ != null) {
                interfaceC44415KwJ.Bnj();
                return;
            }
            return;
        }
        if (this instanceof AbstractC39044IfG) {
            AbstractC39044IfG abstractC39044IfG = (AbstractC39044IfG) this;
            C40980JaA c40980JaA = abstractC39044IfG.A01;
            Integer num = abstractC39044IfG.A00;
            C24750yX.A0G(num, 0);
            Iterator it = c40980JaA.A08.iterator();
            while (it.hasNext()) {
                ((InterfaceC44438Kwg) it.next()).Bp3(num);
            }
            return;
        }
        if (this instanceof C39029If1) {
            PopoverViewFlipper popoverViewFlipper = ((C39029If1) this).A00;
            ((JXW) popoverViewFlipper.A05.get()).A01(popoverViewFlipper);
            return;
        }
        if (this instanceof C39030If2) {
            C39030If2 c39030If2 = (C39030If2) this;
            C24750yX.A0G(c113475Ty, 0);
            if (c113475Ty.A01 != 0.0d) {
                c39030If2.A00.A00.setVisibility(0);
                return;
            }
            return;
        }
        if (this instanceof C39046IfI) {
            C39046IfI c39046IfI = (C39046IfI) this;
            C37909Hzz c37909Hzz = c39046IfI.A02;
            c39046IfI.A00 = c37909Hzz.A0I.getMeasuredHeight();
            View view = new View(c37909Hzz.A0F);
            c39046IfI.A01 = view;
            view.setBackground(c37909Hzz.A00);
            View view2 = c39046IfI.A01;
            if (view2 != null) {
                view2.setPadding(c37909Hzz.A0I.getPaddingLeft(), c37909Hzz.A0I.getPaddingTop(), c37909Hzz.A0I.getPaddingRight(), c37909Hzz.A0I.getPaddingBottom());
            }
            View view3 = c39046IfI.A01;
            if (view3 != null) {
                view3.setPivotX(c37909Hzz.A0I.getPivotX());
            }
            View view4 = c39046IfI.A01;
            if (view4 != null) {
                view4.setPivotY(c37909Hzz.A0I.getPivotY());
            }
            FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(c37909Hzz.A0I);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c37909Hzz.A0I.getMeasuredWidth(), c39046IfI.A00);
            layoutParams.gravity = layoutParamsA0J.gravity;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = ((ViewGroup.MarginLayoutParams) layoutParamsA0J).rightMargin;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((ViewGroup.MarginLayoutParams) layoutParamsA0J).topMargin;
            c37909Hzz.A0J.addView(c39046IfI.A01, 0, layoutParams);
            c37909Hzz.A0I.setBackground(null);
            return;
        }
        if (this instanceof C39049IfL) {
            C39049IfL c39049IfL = (C39049IfL) this;
            C24750yX.A0G(c113475Ty, 0);
            C37909Hzz c37909Hzz2 = c39049IfL.A04;
            View childAt = c37909Hzz2.A0I.getChildAt(0);
            C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.fbui.popover.PopoverListView");
            c39049IfL.A02 = (C37336Ho2) childAt;
            boolean z = (AbstractC165627oS.A0J(c37909Hzz2.A0I).gravity & 112) != 80;
            c39049IfL.A03 = z;
            if (c113475Ty.A01 == 0.0d) {
                c39049IfL.A03 = !z;
            }
            c39049IfL.A00 = -1.0f;
            ((JXW) C273418w.A0D(c37909Hzz2.A01)).A01(c39049IfL.A02);
            return;
        }
        if (this instanceof C39050IfM) {
            C39050IfM c39050IfM = (C39050IfM) this;
            PopoverViewFlipper popoverViewFlipper2 = c39050IfM.A06;
            ((JXW) popoverViewFlipper2.A05.get()).A01(popoverViewFlipper2);
            View view5 = c39050IfM.A05;
            if (view5 == null || c39050IfM.A04 == null) {
                return;
            }
            view5.setVisibility(0);
            c39050IfM.A04.setVisibility(0);
            DisplayMetrics displayMetricsA0X = AbstractC36437HSs.A0X(popoverViewFlipper2);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(displayMetricsA0X.widthPixels, Integer.MIN_VALUE);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(displayMetricsA0X.heightPixels, Integer.MIN_VALUE);
            c39050IfM.A05.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            c39050IfM.A04.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int iA0D = AbstractC36438HSt.A0D(popoverViewFlipper2);
            c39050IfM.A03 = c39050IfM.A05.getMeasuredWidth() + iA0D;
            c39050IfM.A01 = c39050IfM.A04.getMeasuredWidth() + iA0D;
            int iA0H = AbstractC36438HSt.A0H(popoverViewFlipper2);
            c39050IfM.A02 = AbstractC36435HSq.A0O(c39050IfM.A05, iA0H);
            c39050IfM.A00 = AbstractC36435HSq.A0O(c39050IfM.A04, iA0H);
        }
    }

    @Override // p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        View childAt;
        G7Z g7z;
        C39183Ii8 c39183Ii8;
        View viewA01;
        if (this instanceof C39028If0) {
            C36748Hcc.A02(((C39028If0) this).A00);
            return;
        }
        if (this instanceof AbstractC39044IfG) {
            AbstractC39044IfG abstractC39044IfG = (AbstractC39044IfG) this;
            IYI iyi = (IYI) abstractC39044IfG;
            int i = iyi.f2254$t;
            C40980JaA c40980JaA = (C40980JaA) iyi.A00;
            switch (i) {
                case 0:
                    C113475Ty c113475Ty2 = c40980JaA.A01;
                    if (c113475Ty2 != null) {
                        c113475Ty2.A01();
                    }
                    c40980JaA.A01 = null;
                    break;
                case 1:
                    C113475Ty c113475Ty3 = c40980JaA.A02;
                    if (c113475Ty3 != null) {
                        c113475Ty3.A01();
                    }
                    c40980JaA.A02 = null;
                    break;
                case 2:
                    C113475Ty c113475Ty4 = c40980JaA.A03;
                    if (c113475Ty4 != null) {
                        c113475Ty4.A01();
                    }
                    c40980JaA.A03 = null;
                    break;
                case 3:
                    C113475Ty c113475Ty5 = c40980JaA.A04;
                    if (c113475Ty5 != null) {
                        c113475Ty5.A01();
                    }
                    c40980JaA.A04 = null;
                    break;
                default:
                    C113475Ty c113475Ty6 = c40980JaA.A05;
                    if (c113475Ty6 != null) {
                        c113475Ty6.A01();
                    }
                    c40980JaA.A05 = null;
                    break;
            }
            C40980JaA c40980JaA2 = abstractC39044IfG.A01;
            Integer num = abstractC39044IfG.A00;
            C24750yX.A0G(num, 0);
            Iterator it = c40980JaA2.A08.iterator();
            while (it.hasNext()) {
                ((InterfaceC44438Kwg) it.next()).Bp7(num);
            }
            return;
        }
        if (this instanceof C39045IfH) {
            C39045IfH c39045IfH = (C39045IfH) this;
            switch (c39045IfH.f2262$t) {
                case 0:
                    C42019Jtv c42019Jtv = (C42019Jtv) c39045IfH.A00;
                    if (c42019Jtv.A0Q && (viewA01 = AbstractC49542Gf.A01(c42019Jtv.A0I)) != null) {
                        AbstractC49542Gf.A03(viewA01);
                        break;
                    }
                    break;
                case 1:
                    C24750yX.A0G(c113475Ty, 0);
                    C27768D3d c27768D3d = (C27768D3d) c39045IfH.A00;
                    c27768D3d.A01.A00.A03(C27768D3d.A00(c27768D3d));
                    break;
                case 3:
                    PartialNuxCameraFragment.A03((PartialNuxCameraFragment) c39045IfH.A00, C01872._name_removed__res_0x7f180225);
                    break;
                case 4:
                    ((C42348K4b) c39045IfH.A00).A0k = false;
                    break;
            }
            return;
        }
        if (this instanceof C39029If1) {
            PopoverViewFlipper popoverViewFlipper = ((C39029If1) this).A00;
            ((JXW) popoverViewFlipper.A05.get()).A00(popoverViewFlipper);
            return;
        }
        if (this instanceof C39048IfK) {
            C39048IfK c39048IfK = (C39048IfK) this;
            C24750yX.A0G(c113475Ty, 0);
            (c39048IfK.A00 ? c39048IfK.A01 : c39048IfK.A02).CVW(c113475Ty);
            return;
        }
        if (this instanceof C39043IfF) {
            C39043IfF c39043IfF = (C39043IfF) this;
            if (AbstractC36438HSt.A01(c113475Ty) != 0.0d) {
                return;
            } else {
                c39183Ii8 = c39043IfF.A00;
            }
        } else if (this instanceof C39042IfE) {
            C39042IfE c39042IfE = (C39042IfE) this;
            if (AbstractC36438HSt.A01(c113475Ty) != 0.0d) {
                return;
            } else {
                c39183Ii8 = c39042IfE.A00;
            }
        } else {
            if (this instanceof C39041IfD) {
                C37246Hlg c37246Hlg = ((C39041IfD) this).A00;
                c37246Hlg.A0E = false;
                if (c113475Ty.A09.A00 != 0.0d || (g7z = c37246Hlg.A07) == null) {
                    return;
                }
                g7z.A00();
                return;
            }
            if (this instanceof C39039IfB) {
                C39039IfB c39039IfB = (C39039IfB) this;
                C24750yX.A0G(c113475Ty, 0);
                if (c113475Ty.A09.A00 == 0.0d) {
                    c39039IfB.A00.A01 = 0;
                    return;
                }
                return;
            }
            if (this instanceof C39034If6) {
                RunnableC43126KYw runnableC43126KYw = ((C39034If6) this).A00;
                double d = runnableC43126KYw.A02.A01;
                C40803JTe c40803JTe = runnableC43126KYw.A04;
                if (d != 0.0d) {
                    c40803JTe.A00.postDelayed(runnableC43126KYw.A03, 100L);
                    return;
                } else {
                    c40803JTe.A03.A03();
                    c40803JTe.A04 = false;
                    return;
                }
            }
            if (this instanceof C39047IfJ) {
                C39047IfJ c39047IfJ = (C39047IfJ) this;
                C41630Jkl c41630Jkl = c39047IfJ.A03;
                C38288IEy c38288IEy = c41630Jkl.A04;
                MessengerIgluFilter messengerIgluFilterA00 = c38288IEy.A01.A00();
                C24750yX.A0G(messengerIgluFilterA00, 0);
                c38288IEy.A02 = messengerIgluFilterA00;
                MessengerIgluFilter messengerIgluFilter = c38288IEy.A01;
                C24750yX.A0G(messengerIgluFilter, 0);
                c38288IEy.A03 = messengerIgluFilter;
                c38288IEy.A00 = 0.0f;
                C41630Jkl.A01(c41630Jkl);
                if (c39047IfJ.A01) {
                    C40782JSb c40782JSb = c41630Jkl.A03;
                    String str = c41630Jkl.A04.A01.displayName;
                    C24750yX.A0G(str, 0);
                    c40782JSb.A03.setText(str);
                    C0ID.A00(c40782JSb.A02);
                }
                c41630Jkl.A00 = 0.0f;
                c39047IfJ.A02 = true;
                c39047IfJ.A01 = false;
                return;
            }
            if (this instanceof C39030If2) {
                C24750yX.A0G(c113475Ty, 0);
                double d2 = c113475Ty.A01;
                C7YX c7yx = ((C39030If2) this).A00;
                if (d2 == 0.0d) {
                    c7yx.A00.setVisibility(8);
                    return;
                }
                View view = c7yx.A00;
                AbstractC36437HSs.A0Y(view).height = -2;
                view.requestLayout();
                return;
            }
            if (this instanceof C39046IfI) {
                C39046IfI c39046IfI = (C39046IfI) this;
                C37909Hzz c37909Hzz = c39046IfI.A02;
                c37909Hzz.A0I.setBackground(c37909Hzz.A00);
                c37909Hzz.A0J.removeView(c39046IfI.A01);
                return;
            }
            if (!(this instanceof C39049IfL)) {
                if (this instanceof C39050IfM) {
                    C39050IfM c39050IfM = (C39050IfM) this;
                    PopoverViewFlipper popoverViewFlipper2 = c39050IfM.A06;
                    ((JXW) popoverViewFlipper2.A05.get()).A00(popoverViewFlipper2);
                    View view2 = c39050IfM.A05;
                    if (view2 == null || c39050IfM.A04 == null) {
                        return;
                    }
                    view2.setVisibility(8);
                    c39050IfM.A04.setVisibility(0);
                    c39050IfM.A05 = null;
                    c39050IfM.A04 = null;
                    return;
                }
                return;
            }
            C39049IfL c39049IfL = (C39049IfL) this;
            ((JXW) C273418w.A0D(c39049IfL.A04.A01)).A00(c39049IfL.A02);
            C37336Ho2 c37336Ho2 = c39049IfL.A02;
            int firstVisiblePosition = c37336Ho2 != null ? c37336Ho2.getFirstVisiblePosition() : 0;
            C37336Ho2 c37336Ho22 = c39049IfL.A02;
            int lastVisiblePosition = c37336Ho22 != null ? c37336Ho22.getLastVisiblePosition() : 0;
            if ((lastVisiblePosition - firstVisiblePosition) + 1 == 0 || firstVisiblePosition > lastVisiblePosition) {
                return;
            }
            int i2 = firstVisiblePosition;
            while (true) {
                C37336Ho2 c37336Ho23 = c39049IfL.A02;
                if (c37336Ho23 != null && (childAt = c37336Ho23.getChildAt(i2 - firstVisiblePosition)) != null) {
                    childAt.setAlpha(1.0f);
                }
                if (i2 == lastVisiblePosition) {
                    return;
                } else {
                    i2++;
                }
            }
        }
        C39183Ii8.A00(c39183Ii8);
    }

    @Override // p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:711:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.view.View] */
    @Override // p000X.InterfaceC164477mF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CVa(C113475Ty c113475Ty) {
        C39050IfM c39050IfM;
        View view;
        View view2;
        float f;
        Integer num;
        float f2;
        float f3;
        View view3;
        float f4;
        View childAt;
        View childAt2;
        View childAt3;
        View childAt4;
        PopoverViewFlipper popoverViewFlipper;
        float fA00;
        ViewGroup.LayoutParams layoutParams;
        float f5;
        ?? r6;
        boolean z;
        C38288IEy c38288IEy;
        MessengerIgluFilter messengerIgluFilterA00;
        C40911JXo c40911JXo;
        int i;
        float f6;
        float f7;
        int i2;
        int iA0A;
        float fA01;
        View view4;
        if (this instanceof C39028If0) {
            C36748Hcc c36748Hcc = ((C39028If0) this).A00;
            if (c113475Ty == c36748Hcc.A03) {
                c36748Hcc.A00.setX((float) c113475Ty.A09.A00);
            } else if (c113475Ty != c36748Hcc.A04) {
                return;
            } else {
                c36748Hcc.A00.setY((float) c113475Ty.A09.A00);
            }
            Iterator it = c36748Hcc.A06.iterator();
            while (it.hasNext()) {
                C41603JkJ.A00((C41603JkJ) it.next(), c36748Hcc);
            }
            return;
        }
        if (this instanceof AbstractC39044IfG) {
            fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
            IYI iyi = (IYI) ((AbstractC39044IfG) this);
            int i3 = iyi.f2254$t;
            view4 = ((C40980JaA) iyi.A00).A00;
            switch (i3) {
                case 0:
                    view4.setAlpha(fA01);
                    break;
                case 1:
                    view4.setScaleX(fA01);
                    break;
                case 2:
                    break;
                case 3:
                    view4.setTranslationX(fA01);
                    break;
                default:
                    view4.setTranslationY(fA01);
                    break;
            }
            return;
        }
        if (!(this instanceof HWL)) {
            if (this instanceof C39029If1) {
                C5Tz c5Tz = c113475Ty.A09;
                float f8 = (float) c5Tz.A00;
                PopoverViewFlipper popoverViewFlipper2 = ((C39029If1) this).A00;
                popoverViewFlipper2.setAlpha((float) Math.min(Math.max(f8, 0.0d), 1.0d));
                popoverViewFlipper2.setScaleX(f8);
                popoverViewFlipper2.setScaleY(f8);
                if (Math.abs(c5Tz.A00 - 0.0d) > c113475Ty.A00 || c113475Ty.A01 != 0.0d) {
                    return;
                }
            } else {
                if (this instanceof C39045IfH) {
                    C39045IfH c39045IfH = (C39045IfH) this;
                    switch (c39045IfH.f2262$t) {
                        case 1:
                            C27768D3d c27768D3d = (C27768D3d) c39045IfH.A00;
                            c27768D3d.A01.A00.A03(C27768D3d.A00(c27768D3d));
                            break;
                        case 2:
                            ((View) c39045IfH.A00).invalidate();
                            break;
                        case 3:
                            PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) c39045IfH.A00;
                            float f9 = (float) c113475Ty.A09.A00;
                            float f10 = ((1.0f - 0.8f) * f9) + 0.8f;
                            partialNuxCameraFragment.A02.setScaleX(f10);
                            partialNuxCameraFragment.A02.setScaleY(f10);
                            partialNuxCameraFragment.A04.setAlpha(((0.8f - 1.0f) * f9) + 1.0f);
                            break;
                        case 4:
                            C42348K4b c42348K4b = (C42348K4b) c39045IfH.A00;
                            View view5 = c42348K4b.A0A;
                            if (view5 != null) {
                                C5Tz c5Tz2 = c113475Ty.A09;
                                view5.setScaleX((float) c5Tz2.A00);
                                c42348K4b.A0A.setScaleY((float) c5Tz2.A00);
                                break;
                            }
                            break;
                        case 5:
                            Layer layer = ((ViewOnTouchListenerC42247K0e) c39045IfH.A00).A00;
                            if (layer != null) {
                                layer.A09((float) c113475Ty.A09.A00);
                                break;
                            }
                            break;
                    }
                    return;
                }
                if (this instanceof C39031If3) {
                    float f11 = (float) c113475Ty.A09.A00;
                    C41977Jt8 c41977Jt8 = ((C39031If3) this).A00;
                    Iterator it2 = c41977Jt8.A0A.iterator();
                    while (it2.hasNext()) {
                        AbstractC41979JtA abstractC41979JtAA0u = AbstractC36435HSq.A0u(it2);
                        if ((abstractC41979JtAA0u instanceof IZS) || (abstractC41979JtAA0u instanceof IZK) || (abstractC41979JtAA0u instanceof IZN)) {
                            View viewA04 = abstractC41979JtAA0u.A04();
                            if (viewA04 != null) {
                                C41977Jt8.A00(viewA04, c41977Jt8, f11);
                            }
                        }
                    }
                    return;
                }
                if (!(this instanceof C39033If5)) {
                    if (this instanceof C39037If9) {
                        C38806IaL c38806IaL = ((C39037If9) this).A00;
                        c38806IaL.A0I();
                        AbstractC36439HSu.A1S(c38806IaL);
                        c38806IaL.A0H();
                        return;
                    }
                    if (this instanceof C39048IfK) {
                        C39048IfK c39048IfK = (C39048IfK) this;
                        C24750yX.A0G(c113475Ty, 0);
                        (c39048IfK.A00 ? c39048IfK.A01 : c39048IfK.A02).CVa(c113475Ty);
                        return;
                    }
                    if (this instanceof C39043IfF) {
                        C39043IfF c39043IfF = (C39043IfF) this;
                        float fA012 = (float) AbstractC36438HSt.A01(c113475Ty);
                        if (fA012 != 0.0f) {
                            C39183Ii8 c39183Ii8 = c39043IfF.A00;
                            if (c39183Ii8.A02 == 0 || (i = c39183Ii8.A03) == 0) {
                                return;
                            }
                            float width = (c39183Ii8.getWidth() - ((i * c39183Ii8.getHeight()) / c39183Ii8.A02)) / 2.0f;
                            float height = ((c39183Ii8.getHeight() - ((c39183Ii8.A02 * c39183Ii8.getWidth()) / c39183Ii8.A03)) / 2.0f) + c39183Ii8.A04;
                            int i4 = c39183Ii8.A03;
                            int i5 = c39183Ii8.A02;
                            float f12 = i5 / i4;
                            if (c39183Ii8.getWidth() == 0 || f12 <= AbstractC36436HSr.A03(c39183Ii8, AbstractC36435HSq.A05(c39183Ii8))) {
                                int iA0A2 = AbstractC36435HSq.A0A(c39183Ii8.getWidth() - i4, fA012) + i4;
                                int i6 = (i5 * iA0A2) / i4;
                                float f13 = c39183Ii8.A00;
                                f6 = ((0.0f - f13) * fA012) + f13;
                                float f14 = c39183Ii8.A01;
                                f7 = ((height - f14) * fA012) + f14;
                                i2 = iA0A2;
                                iA0A = i6;
                            } else {
                                iA0A = AbstractC36435HSq.A0A(c39183Ii8.getHeight() - i5, fA012) + i5;
                                i2 = (i4 * iA0A) / i5;
                                float f15 = c39183Ii8.A00;
                                f6 = ((width - f15) * fA012) + f15;
                                float f16 = c39183Ii8.A01;
                                f7 = ((c39183Ii8.A04 - f16) * fA012) + f16;
                            }
                            RichVideoPlayer richVideoPlayer = c39183Ii8.A0A;
                            AbstractC36478HUu.A00(richVideoPlayer, i2, iA0A);
                            richVideoPlayer.setX(f6);
                            richVideoPlayer.setY(f7 - c39183Ii8.A04);
                            c39183Ii8.A05.mutate().setAlpha((int) (255.0f * AbstractC18590mV.A00(fA012, 0.0f, 1.0f)));
                            return;
                        }
                        return;
                    }
                    if (this instanceof C39042IfE) {
                        C39042IfE c39042IfE = (C39042IfE) this;
                        float fA013 = (float) AbstractC36438HSt.A01(c113475Ty);
                        if (fA013 != 0.0f) {
                            C39183Ii8 c39183Ii82 = c39042IfE.A00;
                            float fA002 = AbstractC1732086v.A00(AbstractC93734aB.A0B(c39183Ii82));
                            c39183Ii82.setY(fA002 - (fA002 * fA013));
                            return;
                        }
                        return;
                    }
                    if (this instanceof C39041IfD) {
                        double d = 1.0d - c113475Ty.A09.A00;
                        C37246Hlg c37246Hlg = ((C39041IfD) this).A00;
                        c37246Hlg.A04.offsetTopAndBottom(AbstractC36435HSq.A0N(c37246Hlg.A06, (int) (d * c37246Hlg.getBottom())));
                        return;
                    }
                    if (this instanceof C39040IfC) {
                        float f17 = 1.0f - (((float) c113475Ty.A09.A00) * 0.15f);
                        ContentSearchResultItemView contentSearchResultItemView = ((C39040IfC) this).A00;
                        contentSearchResultItemView.setScaleX(f17);
                        contentSearchResultItemView.setScaleY(f17);
                        return;
                    }
                    if (this instanceof C39039IfB) {
                        C24750yX.A0G(c113475Ty, 0);
                        C41898JrJ c41898JrJ = ((C39039IfB) this).A00;
                        c41898JrJ.A00 = (float) c113475Ty.A09.A00;
                        c41898JrJ.A0A.CVY();
                        return;
                    }
                    if (this instanceof C39038IfA) {
                        ((C39038IfA) this).A00.A0H();
                        return;
                    }
                    if (this instanceof C39036If8) {
                        AbstractC38804IaJ abstractC38804IaJ = ((C39036If8) this).A00;
                        if (!abstractC38804IaJ.A0P() && c113475Ty.A0C()) {
                            abstractC38804IaJ.A0N();
                            InterfaceC44451Kwt interfaceC44451Kwt = abstractC38804IaJ.A01;
                            if (interfaceC44451Kwt != null) {
                                interfaceC44451Kwt.CAB(false);
                            }
                        }
                        abstractC38804IaJ.A0I();
                        AbstractC36439HSu.A1S(abstractC38804IaJ);
                        abstractC38804IaJ.A0H();
                        return;
                    }
                    if (this instanceof C39035If7) {
                        C38805IaK c38805IaK = ((C39035If7) this).A00;
                        if (!c38805IaK.A0H && c113475Ty.A0C()) {
                            C38805IaK.A03(c38805IaK);
                            JNZ jnz = c38805IaK.A0D;
                            if (jnz != null && (c40911JXo = jnz.A00.A0Q) != null) {
                                C42041JuR c42041JuR = c40911JXo.A01;
                                if (c42041JuR.A0s == EnumC39851Ivw.A0M) {
                                    C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
                                }
                            }
                        }
                        c38805IaK.A0I();
                        AbstractC36439HSu.A1S(c38805IaK);
                        c38805IaK.A0H();
                        return;
                    }
                    if (this instanceof C39034If6) {
                        C24750yX.A0G(c113475Ty, 0);
                        ((CameraRingView) ((C39034If6) this).A00.A04.A03.A01()).setProgress((float) c113475Ty.A09.A00);
                        return;
                    }
                    if (this instanceof C39032If4) {
                        float fA014 = (float) AbstractC36438HSt.A01(c113475Ty);
                        BetterRecyclerView betterRecyclerView = ((C39032If4) this).A00.A0L;
                        int childCount = betterRecyclerView.getChildCount();
                        for (int i7 = 0; i7 < childCount; i7++) {
                            betterRecyclerView.getChildAt(i7).setRotation(fA014);
                        }
                        return;
                    }
                    if (this instanceof C39047IfJ) {
                        C39047IfJ c39047IfJ = (C39047IfJ) this;
                        C24750yX.A0G(c113475Ty, 0);
                        float f18 = (float) c113475Ty.A01;
                        C41630Jkl c41630Jkl = c39047IfJ.A03;
                        if (f18 == c41630Jkl.A01) {
                            if (c39047IfJ.A02) {
                                float f19 = c41630Jkl.A00;
                                if (f19 >= 0.0f && f18 > 0.0f) {
                                    c38288IEy = c41630Jkl.A04;
                                    messengerIgluFilterA00 = c38288IEy.A01.A00();
                                } else if (f19 > 0.0f || f18 >= 0.0f) {
                                    z = false;
                                    c39047IfJ.A01 = z;
                                    c39047IfJ.A00 = 0.0f;
                                    c39047IfJ.A02 = false;
                                } else {
                                    c38288IEy = c41630Jkl.A04;
                                    messengerIgluFilterA00 = MessengerIgluFilter.values()[((c38288IEy.A01.ordinal() + MessengerIgluFilter.values().length) - 1) % MessengerIgluFilter.values().length];
                                }
                                C24750yX.A0G(messengerIgluFilterA00, 0);
                                c38288IEy.A01 = messengerIgluFilterA00;
                                z = true;
                                c39047IfJ.A01 = z;
                                c39047IfJ.A00 = 0.0f;
                                c39047IfJ.A02 = false;
                            }
                            float f20 = (float) c113475Ty.A09.A00;
                            float f21 = c41630Jkl.A00 + (f20 - c39047IfJ.A00);
                            c41630Jkl.A00 = f21;
                            if (f21 < 0.0f) {
                                f21 += 1.0f;
                            }
                            c41630Jkl.A04.A00 = f21;
                            C41630Jkl.A01(c41630Jkl);
                            c39047IfJ.A00 = f20;
                            return;
                        }
                        return;
                    }
                    if (this instanceof C39030If2) {
                        C39030If2 c39030If2 = (C39030If2) this;
                        C24750yX.A0G(c113475Ty, 0);
                        int iRound = Math.round((float) c113475Ty.A09.A00);
                        int iRound2 = Math.round((float) c113475Ty.A01);
                        if (iRound == 0) {
                            if (iRound2 == 0) {
                                C7YX c7yx = c39030If2.A00;
                                if (c7yx.A00.getVisibility() == 0) {
                                    c7yx.A00.setVisibility(8);
                                    return;
                                }
                            }
                        } else if (iRound > 0) {
                            C7YX c7yx2 = c39030If2.A00;
                            if (c7yx2.A00.getVisibility() != 0) {
                                c7yx2.A00.setVisibility(0);
                            }
                        }
                        View view6 = c39030If2.A00.A00;
                        AbstractC36437HSs.A0Y(view6).height = iRound;
                        view6.requestLayout();
                        return;
                    }
                    if (this instanceof C39046IfI) {
                        C39046IfI c39046IfI = (C39046IfI) this;
                        float fA015 = (float) AbstractC36438HSt.A01(c113475Ty);
                        if (fA015 > 0.0f || c113475Ty.A01 != 0.0d) {
                            double d2 = fA015;
                            if (d2 < 0.5d) {
                                float fA003 = (float) JFK.A00(d2, 0.0d, 0.5d, 0.0d, 1.0d);
                                View view7 = c39046IfI.A01;
                                if (view7 != null) {
                                    view7.setAlpha((float) Math.min(Math.max(fA003, 0.0d), 1.0d));
                                }
                                View view8 = c39046IfI.A01;
                                if (view8 != null) {
                                    view8.setScaleX((float) JFK.A00(fA003, 0.0d, 1.0d, 0.6d, 1.0d));
                                }
                                View view9 = c39046IfI.A01;
                                if (view9 != null && (layoutParams = view9.getLayoutParams()) != null) {
                                    f5 = c39046IfI.A00;
                                    fA00 = (float) JFK.A00(fA003, 0.0d, 1.0d, 0.2d, 0.65d);
                                    layoutParams.height = AbstractC36435HSq.A0A(f5, fA00);
                                }
                                r6 = c39046IfI.A01;
                                popoverViewFlipper = r6;
                                if (r6 == 0) {
                                    return;
                                }
                            } else {
                                View view10 = c39046IfI.A01;
                                if (view10 != null) {
                                    view10.setAlpha(1.0f);
                                }
                                View view11 = c39046IfI.A01;
                                if (view11 != null) {
                                    view11.setScaleX(1.0f);
                                }
                                fA00 = (float) JFK.A00(d2, 0.5d, 1.0d, 0.65d, 1.0d);
                                View view12 = c39046IfI.A01;
                                if (view12 != null && (layoutParams = view12.getLayoutParams()) != null) {
                                    f5 = c39046IfI.A00;
                                    layoutParams.height = AbstractC36435HSq.A0A(f5, fA00);
                                }
                                r6 = c39046IfI.A01;
                                popoverViewFlipper = r6;
                                if (r6 == 0) {
                                }
                            }
                        }
                    } else if (this instanceof C39049IfL) {
                        C39049IfL c39049IfL = (C39049IfL) this;
                        float fA016 = (float) AbstractC36438HSt.A01(c113475Ty);
                        C37336Ho2 c37336Ho2 = c39049IfL.A02;
                        int firstVisiblePosition = c37336Ho2 != null ? c37336Ho2.getFirstVisiblePosition() : 0;
                        C37336Ho2 c37336Ho22 = c39049IfL.A02;
                        int lastVisiblePosition = c37336Ho22 != null ? c37336Ho22.getLastVisiblePosition() : 0;
                        int i8 = (lastVisiblePosition - firstVisiblePosition) + 1;
                        if (i8 == 0) {
                            return;
                        }
                        double d3 = fA016;
                        if (d3 >= 0.5d) {
                            float f22 = c39049IfL.A00;
                            if (f22 < 0.0f) {
                                c39049IfL.A00 = fA016;
                                f22 = fA016;
                                c39049IfL.A01 = ((float) (c113475Ty.A01 - d3)) / i8;
                            }
                            float f23 = fA016 - f22;
                            int i9 = (int) (f23 / c39049IfL.A01);
                            float fA004 = (float) JFK.A00(f23, i9 * r5, (i9 + 1) * r5, 0.0d, 1.0d);
                            if (c39049IfL.A03) {
                                for (int i10 = firstVisiblePosition; i10 < i9; i10++) {
                                    C37336Ho2 c37336Ho23 = c39049IfL.A02;
                                    if (c37336Ho23 != null && (childAt = c37336Ho23.getChildAt(i10 - firstVisiblePosition)) != null) {
                                        childAt.setAlpha(1.0f);
                                    }
                                }
                            } else {
                                i9 = lastVisiblePosition - i9;
                                int i11 = i9 + 1;
                                if (i11 <= lastVisiblePosition) {
                                    while (true) {
                                        C37336Ho2 c37336Ho24 = c39049IfL.A02;
                                        if (c37336Ho24 != null && (childAt3 = c37336Ho24.getChildAt(lastVisiblePosition - firstVisiblePosition)) != null) {
                                            childAt3.setAlpha(1.0f);
                                        }
                                        if (lastVisiblePosition == i11) {
                                            break;
                                        } else {
                                            lastVisiblePosition--;
                                        }
                                    }
                                }
                            }
                            C37336Ho2 c37336Ho25 = c39049IfL.A02;
                            if (c37336Ho25 == null || (childAt2 = c37336Ho25.getChildAt(i9)) == null) {
                                return;
                            }
                            childAt2.setAlpha(fA004);
                            return;
                        }
                        if (firstVisiblePosition > lastVisiblePosition) {
                            return;
                        }
                        int i12 = firstVisiblePosition;
                        while (true) {
                            C37336Ho2 c37336Ho26 = c39049IfL.A02;
                            if (c37336Ho26 != null && (childAt4 = c37336Ho26.getChildAt(i12 - firstVisiblePosition)) != null) {
                                childAt4.setAlpha(0.0f);
                            }
                            if (i12 == lastVisiblePosition) {
                                return;
                            } else {
                                i12++;
                            }
                        }
                    } else {
                        if (!(this instanceof C39050IfM) || (view = (c39050IfM = (C39050IfM) this).A05) == null || c39050IfM.A04 == null) {
                            return;
                        }
                        PopoverViewFlipper popoverViewFlipper3 = c39050IfM.A06;
                        float f24 = (float) c113475Ty.A09.A00;
                        int i13 = c39050IfM.A02 + c39050IfM.A00;
                        int iIntValue = popoverViewFlipper3.A07.intValue();
                        if (iIntValue != 1) {
                            if (iIntValue == 2) {
                                view.setTranslationX((-f24) * c39050IfM.A03);
                                view2 = c39050IfM.A04;
                                f2 = 1.0f - f24;
                            } else if (iIntValue != 3) {
                                if (iIntValue != 4) {
                                    if (iIntValue == 5) {
                                        f3 = i13;
                                        view.setTranslationY(f3 * f24);
                                        view3 = c39050IfM.A04;
                                        f4 = f24 - 1.0f;
                                    }
                                    int i14 = c39050IfM.A01;
                                    popoverViewFlipper3.getLayoutParams().width = (int) (c39050IfM.A03 + ((i14 - r0) * f24));
                                    int i15 = c39050IfM.A00;
                                    int i16 = (int) (c39050IfM.A02 + ((i15 - r0) * f24));
                                    popoverViewFlipper3.getLayoutParams().height = i16;
                                    num = popoverViewFlipper3.A06;
                                    popoverViewFlipper = popoverViewFlipper3;
                                    if (num != C0RG.A00) {
                                        popoverViewFlipper = popoverViewFlipper3;
                                        if (num != C0RG.A0C) {
                                            Rect bounds = popoverViewFlipper3.A01.getBounds();
                                            int intrinsicHeight = popoverViewFlipper3.A01.getIntrinsicHeight();
                                            int iA0B = AbstractC36436HSr.A0B(popoverViewFlipper3, i16);
                                            popoverViewFlipper3.A01.setBounds(bounds.left, iA0B, bounds.right, intrinsicHeight + iA0B);
                                            popoverViewFlipper = popoverViewFlipper3;
                                        }
                                    }
                                } else {
                                    f3 = i13;
                                    view.setTranslationY((-f24) * f3);
                                    view3 = c39050IfM.A04;
                                    f4 = 1.0f - f24;
                                }
                                view3.setTranslationY(f4 * f3);
                                int i142 = c39050IfM.A01;
                                popoverViewFlipper3.getLayoutParams().width = (int) (c39050IfM.A03 + ((i142 - r0) * f24));
                                int i152 = c39050IfM.A00;
                                int i162 = (int) (c39050IfM.A02 + ((i152 - r0) * f24));
                                popoverViewFlipper3.getLayoutParams().height = i162;
                                num = popoverViewFlipper3.A06;
                                popoverViewFlipper = popoverViewFlipper3;
                                if (num != C0RG.A00) {
                                }
                            } else {
                                view.setTranslationX(c39050IfM.A03 * f24);
                                view2 = c39050IfM.A04;
                                f2 = f24 - 1.0f;
                            }
                            f = f2 * c39050IfM.A01;
                        } else {
                            view.setAlpha((float) Math.min(Math.max(f24, 0.0d), 1.0d));
                            view2 = c39050IfM.A04;
                            f = 1.0f - f24;
                        }
                        view2.setTranslationX(f);
                        int i1422 = c39050IfM.A01;
                        popoverViewFlipper3.getLayoutParams().width = (int) (c39050IfM.A03 + ((i1422 - r0) * f24));
                        int i1522 = c39050IfM.A00;
                        int i1622 = (int) (c39050IfM.A02 + ((i1522 - r0) * f24));
                        popoverViewFlipper3.getLayoutParams().height = i1622;
                        num = popoverViewFlipper3.A06;
                        popoverViewFlipper = popoverViewFlipper3;
                        if (num != C0RG.A00) {
                        }
                    }
                    popoverViewFlipper.requestLayout();
                    return;
                }
                float f25 = (float) c113475Ty.A09.A00;
                CircularArtPickerView circularArtPickerView = ((C39033If5) this).A00;
                int i17 = 0;
                while (true) {
                    BetterRecyclerView betterRecyclerView2 = circularArtPickerView.A0i;
                    if (i17 >= betterRecyclerView2.getChildCount()) {
                        circularArtPickerView.A0g.setRotation(f25);
                        return;
                    } else {
                        betterRecyclerView2.getChildAt(i17).setRotation(f25);
                        i17++;
                    }
                }
            }
            c113475Ty.A02();
            return;
        }
        fA01 = (float) c113475Ty.A09.A00;
        HWK hwk = ((HWL) this).A00;
        View view13 = hwk.A03;
        Preconditions.checkNotNull(view13);
        view13.setScaleX(fA01);
        view4 = hwk.A03;
        view4.setScaleY(fA01);
    }
}
