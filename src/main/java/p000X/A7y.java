package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;

/* loaded from: classes5.dex */
public final class A7y implements View.OnClickListener {

    /* renamed from: $t */
    public final int f734$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public A7y(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f734$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = str;
        this.A01 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        String strA0m;
        AbstractC62122ri abstractC62122riA00;
        String str;
        if (this.f734$t != 0) {
            iA05 = C0DX.A05(-771991597);
            C21055A0h c21055A0h = ((C38841Iaz) this.A00).A01;
            HT4 ht4 = (HT4) this.A01;
            if (ht4.getTypeName() == null) {
                C273418w.A06(c21055A0h.A00).DBI("platform_share", "Unknown MessengerUser GraphQL Object Type");
            }
            String typeName = ht4.getTypeName();
            if (ht4.getBooleanValue(887162311)) {
                strA0m = ht4.A0m();
                abstractC62122riA00 = C21055A0h.A00(c21055A0h, "page_tap_event");
                if (abstractC62122riA00 != null) {
                    str = "page_id";
                    abstractC62122riA00.A09(str, strA0m);
                    abstractC62122riA00.A03();
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("extra_mdotme_userid", this.A03);
                ((XMALinearLayout) ((JO0) this.A02).A00).A0G(new C209359xQ(bundleA0G, null, "xma_action_open_mdotme_link"));
                i = -1753133122;
            } else {
                if ("User".equals(typeName)) {
                    strA0m = ht4.A0m();
                    abstractC62122riA00 = C21055A0h.A00(c21055A0h, "people_tap_event");
                    if (abstractC62122riA00 != null) {
                        str = "target_id";
                        abstractC62122riA00.A09(str, strA0m);
                        abstractC62122riA00.A03();
                    }
                } else {
                    C273418w.A06(c21055A0h.A00).DBI("platform_share", AbstractC10760Rg.A0Z("Unknown MessengerUser GraphQL Object Type", typeName));
                }
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("extra_mdotme_userid", this.A03);
                ((XMALinearLayout) ((JO0) this.A02).A00).A0G(new C209359xQ(bundleA0G2, null, "xma_action_open_mdotme_link"));
                i = -1753133122;
            }
        } else {
            iA05 = C0DX.A05(1100482928);
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            InterfaceC30126E9m interfaceC30126E9m = (InterfaceC30126E9m) this.A02;
            String str2 = this.A03;
            C6UO c6uo = (C6UO) this.A01;
            Bundle bundleA0G3 = C18N.A0G();
            bundleA0G3.putString(AbstractC93724aA.A00(337), str2);
            interfaceC30126E9m.CZY(105, bundleA0G3);
            LBJ lbj = LBJ.A01;
            c6uo.A02(fbUserSession, LBH.A0Q, LBI.THREAD_DETAILS, lbj);
            MZp mZpA04 = C45074LNr.A04("custom");
            mZpA04.A01(MLA.A0f);
            mZpA04.A05("thread_details_click");
            c6uo.A06(mZpA04);
            i = 1045382143;
        }
        C0DX.A0B(i, iA05);
    }
}
