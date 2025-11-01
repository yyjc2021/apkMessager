package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.AqE */
/* loaded from: classes6.dex */
public final class C22713AqE extends AbstractC36459HTy {

    /* renamed from: $t */
    public final int f1007$t;
    public final Object A00;

    @NeverInline
    public C22713AqE(Object obj, int i) {
        this.f1007$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        String message;
        String message2;
        switch (this.f1007$t) {
            case 0:
                ((B5S) this.A00).A08.getValue();
                C27855DAk.A01(400895408, (short) 467);
                break;
            case 1:
                ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) this.A00;
                List list = C44C.A0J;
                C81093pf c81093pf = viewOnClickListenerC23216Az8.A06;
                if (c81093pf != null) {
                    c81093pf.A0C("image_load_failed");
                }
                C81093pf c81093pf2 = viewOnClickListenerC23216Az8.A06;
                String str = "";
                if (c81093pf2 != null) {
                    if (th == null || (message2 = th.getMessage()) == null) {
                        message2 = "";
                    }
                    c81093pf2.A0E("image_load_error", message2);
                }
                C81093pf c81093pf3 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf3 != null) {
                    c81093pf3.A09(C0RG.A01);
                }
                C81093pf c81093pf4 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf4 != null) {
                    c81093pf4.A0D("image_load_failed");
                }
                C81093pf c81093pf5 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf5 != null) {
                    if (th != null && (message = th.getMessage()) != null) {
                        str = message;
                    }
                    c81093pf5.A0G("image_load_error", str);
                }
                C81093pf c81093pf6 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf6 != null) {
                    c81093pf6.A0A(C0RG.A01);
                    break;
                }
                break;
            case 11:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:PhotoMessageComponent.onImageFailure");
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        switch (this.f1007$t) {
            case 0:
                ((B5S) this.A00).A08.getValue();
                C27855DAk.A01(400895408, (short) 467);
                return;
            case 1:
                ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) this.A00;
                List list = C44C.A0J;
                if (drawable == null) {
                    C81093pf c81093pf = viewOnClickListenerC23216Az8.A06;
                    if (c81093pf != null) {
                        c81093pf.A0C("image_load_failed");
                    }
                    C81093pf c81093pf2 = viewOnClickListenerC23216Az8.A06;
                    if (c81093pf2 != null) {
                        c81093pf2.A0E("image_load_error", "drawable_is_null");
                    }
                    C81093pf c81093pf3 = viewOnClickListenerC23216Az8.A06;
                    if (c81093pf3 != null) {
                        c81093pf3.A09(C0RG.A01);
                    }
                    C81093pf c81093pf4 = viewOnClickListenerC23216Az8.A06;
                    if (c81093pf4 != null) {
                        c81093pf4.A0D("image_load_failed");
                    }
                    C81093pf c81093pf5 = viewOnClickListenerC23216Az8.A06;
                    if (c81093pf5 != null) {
                        c81093pf5.A0G("image_load_error", "drawable_is_null");
                    }
                    C81093pf c81093pf6 = viewOnClickListenerC23216Az8.A06;
                    if (c81093pf6 != null) {
                        c81093pf6.A0A(C0RG.A01);
                        return;
                    }
                    return;
                }
                C81093pf c81093pf7 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf7 != null) {
                    c81093pf7.A0E("full_image_width", String.valueOf(c4lf != null ? c4lf.getWidth() : 0));
                }
                C81093pf c81093pf8 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf8 != null) {
                    c81093pf8.A0E("full_image_height", String.valueOf(c4lf != null ? c4lf.getHeight() : 0));
                }
                C81093pf c81093pf9 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf9 != null) {
                    c81093pf9.A0C("image_load_completed");
                }
                C81093pf c81093pf10 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf10 != null) {
                    c81093pf10.A09(C0RG.A00);
                }
                C81093pf c81093pf11 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf11 != null) {
                    c81093pf11.A0G("full_image_width", String.valueOf(c4lf != null ? c4lf.getWidth() : 0));
                }
                C81093pf c81093pf12 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf12 != null) {
                    c81093pf12.A0G("full_image_height", String.valueOf(c4lf != null ? c4lf.getHeight() : 0));
                }
                C81093pf c81093pf13 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf13 != null) {
                    c81093pf13.A0D("image_load_completed");
                }
                C81093pf c81093pf14 = viewOnClickListenerC23216Az8.A06;
                if (c81093pf14 != null) {
                    c81093pf14.A03 = true;
                    c81093pf14.A0D("image_load_completed");
                    C81093pf.A01(c81093pf14);
                    return;
                }
                return;
            case 2:
                if (drawable != null) {
                    ((C27485Cvu) this.A00).A00.setBackground(drawable);
                    return;
                }
                return;
            case 3:
                if (drawable instanceof C6F9) {
                    AbstractC22352AkD.A1V(this.A00, drawable);
                    return;
                }
                return;
            case 4:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:MontageProfileComposeComponent.markAsLoaded");
                    return;
                }
                return;
            case 5:
                AbstractC22352AkD.A1T(this.A00);
                return;
            case 6:
                if (c4lf != null) {
                    AbstractC22352AkD.A1V(this.A00, c4lf);
                    return;
                }
                return;
            case 7:
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C22724AqU c22724AqU = qrCodeBottomSheetFragment.A00;
                if (c22724AqU == null) {
                    C24750yX.A0O("communityMessagingLogger");
                    throw C0RU.createAndThrow();
                }
                c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, QrCodeBottomSheetFragment.A0B(qrCodeBottomSheetFragment), null, QrCodeBottomSheetFragment.A0D(qrCodeBottomSheetFragment), null, null, qrCodeBottomSheetFragment.A1f(), "qr_code_rendered", QrCodeBottomSheetFragment.A0C(qrCodeBottomSheetFragment), null, null));
                return;
            case 8:
                ((View) this.A00).setVisibility(0);
                return;
            case 9:
                AbstractC22352AkD.A1T(this.A00);
                return;
            case 10:
                AbstractC22352AkD.A1T(this.A00);
                return;
            default:
                return;
        }
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
        if (1 - this.f1007$t == 0) {
            ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) this.A00;
            List list = C44C.A0J;
            C81093pf c81093pf = viewOnClickListenerC23216Az8.A06;
            if (c81093pf != null) {
                c81093pf.A0C("intermediate_image_load");
            }
            C81093pf c81093pf2 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf2 != null) {
                c81093pf2.A0E("intermediate_image_width", String.valueOf(c4lf != null ? c4lf.getWidth() : 0));
            }
            C81093pf c81093pf3 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf3 != null) {
                c81093pf3.A0E("intermediate_image_height", String.valueOf(c4lf != null ? c4lf.getHeight() : 0));
            }
            C81093pf c81093pf4 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf4 != null) {
                c81093pf4.A09(C0RG.A00);
            }
            C81093pf c81093pf5 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf5 != null) {
                c81093pf5.A0D("intermediate_image_load");
            }
            C81093pf c81093pf6 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf6 != null) {
                c81093pf6.A0G("intermediate_image_width", String.valueOf(c4lf != null ? c4lf.getWidth() : 0));
            }
            C81093pf c81093pf7 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf7 != null) {
                c81093pf7.A0G("intermediate_image_height", String.valueOf(c4lf != null ? c4lf.getHeight() : 0));
            }
            C81093pf c81093pf8 = viewOnClickListenerC23216Az8.A06;
            if (c81093pf8 != null) {
                c81093pf8.A03 = true;
                c81093pf8.A0D("image_load_completed");
                C81093pf.A01(c81093pf8);
            }
        }
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void COj(long j) {
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
        if (this.f1007$t == 0) {
            ((B5S) this.A00).A08.getValue();
            C27855DAk.A00(400895408);
        }
    }
}
