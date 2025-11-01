package com.facebook.messaging.wellbeing.selfremediation.groupignore.nux;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.AbstractC08260Ek;
import p000X.AbstractC22354AkF;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C36571hz;
import p000X.C51332Ox;
import p000X.CAU;
import p000X.Fi1;
import p000X.GQY;
import p000X.ViewOnClickListenerC34509Gah;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupIgnoreNuxFragment extends MigNuxBottomSheet {
    public Fi1 A00;
    public ThreadSummary A01;
    public GQY A02;
    public C36571hz A03;

    public static final void A06(Bundle bundle, GroupIgnoreNuxFragment groupIgnoreNuxFragment) {
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("param");
            Parcelable.Creator creator = ThreadSummary.CREATOR;
            C24750yX.A0D(creator);
            ThreadSummary threadSummary = (ThreadSummary) AbstractC08260Ek.A01(creator, parcelable, ThreadSummary.class);
            if (threadSummary != null) {
                groupIgnoreNuxFragment.A01 = threadSummary;
                return;
            }
        }
        throw AnonymousClass001.A0O();
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    public BW5 A1e() {
        String string = getString(2132023305);
        String string2 = getString(2132023304);
        C36571hz c36571hz = this.A03;
        if (c36571hz == null) {
            C24750yX.A0O("messengerThreadTileViewDataFactory");
            throw C0RU.createAndThrow();
        }
        ThreadSummary threadSummary = this.A01;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        C51332Ox c51332OxA0G = c36571hz.A0G(threadSummary, 0, false, false);
        CAU cau = new CAU();
        cau.A00 = c51332OxA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0x = AbstractC22354AkF.A0x(this, 2132023302);
        return new BW5(new BT7(ViewOnClickListenerC34509Gah.A00(this, 20), ViewOnClickListenerC34509Gah.A00(this, 21), strA0x, getString(2132023303)), cau, string2, null, string, null, true, true);
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2094220172);
        super.onCreate(bundle);
        A06(this.mArguments, this);
        Context context = getContext();
        Fi1 fi1 = this.A00;
        if (fi1 == null) {
            fi1 = context != null ? (Fi1) C273418w.A0D(C273318u.A00(99645)) : null;
        }
        this.A00 = fi1;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A03 = (C36571hz) AbstractC29061Hl.A06(fbUserSessionA0L, 16670);
        this.A02 = (GQY) AbstractC29061Hl.A06(fbUserSessionA0L, 100115);
        C0DX.A08(-2057971380, iA02);
    }
}
