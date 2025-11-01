package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.messaging.business.inboxads.postclick.content.video.InboxAdsPostClickVideoSeekBarPlugin;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.FullscreenSeekBarPlugin;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ihz */
/* loaded from: classes8.dex */
public abstract class AbstractC39178Ihz extends AbstractC39159Ihd implements InterfaceC44344Kv5 {
    public static final float[] A0R = new float[0];
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Drawable A05;
    public SeekBar A06;
    public FbTextView A07;
    public FbTextView A08;
    public VideoPlayerParams A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public C40690JOh A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C115545c3 A0L;
    public final HandlerC37149HjT A0M;
    public final Map A0N;
    public final InterfaceC89054Dg A0O;
    public final C40457JFa A0P;
    public final C33994FzZ A0Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC39178Ihz(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        HandlerC37149HjT handlerC37149HjT = new HandlerC37149HjT(Looper.getMainLooper());
        handlerC37149HjT.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0M = handlerC37149HjT;
        this.A0D = -1;
        this.A0E = -1;
        this.A00 = -1;
        this.A0F = -1;
        this.A02 = -1;
        this.A03 = 4;
        this.A0N = AnonymousClass001.A0w();
        this.A0L = (C115545c3) C272118f.A01(66680);
        this.A0Q = (C33994FzZ) C272118f.A01(98837);
        this.A0J = AbstractC165607oQ.A0O();
        this.A0P = (C40457JFa) AbstractC272018e.A05(114943);
        this.A0K = C273518x.A00(66885);
        this.A0H = C273318u.A00(147508);
        this.A0I = C273518x.A00(147584);
        this.A0O = new K54(this, 1);
        A0D(this instanceof C39144IhK ? C01932._name_removed__res_0x7f1e07eb : this instanceof C39143IhH ? C01932._name_removed__res_0x7f1e024b : this instanceof FullscreenSeekBarPlugin ? C01932._name_removed__res_0x7f1e0252 : this instanceof C39142IhG ? C01932._name_removed__res_0x7f1e06c3 : C01932._name_removed__res_0x7f1e02a6);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        A0n(fbUserSessionA08);
        if (this instanceof InboxAdsPostClickVideoSeekBarPlugin) {
            SeekBar seekBar = this.A06;
            if (seekBar != null) {
                seekBar.setThumb(getContext().getDrawable(C01903.inbox_ads_video_seek_bar_scrubber));
            }
        } else {
            SeekBar seekBar2 = this.A06;
            this.A05 = seekBar2 != null ? seekBar2.getThumb() : null;
        }
        A0j();
        A0m(fbUserSessionA08);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        A0k(0);
        this.A0M.removeMessages(2);
        this.A01 = 0;
        this.A04 = 0;
        this.A0A = false;
        this.A0B = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0142  */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) {
        float[] fArr;
        VideoPlayerParams videoPlayerParams;
        C89D c89d;
        int i;
        TextPaint paint;
        PlayerOrigin playerOrigin;
        String string;
        BaseModelWithTree baseModelWithTreeA0M;
        C24750yX.A0G(c6j9, 0);
        VideoPlayerParams videoPlayerParams2 = c6j9.A03;
        this.A09 = videoPlayerParams2;
        c6j9.A02("GraphQLStoryProps");
        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c6j9.A02("GraphQLMedia");
        if (baseModelWithTree != null && (baseModelWithTreeA0M = baseModelWithTree.A0M(C56524SCg.class, 106164915, 482887193)) != null) {
            baseModelWithTreeA0M.A0T(3355);
        }
        c6j9.A02("GraphQLStoryProps");
        SeekBar seekBar = this.A06;
        ImmutableMap immutableMap = c6j9.A04;
        if (z) {
            if (immutableMap != null) {
                String strA00 = AbstractC93724aA.A00(840);
                if (immutableMap.containsKey(strA00)) {
                    Object obj = immutableMap.get(strA00);
                    if (obj instanceof Integer) {
                        this.A04 = AnonymousClass001.A01(obj);
                    }
                }
            }
            A0k(0);
            FbTextView fbTextView = this.A07;
            if (fbTextView != null) {
                fbTextView.setFocusable(true);
            }
            FbTextView fbTextView2 = this.A08;
            if (fbTextView2 != null) {
                fbTextView2.setFocusable(true);
            }
            if (seekBar != null) {
                seekBar.setFocusable(true);
            }
            this.A0A = true;
        }
        if (immutableMap != null && immutableMap.containsKey("TrimStartPosition") && immutableMap.containsKey("TrimEndPosition")) {
            Object obj2 = immutableMap.get("TrimStartPosition");
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Int");
            this.A00 = AnonymousClass001.A01(obj2);
            Object obj3 = immutableMap.get("TrimEndPosition");
            C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Int");
            this.A0F = AnonymousClass001.A01(obj3);
        }
        int i2 = this.A00;
        int i3 = i2 != -1 ? this.A0F - i2 : videoPlayerParams2.A0O;
        if (i3 > 0) {
            if (i3 < 500 && (playerOrigin = ((AbstractC36482HUz) this).A03) != null && (string = playerOrigin.toString()) != null && AbstractC18130li.A0V(string, "fb_shorts_profile_viewer", false)) {
                i3 *= SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            }
            this.A01 = i3;
            String strA0N = AbstractC10760Rg.A0N(AbstractC203959mG.A00(i3), '-');
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            FbTextView fbTextView3 = this.A08;
            if (fbTextView3 != null && (paint = fbTextView3.getPaint()) != null) {
                paint.getTextBounds(strA0N, 0, strA0N.length(), rectA0Y);
            }
            int iWidth = rectA0Y.width() + 5;
            FbTextView fbTextView4 = this.A07;
            if (fbTextView4 != null) {
                fbTextView4.setMinWidth(iWidth);
            }
            FbTextView fbTextView5 = this.A08;
            if (fbTextView5 != null) {
                fbTextView5.setMinWidth(iWidth);
            }
            if (seekBar != null && ((this instanceof C39144IhK) || (this instanceof C39142IhG))) {
                seekBar.setMax(i3);
            }
        }
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        A0o(fbUserSession, true);
        if (immutableMap != null) {
            Object obj4 = immutableMap.get("PlayerBehaviors");
            if (!(obj4 instanceof C89D) || (c89d = (C89D) obj4) == null || (i = videoPlayerParams2.A0O) <= 0) {
                fArr = A0R;
            } else {
                long[] jArr = (long[]) c89d.A00(C89F.A0A);
                boolean zA1U = AnonymousClass001.A1U(c89d.A00(C89F.A04));
                int length = jArr.length;
                if (zA1U) {
                    length++;
                }
                fArr = new float[length];
                for (int i4 = 0; i4 < length; i4++) {
                    fArr[i4] = jArr[i4] / i;
                }
                if (zA1U) {
                    fArr[length - 1] = 1.0f;
                }
            }
        }
        EnumC39802Iv9 enumC39802Iv9 = EnumC39802Iv9.A04;
        C6J9 c6j9A0E = A0E();
        if (c6j9A0E != null && (videoPlayerParams = c6j9A0E.A03) != null) {
            int i5 = videoPlayerParams.A0O;
            if (Integer.valueOf(i5) != null && i5 > 0) {
                synchronized (C189148vf.A00) {
                }
            }
        }
        Map map = this.A0N;
        map.put(enumC39802Iv9, fArr);
        Iterator itA0u = C18O.A0u(map);
        int length2 = 0;
        while (itA0u.hasNext()) {
            length2 += ((float[]) itA0u.next()).length;
        }
        float[] fArr2 = new float[length2];
        Iterator itA0u2 = C18O.A0u(map);
        int i6 = 0;
        while (itA0u2.hasNext()) {
            float[] fArr3 = (float[]) itA0u2.next();
            int length3 = fArr3.length;
            System.arraycopy(fArr3, 0, fArr2, i6, length3);
            i6 += length3;
        }
        if (length2 > 1) {
            Arrays.sort(fArr2);
        }
        SeekBar seekBar2 = this.A06;
        if (seekBar2 != null) {
            seekBar2.post(new KX6(seekBar2, this, fArr2));
        }
    }

