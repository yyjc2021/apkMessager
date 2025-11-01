package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.payments.p2p.messenger.plugins.banner.irisnotificationbanner.PaymentIRISNotificationBanner;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.NbW */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48819NbW implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2838$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public ViewOnClickListenerC48819NbW(View view, LT2 lt2, String str, int i) {
        this.f2838$t = i;
        this.A01 = lt2;
        if (1 - i != 0) {
            this.A00 = view;
            this.A02 = str;
        } else {
            this.A02 = str;
            this.A00 = view;
        }
    }

    public static void A00(LT2 lt2, String str, String str2, List list) {
        list.add(LT2.A01(lt2, str, str2, false));
    }

    public static void A01(LT2 lt2, String str, List list, int i) {
        String string = lt2.getString(i);
        C24750yX.A0C(string);
        list.add(LT2.A01(lt2, string, str, false));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0381 A[LOOP:0: B:259:0x037b->B:261:0x0381, LOOP_END] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        int i;
        List list;
        String strA0x;
        String str2;
        int i2;
        Iterator it;
        TextView textViewA0D;
        int iA05;
        FragmentActivity activity;
        Window window;
        int i3;
        TextView textViewA0D2;
        switch (this.f2838$t) {
            case 0:
                int iA052 = C0DX.A05(-742750966);
                C187228rQ c187228rQ = (C187228rQ) AbstractC272018e.A05(66261);
                try {
                    Uri uriA04 = C0C4.A04(this.A02);
                    if (uriA04 != null) {
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        Context context = (Context) this.A00;
                        EnumC93794aH enumC93794aH = MessengerInAppBrowserLaunchParam.A0H.A03;
                        C24750yX.A0B(enumC93794aH);
                        c187228rQ.A04(context, uriA04, fbUserSession, enumC93794aH);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C0DX.A0B(-609989216, iA052);
                return;
            case 1:
                int iA053 = C0DX.A05(-876627656);
                LT2 lt2 = (LT2) this.A01;
                View view2 = lt2.A04;
                if (view2 == null) {
                    i = 907632449;
                } else {
                    AbstractC22353AkE.A0G(view2, R.id._name_removed__res_0x7f0b1692).requireViewById(R.id._name_removed__res_0x7f0b1692).setVisibility(0);
                    View view3 = lt2.A02;
                    str = "migColorScheme";
                    if (view3 != null) {
                        view3.setBackgroundResource(C01903.options_button_background);
                        View view4 = lt2.A02;
                        if (view4 != null && (textViewA0D = ECF.A0D(view4, R.id._name_removed__res_0x7f0b1009)) != null) {
                            MigColorScheme migColorScheme = lt2.A06;
                            if (migColorScheme != null) {
                                AbstractC22355AkG.A16(textViewA0D, migColorScheme);
                            }
                        }
                    }
                    String str3 = this.A02;
                    lt2.A09 = str3;
                    View view5 = (View) this.A00;
                    TextView textViewA0D3 = ECF.A0D(view5, R.id._name_removed__res_0x7f0b1009);
                    if (textViewA0D3 != null) {
                        MigColorScheme migColorScheme2 = lt2.A06;
                        if (migColorScheme2 != null) {
                            textViewA0D3.setTextColor(migColorScheme2.BOd());
                        }
                    }
                    view5.setBackgroundResource(C01903.options_button_background_selected);
                    View view6 = lt2.A04;
                    if (view6 != null) {
                        View viewFindViewById = view6.findViewById(R.id._name_removed__res_0x7f0b12a4);
                        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                        viewGroup.removeAllViews();
                        switch (str3.hashCode()) {
                            case -1363869974:
                                if (str3.equals("other_issue")) {
                                    list = lt2.A0H;
                                    if (!list.isEmpty()) {
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            AbstractC44814L6t.A19(viewGroup, it2);
                                        }
                                        break;
                                    } else {
                                        A01(lt2, "other_device_temp_hot", list, 2132032412);
                                        i2 = 2132032410;
                                        A01(lt2, "other_device_battery_drained", list, i2);
                                        A01(lt2, "other_dropped", list, 2132032416);
                                        A01(lt2, "other_app_slow", list, 2132032420);
                                        A01(lt2, "other_co_watch_not_playing", list, 2132032415);
                                        A01(lt2, "other_unwanted_call", list, 2132032421);
                                        A01(lt2, "other_messaging", list, 2132032419);
                                        strA0x = AbstractC22354AkF.A0x(lt2, 2132032414);
                                        str2 = "other_accessibility";
                                        list.add(LT2.A01(lt2, strA0x, str2, false));
                                        Collections.shuffle(list);
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            AbstractC44814L6t.A19(viewGroup, it);
                                        }
                                        break;
                                    }
                                }
                                break;
                            case -594636368:
                                if (str3.equals("device_issue")) {
                                    list = lt2.A0G;
                                    if (!list.isEmpty()) {
                                        Iterator it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            AbstractC44814L6t.A19(viewGroup, it3);
                                        }
                                        break;
                                    } else {
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032411), "device_slowed", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032412), "device_temp_hot", list);
                                        i2 = 2132032410;
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032410), "device_battery_drained", list);
                                        A01(lt2, "other_device_temp_hot", list, 2132032412);
                                        A01(lt2, "other_device_battery_drained", list, i2);
                                        A01(lt2, "other_dropped", list, 2132032416);
                                        A01(lt2, "other_app_slow", list, 2132032420);
                                        A01(lt2, "other_co_watch_not_playing", list, 2132032415);
                                        A01(lt2, "other_unwanted_call", list, 2132032421);
                                        A01(lt2, "other_messaging", list, 2132032419);
                                        strA0x = AbstractC22354AkF.A0x(lt2, 2132032414);
                                        str2 = "other_accessibility";
                                        list.add(LT2.A01(lt2, strA0x, str2, false));
                                        Collections.shuffle(list);
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 775745328:
                                if (str3.equals("audio_issue")) {
                                    list = lt2.A0F;
                                    if (!list.isEmpty()) {
                                        Iterator it4 = list.iterator();
                                        while (it4.hasNext()) {
                                            AbstractC44814L6t.A19(viewGroup, it4);
                                        }
                                        break;
                                    } else {
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032407), "audio_no_audio_to_others", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032408), "audio_no_audio_from_others", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032409), "audio_volume_low", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032404), "audio_robotic", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032406), "audio_lagged", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032405), "audio_echo", list);
                                        strA0x = AbstractC22354AkF.A0x(lt2, 2132032403);
                                        str2 = "audio_background_noise";
                                        list.add(LT2.A01(lt2, strA0x, str2, false));
                                        Collections.shuffle(list);
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 1376360469:
                                if (str3.equals("video_issue")) {
                                    list = lt2.A0I;
                                    if (!list.isEmpty()) {
                                        Iterator it5 = list.iterator();
                                        while (it5.hasNext()) {
                                            AbstractC44814L6t.A19(viewGroup, it5);
                                        }
                                        break;
                                    } else {
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032417), "video_filters", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032428), "video_not_start", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032430), "video_no_video", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032422), "screen_sharing_blurry", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032423), "screen_sharing_lagged", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032427), "video_blurry", list);
                                        A00(lt2, AbstractC22354AkF.A0x(lt2, 2132032429), "video_froze", list);
                                        strA0x = AbstractC22354AkF.A0x(lt2, 2132032426);
                                        str2 = "video_av_sync";
                                        list.add(LT2.A01(lt2, strA0x, str2, false));
                                        Collections.shuffle(list);
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                        }
                                        break;
                                    }
                                }
                                break;
                        }
                        viewGroup.addView(LT2.A01(lt2, AbstractC22354AkF.A0x(lt2, 2132032424), "something_else", false));
                    }
                    lt2.A02 = view5;
                    i = -831102801;
                }
                C0DX.A0B(i, iA053);
                return;
            case 2:
                iA05 = C0DX.A05(-702641484);
                LT2 lt22 = (LT2) this.A01;
                if (lt22.A04 == null) {
                    i3 = 1978382897;
                } else {
                    View view7 = lt22.A03;
                    str = "migColorScheme";
                    if (view7 != null) {
                        view7.setBackgroundResource(C01903.options_button_background);
                        View view8 = lt22.A03;
                        if (view8 != null && (textViewA0D2 = ECF.A0D(view8, R.id._name_removed__res_0x7f0b1009)) != null) {
                            MigColorScheme migColorScheme3 = lt22.A06;
                            if (migColorScheme3 != null) {
                                AbstractC22355AkG.A16(textViewA0D2, migColorScheme3);
                            }
                        }
                    }
                    View view9 = (View) this.A00;
                    lt22.A03 = view9;
                    lt22.A0A = this.A02;
                    TextView textViewA0D4 = ECF.A0D(view9, R.id._name_removed__res_0x7f0b1009);
                    if (textViewA0D4 != null) {
                        MigColorScheme migColorScheme4 = lt22.A06;
                        if (migColorScheme4 != null) {
                            textViewA0D4.setTextColor(migColorScheme4.BOd());
                        }
                    }
                    view9.setBackgroundResource(C01903.options_button_background_selected);
                    if (!C24750yX.areEqual(lt22.A0A, "something_else")) {
                        String str4 = lt22.A0A;
                        if (C24750yX.areEqual(str4, "other_accessibility") || C24750yX.areEqual(str4, "other_messaging") || C24750yX.areEqual(str4, "other_unwanted_call")) {
                            FragmentActivity activity2 = lt22.getActivity();
                            if (activity2 != null && activity2.getWindow() != null && (activity = lt22.getActivity()) != null && (window = activity.getWindow()) != null) {
                                window.setSoftInputMode(16);
                            }
                            LT2.A02(lt22);
                            AbstractC36438HSt.A1A(lt22.A07);
                            FbEditText fbEditText = lt22.A07;
                            if (fbEditText != null) {
                                MigColorScheme migColorScheme5 = lt22.A06;
                                if (migColorScheme5 != null) {
                                    AbstractC22355AkG.A16(fbEditText, migColorScheme5);
                                }
                            }
                            FbEditText fbEditText2 = lt22.A07;
                            if (fbEditText2 != null) {
                                fbEditText2.requestFocus();
                            }
                            FbEditText fbEditText3 = lt22.A07;
                            if (fbEditText3 != null) {
                                C48778Naq.A00(fbEditText3, lt22, 15);
                            }
                            ((InputMethodManager) C273418w.A0D(lt22.A0D)).showSoftInput(lt22.A07, 1);
                        } else {
                            LT2.A03(lt22);
                        }
                        i3 = 851556667;
                    }
                }
                C0DX.A0B(i3, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-1312467562);
                PaymentIRISNotificationBanner paymentIRISNotificationBanner = (PaymentIRISNotificationBanner) this.A00;
                String str5 = this.A02;
                C6UO c6uo = (C6UO) paymentIRISNotificationBanner.A00.get();
                MZp mZpA04 = C45074LNr.A04("custom");
                mZpA04.A05("iris_banner_click");
                mZpA04.A01(MLA.A0X);
                c6uo.A06(mZpA04);
                ((MZF) paymentIRISNotificationBanner.A01.get()).A01(SY0.A0K, MG5.P2P, str5);
                i3 = -1574995181;
                C0DX.A0B(i3, iA05);
                return;
            default:
                iA05 = C0DX.A05(2009916519);
                ((OYF) this.A01).Chf(this.A02);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:GiftBoxOverlayComponent.onLidPopped");
                }
                i3 = -835943479;
                C0DX.A0B(i3, iA05);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public ViewOnClickListenerC48819NbW(Object obj, Object obj2, String str, int i) {
        this.f2838$t = i;
        this.A02 = str;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
