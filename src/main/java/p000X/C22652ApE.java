package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.ApE */
/* loaded from: classes6.dex */
public final class C22652ApE extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44811xz A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C22648ApA A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22487AmR A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0B;

    public C22652ApE() {
        super("MontageGridLayout");
        this.A00 = -1;
    }

    public static final C25444Bwi A00(C41681s6 c41681s6, MigColorScheme migColorScheme, double d, double d2, int i, int i2) {
        BZ9 bz9A05 = C25444Bwi.A05(c41681s6);
        C39014Iem c39014IemA0o = AbstractC22362AkN.A0o();
        c39014IemA0o.A02(0.6f);
        c39014IemA0o.A03(C0CS.A00(C41681s6.A00(c41681s6), 500.0f));
        bz9A05.A2Q(c39014IemA0o.A00());
        bz9A05.A0T();
        C24491Bge c24491Bge = new C24491Bge();
        c24491Bge.A03 = (int) d;
        c24491Bge.A01 = (int) d2;
        c24491Bge.A02 = i;
        c24491Bge.A00 = i2;
        c24491Bge.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bz9A05.A2P(c24491Bge);
        C25444Bwi c25444BwiA2N = bz9A05.A2N();
        C24750yX.A0C(c25444BwiA2N);
        return c25444BwiA2N;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0060  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C1GB c1gbA00;
        C1GB c1gb;
        boolean zEquals;
        int i = c89744Gn.A01;
        if (i != 239257522) {
            if (i == 851046848) {
                C82803sj c82803sj = (C82803sj) obj;
                Object obj2 = c82803sj.A01;
                Object obj3 = c82803sj.A00;
                C24750yX.A0G(obj2, 1);
                C24750yX.A0G(obj3, 2);
                zEquals = obj2.equals(obj3);
            } else {
                if (i != 947264300) {
                    return null;
                }
                C2QD c2qd = (C2QD) obj;
                C4AQ c4aq = c89744Gn.A00.A01;
                EGI egi = (EGI) c2qd.A01;
                EGI egi2 = (EGI) c2qd.A00;
                FbUserSession fbUserSession = ((C22652ApE) c4aq).A06;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(egi, 2);
                C24750yX.A0G(egi2, 3);
                C1C7.A02(null, fbUserSession, 98407);
                EnumC22669ApV enumC22669ApV = egi.A01;
                AbstractC22670ApW abstractC22670ApW = AbstractC22670ApW.$redex_init_class;
                int iOrdinal = enumC22669ApV.ordinal();
                zEquals = false;
                if (iOrdinal == 2 || iOrdinal == 3) {
                    EnumC22669ApV enumC22669ApV2 = egi2.A01;
                    if (enumC22669ApV2 == EnumC22669ApV.A06 || enumC22669ApV2 == EnumC22669ApV.A07) {
                        MontageBucketPreview montageBucketPreview = egi.A02;
                        if (montageBucketPreview == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        MontageBucketPreview montageBucketPreview2 = egi2.A02;
                        if (montageBucketPreview2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (C24750yX.areEqual(montageBucketPreview.A03, montageBucketPreview2.A03) && montageBucketPreview.A02 == montageBucketPreview2.A02 && egi.A06 == egi2.A06) {
                            zEquals = true;
                        }
                    }
                } else if (enumC22669ApV == egi2.A01) {
                }
            }
            return Boolean.valueOf(zEquals);
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq2 = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        EGI egi3 = (EGI) ((C2QO) obj).A01;
        C22652ApE c22652ApE = (C22652ApE) c4aq2;
        C22487AmR c22487AmR = c22652ApE.A09;
        C44811xz c44811xz = c22652ApE.A07;
        MigColorScheme migColorScheme = c22652ApE.A0A;
        int i2 = c22652ApE.A05;
        int i3 = c22652ApE.A03;
        int i4 = c22652ApE.A04;
        int i5 = c22652ApE.A01;
        int i6 = c22652ApE.A02;
        FbUserSession fbUserSession2 = c22652ApE.A06;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c22487AmR, 1);
        C24750yX.A0G(c44811xz, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(fbUserSession2, 9);
        C24750yX.A0G(egi3, 10);
        C272118f.A01(83032);
        EnumC22669ApV enumC22669ApV3 = egi3.A01;
        EnumEntries enumEntries = EnumC22669ApV.A01;
        EAE eae = c22487AmR.A00;
        double d = i2;
        double d2 = i3;
        if (eae == null) {
            throw AnonymousClass001.A0P("No Listener provided for Montage: ");
        }
        AbstractC26351Cc3 abstractC26351Cc3 = AbstractC26351Cc3.$redex_init_class;
        int iOrdinal2 = enumC22669ApV3.ordinal();
        if (iOrdinal2 != 1) {
            if (iOrdinal2 == 0) {
                BXG bxgA05 = C25477BxF.A05(c41681s6);
                C25477BxF c25477BxF = bxgA05.A01;
                c25477BxF.A05 = fbUserSession2;
                BitSet bitSet = bxgA05.A02;
                bitSet.set(0);
                c25477BxF.A06 = egi3;
                bitSet.set(4);
                c25477BxF.A07 = eae;
                bitSet.set(2);
                c25477BxF.A08 = migColorScheme;
                bitSet.set(3);
                c25477BxF.A01 = d;
                bitSet.set(8);
                c25477BxF.A00 = d2;
                bitSet.set(6);
                c25477BxF.A04 = i4;
                bitSet.set(7);
                c25477BxF.A03 = i6;
                bitSet.set(5);
                c25477BxF.A02 = i5;
                bitSet.set(1);
                AbstractC88894Cm.A05(bitSet, bxgA05.A03, 9);
                bxgA05.A0D();
                c1gb = bxgA05.A01;
            } else {
                if (iOrdinal2 != 4 && iOrdinal2 != 2 && iOrdinal2 != 3) {
                    throw AnonymousClass001.A0P(AnonymousClass001.A0Z(egi3, C18M.A00(874), AnonymousClass001.A0k()));
                }
                C22654ApG c22654ApG = new C22654ApG(c41681s6, new C22591AoA());
                C22591AoA c22591AoA = c22654ApG.A01;
                c22591AoA.A06 = egi3;
                BitSet bitSet2 = c22654ApG.A02;
                bitSet2.set(6);
                c22591AoA.A07 = eae;
                bitSet2.set(4);
                c22591AoA.A05 = c44811xz;
                bitSet2.set(2);
                c22654ApG.A2C(AbstractC10760Rg.A0V("page", 0));
                c22654ApG.A1n(EnumC51922Rv.GLOBAL);
                c22591AoA.A08 = migColorScheme;
                bitSet2.set(5);
                c22591AoA.A01 = d;
                bitSet2.set(9);
                c22591AoA.A00 = d2;
                bitSet2.set(7);
                c22591AoA.A03 = i4;
                bitSet2.set(8);
                c22591AoA.A02 = i5;
                bitSet2.set(3);
                c22591AoA.A04 = fbUserSession2;
                bitSet2.set(0);
                c22591AoA.A09 = new HashMap();
                bitSet2.set(1);
                AbstractC88894Cm.A05(bitSet2, c22654ApG.A03, 10);
                c1gb = c22591AoA;
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c22654ApG.A0D();
                    c1gb = c22591AoA;
                }
            }
            C24750yX.A0C(c1gb);
            c1gbA00 = c1gb;
        } else {
            c1gbA00 = A00(c41681s6, migColorScheme, d, d2, i4, i6);
        }
        C2Q5 c2q5 = new C2Q5();
        c2q5.A00(1);
        c2q5.A00 = c1gbA00;
        return new C2Q6(c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C22657ApJ) abstractC64162vT2).A00 = ((C22657ApJ) abstractC64162vT).A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00a7 A[Catch: all -> 0x00f2, TryCatch #0 {, blocks: (B:63:0x0055, B:65:0x0062, B:66:0x006a, B:68:0x0077, B:70:0x0086, B:72:0x008f, B:75:0x0094, B:81:0x00a0, B:83:0x00a3, B:93:0x00b9, B:94:0x00ba, B:84:0x00a7, B:86:0x00ac, B:87:0x00b1, B:96:0x00bd, B:97:0x00be, B:73:0x0090, B:78:0x0097), top: B:104:0x0055, inners: #2 }] */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        int i4;
        FbUserSession fbUserSession = this.A06;
        C24750yX.A0G(fbUserSession, 1);
        Ca1 ca1 = (Ca1) AbstractC272018e.A05(131784);
        InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) C272118f.A01(147528);
        AnonymousClass647 anonymousClass647 = (AnonymousClass647) C1C7.A05(fbUserSession, 100810);
        AnonymousClass643 anonymousClass643 = (AnonymousClass643) C1C7.A05(fbUserSession, 100809);
        if (AnonymousClass647.A00(anonymousClass647).isMarkerOn(5505216)) {
            AnonymousClass647.A00(anonymousClass647).markerPoint(5505216, "tray_items_rendered");
            AtomicBoolean atomicBoolean = anonymousClass647.A00;
            if (atomicBoolean.get()) {
                AnonymousClass647.A00(anonymousClass647).markerEnd(5505216, (short) 2);
                atomicBoolean.set(false);
            }
        }
        synchronized (anonymousClass643) {
            if (AnonymousClass643.A01(anonymousClass643).isMarkerOn(5510782)) {
                AnonymousClass643.A01(anonymousClass643).markerPoint(5510782, "tray_items_rendered");
                if (anonymousClass643.A06 != null) {
                    C22488AmS c22488AmS = anonymousClass643.A06;
                    C24750yX.A0F(c22488AmS);
                    if (c22488AmS.A01().size() > 0) {
                        C22488AmS c22488AmS2 = anonymousClass643.A06;
                        C24750yX.A0F(c22488AmS2);
                        if (c22488AmS2.A06) {
                            synchronized (c22488AmS2) {
                                try {
                                    if (c22488AmS2.A07) {
                                        c22488AmS2.A07 = false;
                                        boolean z3 = c22488AmS2.A01;
                                        boolean z4 = c22488AmS2.A00 == 0;
                                        if (z4) {
                                            C22488AmS.A00(c22488AmS2, z3);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } else {
                        if (anonymousClass643.A06 != null) {
                            C22488AmS c22488AmS3 = anonymousClass643.A06;
                            C24750yX.A0F(c22488AmS3);
                            synchronized (c22488AmS3) {
                                try {
                                    i4 = c22488AmS3.A00;
                                } finally {
                                }
                            }
                        } else {
                            i4 = 0;
                        }
                        AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "tray_image_count_outstanding", i4);
                        AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "end_reason", "non_empty_with_tiles");
                        AnonymousClass643.A01(anonymousClass643).markerEnd(5510782, (short) 2);
                        AnonymousClass643.A02(anonymousClass643);
                        anonymousClass643.A02.set(false);
                    }
                }
            } else {
                C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markMontageTilesRendered called before starting marker");
            }
        }
        interfaceC88614Az.DDo(C0RG.A0N, C0RG.A01, new RunnableC22656ApI(ca1), "montage_homebase_voltron_prefetch");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C22657ApJ) super.A03).A00 = false;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        C24750yX.A0G(c44101wk, 0);
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC22352AkD.A0U(new Object[0], 0), "updateState:MontageGridLayout.setIsDataBound");
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0d(C44101wk c44101wk) {
        C22648ApA c22648ApA = this.A08;
        if (c22648ApA != null) {
            c22648ApA.A00();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C22657ApJ c22657ApJ = (C22657ApJ) super.A03;
        ImmutableList immutableList = this.A0B;
        int i = this.A00;
        boolean z = c22657ApJ.A00;
        C24750yX.A0G(c44101wk, 0);
        if (z && i != -1) {
            AbstractC90174Ip.A0J(c44101wk, i + 1, (int) ((AbstractC22358AkJ.A0J(c44101wk).densityDpi / 160.0f) * 100.0f));
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, immutableList);
        c2q1A0U.A04(AbstractC90174Ip.A0A(c44101wk, C22652ApE.class, "MontageGridLayout"));
        c2q1A0U.A03(AbstractC90174Ip.A0B(c44101wk, C22652ApE.class, "MontageGridLayout"));
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C22652ApE.class, "MontageGridLayout"));
        c45131yYA0W.A00(c2q1A0U);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C22657ApJ();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C22657ApJ();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22652ApE c22652ApE = (C22652ApE) abstractC874845h;
                FbUserSession fbUserSession = this.A06;
                FbUserSession fbUserSession2 = c22652ApE.A06;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c22652ApE.A00) {
                    C44811xz c44811xz = this.A07;
                    C44811xz c44811xz2 = c22652ApE.A07;
                    if (c44811xz != null) {
                        if (!c44811xz.equals(c44811xz2)) {
                            return false;
                        }
                    } else if (c44811xz2 != null) {
                        return false;
                    }
                    if (this.A01 == c22652ApE.A01) {
                        C22487AmR c22487AmR = this.A09;
                        C22487AmR c22487AmR2 = c22652ApE.A09;
                        if (c22487AmR != null) {
                            if (!c22487AmR.equals(c22487AmR2)) {
                                return false;
                            }
                        } else if (c22487AmR2 != null) {
                            return false;
                        }
                        MigColorScheme migColorScheme = this.A0A;
                        MigColorScheme migColorScheme2 = c22652ApE.A0A;
                        if (migColorScheme != null) {
                            if (!migColorScheme.equals(migColorScheme2)) {
                                return false;
                            }
                        } else if (migColorScheme2 != null) {
                            return false;
                        }
                        ImmutableList immutableList = this.A0B;
                        ImmutableList immutableList2 = c22652ApE.A0B;
                        if (immutableList != null) {
                            if (!immutableList.equals(immutableList2)) {
                                return false;
                            }
                        } else if (immutableList2 != null) {
                            return false;
                        }
                        if (this.A02 == c22652ApE.A02) {
                            C22648ApA c22648ApA = this.A08;
                            C22648ApA c22648ApA2 = c22652ApE.A08;
                            if (c22648ApA != null) {
                                if (!c22648ApA.equals(c22648ApA2)) {
                                    return false;
                                }
                            } else if (c22648ApA2 != null) {
                                return false;
                            }
                            if (this.A03 != c22652ApE.A03 || this.A04 != c22652ApE.A04 || this.A05 != c22652ApE.A05) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
