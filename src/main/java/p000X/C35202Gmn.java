package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gmn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35202Gmn implements HRE, CallerContextable {
    public static final CallerContext A0C = CallerContext.A06(C35202Gmn.class);
    public static final String __redex_internal_original_name = "MontageGrootPlayer";
    public EIT A00;
    public String A02;
    public final LithoView A03;
    public final PlayerOrigin A05;
    public final boolean A07;
    public final FbUserSession A08;
    public final C30280EGi A0A;
    public final EIR A0B;
    public C33831FwX A01 = null;
    public final C0M4 A09 = C271818c.A00(101113);
    public final InterfaceC22232AiA A06 = new EIX(this, 2);
    public final InterfaceC90164Io A04 = C1CO.A08();

    public C35202Gmn(FbUserSession fbUserSession, LithoView lithoView, C30280EGi c30280EGi, EIR eir, PlayerOrigin playerOrigin, boolean z) {
        this.A03 = lithoView;
        this.A05 = playerOrigin;
        this.A0B = eir;
        this.A07 = z;
        this.A0A = c30280EGi;
        this.A08 = fbUserSession;
    }

    private C167227rv A00() {
        if (this.A02 == null) {
            return null;
        }
        return ((C131276Fw) C272118f.A01(66885)).A07(this.A05, this.A02);
    }

    @Override // p000X.HRE
    public int Ahp() {
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null) {
            return 0;
        }
        return c167227rvA00.A02();
    }

    @Override // p000X.HRE
    public float Ahu() {
        C167327sI c167327sIA04;
        int iBND;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null || (iBND = c167327sIA04.BND()) <= 0) {
            return 0.0f;
        }
        return c167327sIA04.Ahp() / iBND;
    }

    @Override // p000X.HRE
    public int Akm() {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) {
            return 0;
        }
        return c167327sIA04.BND();
    }

    @Override // p000X.HRE
    public View BNo() {
        return this.A03;
    }

    @Override // p000X.HRE
    public boolean Bbm() {
        C167227rv c167227rvA00 = A00();
        return (c167227rvA00 == null || c167227rvA00.A06() == null || !c167227rvA00.A06().A00()) ? false : true;
    }

    @Override // p000X.HRE
    public void BeU(Uri uri, VideoPlayerParams videoPlayerParams, int i, int i2, boolean z) {
        Preconditions.checkArgument(C18O.A1T(i2));
        this.A0A.A03(uri, videoPlayerParams);
        EIR eir = this.A0B;
        if (eir != null) {
            FbUserSession fbUserSession = this.A08;
            PlayerOrigin playerOrigin = this.A05;
            C24750yX.A0I(fbUserSession, playerOrigin);
            C273418w.A0E(eir.A00).execute(new EIU(fbUserSession, eir, playerOrigin, videoPlayerParams));
        }
        FbUserSession fbUserSession2 = this.A08;
        C6J8 c6j8 = new C6J8(fbUserSession2);
        c6j8.A02 = videoPlayerParams;
        c6j8.A00 = i / i2;
        c6j8.A02(A0C);
        if (uri != null) {
            c6j8.A04(C2CD.A00(uri), "CoverImageParamsKey");
        }
        if (this.A00 != null) {
            if (C18N.A1X(this.A04, 36311594846850487L)) {
                this.A00.A00.A0G.Bxy();
            }
            this.A09.get();
            if (!C18N.A1X(C1CO.A05(fbUserSession2), 72341474196855755L)) {
                this.A00.A00.A0G.By3();
            }
        }
        this.A02 = videoPlayerParams.A0u;
        if (this.A01 == null) {
            C33831FwX c33831FwX = new C33831FwX();
            this.A01 = c33831FwX;
            C34010G0a c34010G0a = new C34010G0a(this, z);
            Ev8 ev8 = new Ev8();
            ev8.A01 = c33831FwX;
            ev8.A00 = c34010G0a;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = this.A03;
            lithoView.A11(AbstractC165607oQ.A0X(C26D.A01(lithoView.A0A, null, 0), ev8));
        }
        C33831FwX c33831FwX2 = this.A01;
        if (c33831FwX2 != null) {
            c33831FwX2.A00.D60(c6j8.A01());
        }
    }

    @Override // p000X.HRE
    public void ChJ(EnumC105054wK enumC105054wK) {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) {
            return;
        }
        c167327sIA04.ChJ(enumC105054wK);
    }

    @Override // p000X.HRE
    public void Cn1() {
        this.A09.get();
        if (C18N.A1X(C1CO.A05(this.A08), 72341474196790218L)) {
            LithoView lithoView = this.A03;
            lithoView.A0m();
            lithoView.A0y();
        }
    }

    @Override // p000X.HRE
    public void CsQ() {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) {
            return;
        }
        c167327sIA04.ChJ(EnumC105054wK.A2g);
    }

    @Override // p000X.HRE
    public void Cws(EIT eit) {
        this.A00 = eit;
    }

    @Override // p000X.HRE
    public void D1b(boolean z) {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) {
            return;
        }
        c167327sIA04.A1I(EnumC105054wK.A00, z ? 0.0f : 1.0f);
    }

    @Override // p000X.HRE
    public void DGZ() {
        C33831FwX c33831FwX = this.A01;
        if (c33831FwX != null) {
            c33831FwX.A00.D60(null);
        }
    }

    @Override // p000X.HRE
    public void pause() {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) {
            return;
        }
        c167327sIA04.Cgd(EnumC105054wK.A2g);
    }

    @Override // p000X.HRE
    public void stop() {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = A00();
        if (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) {
            return;
        }
        EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
        c167327sIA04.Cub(enumC105054wK, 0);
        c167327sIA04.Cgd(enumC105054wK);
    }
}
