package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Anr */
/* loaded from: classes6.dex */
public final class C22572Anr extends AD0 implements InterfaceC22106Afo {
    public LithoView A00;
    public C142436lS A01;
    public InterfaceC22289Aj9 A03;
    public C80113nm A04;
    public C142506lZ A05;
    public String A06;
    public final ImmutableSet A0C;
    public final C273418w A0A = C273318u.A00(135);
    public final String A0M = C18P.A0i();
    public final C159347dU A0G = new C159347dU();
    public final C273418w A08 = AbstractC22354AkF.A0G();
    public final C125525vW A0B = (C125525vW) AbstractC272018e.A05(82808);
    public final C06I A0H = AbstractC22359AkK.A0q();
    public final C273418w A09 = AbstractC165607oQ.A0M();
    public final AnonymousClass469 A0L = (AnonymousClass469) C272118f.A01(16397);
    public final C22423AlN A0J = new C125535vX(AbstractC22698Apy.A00);
    public final C22423AlN A0I = new C125575vc(C5va.A00);
    public final C22423AlN A0K = new C125585vd((Function1[]) Arrays.copyOf(new Function1[0], 0));
    public final C125595ve A0F = new C125595ve();
    public final C45661za A07 = (C45661za) C272118f.A01(16709);
    public C22697Apx A02 = new C22697Apx(null, ImmutableList.m410of(), ImmutableList.m410of(), null, null, AnonymousClass001.A0x());
    public final C51713Oyh A0E = new C51713Oyh(this, 1);
    public final Function1 A0D = C22696Apw.A00;

    public C22572Anr() {
        ImmutableSet immutableSetA06 = ImmutableSet.A06(EnumC84593wU.A0T, EnumC84593wU.A0U, EnumC84593wU.A0V, EnumC84593wU.A0W, EnumC84593wU.A0X);
        C24750yX.A0C(immutableSetA06);
        this.A0C = immutableSetA06;
    }

