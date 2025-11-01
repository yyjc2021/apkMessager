package com.facebook.fos.headers.transparency;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C38312IGn;
import p000X.C40713JPg;
import p000X.C41681s6;
import p000X.C41758Jn3;
import p000X.C48648NEk;
import p000X.EnumC40074Izo;
import p000X.IU1;
import p000X.InterfaceC33671cR;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class HeaderTransparencyInterstitialActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public FbUserSession A00;
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A02 = C271918d.A00(115051);
    public final C0M4 A05 = C271818c.A00(49240);
    public final C0M4 A03 = C271818c.A00(115238);
    public final C0M4 A04 = C271818c.A00(131141);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        LithoView lithoView = new LithoView(c41681s6A0L);
        C41681s6 c41681s6 = lithoView.A0A;
        IU1 iu1 = new IU1();
        C38312IGn c38312IGn = new C38312IGn(iu1, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "listener"};
        c38312IGn.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38312IGn.A02 = bitSetA1D;
        c38312IGn.A00 = iu1;
        c38312IGn.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iu1.A00 = this.A00;
        bitSetA1D.set(0);
        iu1.A01 = new C40713JPg(this, c41681s6A0L);
        bitSetA1D.set(1);
        AbstractC88894Cm.A00(bitSetA1D, strArr);
        c38312IGn.A0D();
        lithoView.A10(c38312IGn.A00);
        setContentView(lithoView);
        C48648NEk c48648NEk = (C48648NEk) this.A02.get();
        C0M4 c0m4 = this.A05;
        boolean zA1X = AbstractC36440HSv.A1X(c0m4);
        c48648NEk.A01(EnumC40074Izo.A04, "", null, AbstractC36440HSv.A08(c0m4), AbstractC36438HSt.A0L(((C41758Jn3) this.A03.get()).A04), true, zA1X);
    }
}
