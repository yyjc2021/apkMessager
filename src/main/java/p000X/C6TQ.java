package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;

/* renamed from: X.6TQ */
/* loaded from: classes4.dex */
public final class C6TQ implements InterfaceC1519378y, InterfaceC165037nE, InterfaceC163717ku, InterfaceC164467mE, InterfaceC141096ir, InterfaceC164967n3, InterfaceC163697ks, EAJ, InterfaceC162617j1, InterfaceC164587mR, InterfaceC162517ir, InterfaceC164577mQ, InterfaceC162557iv, InterfaceC50464OTy, U89, InterfaceC163707kt, InterfaceC163727kv, InterfaceC162527is, InterfaceC162537it, InterfaceC162547iu, InterfaceC162567iw, InterfaceC162577ix, InterfaceC162587iy, InterfaceC162597iz, InterfaceC162607j0, InterfaceC22327Ajo, InterfaceC161497hD {
    public final C273418w A00;
    public final C273418w A01;
    public final C6V9 A02;
    public final C134766Ty A03;
    public final C134676Tp A04;
    public final C6U8 A05;
    public final C134656Tn A06;
    public final C134776Tz A07;
    public final C6VH A08;
    public final C6UJ A09;
    public final C6UK A0A;
    public final C6UB A0B;
    public final C6V0 A0C;
    public final C6UA A0D;
    public final C6UQ A0E;
    public final C6UF A0F;
    public final C135096Vf A0G;
    public final C6UN A0H;
    public final C134686Tq A0I;
    public final C6VJ A0J;
    public final C134696Tr A0K;
    public final Context A0L;
    public final C135126Vi A0M;
    public final C134706Ts A0N;
    public final C134646Tm A0O;
    public final C135026Uy A0P;
    public final C134846Ug A0Q;
    public final C134956Ur A0R;
    public final C6U7 A0S;
    public final C6VM A0T;
    public final C134966Us A0U;
    public final C134716Tt A0V;
    public final C6UL A0W;
    public final C6UM A0X;
    public final C6UV A0Y;
    public final C134666To A0Z;
    public final C6UD A0a;
    public final C135146Vk A0b;
    public final C6UI A0c;
    public final C6VL A0d;
    public final C6UE A0e;
    public final C6V8 A0f;
    public final C134736Tv A0g;
    public final C6UX A0h;
    public final C6V7 A0i;
    public final C6VN A0j;
    public final C135006Uw A0k;
    public final C135136Vj A0l;
    public final C6UC A0m;
    public final C6UW A0n;
    public final C6VO A0o;
    public final C135036Uz A0p;
    public final C6VK A0q;
    public final C134836Uf A0r;
    public final C134826Ue A0s;
    public final C6U9 A0t;
    public final C6UU A0u;
    public final C134726Tu A0v;
    public final C135016Ux A0w;
    public final C134746Tw A0x;

