package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.util.TriState;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class HWW extends C7Lo {
    public static final C138296dn A0L = new C138296dn();
    public ImageView A00;
    public CallerContext A01;
    public InterfaceC44586Kz6 A02;
    public C2CD A03;
    public C6J9 A04;
    public boolean A05;
    public boolean A06;
    public PointF A07;
    public InterfaceC84623wX A08;
    public String A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final boolean A0I;
    public final C53G A0J;
    public final C39140IhC A0K;

    public HWW(Context context, CallerContext callerContext, InterfaceC44586Kz6 interfaceC44586Kz6) {
        boolean zA1V;
        super(context);
        this.A01 = callerContext;
        this.A02 = interfaceC44586Kz6;
        this.A06 = true;
        this.A0F = C273518x.A00(114998);
        this.A0E = AbstractC93734aB.A0b();
        this.A0G = C27791Ba.A00(context, 147526);
        this.A0B = AbstractC165607oQ.A0O();
        this.A0H = C273518x.A00(66885);
        this.A0A = C273318u.A01(context, 147509);
        this.A0D = C273518x.A00(66520);
        this.A0C = C273318u.A00(49513);
        this.A0J = AbstractC165607oQ.A0E();
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C24750yX.A0D(interfaceC84623wX);
        this.A08 = interfaceC84623wX;
        AbstractC36436HSr.A1R(C39140IhC.A00(this, 47), this);
        this.A0I = ((TriState) AbstractC272018e.A05(66263)).asBoolean(false);
        this.A0K = C39140IhC.A00(this, 46);
        C119055j4 c119055j4 = (C119055j4) C273418w.A0D(this.A0D);
        if (c119055j4.A03) {
            zA1V = c119055j4.A02;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140320805368L);
            c119055j4.A02 = zA1V;
            c119055j4.A03 = true;
        }
        if (zA1V) {
            C39140IhC.A03(this, 49);
        }
        A0g(new C39141IhD(AbstractC93764aE.A08(context), this), C39140IhC.A00(this, 48));
    }

    private final void A00() {
        VideoPlayerParams videoPlayerParams;
        C6J9 c6j9 = this.A04;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || !videoPlayerParams.A1i) {
            return;
        }
        C131276Fw c131276Fw = (C131276Fw) C273418w.A0D(this.A0H);
        C6J9 c6j92 = this.A04;
        if (c6j92 == null) {
            throw AnonymousClass001.A0O();
        }
        c131276Fw.A09(((AbstractC36482HUz) this).A03, c6j92.A03());
    }

    private final void A01() {
        this.A09 = null;
        ImageView imageView = this.A00;
        if (imageView != null) {
            AbstractC1286864n.A05(imageView, AbstractC22352AkD.A0G(this.A0J), C5LL.A02, new ContextChain(this.A01.A01, "i", "video_base_cover_image"));
            this.A03 = null;
        }
        L6R l6r = ((AbstractC36482HUz) this).A07;
        if (l6r == null || !((RichVideoPlayer) l6r).A0H) {
            if (A08()) {
                A0k(false);
            } else {
                A0k(true);
            }
            this.A06 = true;
            this.A04 = null;
        }
    }

    private final void A02(ImageView imageView, C6J9 c6j9) {
        InterfaceC162197iL c53z;
        C2CD c2cdA00 = A0L.A00(c6j9);
        EnumC36520HWx enumC36520HWx = EnumC36520HWx.VIDEO;
        if (c6j9.A02("CanAutoplayByPreviewKey") != null && C18O.A1Y(c6j9.A02("CanAutoplayByPreviewKey"), true)) {
            enumC36520HWx = EnumC36520HWx.VIDEO_PREVIEW;
        }
        Object objA02 = c6j9.A02("CoverImageParamsKey");
        CallerContext callerContext = this.A01;
        String str = this.A09;
        Map map = c6j9.A06;
        ContextChain contextChain = new ContextChain(callerContext.A01, "i", "video_base_cover_image");
        if (str != null) {
            contextChain.A01(TraceFieldType.VideoId, str);
        }
        CallerContext callerContextA01 = CallerContext.A01(callerContext, contextChain);
        if (callerContextA01 == null) {
            throw AnonymousClass001.A0O();
        }
        if (map != null) {
            AbstractC148016vC.A00(callerContextA01.A01, map);
        }
        if ((objA02 instanceof Object[]) && (objA02 instanceof C2CD[])) {
            C2CD[] c2cdArr = (C2CD[]) objA02;
            Map mapA0x = C18O.A0x("DIALTONE_FEATURE_TAG", enumC36520HWx);
            C24750yX.A0G(c2cdArr, 0);
            int length = c2cdArr.length;
            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
            for (int i = 0; i < length; i++) {
                C2CD c2cd = c2cdArr[i];
                arrayListA0u.add(c2cd != null ? new C53Z(EnumC49242Fa.FULL_FETCH, c2cd, mapA0x) : C5LL.A02);
            }
            InterfaceC162197iL[] interfaceC162197iLArr = (InterfaceC162197iL[]) arrayListA0u.toArray(new InterfaceC162197iL[0]);
            InterfaceC162197iL[] interfaceC162197iLArr2 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr, interfaceC162197iLArr.length);
            C24750yX.A0G(interfaceC162197iLArr2, 0);
            c53z = new AnonymousClass541(interfaceC162197iLArr2);
        } else {
            c53z = c2cdA00 != null ? new C53Z(EnumC49242Fa.FULL_FETCH, c2cdA00, C18O.A0x("DIALTONE_FEATURE_TAG", enumC36520HWx)) : C5LL.A02;
        }
        C53F c53fA0G = AbstractC22352AkD.A0G(this.A0J);
        InterfaceC44586Kz6 interfaceC44586Kz6 = this.A02;
        AbstractC1286864n.A04(imageView, interfaceC44586Kz6 != null ? new AnonymousClass547(interfaceC44586Kz6) : null, c53fA0G, c53z, callerContextA01);
    }

    public static final void A03(ImageView imageView, HWW hww) {
        boolean zA1O = AnonymousClass001.A1O(imageView.getVisibility());
        C167227rv c167227rvA07 = ((AbstractC36482HUz) hww).A04;
        if (c167227rvA07 == null) {
            C6J9 c6j9 = ((AbstractC36482HUz) hww).A05;
            if (c6j9 == null) {
                return;
            }
            String strA03 = c6j9.A03();
            PlayerOrigin playerOrigin = ((AbstractC36482HUz) hww).A03;
            if (playerOrigin == null || (c167227rvA07 = ((C131276Fw) C273418w.A0D(((AbstractC36482HUz) hww).A0J)).A07(playerOrigin, strA03)) == null) {
                return;
            }
        }
        String str = zA1O ? "VISIBLE" : "INVISIBLE";
        J2T j2t = new J2T();
        j2t.A00 = str;
        Map map = c167227rvA07.A0B;
        C24750yX.A0B(map);
        map.put("CoverImageVisibility", j2t);
    }

    public static final void A05(C6IX c6ix, HWW hww, int i) {
        if (hww.A0I) {
            String strA0G = hww.A0G();
            String hexString = Integer.toHexString(hww.hashCode());
            ImageView imageView = hww.A00;
            C18960nH.A0O(strA0G, "onStateChange this[%s] coverImage[%s] state[%s] videoId[%s] disabled[%s] visibility[%s]", hexString, Integer.toHexString(imageView != null ? imageView.hashCode() : 0), c6ix, hww.A09, Boolean.valueOf(((AbstractC36482HUz) hww).A0D), Integer.valueOf(i));
        }
    }

    private final void A06(C6J9 c6j9) {
        if (c6j9.A02("NeedCenteringKey") != null) {
            Object objA02 = c6j9.A02("NeedCenteringKey");
            C24750yX.A0K(objA02, C18M.A00(1));
            if (AnonymousClass001.A1U(objA02)) {
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                this.A08 = interfaceC84623wX;
                this.A0J.A01(interfaceC84623wX);
                return;
            }
            InterfaceC84623wX interfaceC84623wX2 = InterfaceC84623wX.A0B;
            this.A08 = interfaceC84623wX2;
            C53G c53g = this.A0J;
            c53g.A01(interfaceC84623wX2);
            PointF pointF = new PointF(0.0f, 0.0f);
            this.A07 = pointF;
            ((HTF) c53g).A00 = pointF;
        }
    }

    private final void A07(C6J9 c6j9) {
        C2CD c2cdA00 = c6j9 != null ? A0L.A00(c6j9) : null;
        this.A03 = c2cdA00;
        if (c6j9 == null || c2cdA00 == null) {
            super.A0D = true;
        }
        this.A04 = c6j9;
    }

    private final boolean A08() {
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        return l6q != null && C24750yX.areEqual(l6q.B6J().A00, EnumC131616Hn.A0d.toString()) && C18N.A1X(AbstractC93744aC.A0L(this.A0E), 36311697925148270L);
    }

    public static final boolean A09(C6J9 c6j9, C6J9 c6j92) {
        Object objA02;
        Object objA022;
        boolean zA0M;
        if (c6j9 == null || (objA02 = c6j9.A02("CoverImageParamsKey")) == null || (objA022 = c6j92.A02("CoverImageParamsKey")) == null) {
            return true;
        }
        if ((objA02 instanceof C2CD) && (objA022 instanceof C2CD)) {
            zA0M = objA02.equals(objA022);
        } else {
            if (!(objA02 instanceof Object[]) || !(objA022 instanceof Object[])) {
                return true;
            }
            zA0M = C10M.A0M((Object[]) objA02, (Object[]) objA022);
        }
        return !zA0M;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0J() {
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        if (l6q != null) {
            C6IX c6ixB6L = l6q.B6L();
            if (l6q.B6N() == C6I3.A09) {
                if (c6ixB6L == null || !c6ixB6L.A00()) {
                    A0k(true);
                }
            }
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0K() {
        A0M();
        A00();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        A01();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        A0h(this.A0K);
        A01();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0W(C6J9 c6j9) {
        A07(c6j9);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0X(C6J9 c6j9) {
        this.A09 = c6j9 != null ? c6j9.A03() : null;
        A0j(c6j9, true);
        ImageView imageView = this.A00;
        if (imageView != null) {
            AbstractC165617oR.A11(imageView, -16777216);
        }
        if (c6j9 != null) {
            if (A09(this.A04, c6j9)) {
                A07(c6j9);
            }
            if (c6j9.A03.A2C) {
                AbstractC36436HSr.A1R(this.A0K, this);
            }
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0Z(C6J9 c6j9, C6IC c6ic, L6Q l6q) {
        ((AbstractC36482HUz) this).A08 = l6q;
        A0e(c6ic);
        A00();
        ImageView imageView = this.A00;
        if (imageView == null) {
            throw AnonymousClass001.A0O();
        }
        if (!(imageView.getDrawable() instanceof C7n7) || A09(this.A04, c6j9)) {
            A07(c6j9);
            if (super.A0D) {
                return;
            }
            A02(imageView, c6j9);
            A06(c6j9);
            A00();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        A0j(c6j9, z);
        this.A09 = c6j9.A03();
        ImageView imageView = this.A00;
        if (imageView == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC165617oR.A11(imageView, -16777216);
        C2CD c2cdA00 = A0L.A00(c6j9);
        this.A03 = c2cdA00;
        if (c2cdA00 == null) {
            super.A0D = true;
        } else {
            A06(c6j9);
            A02(imageView, c6j9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x006e, code lost:
    
        if (A08() == false) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0j(C6J9 c6j9, boolean z) {
        VideoPlayerParams videoPlayerParams;
        if (C18O.A1Y(c6j9 != null ? c6j9.A02("CoverImageShouldHideKey") : null, true) || this.A05) {
            C18960nH.A0F(A0G(), "should hide the coverimage");
            A0k(false);
            this.A05 = false;
            return;
        }
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        if (l6q != null && l6q.B6N() == C6I3.A0F && C24750yX.areEqual(l6q.B6J(), PlayerOrigin.A08) && l6q.isPlaying() && !l6q.Bbd()) {
            String strA0G = A0G();
            C18960nH.A0F(strA0G, "Potential invisible CoverImagePlugin at newsfeed inline.");
            C273418w.A06(this.A0B).DBI(strA0G, "Potential invisible CoverImagePlugin at newsfeed inline.");
        }
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || !videoPlayerParams.A1i) {
            if (l6q != null) {
                if (!l6q.isPlaying()) {
                    if (!z) {
                        return;
                    } else {
                        if (l6q.B6N() == C6I3.A09) {
                        }
                    }
                }
                A0k(false);
                return;
            }
            if (!z) {
                return;
            }
        }
        A0k(true);
    }

    public final void A0k(boolean z) {
        ImageView imageView = this.A00;
        if (imageView != null) {
            C273418w.A0G(this.A0F);
            AbstractC36436HSr.A18(imageView);
            imageView.setVisibility(AbstractC36437HSs.A05(z ? 1 : 0));
            imageView.setAlpha(1.0f);
            A03(imageView, this);
        }
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        C2CD c2cd = this.A03;
        String strA0G = A0G();
        if (c2cd != null) {
            c6g2.A05(strA0G, "CoverImageUri", String.valueOf(c2cd.A05));
        } else {
            c6g2.A05(strA0G, "CoverImageRequestNotSetup", "");
            c6g2.A03("CoverImageRequestNotSetup", C0RG.A01);
        }
        ImageView imageView = this.A00;
        if (imageView != null) {
            AbstractC40458JFb.A00(imageView, c6g2, "CoverImage");
        }
    }
}
