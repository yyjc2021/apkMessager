package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.xma.event.XmaImpressionEvent;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKS implements InterfaceC30531Og {
    public final C273418w A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Context A03;

    @NeverInline
    public AKS(Context context, ThreadKey threadKey) {
        C18P.A1J(threadKey, context);
        this.A02 = threadKey;
        this.A03 = context;
        this.A00 = AbstractC93734aB.A0X();
        this.A01 = C273318u.A01(context, 65552);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C193329Ai c193329Ai, AKS aks, C113955Wf c113955Wf) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        String str2;
        String str3;
        Float fAZg;
        Window window;
        InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
        Activity activityA00 = C0A0.A00(aks.A03);
        View decorView = (activityA00 == null || (window = activityA00.getWindow()) == null) ? null : window.getDecorView();
        c193329Ai.A08(C9ZJ.A01, "event");
        c193329Ai.A00.A5g(AbstractC36434HSp.A00(98), (interfaceC22064Af0 == null || (fAZg = interfaceC22064Af0.AZg()) == null) ? null : Double.valueOf(fAZg.floatValue()));
        View viewFindViewWithTag = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag = decorView.findViewWithTag("show_message_header_with_facebook_uri_link");
            } catch (NullPointerException unused) {
            }
            z = viewFindViewWithTag == null;
        }
        c193329Ai.A0A("is_uri_hidden", Boolean.valueOf(z));
        View viewFindViewWithTag2 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag2 = decorView.findViewWithTag("show_image_preview_with_eligible_image_uri");
            } catch (NullPointerException unused2) {
            }
            if (viewFindViewWithTag2 == null) {
                View viewFindViewWithTag3 = null;
                if (decorView != null) {
                    try {
                        viewFindViewWithTag3 = decorView.findViewWithTag("show_image_preview_given_image_drawable");
                    } catch (NullPointerException unused3) {
                    }
                    z2 = viewFindViewWithTag3 != null;
                }
            }
        }
        c193329Ai.A0A("is_preview_image_attached", Boolean.valueOf(z2));
        View viewFindViewWithTag4 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag4 = decorView.findViewWithTag("show_profile_header");
            } catch (NullPointerException unused4) {
            }
            if (viewFindViewWithTag4 == null) {
                View viewFindViewWithTag5 = null;
                if (decorView != null) {
                    try {
                        viewFindViewWithTag5 = decorView.findViewWithTag("show_profile_header_as_media_overlay");
                    } catch (NullPointerException unused5) {
                    }
                    z3 = viewFindViewWithTag5 != null;
                }
            }
        }
        c193329Ai.A0A("has_header", Boolean.valueOf(z3));
        View viewFindViewWithTag6 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag6 = decorView.findViewWithTag("has_title");
            } catch (NullPointerException unused6) {
            }
            z4 = viewFindViewWithTag6 != null;
        }
        c193329Ai.A0A("has_title", Boolean.valueOf(z4));
        View viewFindViewWithTag7 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag7 = decorView.findViewWithTag("has_subtitle");
            } catch (NullPointerException unused7) {
            }
            z5 = viewFindViewWithTag7 != null;
        }
        c193329Ai.A0A("has_subtitle", Boolean.valueOf(z5));
        String strA00 = C18M.A00(2124);
        View viewFindViewWithTag8 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag8 = decorView.findViewWithTag(strA00);
            } catch (NullPointerException unused8) {
            }
        }
        String str4 = null;
        String str5 = viewFindViewWithTag8 != null ? "SocialProof" : null;
        String strA002 = C18M.A00(2123);
        View viewFindViewWithTag9 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag9 = decorView.findViewWithTag(strA002);
            } catch (NullPointerException unused9) {
            }
            str = viewFindViewWithTag9 != null ? "OverlayText" : null;
        }
        View viewFindViewWithTag10 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag10 = decorView.findViewWithTag("icon_branding_overlay_on_media");
            } catch (NullPointerException unused10) {
            }
            if (viewFindViewWithTag10 == null) {
                View viewFindViewWithTag11 = null;
                if (decorView != null) {
                    try {
                        viewFindViewWithTag11 = decorView.findViewWithTag("icon_branding_overlay_on_media_in_mig_xma_template");
                    } catch (NullPointerException unused11) {
                    }
                    if (viewFindViewWithTag11 != null) {
                        str2 = "IconBranding";
                    }
                }
                str2 = null;
            }
        }
        View viewFindViewWithTag12 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag12 = decorView.findViewWithTag("show_play_button_overlay_in_generic_video_xma_thumbnail_component");
            } catch (NullPointerException unused12) {
            }
            str3 = viewFindViewWithTag12 != null ? "PlayButtonFromGenericVideoXmaThumbnail" : null;
        }
        View viewFindViewWithTag13 = null;
        if (decorView != null) {
            try {
                viewFindViewWithTag13 = decorView.findViewWithTag("show_profile_header_as_media_overlay");
            } catch (NullPointerException unused13) {
            }
            if (viewFindViewWithTag13 != null) {
                str4 = "ProfileHeaderAsOverlay";
            }
        }
        c193329Ai.A0D("overlays", AbstractC93734aB.A1E(new String[]{str5, str, str2, str4, str3}));
        c193329Ai.A0C("message_sent_date_time", String.valueOf(((AbstractC187088rA) c113955Wf).A02));
        c193329Ai.A0C("message_id", ((AbstractC187088rA) c113955Wf).A08);
        ThreadKey threadKey = aks.A02;
        c193329Ai.A0A("is_e2ee", Boolean.valueOf(threadKey.A19()));
        C186248pg c186248pg = (C186248pg) c113955Wf.B09(C139846ga.A00);
        c193329Ai.A0A("is_fb_content", c186248pg != null ? Boolean.valueOf(c186248pg.A00) : null);
        c193329Ai.A08(AbstractC77253iK.A00(threadKey), "thread_type");
        c193329Ai.Beo();
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.xma.event.XmaImpressionEvent")) {
            throw C18P.A0c(str);
        }
        XmaImpressionEvent xmaImpressionEvent = (XmaImpressionEvent) interfaceC872644c;
        C24750yX.A0G(xmaImpressionEvent, 0);
        C113955Wf c113955Wf = xmaImpressionEvent.A00;
        ThreadKey threadKey = this.A02;
        boolean zA15 = threadKey.A15();
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2251));
        C193329Ai c193329Ai = new C193329Ai();
        c193329Ai.A00 = c62112rgA0A;
        if (c62112rgA0A.isSampled()) {
            if (!zA15) {
                A00(c193329Ai, this, c113955Wf);
                return;
            }
            FbUserSession fbUserSession = C19p.A07;
            ((AnonymousClass876) C272118f.A01(66023)).A00(C273418w.A04(this.A01), threadKey, new C29972E3n(32, c113955Wf, c193329Ai, this));
        }
    }
}