    public C6TQ(Context context, Fragment fragment, C0X0 c0x0, C0X0 c0x02, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, C134316Sf c134316Sf, InterfaceC165367nq interfaceC165367nq, C134286Sc c134286Sc, Capabilities capabilities, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(c134316Sf, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(c0x0, 3);
        C24750yX.A0G(c0x02, 4);
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(interfaceC187048r6, 7);
        C24750yX.A0G(interfaceC165367nq, 9);
        C24750yX.A0G(c134286Sc, 10);
        C24750yX.A0G(lifecycleOwner, 12);
        C24750yX.A0G(fbUserSession, 13);
        this.A0L = context;
        this.A00 = C273318u.A00(68305);
        this.A01 = C273318u.A00(67518);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(178);
        AbstractC272018e.A05(148042);
        AbstractC272018e.A05(68294);
        C4MP c4mp2 = (C4MP) AbstractC272018e.A05(179);
        AbstractC272018e.A05(68304);
        AbstractC272018e.A05(68306);
        AbstractC272018e.A05(68285);
        C4MP c4mp3 = (C4MP) AbstractC272018e.A05(185);
        C4MP c4mp4 = (C4MP) AbstractC272018e.A05(198);
        AbstractC272018e.A05(148046);
        C4MP c4mp5 = (C4MP) AbstractC272018e.A05(199);
        C4MP c4mp6 = (C4MP) AbstractC272018e.A05(177);
        C4MP c4mp7 = (C4MP) AbstractC272018e.A05(181);
        C4MP c4mp8 = (C4MP) AbstractC272018e.A05(182);
        AbstractC272018e.A05(68287);
        AbstractC272018e.A05(68303);
        AbstractC272018e.A05(68851);
        C4MP c4mp9 = (C4MP) AbstractC272018e.A05(190);
        C4MP c4mp10 = (C4MP) AbstractC272018e.A05(193);
        C4MP c4mp11 = (C4MP) AbstractC272018e.A05(189);
        AbstractC272018e.A05(67514);
        AbstractC272018e.A05(68847);
        C4MP c4mp12 = (C4MP) AbstractC272018e.A05(174);
        C4MP c4mp13 = (C4MP) AbstractC272018e.A05(188);
        AbstractC272018e.A05(68292);
        C4MP c4mp14 = (C4MP) AbstractC272018e.A05(186);
        C4MP c4mp15 = (C4MP) AbstractC272018e.A05(187);
        C4MP c4mp16 = (C4MP) AbstractC272018e.A05(196);
        C4MP c4mp17 = (C4MP) AbstractC272018e.A05(192);
        C4MP c4mp18 = (C4MP) AbstractC272018e.A05(197);
        AbstractC272018e.A05(68291);
        C4MP c4mp19 = (C4MP) AbstractC272018e.A05(195);
        AbstractC272018e.A05(68849);
        AbstractC272018e.A05(67517);
        AbstractC272018e.A05(67516);
        C4MP c4mp20 = (C4MP) AbstractC272018e.A05(180);
        AbstractC272018e.A05(148041);
        C4MP c4mp21 = (C4MP) AbstractC272018e.A05(184);
        AbstractC272018e.A05(68852);
        AbstractC272018e.A05(68307);
        AbstractC272018e.A05(68286);
        AbstractC272018e.A05(68301);
        C4MP c4mp22 = (C4MP) AbstractC272018e.A05(191);
        AbstractC272018e.A05(68850);
        AbstractC272018e.A05(67515);
        AbstractC272018e.A05(68232);
        C4MP c4mp23 = (C4MP) AbstractC272018e.A05(183);
        AbstractC272018e.A05(67519);
        AbstractC272018e.A05(68302);
        AbstractC272018e.A05(68299);
        AbstractC272018e.A05(68290);
        AbstractC272018e.A05(148047);
        AbstractC272018e.A05(68300);
        C4MP c4mp24 = (C4MP) AbstractC272018e.A05(194);
        AbstractC272018e.A05(68196);
        AbstractC272018e.A05(68853);
        AbstractC272018e.A05(68848);
        AbstractC272018e.A0F(c4mp);
        try {
            C134646Tm c134646Tm = new C134646Tm(c134316Sf);
            AbstractC272018e.A0D();
            this.A0O = c134646Tm;
            this.A06 = new C134656Tn(context);
            this.A0Z = new C134666To(c0x0, c0x02);
            AbstractC272018e.A0F(c4mp2);
            C134676Tp c134676Tp = new C134676Tp();
            c134676Tp.A00 = capabilities;
            AbstractC272018e.A0D();
            this.A04 = c134676Tp;
            C134686Tq c134686Tq = new C134686Tq();
            c134686Tq.A03 = C60U.A0A;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            c134686Tq.A05 = immutableListM410of;
            Cm5(c134686Tq);
            this.A0I = c134686Tq;
            C134696Tr c134696Tr = new C134696Tr();
            Cm5(c134696Tr);
            this.A0K = c134696Tr;
            this.A0N = new C134706Ts(fragment, fbUserSession, this);
            AbstractC272018e.A0F(c4mp3);
            C134716Tt c134716Tt = new C134716Tt(interfaceC187048r6, this, this);
            AbstractC272018e.A0D();
            this.A0V = c134716Tt;
            AbstractC272018e.A0F(c4mp4);
            C134726Tu c134726Tu = new C134726Tu(abstractC90674Kz);
            AbstractC272018e.A0D();
            this.A0v = c134726Tu;
            this.A0g = new C134736Tv(interfaceC165367nq);
            AbstractC272018e.A0F(c4mp5);
            C134746Tw c134746Tw = new C79Z(this) { // from class: X.6Tw
                public final C134756Tx A00 = (C134756Tx) AbstractC272018e.A05(65662);

                public C134746Tw(InterfaceC163697ks this) {
                    this.Cm5(this);
                }
            };
            AbstractC272018e.A0D();
            this.A0x = c134746Tw;
            AbstractC272018e.A0F(c4mp6);
            C134766Ty c134766Ty = new C134766Ty(context, fbUserSession, this, this, this, this, this);
            AbstractC272018e.A0D();
            this.A03 = c134766Ty;
            AbstractC272018e.A0F(c4mp7);
            C134776Tz c134776Tz = new C134776Tz(context, lifecycleOwner, fbUserSession, this, this, this, this, this, this, this, this, this, this, this);
            AbstractC272018e.A0D();
            this.A07 = c134776Tz;
            AbstractC272018e.A0F(c4mp8);
            C6U7 c6u7 = new C6U7();
            c6u7.A00 = c134286Sc;
            AbstractC272018e.A0D();
            this.A0S = c6u7;
            this.A05 = new C6U8(fbUserSession, this, interfaceC12750aj);
            this.A0t = new C6U9(context, fbUserSession, this, this, this);
            this.A0D = C7Zz.A00(fbUserSession, this, this, this, this, this, this);
            AbstractC272018e.A0F(c4mp9);
            C6UB c6ub = new C6UB(context, fbUserSession, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0B = c6ub;
            AbstractC272018e.A0F(c4mp10);
            C6UC c6uc = new C6UC(context, this, this, this);
            AbstractC272018e.A0D();
            this.A0m = c6uc;
            AbstractC272018e.A0F(c4mp11);
            C6UD c6ud = new C6UD(context, fbUserSession, this, this);
            AbstractC272018e.A0D();
            this.A0a = c6ud;
            this.A0e = new C6UE(context, fbUserSession, this, this);
            this.A0F = C157427a0.A00(context, fbUserSession, this, this, this, this);
            AbstractC272018e.A0F(c4mp12);
            C6UI c6ui = new C6UI(this, this);
            AbstractC272018e.A0D();
            this.A0c = c6ui;
            AbstractC272018e.A0F(c4mp13);
            C6UJ c6uj = new C6UJ(context, fbUserSession, this, this, this, this, this, c134726Tu);
            AbstractC272018e.A0D();
            this.A09 = c6uj;
            this.A0A = new C6UK(this, this, this);
            AbstractC272018e.A0F(c4mp14);
            C6UL c6ul = new C6UL(context, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0W = c6ul;
            AbstractC272018e.A0F(c4mp15);
            C6UM c6um = new C6UM(fbUserSession, this, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0X = c6um;
            AbstractC272018e.A0F(c4mp16);
            C6UN c6un = new C6UN(context, fbUserSession, this, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0H = c6un;
            AbstractC272018e.A0F(c4mp17);
            C6UQ c6uq = new C6UQ(context, fbUserSession, this, this, this, this, this, this, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0E = c6uq;
            AbstractC272018e.A0F(c4mp18);
            C6UU c6uu = new C6UU(this);
            AbstractC272018e.A0D();
            this.A0u = c6uu;
            C6UV c6uv = new C6UV();
            Cm5(c6uv);
            this.A0Y = c6uv;
            AbstractC272018e.A0F(c4mp19);
            C6UW c6uw = new C6UW(context, this);
            AbstractC272018e.A0D();
            this.A0n = c6uw;
            this.A0h = C157417Zy.A00(fbUserSession, this, this, this, this);
            this.A0s = new C134826Ue(context, fbUserSession, this, this, this, this, this, this, this, this, this);
            this.A0r = new C134836Uf(fbUserSession, this, this, this, this, this, this);
            AbstractC272018e.A0F(c4mp20);
            C134846Ug c134846Ug = new C134846Ug(context, fbUserSession, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0Q = c134846Ug;
            this.A0R = new C134956Ur(fbUserSession, this);
            AbstractC272018e.A0F(c4mp21);
            C134966Us c134966Us = new C79Z(context, fbUserSession, this, this, this, this, this, this, this) { // from class: X.6Us
                public final Context A00;
                public final FbUserSession A01;
                public final InterfaceC165037nE A03;
                public final InterfaceC163707kt A04;
                public final InterfaceC162537it A05;
                public final InterfaceC162547iu A06;
                public final InterfaceC163717ku A07;
                public final InterfaceC1519378y A08;
                public final C134996Uv A09;
                public final C134976Ut A0A = (C134976Ut) AbstractC272018e.A05(49327);
                public final C134986Uu A02 = (C134986Uu) C272118f.A01(68283);

                public C134966Us(Context context2, FbUserSession fbUserSession2, InterfaceC1519378y this, InterfaceC1519378y this, InterfaceC1519378y this, InterfaceC1519378y this, InterfaceC1519378y this, InterfaceC1519378y this, InterfaceC1519378y this) {
                    this.A01 = fbUserSession2;
                    this.A00 = context2;
                    this.A09 = (C134996Uv) AbstractC272018e.A07(context2, 67083);
                    this.Cm5(this);
                    this.A08 = this;
                    this.A07 = this;
                    this.A06 = this;
                    this.A05 = this;
                    this.A04 = this;
                    this.A03 = this;
                }
            };
            AbstractC272018e.A0D();
            this.A0U = c134966Us;
            this.A0k = new C135006Uw(this, this, this);
            this.A0w = new C135016Ux(this, this);
            this.A0P = new C135026Uy(context2, this, this);
            this.A0p = new C135036Uz(this, this);
            AbstractC90674Kz abstractC90674Kz2 = c134726Tu.A00;
            AbstractC272018e.A0F(c4mp22);
            C6V0 c6v0 = new C6V0(context2, fbUserSession2, abstractC90674Kz2, this, this, this, this, c6u7, this, this, this);
            AbstractC272018e.A0D();
            this.A0C = c6v0;
            this.A0i = new C6V7(this);
            this.A0f = new C6V8(context2, this, this);
            this.A02 = new C6V9(fbUserSession2, this, this, this, this, this, this, this);
            AbstractC272018e.A0F(c4mp23);
            C6VH c6vh = new C6VH(context2, fbUserSession2, this, this, this);
            AbstractC272018e.A0D();
            this.A08 = c6vh;
            this.A0J = new C6VJ(this, this);
            this.A0q = new C6VK(fbUserSession2, this);
            this.A0d = new C6VL(this.A06.A00, fbUserSession2, this, this);
            this.A0T = new C6VM(context2, fbUserSession2, this);
            this.A0j = new C6VN(context2, fbUserSession2, this, this, this, this);
            this.A0o = new C6VO(lifecycleOwner, fbUserSession2, this, this, this, this, this, this, this, this, this, this, this, this, this);
            AbstractC272018e.A0F(c4mp24);
            C135096Vf c135096Vf = new C135096Vf(fbUserSession2, this, this, this, this, this, this);
            AbstractC272018e.A0D();
            this.A0G = c135096Vf;
            this.A0M = new C135126Vi(lifecycleOwner, this, this, this);
            this.A0l = new C135136Vj(this);
            this.A0b = C157407Zx.A00(context2, fbUserSession2, this);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A00(C6SR c6sr, boolean z) {
        ImmutableSet immutableSet = C6SR.A4C;
        C6TQ c6tq = c6sr.A0q;
        InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c6sr.A3E.get();
        C24750yX.A0G(interfaceC187048r6, 1);
        C6V9 c6v9 = c6tq.A02;
        if (C6V9.A06(c6v9)) {
            c6v9.A04 = interfaceC187048r6;
            if (z) {
                C6V9.A01(c6v9);
            } else {
                C6V9.A02(c6v9);
            }
        }
    }

    public void A01(boolean z) {
        C6V0 c6v0 = this.A0C;
        C6V0.A02(c6v0).A0A = z;
        ThreadSummary threadSummary = c6v0.A08.AiQ().A03;
        if (threadSummary != null) {
            C6V1 c6v1 = c6v0.A03;
            FbUserSession fbUserSession = c6v0.A01;
            C24750yX.A0G(fbUserSession, 0);
            c6v1.A00 = threadSummary;
            C6V1.A01(fbUserSession, c6v1);
        }
    }

    public boolean A02() {
        Boolean bool;
        WeakReference weakReference;
        C6V0 c6v0 = this.A0C;
        C182218hm c182218hm = c6v0.A09.A05;
        if ((c182218hm == null || !c182218hm.A07) && (((bool = c6v0.A03.A02) == null || !bool.equals(true)) && !C6V0.A01(c6v0).A06())) {
            C135156Vl c135156VlA02 = C6V0.A02(c6v0);
            if ((!C135156Vl.A03(c135156VlA02) || c135156VlA02.A02 == null || c135156VlA02.A09 || (weakReference = c135156VlA02.A08) == null || weakReference.get() == null || c135156VlA02.A0A) && !C6V0.A00(c6v0).A07(c6v0.A01)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC164967n3
    public void A8m(int i) {
        this.A0g.A8m(i);
    }

    @Override // p000X.InterfaceC141096ir
    public void A8n(String str) {
        C24750yX.A0G(str, 0);
        this.A05.A8n(str);
    }

    @Override // p000X.InterfaceC165037nE
    public void AEc(ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(enumC28021Bz, 1);
        this.A0S.AEc(threadKey, enumC28021Bz);
    }

    @Override // p000X.InterfaceC141096ir
    public void AFQ() {
        this.A05.AFQ();
    }

    @Override // p000X.InterfaceC141096ir
    public void AGP() {
        this.A05.AGP();
    }

    @Override // p000X.InterfaceC141096ir
    public void AGV(ExtensionParams extensionParams) {
        this.A05.AGV(extensionParams);
    }

    @Override // p000X.InterfaceC165037nE
    public void AGh() {
        this.A0S.AGh();
    }

    @Override // p000X.InterfaceC162527is
    public AC9 AL4() {
        return new AC9(this.A07, 1);
    }

    @Override // p000X.InterfaceC21990Adn
    public void AVa(MotionEvent motionEvent) {
        this.A0s.AVa(motionEvent);
    }

    @Override // p000X.InterfaceC165037nE
    public Activity AXY() {
        return this.A0S.A00.AXY();
    }

    @Override // p000X.InterfaceC164967n3
    public int AXi() {
        return this.A0g.AXi();
    }

    @Override // p000X.InterfaceC164967n3
    public ImmutableList AXj() {
        return ((C134476Sv) this.A0g.A00).A0Q;
    }

    @Override // p000X.InterfaceC165037nE
    public C40191pC AbA() {
        C40191pC c40191pCAbA = this.A0S.A00.AbA();
        C24750yX.A0C(c40191pCAbA);
        return c40191pCAbA;
    }

    @Override // p000X.InterfaceC141096ir
    public C4H5 AfU() {
        return this.A05.AfU();
    }

    @Override // p000X.InterfaceC141096ir
    public Message AfZ() {
        return this.A05.AfZ();
    }

    @Override // p000X.InterfaceC1519378y
    public C60U AiQ() {
        return this.A0I.A03;
    }

    @Override // p000X.InterfaceC164967n3
    public int Aoy() {
        return this.A0g.Aoy();
    }

    @Override // p000X.InterfaceC165037nE
    public Fragment Api() {
        Fragment fragmentApi = this.A0S.A00.Api();
        C24750yX.A0C(fragmentApi);
        return fragmentApi;
    }

    @Override // p000X.InterfaceC21991Ado
    public InterfaceC22329Ajq Aue(Message message) {
        return this.A0u.Aue(message);
    }

    @Override // p000X.InterfaceC164967n3
    public int Avf() {
        return this.A0g.Avf();
    }

    @Override // p000X.InterfaceC164967n3
    public C6TO AzF() {
        return ((C134476Sv) this.A0g.A00).A0m;
    }

    @Override // p000X.InterfaceC165037nE
    public ViewGroup AzW() {
        ViewGroup viewGroupAzW = this.A0S.A00.AzW();
        C24750yX.A0C(viewGroupAzW);
        return viewGroupAzW;
    }

    @Override // p000X.InterfaceC164967n3
    public ViewGroup AzX() {
        return ((C134476Sv) this.A0g.A00).A0N;
    }

    @Override // p000X.InterfaceC1519378y
    public MessagesCollection Azv() {
        return this.A0I.A00;
    }

    @Override // p000X.InterfaceC1519378y
    public ImmutableList BBL() {
        return this.A0I.A05;
    }

    @Override // p000X.InterfaceC165037nE
    public InterfaceC165107nL BBW() {
        InterfaceC165107nL interfaceC165107nLBBW = this.A0S.A00.BBW();
        C24750yX.A0C(interfaceC165107nLBBW);
        return interfaceC165107nLBBW;
    }

    @Override // p000X.InterfaceC1519378y
    public User BED() {
        return this.A0I.A04;
    }

    @Override // p000X.InterfaceC163717ku
    public C0X0 BH4() {
        return this.A0Z.A01;
    }

    @Override // p000X.InterfaceC141096ir
    public String BIa() {
        return this.A05.BIa();
    }

    @Override // p000X.InterfaceC162517ir
    public Capabilities BIo() {
        return this.A04.A00;
    }

    @Override // p000X.InterfaceC1519378y
    public ThreadKey BIw() {
        return this.A0I.A01;
    }

    @Override // p000X.InterfaceC1519378y
    public ThreadSummary BJ8() {
        return this.A0I.A02;
    }

    @Override // p000X.InterfaceC165037nE
    public EnumC28021Bz BJI() {
        return this.A0S.A00.BJI();
    }

    @Override // p000X.InterfaceC162617j1
    public AbstractC90674Kz BJK() {
        return this.A0v.A00;
    }

    @Override // p000X.EAJ
    public InterfaceC187048r6 BJM() {
        return this.A0V.A00;
    }

    @Override // p000X.InterfaceC162577ix
    public C207629tF BOJ(Message message) {
        return this.A0i.BOJ(message);
    }

    @Override // p000X.InterfaceC165037nE
    public C142326lE BOM(Message message) {
        return this.A0S.A00.BOM(message);
    }

    @Override // p000X.InterfaceC141096ir
    public void BQW(MessageSuggestedReply messageSuggestedReply) {
        this.A05.BQW(messageSuggestedReply);
    }

    @Override // p000X.InterfaceC141096ir
    public void BSI() {
        this.A05.BSI();
    }

    @Override // p000X.InterfaceC165037nE
    public boolean BVH() {
        return this.A0S.A00.BVH();
    }

    @Override // p000X.InterfaceC141096ir
    public boolean BVI() {
        return this.A05.BVI();
    }

    @Override // p000X.InterfaceC141096ir
    public boolean BW0() {
        return this.A05.BW0();
    }

    @Override // p000X.InterfaceC164467mE
    public boolean BY8() {
        return this.A06.BY8();
    }

    @Override // p000X.InterfaceC164467mE
    public boolean BY9() {
        return AbstractC31971Xk.A00(this.A06.A00);
    }

    @Override // p000X.InterfaceC164577mQ
    public boolean BZB() {
        return this.A0D.BZB();
    }

    @Override // p000X.InterfaceC165037nE
    public boolean Bbz() {
        return this.A0S.A00.Bbz();
    }

    @Override // p000X.U89
    public void BdK(Intent intent) {
        this.A0N.BdK(intent);
    }

    @Override // p000X.InterfaceC165037nE
    public void Bdg() {
        this.A0S.Bdg();
    }

    @Override // p000X.InterfaceC141096ir
    public void BjR(String str) {
        this.A05.BjR(str);
    }

    @Override // p000X.InterfaceC141096ir
    public void BjS(ParcelableSecondaryData parcelableSecondaryData, String str) {
        this.A05.BjS(parcelableSecondaryData, str);
    }

    @Override // p000X.InterfaceC141096ir
    public void BjX() {
        this.A05.BjX();
    }

    @Override // p000X.InterfaceC165037nE
    public void Bja() {
        this.A0S.Bja();
    }

    @Override // p000X.InterfaceC165037nE
    public void Bjb(MessageDeepLinkInfo messageDeepLinkInfo) {
        this.A0S.Bjb(messageDeepLinkInfo);
    }

    @Override // p000X.InterfaceC162607j0
    public boolean Bjd(Parcelable parcelable, View view, MenuDialogParams menuDialogParams, C181488gO c181488gO, Capabilities capabilities, Integer num, float[] fArr) {
        C24750yX.A0G(num, 5);
        return this.A0s.Bjd(parcelable, view, menuDialogParams, c181488gO, capabilities, num, fArr);
    }

    @Override // p000X.InterfaceC21984Adh
    public void Bq2(C181488gO c181488gO) {
        this.A0h.Bq2(c181488gO);
    }

    @Override // p000X.InterfaceC22115Afx
    public void BqG(C207629tF c207629tF) {
        this.A0i.A01.remove(c207629tF);
    }

    @Override // p000X.InterfaceC22115Afx
    public void BqH(C207629tF c207629tF) {
        this.A0i.A01.add(c207629tF);
    }

    @Override // p000X.InterfaceC21986Adj
    public void Bs9(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0I(fbUserSession, c181488gO);
        this.A0P.Bs9(fbUserSession, c181488gO);
    }

    @Override // p000X.InterfaceC162587iy
    public void C3B(C181488gO c181488gO) {
        this.A0j.C3B(c181488gO);
    }

    @Override // p000X.InterfaceC162597iz
    public void CAT(MotionEvent motionEvent, View view, InterfaceC22329Ajq interfaceC22329Ajq) throws Resources.NotFoundException {
        this.A0E.CAT(motionEvent, view, interfaceC22329Ajq);
    }

    @Override // p000X.InterfaceC163707kt
    public void CBh(Emoji emoji, String str, String str2) {
        this.A0W.CBh(emoji, str, str2);
    }

    @Override // p000X.InterfaceC164587mR
    public void CF4(ImmutableList immutableList, ImmutableList immutableList2) {
        ((C138646eU) this.A01.A00.get()).CF4(immutableList, immutableList2);
    }

    @Override // p000X.InterfaceC165037nE
    public void CF6() {
        this.A0S.CF6();
    }

    @Override // p000X.InterfaceC165037nE
    public void CFl(ThreadKey threadKey) {
        this.A0S.CFl(threadKey);
    }

    @Override // p000X.InterfaceC21993Adq
    public void CIJ(AbstractC48312Ay abstractC48312Ay) {
        this.A0w.CIJ(abstractC48312Ay);
    }

    @Override // p000X.InterfaceC21987Adk
    public void CIy(FbUserSession fbUserSession, Message message) {
        this.A0n.CIy(fbUserSession, message);
    }

    @Override // p000X.InterfaceC22117Afz
    public void CJp(ImageAttachmentData imageAttachmentData, C181488gO c181488gO) {
        C24750yX.A0I(c181488gO, imageAttachmentData);
        this.A0k.CJp(imageAttachmentData, c181488gO);
    }

    @Override // p000X.InterfaceC21988Adl
    public void CL9(GroupPollingInfoProperties groupPollingInfoProperties) {
        this.A0p.CL9(groupPollingInfoProperties);
    }

    @Override // p000X.InterfaceC22116Afy
    public View CLt(Rect rect, View view) {
        return this.A0e.CLt(rect, view);
    }

    @Override // p000X.InterfaceC21989Adm
    public void CO2(C181488gO c181488gO, Capabilities capabilities) {
        this.A0r.CO2(c181488gO, capabilities);
    }

    @Override // p000X.InterfaceC164587mR
    public void CRq(ImmutableList immutableList, ImmutableList immutableList2, int i, int i2) {
        ((C138646eU) this.A01.A00.get()).CRq(immutableList, immutableList2, i, i2);
    }

    @Override // p000X.InterfaceC21992Adp
    public void CTV(View view, Message message, ThreadSummary threadSummary) {
        this.A0R.CTV(view, message, threadSummary);
    }

    @Override // p000X.InterfaceC22116Afy
    public void CUA(Share share) throws NumberFormatException {
        this.A0e.CUA(share);
    }

    @Override // p000X.InterfaceC21980Add
    public void CWX(Context context, C0X0 c0x0, FbUserSession fbUserSession, C181488gO c181488gO, Capabilities capabilities) {
        this.A0M.CWX(context, c0x0, fbUserSession, c181488gO, capabilities);
    }

    @Override // p000X.InterfaceC165037nE
    public void CZq() {
        this.A0S.CZq();
    }

    @Override // p000X.InterfaceC22118Ag0
    public void CdS(Message message, int i) {
        this.A0l.CdS(message, i);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce1(C208919wN c208919wN) {
        C24750yX.A0G(c208919wN, 0);
        this.A0J.Ce1(c208919wN);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce2(C208919wN c208919wN) {
        C24750yX.A0G(c208919wN, 0);
        this.A0J.Ce2(c208919wN);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce3(String str) {
        this.A0J.Ce3(str);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce4(String str) {
        this.A0J.Ce4(str);
    }

    @Override // p000X.InterfaceC164587mR
    public void Ce5(ImmutableList immutableList, String str) {
        ((C138646eU) C273418w.A0D(this.A01)).Ce5(immutableList, str);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce6(String str) {
        this.A0J.Ce6(str);
    }

    @Override // p000X.InterfaceC165037nE
    public void CfQ(MontageComposerFragmentParams montageComposerFragmentParams) {
        this.A0S.CfQ(montageComposerFragmentParams);
    }

    @Override // p000X.InterfaceC141096ir
    public void CfS() {
        this.A05.CfS();
    }

    @Override // p000X.InterfaceC165037nE
    public void Cfe(ExtensionParams extensionParams) {
        this.A0S.Cfe(extensionParams);
    }

    @Override // p000X.InterfaceC164577mQ
    public void Cfh(Message message) {
        this.A0D.Cfh(message);
    }

    @Override // p000X.InterfaceC164577mQ
    public void Cfi(ImageAttachmentData imageAttachmentData, Message message) {
        this.A0D.Cfi(imageAttachmentData, message);
    }

    @Override // p000X.InterfaceC164577mQ
    public void Cfj(Message message, int i) {
        this.A0D.Cfj(message, i);
    }

    @Override // p000X.InterfaceC163707kt
    public void Cfo() {
        this.A0W.Cfo();
    }

    @Override // p000X.InterfaceC162547iu
    public void Cfp(EnumC680338f enumC680338f, String str) {
        C24750yX.A0G(enumC680338f, 0);
        this.A09.Cfp(enumC680338f, "admin_msg");
    }

    @Override // p000X.InterfaceC162537it
    public void Cft(String str) {
        this.A0X.Cft(str);
    }

    @Override // p000X.InterfaceC141096ir
    public void Cg7(Message message) {
        this.A05.Cg7(message);
    }

    @Override // p000X.InterfaceC165037nE
    public void CgB(int i) {
        this.A0S.CgB(i);
    }

    @Override // p000X.InterfaceC164587mR
    public void Cgg(EnumC105054wK enumC105054wK, ImmutableList immutableList, Set set) {
        C24750yX.A0G(set, 0);
        C24750yX.A0G(enumC105054wK, 2);
        this.A01.A00.get();
        AbstractC138656eV.A00(enumC105054wK, immutableList, set);
    }

    @Override // p000X.InterfaceC165037nE
    public void Cgh() {
        this.A0S.Cgh();
    }

    @Override // p000X.InterfaceC141096ir
    public void Ciu(C2ON c2on, List list) {
        C24750yX.A0G(list, 0);
        this.A05.Ciu(c2on, list);
    }

    @Override // p000X.InterfaceC165037nE
    public void Clu(String str) {
        this.A0S.Clu(str);
    }

    @Override // p000X.InterfaceC163697ks
    public void Cm5(InterfaceC165057nG interfaceC165057nG) {
        this.A0O.Cm5(interfaceC165057nG);
    }

    @Override // p000X.InterfaceC164967n3
    public Runnable CoI() {
        return this.A0g.CoI();
    }

    @Override // p000X.InterfaceC141096ir
    public void Cr8() {
        this.A05.Cr8();
    }

    @Override // p000X.InterfaceC162627j2
    public void CrZ(View view, UserKey userKey) {
        C24750yX.A0G(userKey, 1);
        this.A0Q.CrZ(view, userKey);
    }

    @Override // p000X.InterfaceC165037nE
    public void Crd(boolean z) {
        this.A0S.Crd(z);
    }

    @Override // p000X.InterfaceC141096ir
    public void Crw() {
        this.A05.Crw();
    }

    @Override // p000X.InterfaceC164587mR
    public void Csa(ImmutableList immutableList) {
        ((C138646eU) C273418w.A0D(this.A01)).Csa(immutableList);
    }

    @Override // p000X.EAJ
    public void Csp(int i) {
        this.A0V.Csp(i);
    }

    @Override // p000X.InterfaceC141096ir
    public void Csw(Message message, MediaResource mediaResource) {
        this.A05.Csw(message, mediaResource);
    }

    @Override // p000X.InterfaceC141096ir
    public void Cv6(C5QV c5qv, List list) {
        C24750yX.A0G(c5qv, 1);
        this.A05.Cv6(c5qv, list);
    }

    @Override // p000X.InterfaceC141096ir
    public void Cv8(List list) {
        this.A05.Cv8(list);
    }

    @Override // p000X.InterfaceC165037nE
    public void CvC(C5QV c5qv, Message message) {
        C24750yX.A0I(message, c5qv);
        this.A0S.CvC(c5qv, message);
    }

    @Override // p000X.InterfaceC141096ir
    public void CvJ(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
        this.A05.CvJ(bundle, message, navigationTrigger);
    }

    @Override // p000X.InterfaceC141096ir
    public void CvZ(Sticker sticker, C5VY c5vy) {
        C24750yX.A0G(c5vy, 1);
        this.A05.CvZ(sticker, c5vy);
    }

    @Override // p000X.InterfaceC141096ir
    public void CxX() {
        this.A05.CxX();
    }

    @Override // p000X.EAJ
    public void Cy7(ThreadCustomization threadCustomization, ThreadThemeInfo threadThemeInfo) {
        this.A0V.Cy7(threadCustomization, threadThemeInfo);
    }

    @Override // p000X.InterfaceC164967n3
    public void CzX(C0RD c0rd) {
        this.A0g.CzX(c0rd);
    }

    @Override // p000X.InterfaceC164967n3
    public void D4l(InterfaceC22119Ag1 interfaceC22119Ag1) {
        this.A0g.D4l(interfaceC22119Ag1);
    }

    @Override // p000X.InterfaceC22117Afz
    public void D5N(InterfaceC187048r6 interfaceC187048r6) {
        this.A0k.A00 = interfaceC187048r6;
    }

    @Override // p000X.InterfaceC164577mQ
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        this.A0D.A09 = interfaceC187048r6;
    }

    @Override // p000X.InterfaceC22118Ag0
    public void D6Z(InterfaceC187048r6 interfaceC187048r6) {
        this.A0l.A00 = interfaceC187048r6;
    }

    @Override // p000X.InterfaceC165037nE
    public void DAL(C6CV c6cv) {
        this.A0S.DAL(c6cv);
    }

    @Override // p000X.InterfaceC165037nE
    public void DAM(String str, String str2) {
        this.A0S.DAM(str, str2);
    }

    @Override // p000X.InterfaceC162567iw
    public void DAk(Context context, FbUserSession fbUserSession, User user) {
        this.A0c.DAk(context, fbUserSession, user);
    }

    @Override // p000X.InterfaceC141096ir
    public void DCR(MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger) {
        this.A05.DCR(montageComposerFragmentParams, navigationTrigger);
    }

    @Override // p000X.InterfaceC162557iv
    public void DCX(boolean z) {
        this.A0A.DCX(z);
    }

    @Override // p000X.InterfaceC165037nE
    public void DGW(Message message) {
        this.A0S.DGW(message);
    }

    @Override // p000X.InterfaceC163697ks
    public void DGm(InterfaceC165057nG interfaceC165057nG) {
        this.A0O.DGm(interfaceC165057nG);
    }

    @Override // p000X.InterfaceC165037nE
    public void DHf() {
        this.A0S.DHf();
    }

    @Override // p000X.InterfaceC165037nE
    public void DHp(int i) {
        this.A0S.DHp(i);
    }

    @Override // p000X.InterfaceC165037nE
    public void DIO() {
        this.A0S.DIO();
    }

    @Override // p000X.InterfaceC165037nE
    public void DIP(ImmutableList immutableList, Runnable runnable) {
        C24750yX.A0G(immutableList, 0);
        this.A0S.DIP(immutableList, runnable);
    }

    @Override // p000X.InterfaceC163727kv
    public void DKP(C7US c7us, String str, boolean z) {
        this.A0t.DKP(c7us, str, false);
    }

    @Override // p000X.InterfaceC163727kv
    public void DKQ(String str) {
        this.A0t.DKQ(str);
    }

    @Override // p000X.InterfaceC163717ku
    public C0X0 getChildFragmentManager() {
        return this.A0Z.A00;
    }

    @Override // p000X.InterfaceC164467mE
    public Context getContext() {
        return this.A06.A00;
    }

    @Override // p000X.InterfaceC50464OTy
    public boolean isVisible() {
        return this.A0K.A00;
    }
}
