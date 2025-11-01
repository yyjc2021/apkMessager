package p000X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.SeekBarPreviewThumbnailPlugin;
import com.facebook.video.plugins.SoundTogglePlugin;
import com.facebook.video.plugins.Video360NuxAnimationPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.HUz */
/* loaded from: classes8.dex */
public abstract class AbstractC36482HUz extends HV0 implements InterfaceC162907ja {
    public ViewGroup A00;
    public ViewGroup A01;
    public NMA A02;
    public PlayerOrigin A03;
    public C167227rv A04;
    public C6J9 A05;
    public C6IC A06;
    public L6R A07;
    public L6Q A08;
    public AnonymousClass899 A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final Queue A0K;
    public final List A0L;
    public volatile C6I3 A0M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC36482HUz(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0K = new LinkedList();
        this.A0L = new ArrayList();
        this.A0I = C273518x.A00(65727);
        this.A0J = C273518x.A00(66885);
    }

    public static View A04(Object obj, int i) {
        View viewFindViewById = ((View) obj).findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        viewFindViewById.setVisibility(8);
        return viewFindViewById;
    }

    public C6J9 A0E() {
        if (this.A0B) {
            return this.A05;
        }
        L6R l6r = this.A07;
        if (l6r != null) {
            return l6r.BB3();
        }
        return null;
    }

    public EnumC39803IvA A0F() {
        return this instanceof C39157IhZ ? EnumC39803IvA.A04 : EnumC39803IvA.A02;
    }

    public String A0G() {
        return this instanceof C39153IhT ? "VideoPlayButtonPlugin" : this instanceof C39152IhS ? "VideoMuteVolumePlugin" : this instanceof C39148IhO ? "VideoDurationPlugin" : this instanceof C39149IhP ? "EmptyVideoPlugin" : this instanceof Video360NuxAnimationPlugin ? "Video360NuxAnimationPlugin" : this instanceof SoundTogglePlugin ? "SoundTogglePlugin" : this instanceof C39157IhZ ? "SinglePlayIconPlugin" : this instanceof SeekBarPreviewThumbnailPlugin ? "SeekBarPreviewThumbnailPlugin" : this instanceof LoadingSpinnerPlugin ? "LoadingSpinnerPlugin" : this instanceof C39158Ihb ? "DebugConsolePlugin" : this instanceof AbstractC39151IhR ? "ClickToPlayPlugin" : this instanceof C39154IhV ? "AnimatedGifPlayButtonPlugin" : this instanceof C39156IhY ? "MediaSyncVideoSyncPlugin" : this instanceof C39150IhQ ? "MediaSyncExternalPlugin" : this instanceof C39155IhW ? "InboxAdsPostClickVideoSoundTogglePlugin" : "InboxAdsPostClickPlayPauseControlsPlugin";
    }

