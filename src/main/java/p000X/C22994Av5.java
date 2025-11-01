package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.navigation.home.drawer.model.DisableStateDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerSnippetInfo;
import com.facebook.messaging.navigation.home.drawer.model.PlaceholderDrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Av5 */
/* loaded from: classes6.dex */
public final class C22994Av5 extends C1H4 {
    public static final C22994Av5 $redex_init_class = null;
    public FbUserSession A00;
    public C45441zC A01;
    public C52082Sn A02;
    public C44811xz A03;
    public C27155Cpm A04;
    public C26961CmP A05;
    public DrawerFolderKey A06;
    public InterfaceC30085E7w A07;
    public MigColorScheme A08;
    public List A09;
    public boolean A0A;

    static {
        EnumC45451zD.A05.A00();
    }

    public static final C5DA A05(C22994Av5 c22994Av5, C152617Bx c152617Bx, int i) {
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        C22995Av6 c22995Av6 = c152617Bx.A02;
        anonymousClass572.A03(c22995Av6.A05);
        MigColorScheme migColorScheme = c22994Av5.A08;
        anonymousClass572.A02(migColorScheme);
        anonymousClass572.A01(AbstractC53282Ze.A06);
        AnonymousClass573 anonymousClass573A00 = anonymousClass572.A00();
        C42271tO c42271tO = c22995Av6.A03;
        long jA07 = AbstractC22358AkJ.A07();
        EnumC41021qm enumC41021qm = C22735Aqi.A08;
        C18Q.A0W(c42271tO, migColorScheme, enumC41021qm);
        C5DA c5da = new C5DA(anonymousClass573A00);
        c5da.A04 = c42271tO;
        c5da.A05 = migColorScheme;
        c5da.A03 = enumC41021qm;
        c5da.A00 = i;
        c5da.A01 = jA07;
        c5da.A02 = 9221401712017801216L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5da;
    }

