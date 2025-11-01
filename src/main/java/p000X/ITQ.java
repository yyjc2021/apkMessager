package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JFX A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167227rv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public ITQ() {
        super("DebugOverlayComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C6J9 c6j9 = this.A03;
        C18P.A1K(c44301x5, c6j9);
        AbstractC36439HSu.A1Q(c44301x5, c6j9, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Activity activity;
        C39229Ijy c39229Ijy = (C39229Ijy) obj;
        C167227rv c167227rv = this.A02;
        C6J9 c6j9 = this.A03;
        C6IC c6ic = this.A04;
        PlayerOrigin playerOrigin = this.A00;
        String str = this.A05;
        boolean z = this.A0A;
        boolean z2 = this.A08;
        boolean z3 = this.A09;
        JFX jfx = this.A01;
        boolean z4 = this.A07;
        String str2 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c39229Ijy, c167227rv, c6j9, c6ic);
        AbstractC93744aC.A1L(playerOrigin, 5, jfx);
        C24750yX.A0G(str2, 12);
        String strA03 = c6j9.A03();
        c39229Ijy.A07 = c167227rv;
        c39229Ijy.A0O = z;
        c39229Ijy.A0M = z3;
        c39229Ijy.A0K = z2;
        c39229Ijy.A06 = jfx;
        c39229Ijy.A0N = z4;
        Iterator it = C18O.A0w(str2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!TextUtils.isEmpty(strA0h)) {
                c39229Ijy.A0H.add(AbstractC93744aC.A0r(strA0h));
            }
        }
        c39229Ijy.A0I.set(playerOrigin);
        c39229Ijy.A0J.set(strA03);
        c6ic.Cm7(c39229Ijy.A0C);
        c6ic.Cm7(c39229Ijy.A08);
        c6ic.Cm7(c39229Ijy.A0B);
        C39140IhC c39140IhC = c39229Ijy.A09;
        if (c39140IhC != null) {
            c6ic.Cm7(c39140IhC);
        }
        c6ic.Cm7(c39229Ijy.A0A);
        if (!c39229Ijy.A0M && !c39229Ijy.A0K) {
            AbstractC36439HSu.A19(c39229Ijy);
            if (c39229Ijy.A02 == null && (activity = c39229Ijy.A00) != null) {
                c39229Ijy.A02 = new K16(c39229Ijy);
                Handler handler = c39229Ijy.A01;
                Window window = activity.getWindow();
                Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = c39229Ijy.A02;
                C24750yX.A0K(onFrameMetricsAvailableListener, "null cannot be cast to non-null type android.view.Window.OnFrameMetricsAvailableListener");
                window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
            }
        }
        C167327sI c167327sIA04 = c167227rv.A04();
        if (!z3 && !z2) {
            C24750yX.A0B(c6j9.A01);
            c39229Ijy.A0G("FbGrootPlayer", AbstractC18990nK.A00(c167327sIA04));
            c39229Ijy.A0G("vid", strA03);
            c39229Ijy.A0G("playerOrigin", playerOrigin.toString());
            if (str == null) {
                str = StrictModeDI.empty;
            }
            c39229Ijy.A0G("productKey", str);
        }
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        if (videoPlayerParams != null) {
            C24750yX.A0B(c6j9.A01);
            double d = videoPlayerParams.A01;
            StringBuilder sbA0n = AnonymousClass001.A0n("focus_x:");
            sbA0n.append(d);
            String string = sbA0n.toString();
            double d2 = videoPlayerParams.A02;
            StringBuilder sbA0n2 = AnonymousClass001.A0n("focus_y:");
            sbA0n2.append(d2);
            c39229Ijy.A0G(AbstractC93724aA.A00(909), AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, string, sbA0n2.toString()));
        }
        if (c167327sIA04 != null) {
            c167327sIA04.A1C();
        }
        if (videoPlayerParams == null || !videoPlayerParams.A1M || z2) {
            return;
        }
        C24750yX.A0B(c6j9.A01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("infra:");
        String strA0b = AnonymousClass001.A0b(videoPlayerParams.A0X, sbA0k);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("status:");
        String strA0b2 = AnonymousClass001.A0b(videoPlayerParams.A0Y, sbA0k2);
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        sbA0k3.append("playerState:");
        c39229Ijy.A0G("Broadcast", AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, strA0b, strA0b2, AnonymousClass001.A0b(c167327sIA04 != null ? c167327sIA04.B6L() : "N/A", sbA0k3), AbstractC10760Rg.A1D("isLiveNow:", videoPlayerParams.A1a)));
        Collections.addAll(c39229Ijy.A0G, Arrays.copyOf(new String[]{"Broadcast"}, 1));
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Activity activity;
        C39229Ijy c39229Ijy = (C39229Ijy) obj;
        C6IC c6ic = this.A04;
        C18P.A1J(c39229Ijy, c6ic);
        C02M.A05("GrootPlugin.DebugOverlayComponentSpec.onUnmount", -1309539559);
        try {
            c39229Ijy.A07 = null;
            c39229Ijy.A0O = false;
            c6ic.A0B(c39229Ijy.A0C);
            c39229Ijy.A0J.set(null);
            c39229Ijy.A0I.set(null);
            c6ic.A0B(c39229Ijy.A08);
            c6ic.A0B(c39229Ijy.A0B);
            if (c39229Ijy.A02 != null && (activity = c39229Ijy.A00) != null && c39229Ijy.A01 != null) {
                activity.getWindow().removeOnFrameMetricsAvailableListener(c39229Ijy.A02);
            }
            c39229Ijy.A02 = null;
            C39140IhC c39140IhC = c39229Ijy.A09;
            if (c39140IhC != null) {
                c6ic.A0B(c39140IhC);
            }
            c6ic.A0B(c39229Ijy.A0A);
            C02M.A00(1699744398);
            c39229Ijy.A0E.clear();
            c39229Ijy.A0F.clear();
            c39229Ijy.A0G.clear();
        } catch (Throwable th) {
            C02M.A00(-1341728505);
            throw th;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ITQ itq = (ITQ) c1gb;
                JFX jfx = this.A01;
                JFX jfx2 = itq.A01;
                if (jfx != null) {
                    if (jfx.equals(jfx2)) {
                    }
                } else if (jfx2 != null) {
                    return false;
                }
                C167227rv c167227rv = this.A02;
                C167227rv c167227rv2 = itq.A02;
                if (c167227rv != null) {
                    if (!c167227rv.equals(c167227rv2)) {
                        return false;
                    }
                } else if (c167227rv2 != null) {
                    return false;
                }
                if (this.A07 == itq.A07 && this.A08 == itq.A08 && this.A09 == itq.A09 && this.A0A == itq.A0A) {
                    PlayerOrigin playerOrigin = this.A00;
                    PlayerOrigin playerOrigin2 = itq.A00;
                    if (playerOrigin != null) {
                        if (!playerOrigin.equals(playerOrigin2)) {
                            return false;
                        }
                    } else if (playerOrigin2 != null) {
                        return false;
                    }
                    String str = this.A05;
                    String str2 = itq.A05;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    C6IC c6ic = this.A04;
                    C6IC c6ic2 = itq.A04;
                    if (c6ic != null) {
                        if (!c6ic.equals(c6ic2)) {
                            return false;
                        }
                    } else if (c6ic2 != null) {
                        return false;
                    }
                    C6J9 c6j9 = this.A03;
                    C6J9 c6j92 = itq.A03;
                    if (c6j9 != null) {
                        if (!c6j9.equals(c6j92)) {
                            return false;
                        }
                    } else if (c6j92 != null) {
                        return false;
                    }
                    String str3 = this.A06;
                    String str4 = itq.A06;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C39229Ijy c39229Ijy = new C39229Ijy(context);
        c39229Ijy.A0G = AnonymousClass001.A0x();
        c39229Ijy.A0E = AnonymousClass001.A0w();
        c39229Ijy.A0F = AnonymousClass001.A0w();
        c39229Ijy.A04 = AbstractC93734aB.A0W();
        c39229Ijy.A0I = new AtomicReference(null);
        c39229Ijy.A0J = new AtomicReference(null);
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        C24750yX.A0D(comparator);
        c39229Ijy.A0H = new TreeSet(comparator);
        c39229Ijy.A0D(C01932._name_removed__res_0x7f1e0182);
        c39229Ijy.A05 = AbstractC36436HSr.A0j(c39229Ijy, R.id._name_removed__res_0x7f0b0667);
        c39229Ijy.A03 = AbstractC36436HSr.A0P(c39229Ijy, R.id._name_removed__res_0x7f0b020a);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        c39229Ijy.A0C = new C39141IhD(fbUserSessionA08, c39229Ijy, 4);
        c39229Ijy.A08 = C39140IhC.A00(c39229Ijy, 33);
        c39229Ijy.A0B = new C39141IhD(fbUserSessionA08, c39229Ijy, 3);
        c39229Ijy.A00 = C41116JcP.A00(context, C39229Ijy.A0P);
        c39229Ijy.A09 = C39140IhC.A00(c39229Ijy, 34);
        c39229Ijy.A01 = AnonymousClass001.A09();
        c39229Ijy.A0A = new C39141IhD(fbUserSessionA08, c39229Ijy, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39229Ijy;
    }
}