    public void A0H() {
        ViewParent parent;
        AbstractC36439HSu.A19(this);
        while (true) {
            Queue queue = this.A0K;
            if (queue.isEmpty()) {
                this.A00 = null;
                break;
            }
            View view = (View) queue.poll();
            ViewGroup viewGroup = this.A01;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            } else {
                A0f("mPluginContainer", "detachInternal");
            }
            if (view != null && (parent = view.getParent()) != null) {
                ((ViewGroup) parent).removeView(view);
            }
            ViewGroup viewGroup2 = this.A00;
            if (viewGroup2 == null) {
                A0f("mChildContainer", "detachInternal");
                break;
            }
            viewGroup2.addView(view);
        }
        this.A01 = null;
        this.A0C = false;
    }

    public void A0I() {
    }

    public void A0J() {
    }

    public void A0K() {
        if ((this instanceof LoadingSpinnerPlugin) || (this instanceof C39157IhZ)) {
            A0M();
            this.A08 = null;
        }
    }

    public void A0L() {
        A0M();
        A0O();
        this.A04 = null;
        this.A05 = null;
        this.A03 = null;
        this.A0M = null;
        this.A09 = null;
        this.A08 = null;
        this.A0B = false;
        this.A0E = false;
        this.A0H = false;
    }

    public void A0M() {
        AbstractC131876Iq.A00(null, this.A06, this.A0L);
        this.A06 = null;
    }

    public void A0N() {
    }

    public void A0O() {
        A0N();
        this.A0A = null;
    }

    @Deprecated(message = "")
    public final void A0P() {
        if (this.A0G) {
            A0K();
            this.A0G = false;
        }
    }

    public final void A0Q() {
        C02M.A07("%s.unload", AbstractC34521e6.A01(this), 1009278283);
        try {
            A0N();
            AbstractC131876Iq.A00(null, this.A06, this.A0L);
            this.A0E = false;
            this.A08 = null;
            this.A07 = null;
            C02M.A00(1415317320);
        } catch (Throwable th) {
            C02M.A00(-687283988);
            throw th;
        }
    }

    @Deprecated(message = "")
    public final void A0R() {
        if (this.A0H) {
            if (this.A0G) {
                A0P();
            }
            A0M();
            this.A08 = null;
            this.A07 = null;
            A0O();
            this.A0E = false;
            this.A0F = false;
            this.A0H = false;
        }
    }

    public void A0S(ViewGroup viewGroup) {
        if (this.A0C) {
            if (viewGroup != this.A01) {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s %s", A0G(), "has already been attached to a RichVideoPlayer");
                C24750yX.A0C(strLocaleSafe);
                throw AnonymousClass001.A0P(strLocaleSafe);
            }
            return;
        }
        this.A01 = viewGroup;
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            removeView(childAt);
            if (this instanceof VideoPlugin) {
                viewGroup.addView(childAt, 0);
            } else {
                viewGroup.addView(childAt, -1);
            }
            this.A0K.add(childAt);
        }
        this.A00 = this;
        this.A0C = true;
    }

    public void A0T(C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899) {
        C24750yX.A0G(c167227rv, 0);
        AbstractC22363AkO.A1U(playerOrigin, c6i3, c6j9, c6ic);
        C24750yX.A0G(anonymousClass899, 5);
        this.A04 = c167227rv;
        A0U(c6i3, playerOrigin, c6j9, c6ic, l6q, anonymousClass899);
    }

    @Deprecated(message = "")
    public void A0U(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899) {
        A0e(c6ic);
        this.A08 = l6q;
        this.A09 = anonymousClass899;
        this.A05 = c6j9;
        this.A03 = playerOrigin;
        this.A0M = c6i3;
        this.A0B = true;
        this.A0D = false;
        this.A0A = c6j9.A03();
        A0X(c6j9);
        AbstractC131876Iq.A00(this.A06, null, this.A0L);
        this.A0E = true;
        this.A0H = true;
    }

    @Deprecated(message = "")
    public final void A0V(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9, L6Q l6q) {
        if (this.A0H && this.A08 == l6q && this.A07 == null && playerOrigin == this.A03) {
            if ((c6j9 != null ? c6j9.A03() : null) == this.A0A) {
                return;
            }
        }
        this.A08 = l6q;
        this.A07 = null;
        this.A03 = playerOrigin;
        this.A0M = c6i3;
        if (!this.A0F) {
            A0W(c6j9);
            this.A0F = true;
            this.A0A = c6j9 != null ? c6j9.A03() : null;
        }
        A0X(c6j9);
        AbstractC131876Iq.A00(this.A06, null, this.A0L);
        this.A0A = c6j9 != null ? c6j9.A03() : null;
        this.A0H = true;
    }

    public void A0W(C6J9 c6j9) {
    }

    public void A0X(C6J9 c6j9) {
        if (c6j9 != null) {
            A0d(c6j9, true);
        }
    }

    @Deprecated(message = "")
    public void A0Y(C6J9 c6j9) {
        A0N();
        A0d(c6j9, true);
    }

    public void A0Z(C6J9 c6j9, C6IC c6ic, L6Q l6q) {
        if (this instanceof LoadingSpinnerPlugin) {
            LoadingSpinnerPlugin loadingSpinnerPlugin = (LoadingSpinnerPlugin) this;
            loadingSpinnerPlugin.A0e(c6ic);
            ((AbstractC36482HUz) loadingSpinnerPlugin).A08 = l6q;
            if (C18N.A1X(C1070450z.A00((C1070450z) C273418w.A0D(loadingSpinnerPlugin.A05)), 36311380097960995L)) {
                return;
            }
            LoadingSpinnerPlugin.A00(loadingSpinnerPlugin, false);
            return;
        }
        if (!(this instanceof C39157IhZ)) {
            String str = this.A0A;
            String strA03 = c6j9.A03();
            if (C24750yX.areEqual(str, strA03)) {
                return;
            }
            A0d(c6j9, false);
            this.A0A = strA03;
            return;
        }
        C39157IhZ c39157IhZ = (C39157IhZ) this;
        ((AbstractC36482HUz) c39157IhZ).A08 = l6q;
        if (c6j9.A03.A2C) {
            c39157IhZ.A0e(c6ic);
            return;
        }
        c39157IhZ.A0e(c6ic);
        if (l6q != null) {
            FbUserSession fbUserSession = c6j9.A01;
            C24750yX.A0B(fbUserSession);
            c39157IhZ.A0i(fbUserSession, null, l6q.B6L());
        }
    }

    @Deprecated(message = "")
    public final void A0a(C6J9 c6j9, C6IC c6ic, L6Q l6q) {
        if (this.A0H) {
            A0Z(c6j9, c6ic, l6q);
            this.A0A = c6j9.A03();
            this.A0G = true;
        }
    }

    public final void A0b(C6J9 c6j9, L6R l6r, L6Q l6q) {
        Object obj;
        if (c6j9 != null) {
            C02M.A07("%s.load", AbstractC34521e6.A01(this), 1193126659);
            try {
                this.A0D = false;
                this.A08 = l6q;
                this.A07 = l6r;
                if (!this.A0E && c6j9.A02("LogContext") != null && (c6j9.A02("LogContext") instanceof NMA)) {
                    NMA nma = (NMA) c6j9.A02("LogContext");
                    String strA0G = A0G();
                    C47645Mlo c47645Mlo = null;
                    if (nma == null) {
                        obj = null;
                    } else {
                        obj = nma.A00;
                        c47645Mlo = nma.A03;
                    }
                    NMA nma2 = new NMA(c47645Mlo, nma, obj, strA0G);
                    this.A02 = nma2;
                    AbstractC47004MaQ.A00(nma2, 86, -2);
                }
                A0d(c6j9, !this.A0E);
                if (!this.A0E) {
                    AbstractC131876Iq.A00(this.A06, null, this.A0L);
                }
                this.A0E = true;
                this.A0H = true;
                C02M.A00(428845952);
            } catch (Throwable th) {
                C02M.A00(-722291004);
                throw th;
            }
        }
    }

    public final void A0c(C6J9 c6j9, L6R l6r, L6Q l6q) {
        C02M.A07("%s.reload", AbstractC34521e6.A01(this), 121507422);
        try {
            this.A0D = false;
            this.A08 = l6q;
            this.A07 = l6r;
            AbstractC131876Iq.A00(this.A06, null, this.A0L);
            A0Y(c6j9);
            this.A0E = true;
            C02M.A00(1254109211);
        } catch (Throwable th) {
            C02M.A00(-2100039854);
            throw th;
        }
    }

    public void A0d(C6J9 c6j9, boolean z) {
    }

    public void A0e(C6IC c6ic) {
        C6IC c6ic2 = this.A06;
        if (c6ic != c6ic2) {
            AbstractC131876Iq.A00(c6ic, c6ic2, this.A0L);
            this.A06 = c6ic;
        }
    }

    public final void A0f(String str, String str2) {
        String str3;
        L6Q l6q = this.A08;
        String string = "NA";
        if (l6q != null) {
            string = l6q.B6J().toString();
            str3 = l6q.B6N().value;
        } else {
            str3 = "NA";
        }
        PlayerOrigin playerOrigin = this.A03;
        if (playerOrigin != null) {
            string = playerOrigin.toString();
        }
        C273418w.A06(this.A0I).DBR("RichVideoPlayerPlugin", StringFormatUtil.formatStrLocaleSafe("[%s]%s is null when calling %s(), isAttached: %s, isInitialized: %s, Player Origin: %s, Player Format: %s", A0G(), str, str2, String.valueOf(this.A0C), String.valueOf(this.A0E), string, str3));
    }

    public final void A0g(AbstractC1521779z... abstractC1521779zArr) {
        for (AbstractC1521779z abstractC1521779z : abstractC1521779zArr) {
            if (abstractC1521779z != null) {
                this.A0L.add(abstractC1521779z);
            }
        }
    }

    public final void A0h(AbstractC1521779z... abstractC1521779zArr) {
        for (AbstractC1521779z abstractC1521779z : abstractC1521779zArr) {
            if (abstractC1521779z != null) {
                this.A0L.remove(abstractC1521779z);
            }
        }
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        String string;
        String string2;
        C24750yX.A0G(c6g2, 0);
        String strA1D = AbstractC10760Rg.A1D(AbstractC93724aA.A00(1221), this.A0E);
        String strA1D2 = AbstractC10760Rg.A1D(";attached=", this.A0C);
        String strA1D3 = AbstractC10760Rg.A1D(";bound=", this.A0G);
        String strA1D4 = AbstractC10760Rg.A1D(";disabled=", this.A0D);
        String strA1D5 = AbstractC10760Rg.A1D(";mounted=", this.A0H);
        String strA0G = A0G();
        c6g2.A05(strA0G, "PluginState", AbstractC10760Rg.A12(strA1D, strA1D2, strA1D3, strA1D4, strA1D5));
        AbstractC40458JFb.A00(this, c6g2, strA0G);
        L6R l6r = this.A07;
        String string3 = l6r != null ? C18O.A0Y(l6r).toString() : null;
        String str = "";
        if (string3 == null) {
            string3 = "";
        }
        c6g2.A05(strA0G, "RichVideoPlayer", string3);
        L6Q l6q = this.A08;
        if (l6q == null || (string = C18O.A0Y(l6q).toString()) == null) {
            string = "";
        }
        c6g2.A05(strA0G, "PlaybackController", string);
        C6IC c6ic = this.A06;
        if (c6ic != null && (string2 = C18O.A0Y(c6ic).toString()) != null) {
            str = string2;
        }
        c6g2.A05(strA0G, "EventBus", str);
        Iterator it = this.A0L.iterator();
        while (it.hasNext()) {
            c6g2.A05(strA0G, "EventSubscriber", ((HVH) it.next()).A05().getSimpleName());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC36482HUz(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