    private final C26T A00(Context context, FbUserSession fbUserSession, C41681s6 c41681s6) {
        String str;
        FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FbFragmentActivity.class);
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36606629034467303L);
        MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(context, 66204);
        Drawable drawableA09 = AbstractC22356AkH.A09(EnumC34131dQ.A5e, AbstractC165617oR.A0D(this.A09), migColorSchemeA0h);
        this.A03 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(fbUserSession, 68165);
        C80113nm c80113nm = this.A04;
        if (c80113nm == null) {
            str = "rpStore";
        } else {
            ThreadKey threadKey = AbstractC176918Pr.A00(AbstractC165607oQ.A0u(c80113nm)).A00;
            MontageComposerFragmentParams.Builder builderA01 = C125525vW.A01(threadKey, C6HZ.A05, this.A0B, this.A0C);
            builderA01.A0E = C6HV.A17;
            builderA01.A0b = true;
            this.A01 = new C142436lS(builderA01.A00(), new EGH(this, 43));
            C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
            C57162hE c57162hEA0Q2 = AbstractC22352AkD.A0Q();
            C57162hE c57162hEA0Q3 = AbstractC22352AkD.A0Q();
            C142446lT c142446lT = new C142446lT(c41681s6);
            C142456lU c142456lU = new C142456lU(c41681s6);
            C142466lV c142466lV = new C142466lV(c41681s6, c57162hEA0Q, c57162hEA0Q2);
            CT3 ct3 = new CT3();
            ct3.A00 = c41681s6;
            ct3.A01 = c57162hEA0Q3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C142476lW c142476lW = new C142476lW(c41681s6, c57162hEA0Q, c57162hEA0Q3);
            C142486lX c142486lX = new C142486lX(c41681s6);
            C142496lY c142496lY = new C142496lY(c41681s6, c57162hEA0Q3);
            ContentResolver contentResolver = context.getContentResolver();
            C24750yX.A0C(contentResolver);
            C142506lZ c142506lZ = new C142506lZ(contentResolver, this.A0L, true);
            this.A05 = c142506lZ;
            A02(fragmentActivity, fbUserSession, this);
            C26u c26uA00 = C26D.A00(c41681s6);
            C28445Daq c28445DaqA00 = D2C.A00(C142546ld.A00);
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22419AlJ(28, this, new C137236bs(C41681s6.A00(c41681s6)), fragmentActivity, fbUserSession, threadKey));
            C22423AlN c22423AlN = this.A0J;
            C22423AlN c22423AlN2 = this.A0I;
            C22423AlN c22423AlN3 = this.A0K;
            C125595ve c125595ve = this.A0F;
            String str2 = this.A0M;
            DZP dzp = new DZP(this);
            C159347dU c159347dU = this.A0G;
            InterfaceC22289Aj9 interfaceC22289Aj9 = this.A03;
            if (interfaceC22289Aj9 != null) {
                C29979E3u c29979E3uA00 = C29979E3u.A00(fragmentActivity, fbUserSession, this, threadKey, 49);
                C273418w.A0G(this.A08);
                AbstractC93754aD.A13(context);
                boolean zA1Z = C34781ei.A0j(threadKey, true) ? AbstractC93754aD.A1Z(C1CO.A08(), 36325154057640109L) : false;
                C24750yX.A0F(drawableA09);
                C22697Apx c22697Apx = this.A02;
                C0X0 c0x0BH4 = fragmentActivity != null ? fragmentActivity.BH4() : null;
                C90W c90w = new C90W(19, context, this);
                C18O.A1Q(fbUserSession, 2, c22423AlN);
                AbstractC165617oR.A1V(c22423AlN2, 10, c22423AlN3);
                AbstractC22360AkL.A1R(c125595ve, str2);
                C24750yX.A0G(c159347dU, 20);
                C24750yX.A0G(c22697Apx, 27);
                C25208BsL c25208BsL = new C25208BsL();
                c25208BsL.A0A = migColorSchemeA0h;
                c25208BsL.A02 = fbUserSession;
                c25208BsL.A06 = c57162hEA0Q3;
                c25208BsL.A0K = c142496lY;
                c25208BsL.A0N = c28445DaqA00;
                c25208BsL.A05 = c57162hEA0Q2;
                c25208BsL.A03 = c49332FjA0b;
                c25208BsL.A0O = c142506lZ;
                c25208BsL.A0C = c22423AlN;
                c25208BsL.A0B = c22423AlN2;
                c25208BsL.A0D = c22423AlN3;
                c25208BsL.A0J = c142466lV;
                c25208BsL.A07 = c125595ve;
                c25208BsL.A0P = str2;
                c25208BsL.A0F = c142446lT;
                c25208BsL.A0H = c142456lU;
                c25208BsL.A0M = dzp;
                c25208BsL.A04 = c57162hEA0Q;
                c25208BsL.A0G = c142486lX;
                c25208BsL.A0E = c159347dU;
                c25208BsL.A0I = c142476lW;
                c25208BsL.A0L = ct3;
                c25208BsL.A09 = interfaceC22289Aj9;
                c25208BsL.A0R = c29979E3uA00;
                c25208BsL.A0S = zA1Z;
                c25208BsL.A00 = drawableA09;
                c25208BsL.A08 = c22697Apx;
                c25208BsL.A01 = c0x0BH4;
                c25208BsL.A0Q = c90w;
                return AbstractC165617oR.A0G(c26uA00, c25208BsL);
            }
            str = "activeDrawerSharedState";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(Bundle bundle, Bundle bundle2, FragmentActivity fragmentActivity, C22572Anr c22572Anr) {
        Intent intentA0E = C18N.A0E(fragmentActivity, MontageComposerActivity.class);
        intentA0E.putExtras(bundle);
        intentA0E.putExtras(bundle2);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C070909i c070909iA06 = c22572Anr.A0H.A06();
        C069708t c069708t = new C069708t();
        C071509p c071509p = new C071509p(fragmentActivity.activityResultRegistry.A02(new C27938DFl(c03gA0x, c22572Anr, 1), new C071009j(c069708t, c070909iA06), "edit_photo_key"));
        c03gA0x.element = c071509p;
        c071509p.A01(intentA0E);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(FragmentActivity fragmentActivity, FbUserSession fbUserSession, C22572Anr c22572Anr) {
        boolean z;
        if (fragmentActivity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z = fragmentActivity.getApplicationInfo().targetSdkVersion >= 33;
            }
            C22697Apx c22697Apx = c22572Anr.A02;
            ImmutableList immutableListBAa = z ? c22697Apx.BAa() : c22697Apx.BAZ();
            C24750yX.A0F(immutableListBAa);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableListBAa.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((C186188pa) C273418w.A0D(c22572Anr.A0A)).A0C(fragmentActivity).BRh((String) next)) {
                    builder.add(next);
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Iterator<E> it2 = immutableListBAa.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((C186188pa) C273418w.A0D(c22572Anr.A0A)).A0C(fragmentActivity).BRh((String) next2)) {
                    builder2.add(next2);
                }
            }
            ImmutableList immutableListA012 = C1C4.A01(builder2);
            if (immutableListA01.equals(c22572Anr.A02.A02) && immutableListA012.equals(c22572Anr.A02.A01)) {
                return;
            }
            InterfaceC165457nz interfaceC165457nz = c22572Anr.A02;
            c22572Anr.A02 = (C22697Apx) interfaceC165457nz.Anq().DIk(interfaceC165457nz, immutableListA01, immutableListA012);
            LithoView lithoView = c22572Anr.A00;
            if (lithoView != null) {
                lithoView.A10(c22572Anr.A00(fragmentActivity, fbUserSession, AbstractC22352AkD.A0O(lithoView)));
            }
        }
    }

    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "local_media_share_media_picker";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        this.A06 = C18O.A0e();
        this.A03 = (InterfaceC22289Aj9) AbstractC29061Hl.A06(fbUserSessionA08, 68165);
        C80113nm c80113nmA02 = AbstractC79973nY.A02(((C8GE) context).A01);
        this.A04 = c80113nmA02;
        if (c80113nmA02 == null) {
            C24750yX.A0O("rpStore");
            throw C0RU.createAndThrow();
        }
        MontageComposerFragmentParams.Builder builderA01 = C125525vW.A01(AbstractC176918Pr.A00(AbstractC165607oQ.A0u(c80113nmA02)).A00, C6HZ.A05, this.A0B, this.A0C);
        builderA01.A0E = C6HV.A17;
        builderA01.A0b = true;
        this.A01 = new C142436lS(builderA01.A00(), new EGH(this, 44));
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        LithoView lithoView = new LithoView(c41681s6A0L);
        lithoView.A10(A00(context, fbUserSessionA08, c41681s6A0L));
        this.A00 = lithoView;
        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) AnonymousClass039.A00(context, FbFragmentActivity.class);
        if (fbFragmentActivity != null) {
            fbFragmentActivity.A5G(this.A0E);
        }
        return lithoView;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean BXV(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BY1() {
        return true;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean D7q(FbUserSession fbUserSession) {
        InterfaceC22289Aj9 interfaceC22289Aj9 = this.A03;
        if (interfaceC22289Aj9 != null) {
            int i = interfaceC22289Aj9.Ba7(36) ? 36 : 5;
            InterfaceC22289Aj9 interfaceC22289Aj92 = this.A03;
            if (interfaceC22289Aj92 != null) {
                interfaceC22289Aj92.DAQ(i);
                return true;
            }
        }
        C24750yX.A0O("activeDrawerSharedState");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean D9S(FbUserSession fbUserSession) {
        return false;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 10;
    }
}
