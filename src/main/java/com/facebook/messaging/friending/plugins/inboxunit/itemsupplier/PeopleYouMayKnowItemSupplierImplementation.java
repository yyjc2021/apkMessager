package com.facebook.messaging.friending.plugins.inboxunit.itemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.friending.plugins.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC29061Hl;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C120535mA;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C21D;
import p000X.C22614AoY;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29C;
import p000X.C29D;
import p000X.C29E;
import p000X.C35611gH;
import p000X.C37121iz;
import p000X.C37501jc;
import p000X.C37601jo;
import p000X.C37611jp;
import p000X.C48U;
import p000X.C4KS;
import p000X.C63782um;
import p000X.C65012wz;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC37081iu;
import p000X.InterfaceC877646s;
import p000X.InterfaceC88664Bi;
import p000X.InterfaceC90164Io;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class PeopleYouMayKnowItemSupplierImplementation {
    public ListenableFuture A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C4KS A08;
    public final InterfaceC88664Bi A09;
    public final InterfaceC88664Bi A0A;
    public final C35611gH A0B;
    public final AtomicBoolean A0C;
    public final AtomicBoolean A0D;
    public final AtomicBoolean A0E;
    public final AtomicBoolean A0F;
    public final AtomicInteger A0G;
    public final AtomicLong A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C37501jc A0K;

    public PeopleYouMayKnowItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH) {
        final int i = 1;
        C24750yX.A0G(c35611gH, 1);
        this.A0B = c35611gH;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A0K = (C37501jc) C272118f.A01(66942);
        this.A0J = C273518x.A00(66943);
        this.A06 = C273318u.A00(82504);
        this.A03 = C273518x.A00(131160);
        this.A0H = new AtomicLong(0L);
        final int i2 = 0;
        this.A0E = new AtomicBoolean(false);
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 82500);
        this.A0F = new AtomicBoolean(false);
        this.A05 = C273518x.A00(67028);
        this.A04 = C273318u.A01(context, 67032);
        this.A0C = new AtomicBoolean(false);
        this.A0G = new AtomicInteger(0);
        this.A0D = new AtomicBoolean(false);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68238);
        this.A08 = new C4KS() { // from class: X.1js
            @Override // p000X.C4KS
            public void CAG() {
                this.A00.A0B.A00("PEOPLE_YOU_MAY_KNOW", "PeopleYouMayKnowItem changed");
            }
        };
        this.A0A = new InterfaceC88664Bi(this, i) { // from class: X.2sw

            /* renamed from: $t */
            public final int f208$t;
            public final Object A00;

            {
                this.f208$t = i;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC88664Bi
            public void C4R() {
                if (this.f208$t != 0) {
                    ((PeopleYouMayKnowItemSupplierImplementation) this.A00).A0F.set(false);
                }
            }

            @Override // p000X.InterfaceC88664Bi
            public /* synthetic */ void CYD(C0MK c0mk) {
                if (this.f208$t != 0) {
                    PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation = (PeopleYouMayKnowItemSupplierImplementation) this.A00;
                    peopleYouMayKnowItemSupplierImplementation.A0F.set(false);
                    peopleYouMayKnowItemSupplierImplementation.A0B.A00("PEOPLE_YOU_MAY_KNOW", "New pymk items available");
                }
            }

            @Override // p000X.InterfaceC88664Bi
            public void onSuccess() {
                if (this.f208$t == 0) {
                    ((PeopleYouMayKnowItemSupplierImplementation) this.A00).A0B.A00("PEOPLE_YOU_MAY_KNOW", "Is low count boolean changed");
                }
            }
        };
        this.A09 = new InterfaceC88664Bi(this, i2) { // from class: X.2sw

            /* renamed from: $t */
            public final int f208$t;
            public final Object A00;

            {
                this.f208$t = i2;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC88664Bi
            public void C4R() {
                if (this.f208$t != 0) {
                    ((PeopleYouMayKnowItemSupplierImplementation) this.A00).A0F.set(false);
                }
            }

            @Override // p000X.InterfaceC88664Bi
            public /* synthetic */ void CYD(C0MK c0mk) {
                if (this.f208$t != 0) {
                    PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation = (PeopleYouMayKnowItemSupplierImplementation) this.A00;
                    peopleYouMayKnowItemSupplierImplementation.A0F.set(false);
                    peopleYouMayKnowItemSupplierImplementation.A0B.A00("PEOPLE_YOU_MAY_KNOW", "New pymk items available");
                }
            }

            @Override // p000X.InterfaceC88664Bi
            public void onSuccess() {
                if (this.f208$t == 0) {
                    ((PeopleYouMayKnowItemSupplierImplementation) this.A00).A0B.A00("PEOPLE_YOU_MAY_KNOW", "Is low count boolean changed");
                }
            }
        };
    }

    public static final C37601jo A00(PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation) {
        return (C37601jo) peopleYouMayKnowItemSupplierImplementation.A0J.A00.get();
    }

    public static final C21D A01(PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation) {
        return (C21D) peopleYouMayKnowItemSupplierImplementation.A0I.A00.get();
    }

    public static final boolean A02(PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation) {
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342543644238701L)) {
            return false;
        }
        boolean zAc4 = ((MobileConfigUnsafeContext) C37601jo.A00(A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985101971092L);
        InterfaceC90164Io interfaceC90164IoA00 = C37601jo.A00(A00(peopleYouMayKnowItemSupplierImplementation));
        return zAc4 ? ((MobileConfigUnsafeContext) interfaceC90164IoA00).Ac4(36322985101905555L) && ((MobileConfigUnsafeContext) C37601jo.A00(A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985100005002L) : ((MobileConfigUnsafeContext) interfaceC90164IoA00).Ac4(36322985100005002L);
    }

    public static final boolean A03(PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation, int i) {
        return ((MobileConfigUnsafeContext) C37601jo.A00(A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985101971092L) ? !((MobileConfigUnsafeContext) C37601jo.A00(A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985101905555L) : i <= A00(peopleYouMayKnowItemSupplierImplementation).A01();
    }

    public final ImmutableList A04() {
        ImmutableList immutableListBuild;
        InterfaceC877646s interfaceC877646s;
        C0M4 c0m4 = this.A07.A00;
        if (((C37121iz) c0m4.get()).A00.get() == EnumC37081iu.A02 && ((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985102298774L)) {
            c0m4.get();
        } else {
            if (!A01(this).A04 && this.A0C.get() && ((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985102757530L)) {
                int iA01 = A00(this).A01();
                C21D c21dA01 = A01(this);
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                graphQlQueryParamSet.A05("int", Integer.valueOf(iA01));
                C84783ws c84783ws = new C84783ws(C120535mA.class, null, "MsgrFriendingInboxQuery", null, "fbandroid", null, 273975556, 0, 3046526897L, 3046526897L, false, true);
                c84783ws.A00 = graphQlQueryParamSet;
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                C24750yX.A0F(c84793wtA00);
                C1E6.A0E(new C63782um(c21dA01, 3), C1O9.A02(c21dA01.A09).A06(c84793wtA00), c21dA01.A0D);
            }
            boolean z = this.A0D.get();
            int i = this.A0G.get();
            if (A01(this).A04 || !((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985102757530L)) {
                boolean zA03 = ((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985102757530L) ? A01(this).A06 : A03(this, i);
                if ((i > A00(this).A01() || z || ((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985101971092L) || !((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985102102165L)) && ((zA03 || !((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985101381265L) || !this.A0E.get()) && this.A0C.get() && A01(this).A0A() && !((C37611jp) this.A06.A00.get()).A03())) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ImmutableList immutableListA01 = A01(this).A01((int) ((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).AxI(!zA03 ? 36604460076506301L : 36604460075916473L));
                    if (zA03) {
                        builder.add((Object) new C29C());
                        Iterator<E> it = immutableListA01.iterator();
                        while (it.hasNext()) {
                            C22614AoY c22614AoY = (C22614AoY) it.next();
                            C24750yX.A0F(c22614AoY);
                            C24750yX.A0G(c22614AoY, 1);
                            C29D c29d = new C29D(null, C29D.A02);
                            c29d.A01 = c22614AoY;
                            c29d.A00 = i;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c29d);
                        }
                        if (((MobileConfigUnsafeContext) C37601jo.A00(A00(this))).Ac4(36322985100922509L)) {
                            interfaceC877646s = new C48U() { // from class: X.29F
                                public static final StaticUnitConfig A00 = C18O.A0H(C0RG.A0O, "633087555246225", null);

                                {
                                    StaticUnitConfig staticUnitConfig = A00;
                                }

                                @Override // p000X.InterfaceC877646s
                                public C29L Auj() {
                                    return C29L.A13;
                                }

                                @Override // p000X.InterfaceC877646s
                                public String BO4() {
                                    return "PEOPLE_YOU_MAY_KNOW_DIVIDER";
                                }

                                @Override // p000X.InterfaceC877646s
                                public boolean Baq(InterfaceC877646s interfaceC877646s2) {
                                    C24750yX.A0G(interfaceC877646s2, 0);
                                    if (!(interfaceC877646s2 instanceof C29F)) {
                                        return false;
                                    }
                                    "PEOPLE_YOU_MAY_KNOW_DIVIDER".equals("PEOPLE_YOU_MAY_KNOW_DIVIDER");
                                    return true;
                                }
                            };
                            builder.add((Object) interfaceC877646s);
                        }
                        immutableListBuild = builder.build();
                    } else {
                        if (A02(this)) {
                            builder.add((Object) new C29C());
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            Iterator<E> it2 = immutableListA01.iterator();
                            while (it2.hasNext()) {
                                C22614AoY c22614AoY2 = (C22614AoY) it2.next();
                                C24750yX.A0F(c22614AoY2);
                                builder2.add((Object) new C65012wz(c22614AoY2, C0RG.A01));
                            }
                            ImmutableList immutableListBuild2 = builder2.build();
                            C24750yX.A0C(immutableListBuild2);
                            C29E c29e = new C29E(null, C29E.A01);
                            c29e.A00 = immutableListBuild2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC877646s = c29e;
                            builder.add((Object) interfaceC877646s);
                        }
                        immutableListBuild = builder.build();
                    }
                }
                C24750yX.A0C(immutableListBuild);
                return immutableListBuild;
            }
            A01(this);
        }
        immutableListBuild = ImmutableList.m410of();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
