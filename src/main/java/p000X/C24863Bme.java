package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bme, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24863Bme extends C1H4 {
    public int A00;
    public C0X0 A01;
    public AbstractC89334Eq A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C29X A05;
    public C6Xc A06;
    public C26807Cjs A07;
    public CommunityMemberListSource A08;
    public InterfaceC30070E7h A09;
    public E9W A0A;
    public InterfaceC30040E6d A0B;
    public InterfaceC30071E7i A0C;
    public EnumC28011By A0D;
    public ThreadKey A0E;
    public ThreadSummary A0F;
    public C45J A0G;
    public C134896Ul A0H;
    public MigColorScheme A0I;
    public InterfaceC36401HRb A0J;
    public ParcelableSecondaryData A0K;
    public Boolean A0L;
    public HashMap A0M;
    public List A0N;
    public List A0O;
    public List A0P;
    public Set A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0248, code lost:
    
        if (r13.length() != 0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x024f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C93914aV c93914aVA2N;
        C1GB c1gbA2N;
        int i;
        AbstractC93944aY c93954aZ;
        int i2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A0I;
        C1GB c1gbA2N2 = null;
        c1gbA2N2 = null;
        C29X c29xA00 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2)).A00(this.A05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0V) {
            C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
            c93934aXA0h.A1m(null);
            if (this.A0R) {
                int i3 = AbstractC93944aY.A00;
                LightColorScheme.A00();
                c93954aZ = new C93954aZ(null, new DS3(c2h4A0V, this, 16), migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132020428), null, "", null, true);
            } else {
                c93954aZ = null;
            }
            c93934aXA0h.A2W(c93954aZ);
            c93934aXA0h.A2a(zA1b);
            c93934aXA0h.A2V(this.A0J);
            CommunityMemberListSource communityMemberListSource = this.A08;
            ParcelableSecondaryData parcelableSecondaryData = this.A0K;
            ThreadKey threadKey = this.A0E;
            ThreadSummary threadSummary = this.A0F;
            String strA08 = threadSummary != null ? threadSummary.A1s : null;
            boolean z = this.A0X;
            Community community = parcelableSecondaryData != null ? (Community) ParcelableSecondaryData.A01(parcelableSecondaryData, Community.class, null) : null;
            if (communityMemberListSource == null) {
                i2 = 2132020429;
                strA08 = AbstractC480029j.A08(c2h4A0V, i2);
                c93934aXA0h.A2X(strA08);
                c93934aXA0h.A2T(migColorScheme);
                c93914aVA2N = c93934aXA0h.A2N();
            } else {
                int iOrdinal = communityMemberListSource.ordinal();
                if (iOrdinal == 10) {
                    i2 = 2132020427;
                    strA08 = AbstractC480029j.A08(c2h4A0V, i2);
                    c93934aXA0h.A2X(strA08);
                    c93934aXA0h.A2T(migColorScheme);
                    c93914aVA2N = c93934aXA0h.A2N();
                } else if (iOrdinal != 20) {
                    if (iOrdinal == 11) {
                        if (C1289065j.A02(community != null ? community.A0T : null)) {
                            i2 = 2132033387;
                        } else if (threadKey != null) {
                            i2 = 2132019072;
                            if (!threadKey.A17()) {
                                i2 = 2132023355;
                            }
                        }
                    }
                    strA08 = AbstractC480029j.A08(c2h4A0V, i2);
                    c93934aXA0h.A2X(strA08);
                    c93934aXA0h.A2T(migColorScheme);
                    c93914aVA2N = c93934aXA0h.A2N();
                } else {
                    if (!z) {
                        if (strA08 != null) {
                        }
                    }
                    i2 = 2132020427;
                    strA08 = AbstractC480029j.A08(c2h4A0V, i2);
                    c93934aXA0h.A2X(strA08);
                    c93934aXA0h.A2T(migColorScheme);
                    c93914aVA2N = c93934aXA0h.A2N();
                }
            }
        } else {
            c93914aVA2N = null;
        }
        c2h4A0V.A00(c93914aVA2N);
        if (this.A0S) {
            c1gbA2N = null;
        } else {
            FbUserSession fbUserSession = this.A03;
            C45J c45j = this.A0G;
            C480129k c480129kA05 = C29h.A05(c2h4A0V.A00);
            c480129kA05.A2P(fbUserSession);
            c480129kA05.A2A("omnipicker_search_bar");
            c480129kA05.A2Q(c45j);
            c480129kA05.A01.A05 = null;
            AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
            c480129kA05.A0L();
            c1gbA2N = c480129kA05.A2N();
        }
        c2h4A0V.A00(c1gbA2N);
        FbUserSession fbUserSession2 = this.A03;
        CommunityMemberListSource communityMemberListSource2 = this.A08;
        ParcelableSecondaryData parcelableSecondaryData2 = this.A0K;
        ThreadKey threadKey2 = this.A0E;
        if (communityMemberListSource2 != null && CommunityMemberListSource.A02.value == communityMemberListSource2.value) {
            Community community2 = parcelableSecondaryData2 != null ? (Community) ParcelableSecondaryData.A01(parcelableSecondaryData2, Community.class, null) : null;
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, zA1b ? 1 : 0);
            if (C1289065j.A02(community2 != null ? community2.A0T : null)) {
                i = 2132033378;
            } else if (threadKey2 != null) {
                i = 2132019950;
                if (!threadKey2.A17()) {
                    i = 2132020342;
                }
            }
            AbstractC22358AkJ.A1P(c2heA0p, AbstractC480029j.A08(c2h4A0V, i));
            c2heA0p.A2p(migColorScheme);
            c2heA0p.A2O(Layout.Alignment.ALIGN_NORMAL);
            AbstractC165617oR.A1C(c2heA0p, EnumC45451zD.A05);
            c2heA0p.A0O();
            c1gbA2N2 = c2heA0p.A2N();
        }
        c2h4A0V.A00(c1gbA2N2);
        C134936Up c134936Up = this.A0H.A0L;
        List list = this.A0N;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        int i4 = this.A00;
        E9W e9w = this.A0A;
        InterfaceC30070E7h interfaceC30070E7h = this.A09;
        EnumC28011By enumC28011By = this.A0D;
        boolean z2 = this.A0T;
        boolean z3 = this.A0U;
        AbstractC89334Eq abstractC89334Eq = this.A02;
        C6Xc c6Xc = this.A06;
        HashMap map = this.A0M;
        ThreadSummary threadSummary2 = this.A0F;
        boolean z4 = this.A0W;
        DQ3 dq3 = DQ3.A00;
        Integer numValueOf = communityMemberListSource2 != null ? Integer.valueOf(communityMemberListSource2.value) : null;
        C0X0 c0x0 = this.A01;
        InterfaceC30071E7i interfaceC30071E7i = this.A0C;
        InterfaceC30040E6d interfaceC30040E6d = this.A0B;
        List list2 = this.A0P;
        Set set = this.A0Q;
        C24484BgX c24484BgX = null;
        C24750yX.A0G(fbUserSession2, 1);
        C18O.A1M(e9w, 2, interfaceC30070E7h);
        C24750yX.A0G(list, 6);
        C24750yX.A0G(list2, 32);
        C24860Bmb c24860Bmb = new C24860Bmb();
        c24860Bmb.A03 = fbUserSession2;
        c24860Bmb.A06 = e9w;
        c24860Bmb.A0D = migColorScheme;
        c24860Bmb.A05 = interfaceC30070E7h;
        c24860Bmb.A0C = c134936Up;
        c24860Bmb.A0K = list;
        c24860Bmb.A0L = arrayListA0t;
        c24860Bmb.A0J = arrayListA0t2;
        c24860Bmb.A0I = arrayListA0t3;
        c24860Bmb.A00 = i4;
        c24860Bmb.A0B = dq3;
        c24860Bmb.A01 = c0x0;
        c24860Bmb.A0A = threadSummary2;
        c24860Bmb.A0Q = z3;
        c24860Bmb.A02 = abstractC89334Eq;
        c24860Bmb.A09 = enumC28011By;
        c24860Bmb.A04 = c6Xc;
        c24860Bmb.A0G = map;
        c24860Bmb.A0P = z2;
        c24860Bmb.A0S = z4;
        c24860Bmb.A0O = zA1b;
        c24860Bmb.A0F = numValueOf;
        c24860Bmb.A0E = parcelableSecondaryData2;
        c24860Bmb.A08 = interfaceC30071E7i;
        c24860Bmb.A07 = interfaceC30040E6d;
        c24860Bmb.A0N = set;
        c24860Bmb.A0H = null;
        c24860Bmb.A0R = zA1b;
        c24860Bmb.A0M = list2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24860Bmb);
        if (this.A0X) {
            List list3 = this.A0O;
            Boolean bool = this.A0L;
            C26807Cjs c26807Cjs = this.A07;
            c24484BgX = new C24484BgX();
            c24484BgX.A00 = fbUserSession2;
            c24484BgX.A02 = migColorScheme;
            c24484BgX.A04 = list3;
            c24484BgX.A03 = bool;
            c24484BgX.A01 = c26807Cjs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return AbstractC165607oQ.A0Y(c24484BgX, c41681s6, c2h4A0V, c29xA00);
    }
}