    public void A0j() {
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        A0g(new C39141IhD(fbUserSessionA0H, this, 9), C39140IhC.A00(this, 58), C39140IhC.A00(this, 59), new C39141IhD(fbUserSessionA0H, this, 7), C39140IhC.A00(this, 57));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0k(int i) {
        FbTextView fbTextView = this.A07;
        int i2 = 8;
        if (fbTextView != null) {
            if (this instanceof C39144IhK) {
                C39144IhK c39144IhK = (C39144IhK) this;
                int i3 = c39144IhK.A0L.A00(c39144IhK.A0H, c39144IhK.A03) ? i : 8;
                fbTextView.setVisibility(i3);
            }
        }
        FbTextView fbTextView2 = this.A08;
        if (fbTextView2 != null) {
            if (this instanceof C39144IhK) {
                C39144IhK c39144IhK2 = (C39144IhK) this;
                if (!c39144IhK2.A0L.A00(c39144IhK2.A0H, c39144IhK2.A03)) {
                    i2 = i;
                }
                fbTextView2.setVisibility(i2);
            } else {
                if (!(this instanceof InboxAdsPostClickVideoSeekBarPlugin)) {
                }
                fbTextView2.setVisibility(i2);
            }
        }
        SeekBar seekBar = this.A06;
        if (seekBar != null) {
            seekBar.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0l(int i, int i2) {
        String strA0N;
        TextView textView;
        String str;
        if (this instanceof C39143IhH) {
            C39143IhH c39143IhH = (C39143IhH) this;
            if (i2 <= 0 || i < 0) {
                return;
            }
            SeekBar seekBar = ((AbstractC39178Ihz) c39143IhH).A06;
            if (seekBar != null) {
                Rect rectA0J = AbstractC36436HSr.A0J(seekBar.getThumb());
                int thumbOffset = ((rectA0J.right + rectA0J.left) >> 1) + seekBar.getThumbOffset();
                TextView textView2 = c39143IhH.A01;
                str = "currentTimeView";
                if (textView2 != null) {
                    ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                    if (layoutParams == null) {
                        throw AnonymousClass001.A0R("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    TextView textView3 = c39143IhH.A01;
                    if (textView3 != null) {
                        marginLayoutParams.leftMargin = Math.max(0, thumbOffset - (textView3.getWidth() >> 1));
                        textView2.setLayoutParams(marginLayoutParams);
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            strA0N = AbstractC203959mG.A00(i);
            textView = c39143IhH.A01;
            if (textView == null) {
                str = "currentTimeView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        } else {
            if (i2 <= 0 || i < 0) {
                return;
            }
            int i3 = i2 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            int i4 = i / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            int i5 = i3 - i4;
            if (i4 == this.A0D && i5 == this.A0E) {
                return;
            }
            this.A0D = i4;
            this.A0E = i5;
            String strA00 = AbstractC203959mG.A00(i4 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            strA0N = AbstractC10760Rg.A0N(AbstractC203959mG.A00(AbstractC22355AkG.A04(i5)), '-');
            C24750yX.A0G(strA00, 0);
            if (this instanceof C39144IhK) {
                C39144IhK c39144IhK = (C39144IhK) this;
                if (c39144IhK.A0L.A00(c39144IhK.A0H, c39144IhK.A03)) {
                    FbTextView fbTextView = this.A07;
                    if (fbTextView != null) {
                        fbTextView.setText(strA00);
                        fbTextView.setVisibility(0);
                    }
                }
                textView = this.A08;
                if (textView == null) {
                    return;
                }
            }
        }
        textView.setText(strA0N);
    }

    public void A0m(FbUserSession fbUserSession) {
        SeekBar seekBar = this.A06;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new C42271K1c(AbstractC36439HSu.A0H(this), this));
            seekBar.setOnTouchListener(ViewOnTouchListenerC42253K0k.A00);
        }
    }

    public void A0n(FbUserSession fbUserSession) {
        FbTextView fbTextView = (FbTextView) findViewById(R.id._name_removed__res_0x7f0b0781);
        if (fbTextView != null) {
            this.A07 = fbTextView;
        }
        FbTextView fbTextView2 = (FbTextView) findViewById(R.id._name_removed__res_0x7f0b12d3);
        if (fbTextView2 != null) {
            this.A08 = fbTextView2;
        }
        this.A06 = (SeekBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1409);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0o(FbUserSession fbUserSession, boolean z) {
        boolean zA0D;
        boolean z2;
        int iMin;
        SeekBar seekBar;
        C24750yX.A0G(fbUserSession, 0);
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
        VideoPlayerParams videoPlayerParams = this.A09;
        if (l6q != null) {
            zA0D = l6q.Bbl();
        } else {
            if (anonymousClass899 == null || videoPlayerParams == null) {
                C273418w.A06(this.A0J).softReport("seekBarBasePlugin", "Attempt to update progress bar while the playback controller is null", null);
                return;
            }
            zA0D = anonymousClass899.A0D(((AbstractC36482HUz) this).A03, videoPlayerParams.A0u);
        }
        L6Q l6q2 = ((AbstractC36482HUz) this).A08;
        AnonymousClass899 anonymousClass8992 = ((AbstractC36482HUz) this).A09;
        VideoPlayerParams videoPlayerParams2 = this.A09;
        int iAhp = l6q2 != null ? l6q2.Ahp() : (anonymousClass8992 == null || videoPlayerParams2 == null) ? -1 : anonymousClass8992.A00(((AbstractC36482HUz) this).A03, videoPlayerParams2.A0u);
        int i = this.A01;
        if (!zA0D) {
            z2 = z;
        }
        int i2 = this.A04;
        if (i2 == 0 || iAhp != 0) {
            this.A04 = 0;
        } else {
            iAhp = i2;
        }
        int i3 = this.A00;
        if (i3 != -1 && iAhp != 0) {
            iAhp -= i3;
        }
        if (this.A0B) {
            return;
        }
        if ((!C18N.A1X(C1CO.A08(), 36318746005158293L) || ((seekBar = this.A06) != null && seekBar.getVisibility() == 0)) && this.A0A) {
            A0l(iAhp, i);
            SeekBar seekBar2 = this.A06;
            if (i == 0 || seekBar2 == null) {
                iMin = 0;
            } else {
                int max = seekBar2.getMax();
                iMin = Math.min(Math.max(0, (int) ((iAhp * max) / i)), max);
            }
            SeekBar seekBar3 = this.A06;
            if (seekBar3 != null) {
                if (z2 || seekBar3.getProgress() != iMin) {
                    seekBar3.setProgress(iMin);
                    HandlerC37149HjT handlerC37149HjT = this.A0M;
                    handlerC37149HjT.removeMessages(2);
                    handlerC37149HjT.sendEmptyMessageDelayed(2, this instanceof C39144IhK ? ((C39144IhK) this).A0G : this instanceof C39143IhH ? 42L : this instanceof C39142IhG ? 25L : 1000L);
                }
            }
        }
    }

    @Override // p000X.InterfaceC44344Kv5
    public void D6V(C40690JOh c40690JOh) {
        C24750yX.A0G(c40690JOh, 0);
        this.A0G = c40690JOh;
    }
}
