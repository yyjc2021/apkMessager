package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.CircularCanvasCropOverlayView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.ImageOverlayCropView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class B5Z extends C62082rd implements C0LR {
    public Bitmap A00;
    public Uri A01;
    public Uri A02;
    public View A03;
    public View A04;
    public CircularCanvasCropOverlayView A05;
    public ImageOverlayCropView A06;
    public AbstractC27651CzM A07;
    public C27097Coo A08;
    public CanvasOverlayCropOverlayView A09;
    public FbButton A0A;
    public FbButton A0B;
    public FbTextView A0C;
    public Integer A0D;
    public C03R A0E;
    public boolean A0F;
    public InterfaceC875145m A0G;
    public C03R A0H;
    public C03R A0I;
    public final C273418w A0L;
    public static final String __redex_internal_original_name = "AvatarCanvasOverlayCropViewFragment";
    public static final CallerContext A0Q = CallerContext.A0B(__redex_internal_original_name);
    public final C273418w A0M = C273518x.A00(32821);
    public final BitmapUtil A0N = (BitmapUtil) AbstractC272018e.A05(82889);
    public final C0K4 A0O = C29682Dwb.A00(C0RG.A0C, this, 16);
    public final C0K4 A0P = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 17), C29682Dwb.A01(this, 18), C29692Dwl.A00(this, null, 11), AbstractC22355AkG.A10());
    public final C273418w A0K = AbstractC22354AkF.A0G();
    public final Rect A0J = new Rect(0, 0, 0, 0);

    public B5Z() {
        Double dValueOf = Double.valueOf(0.0d);
        this.A0I = new C03R(dValueOf, dValueOf);
        this.A0E = new C03R(dValueOf, dValueOf);
        this.A0H = new C03R(dValueOf, dValueOf);
        this.A0L = AbstractC22354AkF.A0R();
    }

    public static C03R A01(double d, double d2) {
        return new C03R(Double.valueOf(d), Double.valueOf(d2));
    }

    public static final void A02(Rect rect, FbUserSession fbUserSession, C2D2 c2d2, B5Z b5z, Integer num, C03R c03r, int i, int i2, int i3, int i4) throws IOException {
        C24750yX.A0H(fbUserSession, 0, num);
        AbstractC272018e.A05(82606);
        Uri uriA00 = C27741D2c.A00(fbUserSession, c2d2);
        double d = i;
        if (num == C0RG.A00) {
            double d2 = i3;
            b5z.A0I = C18N.A17(Double.valueOf(d), Double.valueOf(d2));
            double d3 = i2 - i;
            double d4 = i4 - i3;
            C03R c03rA01 = A01(d + (d3 / 2.0d), d2 + (d4 / 2.0d));
            C03R c03rA012 = A01(AbstractC22357AkI.A00(c03rA01) / AbstractC22357AkI.A00(c03r), AbstractC22356AkH.A00(c03rA01) / AbstractC22356AkH.A00(c03r));
            double dA00 = AbstractC22357AkI.A00(c03rA012);
            double dA002 = AbstractC22356AkH.A00(c03rA012);
            C03R c03rA013 = A01(d3 / AbstractC22357AkI.A00(c03r), d4 / AbstractC22356AkH.A00(c03r));
            double dA003 = AbstractC22357AkI.A00(c03rA013);
            double dA004 = AbstractC22356AkH.A00(c03rA013);
            P1K p1k = rect != null ? new P1K(rect.left, rect.top, rect.width(), rect.height(), 0) : null;
            ViewModel viewModelA0J = AbstractC22353AkE.A0J(b5z.A0P);
            AbstractC42681u7.A02(null, null, new C22561Ang(viewModelA0J, A01(dA003, dA004), p1k, A01(dA00, dA002), (InterfaceC09350Kg) null, 16), ViewModelKt.getViewModelScope(viewModelA0J), 3);
            b5z.A01 = uriA00;
            return;
        }
        int i5 = i2 - i;
        int i6 = i4 - i3;
        C03R c03rA014 = A01(d + (i5 / 2.0d), i3 + (i6 / 2.0d));
        double dA005 = AbstractC22357AkI.A00(c03rA014);
        double dA006 = AbstractC22356AkH.A00(c03rA014);
        C03R c03rA015 = A01((dA005 + AbstractC22357AkI.A00(b5z.A0I)) / AbstractC22357AkI.A00(c03r), (dA006 + AbstractC22356AkH.A00(b5z.A0I)) / AbstractC22356AkH.A00(c03r));
        double dA007 = AbstractC22357AkI.A00(c03rA015);
        double dA008 = AbstractC22356AkH.A00(c03rA015);
        double dMin = Math.min(i5, i6);
        C03R c03rA016 = A01(dMin / AbstractC22357AkI.A00(c03r), dMin / AbstractC22356AkH.A00(c03r));
        double dA009 = AbstractC22357AkI.A00(c03rA016);
        double dA0010 = AbstractC22356AkH.A00(c03rA016);
        P1K p1k2 = rect != null ? new P1K(rect.left, rect.top, rect.width(), rect.height(), 0) : null;
        C0K4 c0k4 = b5z.A0P;
        ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(c0k4);
        AbstractC42681u7.A02(null, null, new C22561Ang(viewModelA0J2, A01(dA009, dA0010), p1k2, A01(dA007, dA008), (InterfaceC09350Kg) null, 17), ViewModelKt.getViewModelScope(viewModelA0J2), 3);
        b5z.A02 = uriA00;
        C03R c03r2 = b5z.A0H;
        C03R c03rA017 = A01(dA005 / AbstractC22357AkI.A00(c03r2), dA006 / AbstractC22356AkH.A00(c03r2));
        double dA0011 = AbstractC22357AkI.A00(c03rA017);
        double dA0012 = AbstractC22356AkH.A00(c03rA017);
        C03R c03r3 = b5z.A0H;
        C03R c03rA018 = A01(dMin / AbstractC22357AkI.A00(c03r3), dMin / AbstractC22356AkH.A00(c03r3));
        double dA0013 = AbstractC22357AkI.A00(c03rA018);
        double dA0014 = AbstractC22356AkH.A00(c03rA018);
        ViewModel viewModelA0J3 = AbstractC22353AkE.A0J(c0k4);
        AbstractC42681u7.A02(null, null, new C22561Ang(viewModelA0J3, A01(dA0013, dA0014), p1k2, A01(dA0011, dA0012), (InterfaceC09350Kg) null, 18), ViewModelKt.getViewModelScope(viewModelA0J3), 3);
    }

    public static final void A03(B5Z b5z, Integer num) {
        Rect rect;
        Bitmap bitmap;
        C0K4 c0k4;
        C2D2 c2d2A03;
        C03R c03r;
        C03R c03r2;
        Bitmap bitmapA0D;
        AbstractC93754aD.A17(b5z.A09);
        C2D2 c2d2A05 = null;
        if (!b5z.A0F || num == C0RG.A00) {
            CanvasOverlayCropOverlayView canvasOverlayCropOverlayView = b5z.A09;
            if (canvasOverlayCropOverlayView == null) {
                return;
            } else {
                rect = canvasOverlayCropOverlayView.A0I;
            }
        } else {
            CircularCanvasCropOverlayView circularCanvasCropOverlayView = b5z.A05;
            if (circularCanvasCropOverlayView == null) {
                return;
            } else {
                rect = circularCanvasCropOverlayView.A0E;
            }
        }
        if (rect == null || (bitmap = b5z.A00) == null) {
            return;
        }
        Integer num2 = C0RG.A00;
        C03R c03rA17 = C18N.A17(Double.valueOf(bitmap.getWidth()), Double.valueOf(bitmap.getHeight()));
        if (num == num2) {
            b5z.A0E = c03rA17;
        } else {
            b5z.A0H = c03rA17;
        }
        int i = rect.left;
        Rect rect2 = b5z.A0J;
        int iA01 = AbstractC22362AkN.A01(bitmap, rect2, i);
        int iA00 = AbstractC22362AkN.A00(bitmap, rect2, rect.top);
        int iA012 = AbstractC22362AkN.A01(bitmap, rect2, rect.right);
        int iA002 = AbstractC22362AkN.A00(bitmap, rect2, rect.bottom);
        try {
            c2d2A05 = ((C4KU) C273418w.A0D(b5z.A0M)).A05(bitmap, iA01, iA00, iA012 - iA01, iA002 - iA00);
            BitmapUtil bitmapUtil = b5z.A0N;
            c0k4 = b5z.A0O;
            c0k4.getValue();
            c2d2A03 = bitmapUtil.A03(AbstractC22353AkE.A0D(c2d2A05));
            if (num == num2) {
                if (c2d2A03 == null || (bitmapA0D = AbstractC22353AkE.A0D(c2d2A03)) == null) {
                    Double dValueOf = Double.valueOf(0.0d);
                    c03r2 = new C03R(dValueOf, dValueOf);
                } else {
                    c03r2 = C18N.A17(Double.valueOf(bitmapA0D.getWidth()), Double.valueOf(bitmapA0D.getHeight()));
                }
                b5z.A0H = c03r2;
            }
            c03r = b5z.A0E;
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            C2D2.A04(null);
            throw th;
        }
        if (AbstractC22357AkI.A00(c03r) == 0.0d || AbstractC22356AkH.A00(c03r) == 0.0d || AbstractC22357AkI.A00(b5z.A0H) == 0.0d || AbstractC22356AkH.A00(b5z.A0H) == 0.0d) {
            throw AnonymousClass001.A0T("Image dimensions are not set");
        }
        A02(rect, AbstractC165607oQ.A0C(c0k4), c2d2A03, b5z, num, c03r, iA01, iA012, iA00, iA002);
        C2D2.A04(c2d2A05);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(B5Z b5z, Integer num) {
        CanvasOverlayCropOverlayView canvasOverlayCropOverlayView;
        FbButton fbButton;
        int color;
        int i;
        P1K p1k;
        ImageOverlayCropView imageOverlayCropView;
        int iMin;
        int i2;
        int i3;
        int i4;
        Rect rect;
        CanvasOverlayCropOverlayView canvasOverlayCropOverlayView2;
        CanvasOverlayCropOverlayView canvasOverlayCropOverlayView3;
        View view;
        ImageOverlayCropView imageOverlayCropView2;
        Window window;
        WindowInsets rootWindowInsets;
        int systemWindowInsetBottom;
        int systemWindowInsetTop;
        Context applicationContext;
        FbTextView fbTextView = b5z.A0C;
        if (fbTextView != null) {
            fbTextView.setText(num == C0RG.A00 ? 2132023689 : 2132023694);
        }
        if ((!b5z.A0F || num == C0RG.A00) && (canvasOverlayCropOverlayView = b5z.A09) != null) {
            canvasOverlayCropOverlayView.A07(new C40758JRd(num == C0RG.A00 ? C0RG.A0Y : C0RG.A01));
        }
        Integer num2 = C0RG.A00;
        Integer num3 = num == num2 ? C0RG.A0Y : C0RG.A01;
        ImageOverlayCropView imageOverlayCropView3 = b5z.A06;
        if (imageOverlayCropView3 != null) {
            b5z.A00 = AbstractC40416JDl.A00(imageOverlayCropView3);
            if (b5z.A1Q() != null) {
                Activity activityA1Q = b5z.A1Q();
                if (activityA1Q != null && (window = activityA1Q.getWindow()) != null && (rootWindowInsets = window.getDecorView().getRootWindowInsets()) != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        systemWindowInsetBottom = rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
                        systemWindowInsetTop = rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).top;
                    } else {
                        systemWindowInsetBottom = rootWindowInsets.getSystemWindowInsetBottom();
                        systemWindowInsetTop = rootWindowInsets.getSystemWindowInsetTop();
                    }
                    i = systemWindowInsetBottom + systemWindowInsetTop;
                    Rect rect2 = new Rect();
                    window.getDecorView().getWindowVisibleDisplayFrame(rect2);
                    int i5 = rect2.top;
                    if (window.findViewById(R.id.content) != null) {
                        int iAbs = (int) Math.abs(r0.getTop() - i5);
                        Context context = b5z.getContext();
                        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                            HTD htd = new HTD(applicationContext);
                            if ((window.getAttributes().flags & 1024) != 0) {
                                i += iAbs;
                            } else if (htd.A03() != rect2.height()) {
                                i -= iAbs;
                            }
                        }
                    }
                }
            } else {
                i = 0;
            }
            Bitmap bitmap = b5z.A00;
            if (bitmap != null && (imageOverlayCropView2 = b5z.A06) != null) {
                imageOverlayCropView2.A00(i, bitmap);
            }
            C40758JRd c40758JRd = new C40758JRd(num3);
            int iIntValue = c40758JRd.A02.intValue();
            if (iIntValue != 1) {
                if (iIntValue == 4) {
                    p1k = ((BSd) AbstractC22353AkE.A0Z(b5z.A0P).A0L.getValue()).A01;
                }
                imageOverlayCropView = b5z.A06;
                if (imageOverlayCropView != null) {
                    rect = new Rect(0, 0, 0, 0);
                    if (!b5z.A0F || num3 == C0RG.A0Y) {
                        canvasOverlayCropOverlayView2 = b5z.A09;
                        if (canvasOverlayCropOverlayView2 != null) {
                            canvasOverlayCropOverlayView2.A06(rect, 0);
                        }
                        canvasOverlayCropOverlayView3 = b5z.A09;
                        if (canvasOverlayCropOverlayView3 != null) {
                            canvasOverlayCropOverlayView3.setVisibility(0);
                        }
                        view = b5z.A05;
                    } else {
                        CircularCanvasCropOverlayView circularCanvasCropOverlayView = b5z.A05;
                        if (circularCanvasCropOverlayView != null) {
                            circularCanvasCropOverlayView.A0E.set(rect);
                            CircularCanvasCropOverlayView.A00(circularCanvasCropOverlayView);
                            circularCanvasCropOverlayView.invalidate();
                        }
                        CircularCanvasCropOverlayView circularCanvasCropOverlayView2 = b5z.A05;
                        if (circularCanvasCropOverlayView2 != null) {
                            circularCanvasCropOverlayView2.setVisibility(0);
                        }
                        view = b5z.A09;
                    }
                    if (view != null) {
                        view.setVisibility(8);
                    }
                } else {
                    int i6 = imageOverlayCropView.A03;
                    int i7 = c40758JRd.A01;
                    int i8 = c40758JRd.A00;
                    iMin = (int) Math.min(imageOverlayCropView.A02, (i6 / i7) * i8);
                    i2 = (int) imageOverlayCropView.A00;
                    i3 = (int) imageOverlayCropView.A01;
                    i4 = i2 + ((iMin / i8) * i7);
                    rect = new Rect(i2, i3, i4, i3 + iMin);
                    if (b5z.A0F) {
                        canvasOverlayCropOverlayView2 = b5z.A09;
                        if (canvasOverlayCropOverlayView2 != null) {
                        }
                        canvasOverlayCropOverlayView3 = b5z.A09;
                        if (canvasOverlayCropOverlayView3 != null) {
                        }
                        view = b5z.A05;
                        if (view != null) {
                        }
                    }
                }
            } else {
                p1k = ((BSd) AbstractC22353AkE.A0Z(b5z.A0P).A0L.getValue()).A02;
            }
            if (p1k != null) {
                i2 = p1k.A01;
                i3 = p1k.A02;
                i4 = i2 + p1k.A03;
                iMin = p1k.A00;
            } else {
                imageOverlayCropView = b5z.A06;
                if (imageOverlayCropView != null) {
                }
            }
            rect = new Rect(i2, i3, i4, i3 + iMin);
            if (b5z.A0F) {
            }
        }
        FbButton fbButton2 = b5z.A0A;
        if (num == num2) {
            if (fbButton2 != null) {
                fbButton2.setBackgroundResource(C01903.crop_button);
                fbButton2.setTextColor(Color.parseColor("#ffffff"));
            }
            fbButton = b5z.A0B;
            if (fbButton == null) {
                return;
            }
            fbButton.setBackgroundResource(C01903.disabled_crop_button);
            color = Color.parseColor("#8F9297");
        } else {
            if (fbButton2 != null) {
                fbButton2.setBackgroundResource(C01903.disabled_crop_button);
                fbButton2.setTextColor(Color.parseColor("#8F9297"));
            }
            fbButton = b5z.A0B;
            if (fbButton == null) {
                return;
            }
            fbButton.setBackgroundResource(C01903.crop_button);
            color = Color.parseColor("#ffffff");
        }
        fbButton.setTextColor(color);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(853887427);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0168, false);
        C0DX.A08(-1078625907, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1781594855);
        super.onDestroyView();
        this.A09 = null;
        this.A03 = null;
        this.A04 = null;
        this.A06 = null;
        this.A0A = null;
        this.A0B = null;
        this.A0C = null;
        this.A08 = null;
        C0DX.A08(1004804179, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        View currentFocus;
        int iA02 = C0DX.A02(368424239);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            AbstractC22363AkO.A10(currentFocus);
            currentFocus.clearFocus();
        }
        C0DX.A08(1424219027, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC22363AkO.A11(view);
        this.A0G = AbstractC44921yC.A00(view);
        C34781ei c34781eiA0P = AbstractC22357AkI.A0P(this.A0K);
        C0K4 c0k4 = this.A0O;
        this.A0F = C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0P, c0k4.getValue()), 72341650291563928L);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A0G;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C0K4 c0k42 = this.A0P;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        this.A07 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "AvatarCanvasOverlayCropViewFragment.listener_key", __redex_internal_original_name);
        AbstractC42681u7.A02(null, null, new C29037Dlz(this, null, 0), AbstractC22355AkG.A0E(this), 3);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A0L);
        c0k4.getValue();
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C24750yX.A0G(strA07, 3);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_crop_screen_shown", strA08);
        }
    }
}
