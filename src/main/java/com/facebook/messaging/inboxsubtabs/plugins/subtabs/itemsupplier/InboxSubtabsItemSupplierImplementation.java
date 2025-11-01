package com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC90674Kz;
import p000X.C02M;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C35701gQ;
import p000X.C57292hS;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;

/* loaded from: classes2.dex */
public final class InboxSubtabsItemSupplierImplementation {
    public ListenableFuture A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C35641gK A04;
    public final AtomicBoolean A05;
    public final Context A06;
    public final FbUserSession A07;
    public final AbstractC90674Kz A08;
    public final C35611gH A09;

    public InboxSubtabsItemSupplierImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C35611gH c35611gH, C35641gK c35641gK) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c35641gK, 2);
        C24750yX.A0G(c35611gH, 3);
        C24750yX.A0G(abstractC90674Kz, 5);
        this.A06 = context;
        this.A04 = c35641gK;
        this.A09 = c35611gH;
        this.A07 = fbUserSession;
        this.A08 = abstractC90674Kz;
        this.A03 = C273518x.A00(163937);
        this.A02 = C273518x.A00(67028);
        this.A01 = C273318u.A01(context, 67032);
        this.A05 = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00() {
        boolean zAcD;
        ImmutableList immutableListM410of;
        C0M4 c0m4 = this.A03.A00;
        if (((C35701gQ) c0m4.get()).A02(this.A07) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342163267009331339L)) {
            zAcD = false;
            if (this.A05.get()) {
            }
        } else {
            zAcD = true;
        }
        C35641gK c35641gK = this.A04;
        EnumC28011By enumC28011ByA00 = c35641gK.A00();
        EnumC28011By enumC28011By = EnumC28011By.A0O;
        c0m4.get();
        if (enumC28011ByA00 != enumC28011By) {
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L)) {
                immutableListM410of = ImmutableList.m410of();
            }
            if (immutableListM410of == null) {
                return immutableListM410of;
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        zAcD = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36319136813759488L);
        if (zAcD) {
            EnumC28201Db enumC28201DbA01 = c35641gK.A01();
            C24750yX.A0C(enumC28201DbA01);
            immutableListM410of = ImmutableList.m411of((Object) new C57292hS(enumC28201DbA01, HeterogeneousMap.A02));
        }
        if (immutableListM410of == null) {
        }
    }

    public final void A01() {
        C02M.A05("InboxSubtabsItemSupplierImplementation.onSubscribe", -2083998748);
        try {
            if (((C35701gQ) this.A03.A00.get()).A02(this.A07) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342163267009331339L) && !this.A05.get()) {
                C1IT c1it = (C1IT) this.A02.A00.get();
                C1I7 c1i7 = (C1I7) this.A01.A00.get();
                c1i7.A01 = new Runnable() { // from class: X.2hP
                    public static final String __redex_internal_original_name = "InboxSubtabsItemSupplierImplementation$onSubscribe$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00.A05.set(true);
                    }
                };
                c1i7.A03("InboxSubtabsRender");
                c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                this.A00 = c1it.A03(c1i7.A01(), "KeepExisting");
            }
            C02M.A00(1168550597);
        } catch (Throwable th) {
            C02M.A00(-915877793);
            throw th;
        }
    }

    public final void A02() {
        C02M.A05("InboxSubtabsItemSupplierImplementation.onUnsubscribe", 1810403800);
        try {
            ListenableFuture listenableFuture = this.A00;
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
            this.A00 = null;
            C02M.A00(1891714812);
        } catch (Throwable th) {
            C02M.A00(-1793709297);
            throw th;
        }
    }
}
