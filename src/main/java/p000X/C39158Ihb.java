package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ihb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39158Ihb extends AbstractC36482HUz {
    public static final Set A09 = ECG.A18(new String[]{"Stalls", "Streaming"});
    public Window.OnFrameMetricsAvailableListener A00;
    public final Activity A01;
    public final Handler A02;
    public final C273418w A03;
    public final C273418w A04;
    public final FbTextView A05;
    public final HandlerC37148HjS A06;
    public final Map A07;
    public final Map A08;

    public C39158Ihb(Context context) {
        super(context, null, 0);
        this.A08 = AnonymousClass001.A0w();
        this.A07 = AnonymousClass001.A0w();
        this.A02 = AnonymousClass001.A09();
        this.A03 = AbstractC93734aB.A0W();
        this.A04 = C273318u.A00(98485);
        A0D(C01932._name_removed__res_0x7f1e0182);
        this.A01 = A00(context);
        this.A05 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b0667);
        C39140IhC.A03(this, 53);
        C39140IhC.A03(this, 52);
        HandlerC37148HjS handlerC37148HjS = new HandlerC37148HjS(Looper.getMainLooper());
        handlerC37148HjS.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = handlerC37148HjS;
    }

    private final Activity A00(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C39158Ihb c39158Ihb) {
        boolean z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map = c39158Ihb.A08;
        Object obj = map.get("Streaming");
        if (obj != null) {
            z = obj.equals("RTC");
        }
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            String strA0c = AnonymousClass001.A0c(strA0h, map);
            if (!C24750yX.areEqual(strA0h, "Stream Type") || !C24750yX.areEqual(strA0c, "stream")) {
                if (!C24750yX.areEqual(strA0h, "Version") || !C24750yX.areEqual(strA0c, "old_api_exo")) {
                    if (!z || A09.contains(strA0h)) {
                        if (C24750yX.areEqual(strA0h, "Color")) {
                            if (strA0c != null && strA0c.length() != 0) {
                                try {
                                    c39158Ihb.A05.setTextColor(Color.parseColor(strA0c));
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                        } else if (c39158Ihb.A02(strA0h) && strA0c != null && strA0c.length() != 0) {
                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s=%s", strA0h, strA0c);
                            C24750yX.A0C(strLocaleSafe);
                            arrayListA0t.add(strLocaleSafe);
                        }
                    }
                }
            }
        }
        L6R l6r = ((AbstractC36482HUz) c39158Ihb).A07;
        if (l6r != null && !C273418w.A0K(c39158Ihb.A04)) {
            L6Q l6qB5z = l6r.B5z();
            int iAWo = l6qB5z != null ? l6qB5z.AWo() : 0;
            RichVideoPlayer richVideoPlayer = (RichVideoPlayer) l6r;
            C51056OjJ c51056OjJ = richVideoPlayer.A05;
            int iA0F = AbstractC36435HSq.A0F(c51056OjJ != null ? c51056OjJ.A09.Acd() : -1, iAWo, 0);
            C51056OjJ c51056OjJ2 = richVideoPlayer.A05;
            int iA0F2 = AbstractC36435HSq.A0F(c51056OjJ2 != null ? c51056OjJ2.A09.AZv() : -1, iAWo, 0);
            C51056OjJ c51056OjJ3 = richVideoPlayer.A05;
            int iA0F3 = AbstractC36435HSq.A0F(c51056OjJ3 != null ? c51056OjJ3.A09.BN6() : -1, iAWo, 0);
            C51056OjJ c51056OjJ4 = richVideoPlayer.A05;
            String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("%s=%sms, %s=%sms, %s=%sms, %s=%sms", "Buf", Integer.valueOf(iA0F), "Aud", Integer.valueOf(iA0F2), "Vid", Integer.valueOf(iA0F3), "Lat", Integer.valueOf(Math.max(0, (int) ((c51056OjJ4 != null ? c51056OjJ4.A09.AwU() : 0L) - iAWo))));
            C24750yX.A0C(strLocaleSafe2);
            arrayListA0t.add(strLocaleSafe2);
        }
        Map map2 = c39158Ihb.A07;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0v2 = C18O.A0v(map2);
        while (itA0v2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(itA0v2);
            if (c39158Ihb.A02(strA0h2)) {
                sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%s=%s ", strA0h2, map2.get(strA0h2)));
            }
        }
        arrayListA0t.add(C24750yX.A03(sbA0k));
        FbTextView fbTextView = c39158Ihb.A05;
        fbTextView.setVisibility(AbstractC36437HSs.A04(arrayListA0t.isEmpty() ? 1 : 0));
        fbTextView.setText(AbstractC29281Ij.A06("\n", C07260Aa.A00(arrayListA0t)));
    }

    private final boolean A02(String str) {
        return !C273418w.A0K(this.A04) || C24750yX.areEqual(str, "Format") || C24750yX.areEqual(str, "mos") || C24750yX.areEqual(str, "csvqm") || C24750yX.areEqual(str, "uuMos") || C24750yX.areEqual(str, "uumos_cs");
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        Activity activity;
        Window window;
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = this.A00;
        if (onFrameMetricsAvailableListener != null && (activity = this.A01) != null && (window = activity.getWindow()) != null) {
            window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
        }
        this.A00 = null;
        this.A08.clear();
        this.A07.clear();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        Window window;
        C24750yX.A0G(c6j9, 0);
        if (z) {
            Map map = this.A07;
            map.put("RVP", AbstractC18990nK.A00(((AbstractC36482HUz) this).A07));
            try {
                L6Q l6q = ((AbstractC36482HUz) this).A08;
                if (l6q != null) {
                    map.put("VP", AbstractC18990nK.A00(Integer.valueOf(l6q.BNS())));
                }
                VideoPlayerParams videoPlayerParams = c6j9.A03;
                map.put("vid", videoPlayerParams != null ? videoPlayerParams.A0u : null);
                L6Q l6q2 = ((AbstractC36482HUz) this).A08;
                if (l6q2 != null) {
                    map.put("playerOrigin", l6q2.B6J().toString());
                }
            } catch (NullPointerException unused) {
            }
            C273418w.A07(this.A03).A06(new KTH(this));
        }
        if (this.A00 == null) {
            K17 k17 = new K17(this);
            this.A00 = k17;
            Activity activity = this.A01;
            if (activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.addOnFrameMetricsAvailableListener(k17, this.A02);
        }
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        AbstractC40458JFb.A00(this.A05, c6g2, "DebugConsole");
    }
}