    public static final InterfaceC78183kB A06(FbUserSession fbUserSession, C22995Av6 c22995Av6) {
        if (!c22995Av6.A0C) {
            return c22995Av6.A05;
        }
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A02);
        return ((C27628Cyu) C1C7.A05(fbUserSession, 69553)).A01(c22995Av6.A04, ImmutableList.m411of((Object) userKeyA0a));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C22994Av5 c22994Av5, InterfaceC30085E7w interfaceC30085E7w) {
        Integer numValueOf;
        int i;
        int i2;
        GRh gRh = (GRh) C272118f.A01(101295);
        C24750yX.A0I(c22994Av5.A00, interfaceC30085E7w);
        boolean z = interfaceC30085E7w instanceof C22995Av6;
        FOU fou = (z || (interfaceC30085E7w instanceof C152617Bx)) ? FOU.A01 : FOU.A0S;
        if (z) {
            C22995Av6 c22995Av6 = (C22995Av6) interfaceC30085E7w;
            i = c22995Av6.A03.A00;
            i2 = c22995Av6.A02.A00;
        } else {
            if (!(interfaceC30085E7w instanceof C152617Bx)) {
                numValueOf = null;
                CNR cnr = CNR.SINGLE_CLICK;
                FOJ foj = FOJ.MENU_MAIN_PAGE;
                FOC foc = FOC.HEADER;
                FNY fny = FNY.A01;
                Long lA0b = numValueOf != null ? C18O.A0b(numValueOf) : null;
                Long lA0Z = C18O.A0Z();
                GRh.A00(fou, cnr, foj, null, foc, fny, lA0b, lA0Z, lA0Z, (String) gRh.A00.get(), !C34831en.A00() ? "menu_tab" : "left_nav");
            }
            C152617Bx c152617Bx = (C152617Bx) interfaceC30085E7w;
            i = c152617Bx.A02.A03.A00;
            i2 = c152617Bx.A00;
        }
        numValueOf = Integer.valueOf(i + i2);
        CNR cnr2 = CNR.SINGLE_CLICK;
        FOJ foj2 = FOJ.MENU_MAIN_PAGE;
        FOC foc2 = FOC.HEADER;
        FNY fny2 = FNY.A01;
        if (numValueOf != null) {
        }
        Long lA0Z2 = C18O.A0Z();
        GRh.A00(fou, cnr2, foj2, null, foc2, fny2, lA0b, lA0Z2, lA0Z2, (String) gRh.A00.get(), !C34831en.A00() ? "menu_tab" : "left_nav");
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0428 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x034a A[SYNTHETIC] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        Integer num;
        C29X c29xA0Q;
        InterfaceC162287iU interfaceC162287iUA00;
        int iAk8;
        InterfaceC162287iU interfaceC162287iU;
        DrawerSnippetInfo drawerSnippetInfo;
        E7D e7d;
        E7D c57c;
        boolean z;
        String str;
        String strA0r;
        C23973BVo c23973BVo;
        int i;
        Object next;
        Object next2;
        C24750yX.A0G(c479229a, 0);
        boolean z2 = false;
        C27154Cpl c27154Cpl = (C27154Cpl) C2J4.A00(c479229a, C22415AlF.A00(c479229a, 18), new Object[0]);
        float fA00 = AbstractC22358AkJ.A00(c479229a, C22415AlF.A00(c479229a, 16), new Object[0]);
        float fA002 = AbstractC22358AkJ.A00(c479229a, C22415AlF.A00(c479229a, 19), new Object[0]);
        MigColorScheme migColorScheme = this.A08;
        int iAlQ = migColorScheme.AlQ(C0RG.A1G);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29398Drz.A00);
        Object objA00 = c2jgA00.A00();
        AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) C2J4.A00(c479229a, new C22490AmU(13, c479229a, c2jgA00), new Object[0]);
        C2JI.A00(c479229a, new C22490AmU(12, this, objA00), new Object[]{objA00});
        InterfaceC30085E7w interfaceC30085E7w = this.A07;
        InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) C2J4.A00(c479229a, new C22500Ame(iAlQ, 6, c479229a, this), new Object[]{migColorScheme, interfaceC30085E7w});
        Object objA002 = C2J4.A00(c479229a, C22415AlF.A00(this, 17), new Object[]{migColorScheme, interfaceC30085E7w});
        if (interfaceC30085E7w != null && interfaceC30085E7w.BbU() && interfaceC163557ke != null) {
            z2 = true;
        }
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C24952Bo5 c24952Bo5 = null;
        C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num2, 1.0f, 1)), C0RG.A0D, "drawer_main_content_component", 2), num2, 2, true);
        if (this.A0A) {
            int iBHB = migColorScheme.BHB();
            num = C0RG.A00;
            c29xA0Q = AbstractC165637oT.A0Q(null, num, iBHB, 2);
        } else {
            C29X c29xA00 = C61682qx.A00(AbstractC22359AkK.A0O(this.A01, C61682qx.A00(null, C0RG.A0j, 0, ((int) fA002) | 9221401712017801216L), C0RG.A02), C0RG.A0B, 0, ((int) fA00) | 9221401712017801216L);
            num = C0RG.A00;
            c29xA0Q = AbstractC165637oT.A0Q(c29xA00, num, iAlQ, 2);
        }
        C29X c29xA002 = c29xA0R.A00(c29xA0Q);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z2) {
            FbUserSession fbUserSession = this.A00;
            if (interfaceC163557ke == null) {
                throw C18N.A0j();
            }
            c24952Bo5 = new C24952Bo5(fbUserSession, interfaceC163557ke, num, ((EnumC25955CLb) c2jgA00.A00()).canScrollUp);
        }
        C22957AuU c22957AuUA05 = C22945AuI.A05(AbstractC22352AkD.A0M(c24952Bo5, c2h4A0V));
        c22957AuUA05.A0Y(1.0f);
        c22957AuUA05.A0Z(1.0f);
        c22957AuUA05.A0T();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        c22945AuI.A00 = abstractC89334Eq;
        c22945AuI.A01 = this.A02;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (interfaceC163557ke != null && !z2) {
            builder.add((Object) interfaceC163557ke);
        }
        C27155Cpm c27155Cpm = this.A04;
        FbUserSession fbUserSession2 = this.A00;
        List<BRK> list = this.A09;
        DrawerFolderKey drawerFolderKey = this.A06;
        C44811xz c44811xz = this.A03;
        AbstractC22360AkL.A0x(0, 2, c27155Cpm, fbUserSession2, list);
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(c44811xz, 5);
        int size = 0;
        for (BRK brk : list) {
            List list2 = brk.A06;
            if (!list2.isEmpty()) {
                if (brk.A07 && objA002 != null) {
                    arrayListA0v.add(objA002);
                }
                String str2 = brk.A05;
                if (str2 != null) {
                    InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
                    C24750yX.A0D(interfaceC90634Ku);
                    arrayListA0v.add(new C1086258j(new DFI(c27155Cpm, brk, 48), null, interfaceC90634Ku, null, migColorScheme, str2, brk.A03, null, brk.A04, 3, AbstractC51330Oqj.A00(brk.A02).hashCode(), true));
                }
                Integer num3 = brk.A02;
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list2, 10));
                int i2 = 0;
                for (Object obj : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    BRJ brj = (BRJ) obj;
                    C51286OpT c51286OpT = new C51286OpT(num3, i2, size + i2, 4);
                    DrawerFolderKey drawerFolderKey2 = brj.A03;
                    boolean z3 = drawerFolderKey2 instanceof PlaceholderDrawerFolderKey;
                    boolean z4 = drawerFolderKey2 instanceof DisableStateDrawerFolderKey;
                    String str3 = brj.A06;
                    if (z3) {
                        iAk8 = migColorScheme.CsG(C29V.A0B);
                    } else if (z4) {
                        iAk8 = migColorScheme.Ak8();
                    } else {
                        interfaceC162287iUA00 = AbstractC113435Tt.A00(str3);
                        interfaceC162287iU = interfaceC162287iUA00;
                        if (interfaceC162287iU != null) {
                            throw AnonymousClass001.A0O();
                        }
                        List list3 = brj.A07;
                        if (list3 != null) {
                            Iterator it = list3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                                DrawerSnippetInfo drawerSnippetInfo2 = (DrawerSnippetInfo) next2;
                                if (drawerSnippetInfo2.A02 && drawerSnippetInfo2.A01 != null) {
                                    break;
                                }
                            }
                            drawerSnippetInfo = (DrawerSnippetInfo) next2;
                        } else {
                            drawerSnippetInfo = null;
                        }
                        AnonymousClass571 anonymousClass571A01 = z4 ? AnonymousClass570.A01(drawerSnippetInfo != null ? drawerSnippetInfo.A01 : null, migColorScheme.Ak8()) : AnonymousClass570.A00(drawerSnippetInfo != null ? drawerSnippetInfo.A01 : null);
                        C1083656w c1083656w = new C1083656w();
                        c1083656w.A05(migColorScheme);
                        c1083656w.A00 = drawerFolderKey2.hashCode();
                        AbstractC26044CPn abstractC26044CPn = brj.A02;
                        if (abstractC26044CPn instanceof C51) {
                            Uri uriA04 = C0C4.A04(((C51) abstractC26044CPn).A00);
                            C273418w.A0G(c27154Cpl.A01);
                            c57c = AbstractC157497a8.A00(uriA04, C34831en.A00() ? AbstractC53282Ze.A07 : new C53292Zf(3.0f, 3.0f, 12.0f, 30.0f, 2.25f, 10, 40, 15, 20, 26), EnumC53302Zg.ROUND_RECT, migColorScheme);
                        } else if (abstractC26044CPn instanceof C52) {
                            C52 c52 = (C52) abstractC26044CPn;
                            EnumC34131dQ enumC34131dQ = c52.A00;
                            C24750yX.A0G(enumC34131dQ, 0);
                            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                            U9Q u9q = c52.A01;
                            C24750yX.A0G(u9q, 0);
                            c57c = new C57C(enumC34131dQ, enumC45771zl, u9q, migColorScheme, "", 0);
                        } else {
                            if (abstractC26044CPn != null) {
                                throw C18N.A16();
                            }
                            e7d = null;
                            c1083656w.A03 = e7d;
                            c1083656w.A03(interfaceC162287iU);
                            c1083656w.A02 = anonymousClass571A01;
                            Context context = c27154Cpl.A00;
                            int i4 = i2 + 1;
                            int size2 = list2.size();
                            z = drawerFolderKey != null;
                            boolean zEquals = drawerFolderKey2.equals(drawerFolderKey);
                            str = null;
                            if (list3 != null) {
                                Iterator it2 = list3.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    DrawerSnippetInfo drawerSnippetInfo3 = (DrawerSnippetInfo) next;
                                    if (drawerSnippetInfo3.A02 && drawerSnippetInfo3.A01 != null) {
                                        break;
                                    }
                                }
                                DrawerSnippetInfo drawerSnippetInfo4 = (DrawerSnippetInfo) next;
                                if (drawerSnippetInfo4 != null) {
                                    str = drawerSnippetInfo4.A01;
                                }
                            }
                            strA0r = "";
                            if (str == null) {
                                str = "";
                            }
                            String strA0Z = AbstractC10760Rg.A0Z(str3, str);
                            HeterogeneousMap heterogeneousMap = brj.A04;
                            c23973BVo = (C23973BVo) heterogeneousMap.A00(C23973BVo.A01);
                            if (c23973BVo != null && (i = c23973BVo.A00) > 0 && (strA0r = AbstractC22360AkL.A0r(context.getResources(), i, R.plurals._name_removed__res_0x7f120034)) == null) {
                                C24750yX.A0F(strA0r);
                            }
                            String string = context.getResources().getString(2132021852, Integer.valueOf(i4), Integer.valueOf(size2));
                            C24750yX.A0C(string);
                            StringBuilder sb = new StringBuilder();
                            if (z) {
                                AbstractC49542Gf.A08(context.getString(zEquals ? 2132021853 : 2132021854), sb, true);
                            }
                            AbstractC49542Gf.A08(strA0Z, sb, true);
                            AbstractC49542Gf.A08(string, sb, true);
                            AbstractC49542Gf.A08(strA0r, sb, true);
                            String string2 = sb.toString();
                            C24750yX.A0C(string2);
                            c1083656w.A0A = string2;
                            c1083656w.A04(EnumC1083756x.REGULAR);
                            ImmutableList immutableListM410of = !heterogeneousMap.A00.isEmpty() ? ImmutableList.m410of() : ImmutableList.m411of((Object) new C109505Bt(fbUserSession2, c27155Cpm.A00, drawerFolderKey2, migColorScheme, heterogeneousMap));
                            C24750yX.A0C(immutableListM410of);
                            c1083656w.A06(immutableListM410of);
                            c1083656w.A04 = !z3 ? UBW.A01 : new Gv3(13, c27155Cpm, brj, c51286OpT);
                            if (!drawerFolderKey2.equals(drawerFolderKey)) {
                                c1083656w.A02(new C5EA(new int[]{(int) TypedValue.applyDimension(1, 8.0f, C18O.A08(context)), 0, (int) TypedValue.applyDimension(1, 8.0f, C18O.A08(context)), 0}, TypedValue.applyDimension(1, 16.0f, C18O.A08(context)), TypedValue.applyDimension(1, 16.0f, C18O.A08(context)), migColorScheme.BCk()));
                            }
                            c1083656w.A02(C5E8.A01.A00(fbUserSession2, c44811xz, new C30452ENs(brj)));
                            arrayList.add(c1083656w.A00());
                            i2 = i3;
                        }
                        e7d = c57c;
                        c1083656w.A03 = e7d;
                        c1083656w.A03(interfaceC162287iU);
                        c1083656w.A02 = anonymousClass571A01;
                        Context context2 = c27154Cpl.A00;
                        int i42 = i2 + 1;
                        int size22 = list2.size();
                        if (drawerFolderKey != null) {
                        }
                        boolean zEquals2 = drawerFolderKey2.equals(drawerFolderKey);
                        str = null;
                        if (list3 != null) {
                        }
                        strA0r = "";
                        if (str == null) {
                        }
                        String strA0Z2 = AbstractC10760Rg.A0Z(str3, str);
                        HeterogeneousMap heterogeneousMap2 = brj.A04;
                        c23973BVo = (C23973BVo) heterogeneousMap2.A00(C23973BVo.A01);
                        if (c23973BVo != null) {
                            C24750yX.A0F(strA0r);
                        }
                        String string3 = context2.getResources().getString(2132021852, Integer.valueOf(i42), Integer.valueOf(size22));
                        C24750yX.A0C(string3);
                        StringBuilder sb2 = new StringBuilder();
                        if (z) {
                        }
                        AbstractC49542Gf.A08(strA0Z2, sb2, true);
                        AbstractC49542Gf.A08(string3, sb2, true);
                        AbstractC49542Gf.A08(strA0r, sb2, true);
                        String string22 = sb2.toString();
                        C24750yX.A0C(string22);
                        c1083656w.A0A = string22;
                        c1083656w.A04(EnumC1083756x.REGULAR);
                        if (!heterogeneousMap2.A00.isEmpty()) {
                        }
                        C24750yX.A0C(immutableListM410of);
                        c1083656w.A06(immutableListM410of);
                        c1083656w.A04 = !z3 ? UBW.A01 : new Gv3(13, c27155Cpm, brj, c51286OpT);
                        if (!drawerFolderKey2.equals(drawerFolderKey)) {
                        }
                        c1083656w.A02(C5E8.A01.A00(fbUserSession2, c44811xz, new C30452ENs(brj)));
                        arrayList.add(c1083656w.A00());
                        i2 = i3;
                    }
                    interfaceC162287iUA00 = AbstractC1083856y.A01(str3, iAk8);
                    interfaceC162287iU = interfaceC162287iUA00;
                    if (interfaceC162287iU != null) {
                    }
                }
                arrayListA0v.addAll(arrayList);
            }
            size += list2.size();
        }
        c22957AuUA05.A2O(C1C4.A02(builder, arrayListA0v));
        c22957AuUA05.A0D();
        c2h4A0V.A00(c22957AuUA05.A01);
        return C2H5.A06(c41681s6, c2h4A0V, c29xA002);
    }
}
