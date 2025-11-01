package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R;
import com.facebook.orca.threadview.ThreadViewActivity;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fgp */
/* loaded from: classes7.dex */
public final class C32991Fgp {
    public Context A00;
    public C29S A01;
    public C4BJ A02;
    public C1D3 A03;
    public C3JO A04;
    public C06I A05;
    public InterfaceC12750aj A06;
    public boolean A07;

    public void A00(Menu menu, MenuInflater menuInflater) {
        boolean z = menuInflater instanceof C37365Hoo;
        MenuInflater menuInflater2 = menuInflater;
        if (!z) {
            Context context = this.A00;
            C37365Hoo c37365Hoo = new C37365Hoo(context);
            c37365Hoo.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            menuInflater2 = c37365Hoo;
        }
        if (this.A02.BYw()) {
            menuInflater2.inflate(R.menu._name_removed__res_0x7f0f0009, menu);
            if (this.A00 instanceof InterfaceC36266HLs) {
                menu.removeItem(R.id._name_removed__res_0x7f0b12ed);
            }
        } else {
            menuInflater2.inflate(R.menu._name_removed__res_0x7f0f000a, menu);
        }
        if (this.A00 instanceof ThreadViewActivity) {
            menu.removeItem(R.id._name_removed__res_0x7f0b09d0);
            menu.removeItem(R.id._name_removed__res_0x7f0b12ed);
        }
    }

    public boolean A01(MenuItem menuItem) {
        String strAYw;
        int itemId = menuItem.getItemId();
        if (itemId == R.id._name_removed__res_0x7f0b09d0) {
            Uri.Builder builderA0B = ECI.A0B();
            boolean z = this.A07;
            C3JO c3jo = this.A04;
            if (z) {
                if (!C273418w.A0K(c3jo.A01)) {
                    throw AnonymousClass001.A0q("You're querying community link on not AtWork build");
                }
                AbstractC272018e.A05(148137);
            }
            this.A05.A03().A0B(this.A00, AbstractC93734aB.A0D(AbstractC22356AkH.A0A(builderA0B.authority(c3jo.A00()).path(z ? "/help/work-chat" : "/mobile/messenger/help"), "locale", this.A03.A01())));
        } else {
            if (itemId != R.id._name_removed__res_0x7f0b12ed) {
                return false;
            }
            C52W c52w = (C52W) this.A06.get();
            N3P n3p = new N3P();
            n3p.A00(this.A00);
            ECK.A1S(n3p, c52w, FN1.A0S);
        }
        C29S c29s = this.A01;
        Object obj = this.A00;
        if (!(obj instanceof InterfaceC83863v3) || (strAYw = ((InterfaceC83863v3) obj).AYw()) == null) {
            strAYw = XplatRemoteAsset.UNKNOWN;
        }
        ((C1SJ) c29s.A02.get()).A0D(strAYw, "opt_menu_item", c29s.A00.getResources().getResourceEntryName(menuItem.getItemId()));
        return true;
    }
}
