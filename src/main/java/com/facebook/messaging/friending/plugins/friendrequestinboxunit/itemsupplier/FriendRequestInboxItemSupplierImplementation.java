package com.facebook.messaging.friending.plugins.friendrequestinboxunit.itemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC12100Xa;
import p000X.AbstractC29061Hl;
import p000X.C0RG;
import p000X.C122265pH;
import p000X.C1CO;
import p000X.C21D;
import p000X.C22614AoY;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29C;
import p000X.C29E;
import p000X.C33z;
import p000X.C35611gH;
import p000X.C37501jc;
import p000X.C37601jo;
import p000X.C477828k;
import p000X.C48U;
import p000X.C4KS;
import p000X.C65012wz;
import p000X.C673733r;
import p000X.C673833s;
import p000X.C673933t;
import p000X.EnumC477528g;
import p000X.InterfaceC30065E7c;
import p000X.InterfaceC76173ec;
import p000X.InterfaceC877646s;
import p000X.InterfaceC88664Bi;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class FriendRequestInboxItemSupplierImplementation {
    public ListenableFuture A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC30065E7c A07;
    public final InterfaceC76173ec A08;
    public final InterfaceC76173ec A09;
    public final C4KS A0A;
    public final InterfaceC88664Bi A0B;
    public final C35611gH A0C;
    public final AtomicBoolean A0D;
    public final AtomicBoolean A0E;
    public final AtomicBoolean A0F;
    public final AtomicBoolean A0G;
    public final AtomicBoolean A0H;
    public final C273418w A0I;
    public final C37501jc A0J;
    public final AtomicInteger A0K;

    public FriendRequestInboxItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH) {
        final int i = 1;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c35611gH, 3);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A0C = c35611gH;
        this.A06 = C273518x.A00(66943);
        this.A0J = (C37501jc) C272118f.A01(66942);
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 82499);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 82500);
        final int i2 = 0;
        this.A0D = new AtomicBoolean(false);
        this.A0G = new AtomicBoolean(false);
        this.A0K = new AtomicInteger(1);
        this.A0E = new AtomicBoolean(false);
        this.A0H = new AtomicBoolean(false);
        this.A0F = new AtomicBoolean(false);
        this.A04 = C273518x.A00(67028);
        this.A03 = C273318u.A01(context, 67032);
        this.A09 = new InterfaceC76173ec(this, i) { // from class: X.2sR

            /* renamed from: $t */
            public final int f177$t;
            public final Object A00;

            {
                this.f177$t = i;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC76173ec
            public void C4R() {
                int i3 = this.f177$t;
                FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = (FriendRequestInboxItemSupplierImplementation) this.A00;
                (i3 != 0 ? friendRequestInboxItemSupplierImplementation.A0E : friendRequestInboxItemSupplierImplementation.A0F).set(false);
            }

            @Override // p000X.InterfaceC76173ec
            public void onSuccess() {
                C35611gH c35611gH2;
                String str;
                String str2;
                int i3 = this.f177$t;
                FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = (FriendRequestInboxItemSupplierImplementation) this.A00;
                if (i3 != 0) {
                    friendRequestInboxItemSupplierImplementation.A0E.set(false);
                    friendRequestInboxItemSupplierImplementation.A0D.set(true);
                    c35611gH2 = friendRequestInboxItemSupplierImplementation.A0C;
                    str = "FRIEND_REQUESTS";
                    str2 = "New friend request items available";
                } else {
                    friendRequestInboxItemSupplierImplementation.A0F.set(false);
                    c35611gH2 = friendRequestInboxItemSupplierImplementation.A0C;
                    str = "FRIEND_REQUESTS";
                    str2 = "Is low count boolean changed";
                }
                c35611gH2.A00(str, str2);
            }
        };
        this.A08 = new InterfaceC76173ec(this, i2) { // from class: X.2sR

            /* renamed from: $t */
            public final int f177$t;
            public final Object A00;

            {
                this.f177$t = i2;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC76173ec
            public void C4R() {
                int i3 = this.f177$t;
                FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = (FriendRequestInboxItemSupplierImplementation) this.A00;
                (i3 != 0 ? friendRequestInboxItemSupplierImplementation.A0E : friendRequestInboxItemSupplierImplementation.A0F).set(false);
            }

            @Override // p000X.InterfaceC76173ec
            public void onSuccess() {
                C35611gH c35611gH2;
                String str;
                String str2;
                int i3 = this.f177$t;
                FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = (FriendRequestInboxItemSupplierImplementation) this.A00;
                if (i3 != 0) {
                    friendRequestInboxItemSupplierImplementation.A0E.set(false);
                    friendRequestInboxItemSupplierImplementation.A0D.set(true);
                    c35611gH2 = friendRequestInboxItemSupplierImplementation.A0C;
                    str = "FRIEND_REQUESTS";
                    str2 = "New friend request items available";
                } else {
                    friendRequestInboxItemSupplierImplementation.A0F.set(false);
                    c35611gH2 = friendRequestInboxItemSupplierImplementation.A0C;
                    str = "FRIEND_REQUESTS";
                    str2 = "Is low count boolean changed";
                }
                c35611gH2.A00(str, str2);
            }
        };
        this.A07 = new InterfaceC30065E7c() { // from class: X.1jk
            @Override // p000X.InterfaceC30065E7c
            public void CAG() {
                this.A00.A0C.A00("FRIEND_REQUESTS", "FriendRequestItem changed");
            }
        };
        this.A0A = new C4KS() { // from class: X.3RX
            @Override // p000X.C4KS
            public void CAG() {
                this.A00.A0C.A00("PEOPLE_YOU_MAY_KNOW", "PeopleYouMayKnowItem changed");
            }
        };
        this.A0B = new InterfaceC88664Bi() { // from class: X.3RY
            @Override // p000X.InterfaceC88664Bi
            public void C4R() {
                this.A00.A0H.set(false);
            }

            @Override // p000X.InterfaceC88664Bi
            public void CYD(C0MK c0mk) {
                FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = this.A00;
                friendRequestInboxItemSupplierImplementation.A0H.set(false);
                friendRequestInboxItemSupplierImplementation.A0G.set(true);
                friendRequestInboxItemSupplierImplementation.A0C.A00("PEOPLE_YOU_MAY_KNOW", "New pymk items available");
            }

            @Override // p000X.InterfaceC88664Bi
            public /* synthetic */ void onSuccess() {
            }
        };
    }

    public static final C477828k A00(FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation) {
        return (C477828k) friendRequestInboxItemSupplierImplementation.A0I.A00.get();
    }

    public final ImmutableList A01() {
        ImmutableList immutableListM410of;
        EnumC477528g enumC477528g;
        ImmutableList immutableListBuild;
        ImmutableList immutableListBuild2;
        InterfaceC877646s interfaceC877646s;
        InterfaceC877646s interfaceC877646s2;
        if (A00(this).A01 || A00(this).A03 || A00(this).A04) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList immutableListA02 = A00(this).A02();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long jAxI = ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620876317L)) * 24 * 60 * 60;
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = immutableListA02.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C122265pH) next).A01 >= jCurrentTimeMillis - jAxI) {
                    arrayList.add(next);
                }
            }
            if (A00(this).A02 && !arrayList.isEmpty() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342543643190123L)) {
                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620024338L);
                C33z c33z = new C33z(null, C33z.A01);
                c33z.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c33z);
                for (C122265pH c122265pH : AbstractC12100Xa.A0p(arrayList, iAxI)) {
                    C24750yX.A0F(c122265pH);
                    C24750yX.A0G(c122265pH, 1);
                    C673833s c673833s = new C673833s(null, C673833s.A01);
                    c673833s.A00 = c122265pH;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c673833s);
                }
                interfaceC877646s2 = new C48U() { // from class: X.33u
                    public static final StaticUnitConfig A00 = C18O.A0H(C0RG.A0V, "633087555246225", null);

                    {
                        StaticUnitConfig staticUnitConfig = A00;
                    }

                    @Override // p000X.InterfaceC877646s
                    public C29L Auj() {
                        return C29L.A0U;
                    }

                    @Override // p000X.InterfaceC877646s
                    public String BO4() {
                        return "FRIEND_REQUEST_DIVIDER";
                    }

                    @Override // p000X.InterfaceC877646s
                    public boolean Baq(InterfaceC877646s interfaceC877646s3) {
                        C24750yX.A0G(interfaceC877646s3, 0);
                        if (!(interfaceC877646s3 instanceof C674033u)) {
                            return false;
                        }
                        "FRIEND_REQUEST_DIVIDER".equals("FRIEND_REQUEST_DIVIDER");
                        return true;
                    }
                };
            } else {
                if (!A00(this).A02 && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342543644238701L)) {
                    if (!this.A0H.get()) {
                        List<C122265pH> listA0p = AbstractC12100Xa.A0p(arrayList, 8);
                        ImmutableList immutableListA01 = ((C21D) this.A05.A00.get()).A01((int) ((MobileConfigUnsafeContext) C37601jo.A00((C37601jo) this.A06.A00.get())).AxI(36604460076506301L));
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        for (C122265pH c122265pH2 : listA0p) {
                            C24750yX.A0F(c122265pH2);
                            C24750yX.A0G(c122265pH2, 1);
                            C673933t c673933t = new C673933t(null, C673933t.A01);
                            c673933t.A00 = c122265pH2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c673933t);
                        }
                        int size = 8 - listA0p.size();
                        if (size <= 0) {
                            enumC477528g = null;
                            C33z c33z2 = new C33z(null, C33z.A01);
                            c33z2.A00 = false;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c33z2);
                            immutableListBuild = builder2.build();
                            C24750yX.A0C(immutableListBuild);
                            immutableListBuild2 = ImmutableList.m410of();
                        } else {
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            for (C22614AoY c22614AoY : AbstractC12100Xa.A0p(immutableListA01, size)) {
                                C24750yX.A0F(c22614AoY);
                                builder3.add((Object) new C65012wz(c22614AoY, C0RG.A01));
                            }
                            if (size < 8) {
                                enumC477528g = null;
                                C33z c33z3 = new C33z(null, C33z.A01);
                                c33z3.A00 = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) c33z3);
                                immutableListBuild = builder2.build();
                                C24750yX.A0C(immutableListBuild);
                                immutableListBuild2 = builder3.build();
                            } else if (!immutableListA01.isEmpty()) {
                                builder.add((Object) new C29C());
                                ImmutableList immutableListBuild3 = builder3.build();
                                C24750yX.A0C(immutableListBuild3);
                                C29E c29e = new C29E(null, C29E.A01);
                                c29e.A00 = immutableListBuild3;
                                interfaceC877646s = c29e;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC877646s2 = interfaceC877646s;
                            }
                        }
                        C24750yX.A0C(immutableListBuild2);
                        int size2 = immutableListA02.size();
                        int size3 = immutableListA01.size();
                        C673733r c673733r = new C673733r(enumC477528g, C673733r.A04);
                        c673733r.A02 = immutableListBuild;
                        c673733r.A03 = immutableListBuild2;
                        c673733r.A00 = size2;
                        c673733r.A01 = size3;
                        interfaceC877646s = c673733r;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC877646s2 = interfaceC877646s;
                    }
                    immutableListM410of = ImmutableList.m410of();
                }
                immutableListM410of = builder.build();
            }
            builder.add((Object) interfaceC877646s2);
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
