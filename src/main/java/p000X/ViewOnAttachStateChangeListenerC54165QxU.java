package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.primitive.video.ViewOwnerTracker;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.QxU */
/* loaded from: classes10.dex */
public final class ViewOnAttachStateChangeListenerC54165QxU implements View.OnAttachStateChangeListener {
    public InterfaceC44327Kum A00;
    public ViewOwnerTracker A01;
    public R97 A02;
    public Integer A03;
    public String A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;
    public Uri A09;
    public EnumC25903CJb A0A;
    public C38284IEt A0B;
    public Float A0C;
    public Integer A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final C52777PtD A0L;
    public final Context A0M;
    public final D2H A0N;

    public ViewOnAttachStateChangeListenerC54165QxU(Context context, D2H d2h) {
        this.A0M = context;
        this.A0N = d2h;
        C22464Am4 c22464Am4 = new C22464Am4(this, 27);
        C52777PtD c52777PtD = new C52777PtD();
        c52777PtD.A00 = 200L;
        c52777PtD.A03 = c22464Am4;
        c52777PtD.A01 = AnonymousClass001.A09();
        c52777PtD.A02 = new RNF(c52777PtD);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0L = c52777PtD;
        this.A03 = C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Uri uri, ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU, EnumC25903CJb enumC25903CJb, C38284IEt c38284IEt, String str, String str2, String str3, String str4, int i, boolean z, boolean z2) {
        String str5;
        String str6;
        float f;
        int iIntValue = i;
        String str7 = str2;
        C18O.A1N(str, 1, enumC25903CJb);
        viewOnAttachStateChangeListenerC54165QxU.A0B = c38284IEt;
        viewOnAttachStateChangeListenerC54165QxU.A04 = str;
        viewOnAttachStateChangeListenerC54165QxU.A0F = str7;
        viewOnAttachStateChangeListenerC54165QxU.A0G = str3;
        viewOnAttachStateChangeListenerC54165QxU.A0E = str4;
        viewOnAttachStateChangeListenerC54165QxU.A0A = enumC25903CJb;
        viewOnAttachStateChangeListenerC54165QxU.A0H = z;
        viewOnAttachStateChangeListenerC54165QxU.A09 = uri;
        viewOnAttachStateChangeListenerC54165QxU.A0J = z2;
        R97 r97 = new R97(viewOnAttachStateChangeListenerC54165QxU.A0M, viewOnAttachStateChangeListenerC54165QxU, enumC25903CJb, c38284IEt != null ? c38284IEt.A01 : null, z2);
        viewOnAttachStateChangeListenerC54165QxU.A02 = r97;
        Uri uri2 = c38284IEt != null ? c38284IEt.A00 : null;
        boolean zA02 = C131986Jb.A02(uri2);
        if (str2 == null) {
            str7 = "";
        }
        C131986Jb c131986JbA00 = C131986Jb.A00(uri2, uri, str4, str, str7, str3, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, null, null, C05A.A0E(), -1, -1, -1, -1L, -1L, zA02, false, false, false, false, false, false, false, false, false);
        r97.A01 = c131986JbA00;
        InterfaceC22337Ajy interfaceC22337Ajy = r97.A02;
        C24750yX.A0G(interfaceC22337Ajy, 0);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        C115415bo c115415bo = FbVpsController.A01((FbVpsController) C272118f.A01(49291)).loggerSDKConfig;
        C24750yX.A0B(c115415bo);
        C50935OhH c50935OhH = new C50935OhH(scheduledExecutorService);
        InterfaceC90244Iz interfaceC90244Iz = (InterfaceC90244Iz) C272118f.A01(66151);
        C24750yX.A0G(interfaceC12540aG, 1);
        String str8 = c115415bo.mAllowedProviders;
        if (AbstractC44810L6p.A01(str8) == 0) {
            c115415bo.mAllowedProviders = "VIDEO_PRIMITIVE_COMPONENT";
        } else if (!AbstractC18130li.A0V(str8, "VIDEO_PRIMITIVE_COMPONENT", false)) {
            c115415bo.mAllowedProviders = AbstractC10760Rg.A0k(str8, ", ", "VIDEO_PRIMITIVE_COMPONENT");
        }
        C50914Ogu c50914Ogu = new C50914Ogu(interfaceC12540aG, c50935OhH, interfaceC22337Ajy, new C6JS(c50935OhH, c115415bo), null, c115415bo, interfaceC90244Iz);
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(r97);
        C24750yX.A0G(c131986JbA00, 1);
        R9A r9a = new R9A();
        r9a.A03 = weakReferenceA1C;
        C51611OwH c51611OwH = new C51611OwH();
        c51611OwH.A07("current_watching_module", "video");
        c51611OwH.A06("media_id", Long.valueOf(C7AL.A00(c131986JbA00.A0K, false)));
        c51611OwH.A01(EnumC50964Ohk.ORGANIC, "tracking_type");
        c51611OwH.A07("player_format", "inline");
        c51611OwH.A07("player_origin", c131986JbA00.A0C);
        c51611OwH.A07("player_suborigin", c131986JbA00.A0D);
        r9a.A00 = c51611OwH;
        r9a.A02 = C0RG.A09;
        C6Jh c6Jh = new C6Jh();
        EnumC131996Jc enumC131996Jc = c131986JbA00.A08;
        if (enumC131996Jc == null) {
            str5 = null;
        } else {
            int iOrdinal = enumC131996Jc.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                str5 = "dash";
            } else if (iOrdinal == 2) {
                str5 = "progressive";
            }
        }
        c6Jh.A07("video_format", str5);
        r9a.A01 = c6Jh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC22337Ajy.A66(c50914Ogu);
        interfaceC22337Ajy.D4m(c50914Ogu);
        c50914Ogu.A0L(QVA.A00, r9a, C7AL.A00(c131986JbA00.A0K, false), false);
        EnumC115975cr enumC115975cr = EnumC115975cr.IN_PLAY;
        int i2 = C6J3.AUDIO_VIDEO.mValue;
        C103414sZ c103414sZ = new C103414sZ();
        Integer num = C0RG.A00;
        AudioFocusLossSettings audioFocusLossSettings = new AudioFocusLossSettings();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Uri uri3 = c131986JbA00.A06;
        boolean z3 = false;
        if (r97.A03) {
            String scheme = uri3 != null ? uri3.getScheme() : null;
            if (scheme != null && scheme.equals(DGWRegionHintManager.SERVICE_KEY_MSYS)) {
                z3 = true;
            }
        }
        interfaceC22337Ajy.D6P(AbstractC132006Jd.A01(audioFocusLossSettings, enumC115975cr, c103414sZ, c131986JbA00, null, null, num, null, "", null, arrayListA0t, arrayListA0t3, arrayListA0t2, -1, -1, -1, -1, -1, -1, -1, -1, -1, i2, 0, 0L, false, z3, false, false, true, false, false, false, false, false, false, false, false, false));
        if (viewOnAttachStateChangeListenerC54165QxU.A0I) {
            viewOnAttachStateChangeListenerC54165QxU.A02();
        }
        Integer num2 = viewOnAttachStateChangeListenerC54165QxU.A0D;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        R97 r972 = viewOnAttachStateChangeListenerC54165QxU.A02;
        if (r972 != null) {
            r972.A02.Cud(iIntValue);
        }
        Float f2 = viewOnAttachStateChangeListenerC54165QxU.A0C;
        if (f2 != null) {
            interfaceC22337Ajy.D6m("player_initiated", f2.floatValue());
        } else {
            R97 r973 = viewOnAttachStateChangeListenerC54165QxU.A02;
            if (z) {
                if (r973 != null) {
                    str6 = "player_initiated";
                    f = 0.0f;
                    r973.A02.D6m(str6, f);
                }
            } else if (r973 != null) {
                str6 = "player_initiated";
                f = 1.0f;
                r973.A02.D6m(str6, f);
            }
        }
        interfaceC22337Ajy.D16(viewOnAttachStateChangeListenerC54165QxU.A0K);
    }

    public static final void A01(ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU, Integer num) {
        viewOnAttachStateChangeListenerC54165QxU.A03 = num;
        InterfaceC44327Kum interfaceC44327Kum = viewOnAttachStateChangeListenerC54165QxU.A00;
        if (interfaceC44327Kum != null) {
            interfaceC44327Kum.Cdz(num);
        }
    }

    public void A02() {
        R97 r97 = this.A02;
        if (r97 != null) {
            r97.A02.ChI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03() {
        boolean z;
        R97 r97 = this.A02;
        if (r97 != null) {
            if (!AbstractC165627oS.A1V(r97.A02.isPlaying() ? 1 : 0)) {
                z = this.A08;
            }
            this.A0I = z;
            R97 r972 = this.A02;
            this.A0D = r972 != null ? Integer.valueOf(r972.A02.Ahp()) : null;
            R97 r973 = this.A02;
            this.A0C = r973 != null ? Float.valueOf(r973.A02.BOO()) : null;
            R97 r974 = this.A02;
            this.A0K = r974 != null && r974.A02.AxW();
            R97 r975 = this.A02;
            if (r975 != null) {
                r975.A02.release();
            }
            this.A02 = null;
            A01(this, C0RG.A00);
            this.A0J = false;
        }
    }

    public final void A04(ViewGroup viewGroup) {
        ViewOwnerTracker viewOwnerTracker;
        ContextWrapper contextWrapper;
        if (viewGroup.isAttachedToWindow() && !this.A07) {
            this.A07 = true;
            R97 r97 = this.A02;
            if (r97 != null) {
                r97.A00 = viewGroup;
                r97.A02.AAX(viewGroup);
            }
        }
        viewGroup.addOnAttachStateChangeListener(this);
        ViewOwnerTracker viewOwnerTracker2 = null;
        try {
            Fragment fragmentA02 = C0X0.A02(viewGroup);
            viewOwnerTracker = new ViewOwnerTracker();
            viewOwnerTracker.A01 = fragmentA02;
            viewOwnerTracker.A00 = null;
            viewOwnerTracker.A02 = this;
            fragmentA02.getParentFragmentManager().A1I(viewOwnerTracker, false);
        } catch (IllegalStateException unused) {
            Context context = viewGroup.getContext();
            if (context != null) {
                while (true) {
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity != null) {
                            viewOwnerTracker = new ViewOwnerTracker();
                            viewOwnerTracker.A01 = null;
                            viewOwnerTracker.A00 = activity;
                            viewOwnerTracker.A02 = this;
                            Application application = activity.getApplication();
                            if (application != null) {
                                application.registerActivityLifecycleCallbacks(viewOwnerTracker);
                            }
                        }
                    } else if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null || (context = contextWrapper.getBaseContext()) == null) {
                        break;
                    }
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewOwnerTracker2 = viewOwnerTracker;
        this.A01 = viewOwnerTracker2;
    }

    public void A05(String str) {
        R97 r97 = this.A02;
        if (r97 != null) {
            if (str == null) {
                str = "player_initiated";
            }
            r97.A02.Cge(str);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        C24750yX.A0G(view, 0);
        if (view instanceof ViewGroup) {
            if (this.A02 == null) {
                C38284IEt c38284IEt = this.A0B;
                String str = this.A04;
                if (str == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str2 = this.A0F;
                String str3 = this.A0G;
                String str4 = this.A0E;
                EnumC25903CJb enumC25903CJb = this.A0A;
                if (enumC25903CJb == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                A00(this.A09, this, enumC25903CJb, c38284IEt, str, str2, str3, str4, 0, this.A0H, this.A0J);
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (this.A07) {
                return;
            }
            this.A07 = true;
            R97 r97 = this.A02;
            if (r97 != null) {
                C24750yX.A0G(viewGroup, 0);
                r97.A00 = viewGroup;
                r97.A02.AAX(viewGroup);
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C24750yX.A0G(view, 0);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (this.A07) {
                this.A07 = false;
                R97 r97 = this.A02;
                if (r97 != null) {
                    r97.A00 = null;
                    r97.A02.AO4(viewGroup);
                }
            }
            A03();
        }
    }
}
