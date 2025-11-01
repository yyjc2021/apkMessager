package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.common.ZeroTrafficEnforcementConfig;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tmm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59350Tmm implements InterfaceC76273es {
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final Set A06;
    public final C85593yk A07;

    public C59350Tmm() {
        C271818c c271818cA00 = C271818c.A00(16582);
        this.A04 = c271818cA00;
        this.A05 = new C271918d(FbInjector.A00(), 16826);
        this.A01 = C271818c.A00(68605);
        this.A06 = AnonymousClass001.A0x();
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A02 = new C27801Bb(contextA00, 65619);
        this.A03 = C271818c.A00(66262);
        C85593yk c85593yk = (C85593yk) C272118f.A01(32900);
        this.A07 = c85593yk;
        c85593yk.A00.add(this);
        C30421Nt c30421Nt = ((ZeroSDKServiceProvider) c271818cA00.get()).A07;
        FbUserSession fbUserSessionA01 = C1BN.A01();
        A00(fbUserSessionA01, c30421Nt, C1O2.NORMAL);
        A00(fbUserSessionA01, c30421Nt, C1O2.DIALTONE);
        C59306Tlu c59306Tlu = new C59306Tlu();
        C59339Tmb c59339Tmb = new C59339Tmb(fbUserSessionA01, this, 2);
        C1069750q c1069750q = C1069750q.A00;
        C5HO.A00(c59306Tlu, c1069750q, c30421Nt, c59339Tmb);
        C5HO.A00(new C59307Tlv(), c1069750q, c30421Nt, new C59339Tmb(fbUserSessionA01, this, 3));
    }

    private void A00(final FbUserSession fbUserSession, C30421Nt c30421Nt, final C1O2 c1o2) {
        C59309Tlx c59309Tlx = new C59309Tlx();
        c59309Tlx.A00 = c1o2;
        C1069350m c1069350mA00 = C56256Rz8.A00(c59309Tlx, 14);
        InterfaceC60103U8d interfaceC60103U8d = new InterfaceC60103U8d() { // from class: X.3Ue
            public static ImmutableList A00(C30441Nv c30441Nv) {
                ImmutableList.Builder builder = new ImmutableList.Builder();
                Iterator it = c30441Nv.iterator();
                while (it.hasNext()) {
                    C68633Cc c68633Cc = (C68633Cc) it.next();
                    builder.add((Object) new ZeroUrlRewriteRule(c68633Cc.A00, c68633Cc.A01));
                }
                return builder.build();
            }

            @Override // p000X.InterfaceC60103U8d
            public /* bridge */ /* synthetic */ void CTG(Object obj) {
                if (AnonymousClass001.A07(obj) != 0) {
                    C59350Tmm c59350Tmm = this;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C1O2 c1o22 = c1o2;
                    C59308Tlw c59308Tlw = new C59308Tlw();
                    c59308Tlw.A00 = c1o22;
                    InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) c59350Tmm.A04.get()).A00;
                    if (interfaceC78003jp == null) {
                        throw AnonymousClass001.A0T("Token component enabled but store is null");
                    }
                    C72403Ug c72403Ug = c59308Tlw.get((C58412TDu) interfaceC78003jp.getState());
                    Parcelable.Creator creator = ZeroToken.CREATOR;
                    String str = c72403Ug.A08;
                    String str2 = c72403Ug.A0H;
                    String str3 = c72403Ug.A0G;
                    String str4 = c72403Ug.A0B;
                    String str5 = c72403Ug.A09;
                    String str6 = c72403Ug.A0A;
                    int i = c72403Ug.A02;
                    C59351Tmn c59351Tmn = c72403Ug.A07;
                    C1F6 c1f6 = new C1F6();
                    c1f6.A07(c59351Tmn);
                    ImmutableSet immutableSetBuild = c1f6.build();
                    C24750yX.A0C(immutableSetBuild);
                    C41781sG c41781sG = new C41781sG();
                    ImmutableList immutableListA00 = A00(c72403Ug.A05);
                    String str7 = c72403Ug.A0J;
                    ImmutableList immutableListA002 = A00(c72403Ug.A04);
                    String str8 = c72403Ug.A0I;
                    int i2 = c72403Ug.A01;
                    String str9 = c72403Ug.A0D;
                    String str10 = c72403Ug.A0F;
                    String str11 = c72403Ug.A0E;
                    String str12 = c72403Ug.A0C;
                    C3LK c3lk = c72403Ug.A03;
                    ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig = ZeroTrafficEnforcementConfig.A00;
                    C30441Nv c30441Nv = c3lk.A01;
                    ImmutableList.Builder builder = new ImmutableList.Builder();
                    builder.addAll(c30441Nv);
                    ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig2 = new ZeroTrafficEnforcementConfig(C1C4.A01(builder), c3lk.A00 / 100.0d, c3lk.A02);
                    C30441Nv c30441Nv2 = c72403Ug.A06;
                    ImmutableList.Builder builder2 = new ImmutableList.Builder();
                    builder2.addAll(c30441Nv2);
                    ZeroToken zeroToken = new ZeroToken(c41781sG, zeroTrafficEnforcementConfig2, immutableListA00, immutableListA002, C1C4.A01(builder2), null, immutableSetBuild, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, null, null, i, i2);
                    Set set = c59350Tmm.A06;
                    synchronized (set) {
                        Iterator it = C18N.A0y(set).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC879347t) it.next()).C5Y(fbUserSession2, zeroToken, c1o22, "", null);
                        }
                    }
                }
            }
        };
        C1069750q c1069750q = C1069750q.A00;
        C5HO.A00(c1069350mA00, c1069750q, c30421Nt, interfaceC60103U8d);
        C59309Tlx c59309Tlx2 = new C59309Tlx();
        c59309Tlx2.A00 = c1o2;
        C5HO.A00(C56256Rz8.A00(c59309Tlx2, 15), c1069750q, c30421Nt, new C59339Tmb(c1o2, this, 1));
    }

    public static boolean A01(C59350Tmm c59350Tmm) {
        if (AbstractC36438HSt.A0v(c59350Tmm.A05).equals("wifi")) {
            return !C18N.A1V(C1DO.A07, C1CO.A08(), 36314240545530032L);
        }
        return false;
    }

    @Override // p000X.InterfaceC76273es
    public void C8H(Map map) {
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) this.A04.get()).A00;
        if (interfaceC78003jp != null) {
            C1O1 c1o1 = new C1O1();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AbstractC56224RyX.A1F(c1o1, entryA13.getKey(), entryA13.getValue());
            }
            SNM snm = new SNM();
            snm.A00 = c1o1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC78003jp.AOu(snm);
        }
    }

    @Override // p000X.InterfaceC76273es
    public void C8I() {
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) this.A04.get()).A00;
        if (interfaceC78003jp != null) {
            interfaceC78003jp.AOu(new C56654SNl());
        }
    }
}
