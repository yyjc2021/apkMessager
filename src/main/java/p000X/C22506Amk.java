package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Amk */
/* loaded from: classes6.dex */
public final class C22506Amk extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;
    public C89744Gn A05;
    public C52052Sj A06;
    public C52052Sj A07;
    public C52052Sj A08;
    public C52052Sj A09;
    public C52052Sj A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30106E8s A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30107E8t A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142456lU A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142476lW A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30111E8x A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function1 A0I;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function2 A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0Q;

    public C22506Amk() {
        super("GalleryAlbumSelectionHeader");
        this.A0K = false;
        this.A00 = -6841697;
        this.A01 = -16777216;
        this.A03 = -16777216;
    }

    public static BZH A05(C41681s6 c41681s6) {
        C22506Amk c22506Amk = new C22506Amk();
        BZH bzh = new BZH(c22506Amk, c41681s6, 0, 0);
        bzh.A03 = new String[]{"collapseDelegate", "externalMediaFolderFactory", "fbUserSession", "hdButtonInitialState", "hdToggleSelectionProxy", "hideAlbumListProxy", "migColorScheme", "onGooglePhotosButtonClicked", "onHdButtonClicked", "showAlbumListProxy", "showAlbumToggle", "showGooglePhotosButton", "showHdMediaToggleInCollapsedState", "tintColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
        bzh.A02 = bitSetA1D;
        bzh.A01 = c22506Amk;
        bzh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzh;
    }

    public static void A06(C41681s6 c41681s6) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22352AkD.A0U(C18N.A1Z(), 3), "updateState:GalleryAlbumSelectionHeader.onUpdateAlbumListVisibilityState");
        }
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        Intent intent;
        switch (c89744Gn.A01) {
            case -1979352745:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C22506Amk c22506Amk = (C22506Amk) c4aq;
                C22510Amo c22510Amo = (C22510Amo) C1GB.A01(c41681s6).A00();
                C142476lW c142476lW = c22506Amk.A0F;
                Function2 function2 = c22506Amk.A0J;
                boolean z2 = c22510Amo.A05;
                int i = c22510Amo.A00;
                AbstractC93764aE.A13(c41681s6, c142476lW, function2);
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:GalleryAlbumSelectionHeader.onUpdateHdToggleSelectionState");
                }
                boolean z3 = !z2;
                c142476lW.A00(z3);
                function2.invoke(Boolean.valueOf(z3), Integer.valueOf(i));
                return null;
            case -1794151755:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C40193J4h c40193J4h = ((C22510Amo) C1GB.A01(c1gf2.A00).A00()).A01;
                Function1 function1 = ((C22506Amk) c4aq2).A0I;
                C24750yX.A0G(function1, 2);
                if (c40193J4h != null && (intent = c40193J4h.A00) != null) {
                    function1.invoke(intent);
                    return null;
                }
                return null;
            case -1757365105:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s62 = c1gf3.A00;
                InterfaceC30111E8x interfaceC30111E8x = ((C22506Amk) c4aq3).A0G;
                boolean zA0V = C24750yX.A0V(c41681s62, interfaceC30111E8x);
                InterfaceC30107E8t interfaceC30107E8t = ((C22506Amk) ((AbstractC63432tz) c41681s62.A02)).A0D;
                boolean z4 = ((C22510Amo) C1GB.A01(c41681s62).A00()).A04;
                C24750yX.A0G(interfaceC30107E8t, zA0V ? 1 : 0);
                if (z4) {
                    interfaceC30107E8t.BSD();
                    A06(c41681s62);
                    z = true;
                } else {
                    z = false;
                }
                if (!Boolean.valueOf(z).booleanValue()) {
                    interfaceC30111E8x.AGj();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -305129237:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s63 = c1gf4.A00;
                C22506Amk c22506Amk2 = (C22506Amk) c4aq4;
                C22510Amo c22510Amo2 = (C22510Amo) C1GB.A01(c41681s63).A00();
                C142456lU c142456lU = c22506Amk2.A0E;
                InterfaceC30107E8t interfaceC30107E8t2 = c22506Amk2.A0D;
                boolean z5 = c22510Amo2.A04;
                AbstractC93764aE.A13(c41681s63, c142456lU, interfaceC30107E8t2);
                if (z5) {
                    interfaceC30107E8t2.BSD();
                } else {
                    AbstractC165617oR.A1N(c142456lU.A01, new C26595CgK());
                }
                A06(c41681s63);
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x019c A[PHI: r13
      0x019c: PHI (r13v4 java.lang.Object) = (r13v1 java.lang.Object), (r13v2 java.lang.Object) binds: [B:101:0x012f, B:119:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e2  */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C2GF c2gfA0E;
        C49302Fg c49302FgA2N;
        EnumC34131dQ enumC34131dQ;
        C22510Amo c22510Amo = (C22510Amo) C1GB.A01(c41681s6).A00();
        FbUserSession fbUserSession = this.A04;
        boolean z = this.A0O;
        boolean z2 = this.A0P;
        int i = this.A02;
        C142476lW c142476lW = this.A0F;
        Function2 function2 = this.A0J;
        MigColorScheme migColorScheme = this.A0B;
        int i2 = this.A03;
        int i3 = this.A01;
        boolean z3 = this.A0L;
        Integer num = this.A0H;
        boolean z4 = this.A0K;
        boolean z5 = c22510Amo.A03;
        String str = c22510Amo.A02;
        boolean z6 = c22510Amo.A04;
        boolean z7 = c22510Amo.A07;
        boolean z8 = c22510Amo.A05;
        boolean z9 = c22510Amo.A06;
        C40193J4h c40193J4h = c22510Amo.A01;
        ?? A0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC93764aE.A14(c142476lW, function2, migColorScheme);
        C24750yX.A0G(str, 17);
        C1GB c1gbA0E = null;
        if (z9) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165607oQ.A1M(c2ggA05);
            c2ggA05.A0G();
            c2ggA05.A14(R.attr._name_removed__res_0x7f040bca);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C22506Amk.class, "GalleryAlbumSelectionHeader", -1757365105);
            c2ggA05.A2P(i);
            c2ggA05.A17(2132022993);
            c2ggA05.A2S(AbstractC22355AkG.A0F().A00());
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        } else {
            c2gfA0E = null;
        }
        List listA0j = AbstractC12100Xa.A0j(C24750yX.A07(c2gfA0E));
        if (!z2 || c40193J4h == null) {
            c49302FgA2N = null;
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            AbstractC22356AkH.A1E(c49312FhA05);
            c49312FhA05.A11(4.0f);
            c49312FhA05.A2Q();
            c49312FhA05.A2S(c40193J4h.A01);
            AbstractC22354AkF.A1H(c49312FhA05, c41681s6, C22506Amk.class, "GalleryAlbumSelectionHeader", -1794151755);
            c49302FgA2N = c49312FhA05.A2N();
        }
        if (z7 && !z3) {
            C29Y c29y = C29X.A02;
            C29X c29xA01 = C61692qy.A01(null, C0RG.A15, new C8t9(z8, 12), 0);
            C272118f.A01(147867);
            if (C18N.A1X(C1CO.A03(), 72342152801231181L)) {
                c1gbA0E = new C22509Amn(fbUserSession, c41681s6.A0E(C22506Amk.class, "GalleryAlbumSelectionHeader", -1979352745), C61682qx.A00(null, C0RG.A03, 0, C8t6.A02(C0RG.A0j)), migColorScheme, z8);
            } else {
                C2GG c2ggA052 = C2GF.A05(c41681s6);
                if (!z8) {
                    i = -6841697;
                }
                c2ggA052.A2P(i);
                c2ggA052.A0G();
                c2ggA052.A17(2132022995);
                C45761zk c45761zkA0F = AbstractC22355AkG.A0F();
                if (z8) {
                    C272118f.A01(147867);
                    enumC34131dQ = C18N.A1X(C1CO.A03(), 72342152801296718L) ? EnumC34131dQ.A4H : EnumC34131dQ.A4G;
                } else {
                    enumC34131dQ = EnumC34131dQ.A4I;
                }
                AbstractC165617oR.A16(c2ggA052, enumC34131dQ, c45761zkA0F);
                AbstractC22354AkF.A1H(c2ggA052, c41681s6, C22506Amk.class, "GalleryAlbumSelectionHeader", -1979352745);
                AbstractC49322Fi.A00(c2ggA052, c29xA01);
                c1gbA0E = AbstractC22352AkD.A0E(c2ggA052);
                C24750yX.A0F(c1gbA0E);
            }
        }
        int i4 = 1;
        List listA0j2 = AbstractC12100Xa.A0j(AbstractC16250gj.A1H(c49302FgA2N, c1gbA0E));
        int size = listA0j.size() - listA0j2.size();
        Object objA01 = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1N(num != null ? num.intValue() : C01882._name_removed__res_0x7f19000e);
        if (!z4) {
            objA01 = C272118f.A01(147867);
            AnonymousClass277 anonymousClass277 = C18N.A1X(C1CO.A03(), 72342152801362255L) ? AnonymousClass277.END : AnonymousClass277.HORIZONTAL;
            anonymousClass273A01.A1r(anonymousClass277);
            EnumC681138n enumC681138n = EnumC681138n.COLUMN;
            AnonymousClass205 anonymousClass205 = ((AbstractC63432tz) anonymousClass273A01.A00).A00;
            if (anonymousClass205 != null) {
                anonymousClass205.A0e(enumC681138n, AbstractC22352AkD.A01(anonymousClass273A01, 4.0f));
            }
            anonymousClass273A01.A2F(false);
            anonymousClass273A01.A0T();
            Iterator it = listA0j.iterator();
            while (it.hasNext()) {
                anonymousClass273A01.A2P((C1GB) it.next());
            }
            if (size < 0) {
                if (z4) {
                    int iAbs = Math.abs(size);
                    if (A0Q <= iAbs) {
                        int i5 = 1;
                        while (true) {
                            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                            anonymousClass273A012.A1K(C01882._name_removed__res_0x7f19000b);
                            AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
                            if (i5 == iAbs) {
                                break;
                            }
                            i5++;
                        }
                    }
                } else {
                    if (objA01 == null) {
                        C272118f.A01(147867);
                    }
                    if (!C18N.A1X(C1CO.A03(), 72342152801362255L)) {
                    }
                }
            }
            C22508Amm c22508Amm = new C22508Amm(c41681s6, new C22507Aml());
            C22507Aml c22507Aml = c22508Amm.A01;
            c22507Aml.A02 = fbUserSession;
            BitSet bitSet = c22508Amm.A02;
            bitSet.set(A0Q == true ? 1 : 0);
            c22507Aml.A07 = z6;
            bitSet.set(2);
            c22507Aml.A04 = str;
            bitSet.set(4);
            c22507Aml.A08 = z;
            bitSet.set(3);
            c22507Aml.A05 = z5;
            bitSet.set(0);
            c22507Aml.A01 = i2;
            c22507Aml.A00 = i3;
            c22507Aml.A03 = c41681s6.A0E(C22506Amk.class, "GalleryAlbumSelectionHeader", -305129237);
            c22507Aml.A06 = z4;
            AbstractC88894Cm.A04(bitSet, c22508Amm.A03);
            C18Q.A0O(c22508Amm);
            anonymousClass273A01.A2P(c22507Aml);
            if (size > 0) {
                while (true) {
                    AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A013.A1K(C01882._name_removed__res_0x7f19000b);
                    AbstractC22352AkD.A1K(anonymousClass273A013, anonymousClass273A01);
                    if (i4 == size) {
                        break;
                    }
                    i4++;
                }
            }
            Iterator it2 = listA0j2.iterator();
            while (it2.hasNext()) {
                anonymousClass273A01.A2P((C1GB) it2.next());
            }
            return anonymousClass273A01.A00;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C22510Amo();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        boolean z;
        C41681s6 c41681s6;
        C52122Sr c52122SrA0U;
        String str;
        boolean z2;
        switch (c52052Sj.A02) {
            case -1596505398:
                c41681s6 = c52052Sj.A00;
                boolean z3 = ((C27067CoK) obj).A00;
                C24750yX.A0G(c41681s6, 0);
                C1GB c1gb = c41681s6.A02;
                if (z3) {
                    if (c1gb != null) {
                        c52122SrA0U = AbstractC22352AkD.A0U(new Object[0], 2);
                        str = "updateState:GalleryAlbumSelectionHeader.onSelectHdToggleSelectionState";
                        break;
                    }
                    return null;
                }
                if (c1gb != null) {
                    c52122SrA0U = AbstractC22359AkK.A0M();
                    str = "updateState:GalleryAlbumSelectionHeader.onUnselectHdToggleSelectionState";
                    break;
                }
                return null;
            case 734181858:
                c41681s6 = c52052Sj.A00;
                boolean z4 = ((C27066CoJ) obj).A00;
                if (AbstractC22356AkH.A0M(c41681s6) != null) {
                    c52122SrA0U = AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z4), 4);
                    str = "updateState:GalleryAlbumSelectionHeader.onUpdateCloseButtonVisibility";
                    break;
                }
                return null;
            case 1474100937:
                C41681s6 c41681s62 = c52052Sj.A00;
                GDY gdy = (GDY) objArr[0];
                C18O.A1K(c41681s62, 0, gdy);
                String str2 = gdy.A03;
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22352AkD.A0U(new Object[]{str2}, 8), "updateState:GalleryAlbumSelectionHeader.onUpdateTitle");
                }
                A06(c41681s62);
                return null;
            case 2027410760:
                C41681s6 c41681s63 = c52052Sj.A00;
                InterfaceC30107E8t interfaceC30107E8t = ((C22506Amk) c52052Sj.A01).A0D;
                boolean z5 = ((C22510Amo) C1GB.A01(c41681s63).A00()).A04;
                C24750yX.A0I(c41681s63, interfaceC30107E8t);
                if (z5) {
                    interfaceC30107E8t.BSD();
                    A06(c41681s63);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2042417689:
                C27197CqS c27197CqS = (C27197CqS) obj;
                c41681s6 = c52052Sj.A00;
                C4BA c4ba = c52052Sj.A01;
                int i = c27197CqS.A00;
                boolean z6 = c27197CqS.A01;
                C22506Amk c22506Amk = (C22506Amk) c4ba;
                boolean z7 = c22506Amk.A0Q;
                C142476lW c142476lW = c22506Amk.A0F;
                boolean z8 = c22506Amk.A0M;
                boolean z9 = ((C22510Amo) C1GB.A01(c41681s6).A00()).A05;
                AbstractC93754aD.A1K(c41681s6, c142476lW);
                if (z7) {
                    if (i == 0) {
                        if (!z8 && c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22359AkK.A0M(), "updateState:GalleryAlbumSelectionHeader.onUnselectHdToggleSelectionState");
                        }
                        if (c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z7), 5), "updateState:GalleryAlbumSelectionHeader.onUpdateHdToggleVisibility");
                        }
                    } else {
                        boolean z10 = !z6;
                        if (c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z10), 5), "updateState:GalleryAlbumSelectionHeader.onUpdateHdToggleVisibility");
                        }
                        if (!z6) {
                            z2 = true;
                            if (!z9) {
                            }
                            c142476lW.A00(z2);
                        }
                        z2 = false;
                        c142476lW.A00(z2);
                    }
                }
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(AnonymousClass001.A1Z(i), 7), "updateState:GalleryAlbumSelectionHeader.onUpdateSelectedCountState");
                }
                if (c41681s6.A02 != null) {
                    c52122SrA0U = AbstractC22352AkD.A0U(AnonymousClass001.A1Z(i), 6);
                    str = "updateState:GalleryAlbumSelectionHeader.onUpdateAlbumToggleState";
                    break;
                }
                return null;
            default:
                return null;
        }
        c41681s6.A0S(c52122SrA0U, str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A09, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A07, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A08, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0A, this, c44501xT);
        C52052Sj c52052Sj = this.A06;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C22510Amo c22510Amo = (C22510Amo) abstractC64162vT;
        FbUserSession fbUserSession = this.A04;
        boolean z = this.A0Q;
        boolean z2 = this.A0N;
        InterfaceC30106E8s interfaceC30106E8s = this.A0C;
        C18O.A1P(c41681s6, 0, fbUserSession);
        Boolean boolValueOf = Boolean.valueOf(z2);
        Boolean boolValueOf2 = Boolean.valueOf(z);
        String strA0P = c41681s6.A0P(2132022990);
        Object objA0V = interfaceC30106E8s != null ? AbstractC12100Xa.A0V(interfaceC30106E8s.AnU(C41681s6.A00(c41681s6))) : null;
        c22510Amo.A03 = true;
        c22510Amo.A05 = boolValueOf.booleanValue();
        c22510Amo.A07 = boolValueOf2.booleanValue();
        c22510Amo.A06 = false;
        c22510Amo.A02 = strA0P;
        c22510Amo.A01 = (C40193J4h) objA0V;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0K), this.A0G, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0M), this.A0C, this.A04, Boolean.valueOf(this.A0N), this.A0F, this.A0D, Integer.valueOf(this.A00), this.A0B, this.A0I, this.A0J, this.A0E, Boolean.valueOf(this.A0O), Boolean.valueOf(this.A0P), Boolean.valueOf(this.A0Q), null, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0H};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
