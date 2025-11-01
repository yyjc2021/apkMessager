package com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC29061Hl;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27502CwF;
import p000X.C35331fn;
import p000X.C35611gH;
import p000X.C36711iD;
import p000X.C3FH;
import p000X.C673233m;
import p000X.EnumC28201Db;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class FilterSegmentedControlItemSupplierImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C35611gH A05;
    public C0K4 A06;
    public C0K4 A07;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00() {
        ImmutableList immutableListM411of;
        FbUserSession fbUserSession = this.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 69567);
        if (((C36711iD) C273418w.A0D(this.A02)).A05(fbUserSession)) {
            C0M4 c0m4 = c273418wA02.A00;
            if (((C35331fn) c0m4.get()).A00 == EnumC28201Db.A02 || ((C35331fn) c0m4.get()).A02(((C35331fn) c0m4.get()).A00, "inbox_segmented_control")) {
                boolean zA00 = ((C27502CwF) C273418w.A0D(this.A04)).A00(this.A01);
                C673233m c673233m = new C673233m(null, C3FH.A00);
                c673233m.A00 = zA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                immutableListM411of = ImmutableList.m411of((Object) c673233m);
            } else {
                immutableListM411of = ImmutableList.m410of();
            }
        }
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }
}
