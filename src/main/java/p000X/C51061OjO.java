package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.OjO */
/* loaded from: classes10.dex */
public final class C51061OjO implements CallerContextable {
    public static final String __redex_internal_original_name = "VideoPlayerManager";
    public int A00;
    public final C115155bM A0B;
    public final C6JJ A0C;
    public final Looper A0F;
    public final C103434sb A0G;
    public final C6JG A0H;
    public final FbVpsController A0I;
    public final InterfaceC12750aj A0L;
    public final List A0J = AnonymousClass001.A0t();
    public final List A0D = AnonymousClass001.A0t();
    public final List A0K = AnonymousClass001.A0t();
    public final List A0E = AnonymousClass001.A0t();
    public final C273418w A01 = C273518x.A00(16424);
    public final C273418w A0A = C273518x.A00(147582);
    public final C273418w A08 = C273518x.A00(49511);
    public final C273418w A06 = C273518x.A00(65754);
    public final C273418w A04 = C273518x.A00(67668);
    public final C273418w A07 = C273518x.A00(147580);
    public final C273418w A03 = C273518x.A00(147581);
    public final C273418w A09 = C273518x.A00(49274);
    public final C273418w A02 = C273518x.A00(66685);
    public final C273418w A05 = C273318u.A00(49515);

    public C51061OjO() {
        FbVpsController fbVpsController = (FbVpsController) C272118f.A01(49291);
        C51069OjW c51069OjW = C51069OjW.A00;
        C6JE c6je = (C6JE) C272118f.A01(69277);
        C103434sb c103434sb = (C103434sb) C272118f.A01(147566);
        C6JG c6jg = (C6JG) C272118f.A01(147574);
        C115155bM c115155bM = (C115155bM) C272118f.A01(147563);
        this.A0B = c115155bM;
        this.A0I = fbVpsController;
        this.A0F = c6je.A01(C1BN.A03(), c115155bM);
        this.A0G = c103434sb;
        this.A0H = c6jg;
        this.A0L = c51069OjW;
        this.A0C = new C6JJ(new C23850wC(C273418w.A0D(this.A04)));
        C273418w.A0G(this.A02);
    }

    public final synchronized C51070OjX A00(Context context, FbUserSession fbUserSession, InterfaceC56019RuP interfaceC56019RuP, C115545c3 c115545c3, C6G0 c6g0) {
        C51062OjP c51062OjP;
        FbVpsController fbVpsController;
        C6JN c6jnA09;
        C115635cD c115635cDA08;
        C51063OjQ c51063OjQ;
        WeakReference weakReferenceA1C;
        int i;
        AbstractC93764aE.A0k(1, fbUserSession, c115545c3, c6g0);
        if (!((MobileConfigUnsafeContext) this.A0B.A00).Ac5(36323938583335840L, false)) {
            C273418w.A0G(this.A08);
        }
        C02M.A05("VideoPlayerManager.createVideoPlayer.initSharedParams", 1518929509);
        try {
            c51062OjP = new C51062OjP(fbUserSession, interfaceC56019RuP, this);
            C02M.A00(160802874);
            C103434sb c103434sb = this.A0G;
            if (C18N.A1X(C103434sb.A01(c103434sb), 2342155626264139107L)) {
                fbVpsController = this.A0I;
                c6jnA09 = fbVpsController.A09();
                c115635cDA08 = null;
            } else {
                fbVpsController = this.A0I;
                c115635cDA08 = fbVpsController.A08();
                c6jnA09 = null;
            }
            Looper looper = this.A0F;
            C0Js c0Js = (C0Js) C273418w.A0D(this.A06);
            C23850wC c23850wC = new C23850wC((C51120OkQ) C273418w.A0D(this.A0A));
            C1CI c1ciA07 = C273418w.A07(this.A01);
            C6JG c6jg = this.A0H;
            HeroPlayerSetting heroPlayerSettingA01 = FbVpsController.A01(fbVpsController);
            c51063OjQ = new C51063OjQ(context, looper, looper, AbstractC187008qz.A00(), fbUserSession, c1ciA07, c0Js, c23850wC, new C23850wC((C51072OjZ) C273418w.A0D(this.A07)), new C23850wC((C51106OkC) C273418w.A0D(this.A03)), c103434sb, c6jg, (C6JO) C273418w.A0D(this.A05), (C52R) C273418w.A0D(this.A09), this.A0C, c51062OjP, c115545c3, c115635cDA08, c6jnA09, heroPlayerSettingA01, c6g0, this.A0L);
            weakReferenceA1C = AbstractC93734aB.A1C(this);
            i = this.A00;
            this.A00 = i + 1;
        } catch (Throwable th) {
            C02M.A00(-388864057);
            throw th;
        }
        return new C51070OjX(c51063OjQ, c51062OjP, weakReferenceA1C, i);
    }
}
