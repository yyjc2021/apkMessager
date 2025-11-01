package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lse, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46169Lse extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PaginableList A04;
    public C89744Gn A05;
    public C48631NDf A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C46169Lse() {
        super("BaseInternalPaginableListSection");
        this.A07 = true;
        this.A00 = 1;
        this.A01 = 5;
        this.A02 = 10;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C46169Lse) abstractC874845h).A06;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C46168Lsd c46168Lsd = (C46168Lsd) abstractC64162vT;
        C46168Lsd c46168Lsd2 = (C46168Lsd) abstractC64162vT2;
        c46168Lsd2.A05 = c46168Lsd.A05;
        c46168Lsd2.A01 = c46168Lsd.A01;
        c46168Lsd2.A00 = c46168Lsd.A00;
        c46168Lsd2.A03 = c46168Lsd.A03;
        c46168Lsd2.A02 = c46168Lsd.A02;
        c46168Lsd2.A04 = c46168Lsd.A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        int i4;
        C0M4 c0m4;
        C46168Lsd c46168Lsd = (C46168Lsd) super.A03;
        PaginableList paginableList = this.A04;
        int i5 = c46168Lsd.A00;
        C48307Mz0 c48307Mz0 = c46168Lsd.A04;
        Object objA05 = AbstractC272018e.A05(132707);
        C47918MqT c47918MqT = (C47918MqT) objA05;
        if (i5 != 0) {
            String str = paginableList.nextPageUUID;
            if (paginableList.isLoadingNext || AbstractC29281Ij.A0A(str) || !c48307Mz0.A00(str)) {
                return;
            }
            for (C2Q9 c2q9 : c45201yg.A00) {
                if (c2q9 != null && ((i4 = c2q9.A03) == -1 || i4 == 1)) {
                    synchronized (c48307Mz0) {
                        c48307Mz0.A01.remove(str);
                    }
                    int iHashCode = str.hashCode();
                    synchronized (objA05) {
                        c0m4 = c47918MqT.A01;
                        C18N.A0W(c0m4).markerPoint(i5, iHashCode, "render_end", C18P.A0E(c47918MqT.A00), TimeUnit.MILLISECONDS);
                    }
                    synchronized (objA05) {
                        C18N.A0V(c0m4).markerEnd(i5, iHashCode, (short) 2);
                    }
                    return;
                }
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C46169Lse) abstractC874845h2).A06 = ((C46169Lse) abstractC874845h).A06;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Z(C44101wk c44101wk) {
        C46168Lsd c46168Lsd = (C46168Lsd) super.A03;
        C48631NDf c48631NDf = this.A06;
        MSD msd = c46168Lsd.A02;
        MQW mqw = c46168Lsd.A03;
        EnumC46569MFw enumC46569MFw = c46168Lsd.A01;
        Throwable th = c46168Lsd.A05;
        C0NH c0nhA0D = C18O.A0D();
        if (c48631NDf == null) {
            AbstractC44814L6t.A1C(c0nhA0D, C09D.A01("BasePaginableListSection", "null service param in onBindService()"), AnonymousClass001.A0L("service should not be null"));
            return;
        }
        if (mqw != null) {
            mqw.A01.set(c48631NDf);
        }
        if (msd != null) {
            synchronized (msd) {
                msd.A00 = c44101wk;
                msd.A01 = enumC46569MFw;
                msd.A02 = th;
            }
            c48631NDf.A05.set(msd);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C46168Lsd c46168Lsd = (C46168Lsd) super.A03;
        FbUserSession fbUserSession = this.A03;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.INITIAL_STATE;
        MSD msd = new MSD();
        msd.A00 = c44101wk;
        Integer numValueOf = Integer.valueOf(C18N.A1X(C1CO.A08(), 36311955623121018L) ? 25821189 : 0);
        MQW mqw = new MQW();
        mqw.A01 = new AtomicReference();
        mqw.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48307Mz0 c48307Mz0 = new C48307Mz0();
        c46168Lsd.A01 = enumC46569MFw;
        c46168Lsd.A02 = msd;
        if (numValueOf != null) {
            c46168Lsd.A00 = numValueOf.intValue();
        }
        c46168Lsd.A03 = mqw;
        c46168Lsd.A04 = c48307Mz0;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        this.A06 = (C48631NDf) AbstractC272018e.A05(132706);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0e(C44101wk c44101wk) {
        C46168Lsd c46168Lsd = (C46168Lsd) super.A03;
        C48631NDf c48631NDf = this.A06;
        MSD msd = c46168Lsd.A02;
        MQW mqw = c46168Lsd.A03;
        C0NH c0nhA0D = C18O.A0D();
        if (c48631NDf == null) {
            AbstractC44814L6t.A1C(c0nhA0D, C09D.A01("BasePaginableListSection", "null service param in onUnbindService()"), AnonymousClass001.A0L("service should not be null"));
            return;
        }
        c48631NDf.A05.set(null);
        if (msd != null) {
            synchronized (msd) {
                msd.A00 = null;
            }
        }
        if (mqw != null) {
            mqw.A01.set(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        int i6;
        String strA0e;
        boolean z;
        boolean z2;
        boolean z3;
        C46168Lsd c46168Lsd = (C46168Lsd) super.A03;
        PaginableList paginableList = this.A04;
        int i7 = this.A01;
        int i8 = this.A02;
        boolean z4 = this.A07;
        int i9 = this.A00;
        int i10 = c46168Lsd.A00;
        MQW mqw = c46168Lsd.A03;
        C48307Mz0 c48307Mz0 = c46168Lsd.A04;
        C47918MqT c47918MqT = (C47918MqT) AbstractC272018e.A05(132707);
        C0NH c0nhA0D = C18O.A0D();
        if (paginableList == null || mqw == null || !z4 || i2 == -1 || (i6 = i2 + 1) < i3 - i7) {
            return;
        }
        if (i8 <= 0) {
            C09E c09eA01 = C09D.A01("BasePaginableListSection", "page size should be greater than 0. Using the default page size instead");
            c09eA01.A04 = AnonymousClass001.A0L("page size should be greater than 0.");
            c09eA01.A05 = true;
            c09eA01.A00 = 1;
            c0nhA0D.DBH(new C09D(c09eA01));
            i8 = 10;
        }
        if (i10 == 0) {
            synchronized (mqw) {
                C48631NDf c48631NDf = (C48631NDf) mqw.A01.get();
                if (c48631NDf != null) {
                    FbUserSession fbUserSession = mqw.A00;
                    synchronized (c48631NDf) {
                        if (paginableList.hasNextPage) {
                            EnumC46569MFw enumC46569MFw = c48631NDf.A01;
                            EnumC46569MFw enumC46569MFw2 = EnumC46569MFw.DOWNLOADING_STATE;
                            if (enumC46569MFw != enumC46569MFw2) {
                                C48631NDf.A00(enumC46569MFw2, c48631NDf, null);
                                if (c48631NDf.A00 == null) {
                                    c48631NDf.A00 = new No8(c48631NDf);
                                }
                                GraphQLService graphQLService = (GraphQLService) C1C7.A04(fbUserSession, 131257);
                                C48022MsF c48022MsF = new C48022MsF();
                                c48022MsF.A01 = i8;
                                c48022MsF.A02 = c48631NDf.A00;
                                GraphQLService.Token tokenLoadNextPageWithService = paginableList.loadNextPageWithService(graphQLService, c48022MsF, C18N.A14(c48631NDf.A02));
                                if (tokenLoadNextPageWithService != null) {
                                    c48631NDf.A04.set(tokenLoadNextPageWithService);
                                } else {
                                    C48631NDf.A00(EnumC46569MFw.IDLE_STATE, c48631NDf, null);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
        boolean zA1N = AnonymousClass001.A1N(i);
        synchronized (mqw) {
            C48631NDf c48631NDf2 = (C48631NDf) mqw.A01.get();
            if (c48631NDf2 != null) {
                FbUserSession fbUserSession2 = mqw.A00;
                synchronized (c48631NDf2) {
                    if (paginableList.hasNextPage) {
                        EnumC46569MFw enumC46569MFw3 = c48631NDf2.A01;
                        EnumC46569MFw enumC46569MFw4 = EnumC46569MFw.DOWNLOADING_STATE;
                        if (enumC46569MFw3 != enumC46569MFw4) {
                            C48631NDf.A00(enumC46569MFw4, c48631NDf2, null);
                            if (c48631NDf2.A00 == null) {
                                c48631NDf2.A00 = new No8(c48631NDf2);
                            }
                            strA0e = C18O.A0e();
                            if (zA1N) {
                                C47918MqT c47918MqT2 = (C47918MqT) c48631NDf2.A03.get();
                                int iHashCode = strA0e.hashCode();
                                synchronized (c47918MqT2) {
                                    C0M4 c0m4 = c47918MqT2.A01;
                                    if (!C18N.A0V(c0m4).isMarkerOn(i10, iHashCode)) {
                                        C18N.A0V(c0m4).markerStart(i10, iHashCode);
                                    }
                                }
                            }
                            GraphQLService graphQLService2 = (GraphQLService) C1C7.A04(fbUserSession2, 131257);
                            C48022MsF c48022MsF2 = new C48022MsF();
                            c48022MsF2.A01 = i8;
                            c48022MsF2.A00 = i9;
                            c48022MsF2.A02 = c48631NDf2.A00;
                            GraphQLService.Token tokenLoadNextPageWithService2 = paginableList.loadNextPageWithService(graphQLService2, c48022MsF2, C18N.A14(c48631NDf2.A02), strA0e);
                            if (tokenLoadNextPageWithService2 != null) {
                                c48631NDf2.A04.set(tokenLoadNextPageWithService2);
                            } else {
                                C48631NDf.A00(EnumC46569MFw.IDLE_STATE, c48631NDf2, null);
                            }
                        } else {
                            strA0e = paginableList.nextPageUUID;
                        }
                    } else {
                        strA0e = null;
                    }
                }
            } else {
                strA0e = null;
            }
        }
        if (!zA1N || AbstractC29281Ij.A0A(strA0e)) {
            return;
        }
        synchronized (c48307Mz0) {
            if (!AbstractC29281Ij.A0A(strA0e)) {
                AbstractC93734aB.A1U(strA0e, c48307Mz0.A01, false);
            }
        }
        synchronized (c48307Mz0) {
            z = c48307Mz0.A00;
        }
        if (!z) {
            z3 = true;
            if (i6 == i3) {
                int iHashCode2 = strA0e.hashCode();
                synchronized (c47918MqT) {
                    C18N.A0W(c47918MqT.A01).markerPoint(i10, iHashCode2, "interrupted", C18P.A0E(c47918MqT.A00), TimeUnit.MILLISECONDS);
                }
            } else {
                synchronized (c48307Mz0) {
                    z2 = c48307Mz0.A00;
                }
                if (!z2) {
                    return;
                } else {
                    z3 = false;
                }
            }
        }
        synchronized (c48307Mz0) {
            c48307Mz0.A00 = z3;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        if (r0 == false) goto L32;
     */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        Boolean bool;
        C46168Lsd c46168Lsd = (C46168Lsd) super.A03;
        PaginableList paginableList = this.A04;
        int i = c46168Lsd.A00;
        EnumC46569MFw enumC46569MFw = c46168Lsd.A01;
        Throwable th = c46168Lsd.A05;
        C48307Mz0 c48307Mz0 = c46168Lsd.A04;
        Object objA05 = AbstractC272018e.A05(132707);
        C47918MqT c47918MqT = (C47918MqT) objA05;
        if (i != 0) {
            String str = paginableList.nextPageUUID;
            if (!paginableList.isLoadingNext && !AbstractC29281Ij.A0A(str) && c48307Mz0.A00(str)) {
                synchronized (c48307Mz0) {
                    if (th != null) {
                        c48307Mz0.A01.remove(str);
                        int iHashCode = str.hashCode();
                        synchronized (objA05) {
                            C18N.A0V(c47918MqT.A01).markerEnd(i, iHashCode, (short) 3);
                        }
                    } else {
                        if (c48307Mz0.A00(str) && (bool = (Boolean) c48307Mz0.A01.get(str)) != null) {
                            boolean zBooleanValue = bool.booleanValue();
                        }
                        synchronized (c48307Mz0) {
                            AbstractC93734aB.A1U(str, c48307Mz0.A01, true);
                        }
                        int iHashCode2 = str.hashCode();
                        synchronized (objA05) {
                            C18N.A0W(c47918MqT.A01).markerPoint(i, iHashCode2, "render_start", C18P.A0E(c47918MqT.A00), TimeUnit.MILLISECONDS);
                        }
                    }
                }
            }
        }
        C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C46169Lse) c44101wk.A0V()).A05;
        ImmutableList immutableListM410of = paginableList != null ? paginableList.list : ImmutableList.m410of();
        C48024MsH c48024MsH = new C48024MsH();
        c48024MsH.A01 = immutableListM410of;
        c48024MsH.A00 = enumC46569MFw;
        c48024MsH.A02 = th;
        return (C45141yZ) c89744Gn.A00(c48024MsH);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C46168Lsd();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C46168Lsd();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C46169Lse c46169Lse = (C46169Lse) abstractC874845h;
                if (this.A07 == c46169Lse.A07) {
                    FbUserSession fbUserSession = this.A03;
                    FbUserSession fbUserSession2 = c46169Lse.A03;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A00 == c46169Lse.A00 && this.A01 == c46169Lse.A01 && this.A02 == c46169Lse.A02) {
                        PaginableList paginableList = this.A04;
                        PaginableList paginableList2 = c46169Lse.A04;
                        if (paginableList != null) {
                            if (!paginableList.equals(paginableList2)) {
                                return false;
                            }
                        } else if (paginableList2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
