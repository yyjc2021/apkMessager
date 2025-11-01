package com.facebook.messenger.bugreporter.bottomsheet;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.app.update.InAppUpdater;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC26051CPu;
import p000X.AbstractC44810L6p;
import p000X.AbstractC65092x8;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C25363BvP;
import p000X.C26121CSs;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C41681s6;
import p000X.C41O;
import p000X.C45661za;
import p000X.C46124Lre;
import p000X.C48703NLp;
import p000X.C48886Nci;
import p000X.C49625Nrl;
import p000X.C49906O3o;
import p000X.C4GG;
import p000X.DRR;
import p000X.E9N;
import p000X.ECF;
import p000X.ECJ;
import p000X.ED7;
import p000X.FN1;
import p000X.InterfaceC50562OYs;
import p000X.N3P;
import p000X.NE8;
import p000X.S2B;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class MessengerBugReporterMenuBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public volatile NE8 A0H;
    public static final C0M4 A0J = AbstractC93734aB.A0b();
    public static final CallerContext A0K = CallerContext.A0B("MessengerBugReporterMenuBottomSheetDialogFragment");
    public static final C0M4 A0I = C271918d.A00(68401);
    public List A04 = ImmutableList.m410of();
    public final C0M4 A07 = C271818c.A00(131190);
    public final C0M4 A09 = C271918d.A00(101283);
    public final C0M4 A08 = ECF.A0V(this, 100718);
    public final C0M4 A0G = C271818c.A00(100716);
    public final C0M4 A0F = C271818c.A00(16709);
    public boolean A05 = true;
    public final C0M4 A06 = C271918d.A00(131891);
    public final S2B A0B = new C49625Nrl(this, 5);
    public final S2B A0E = new C49625Nrl(this, 3);
    public final S2B A0D = new C49625Nrl(this, 6);
    public final S2B A0C = new C49625Nrl(this, 7);
    public final S2B A0A = new C49625Nrl(this, 4);

    public static void A06(Context context, ThreadKey threadKey, MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment) {
        LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKey);
        liveDataAU7.observeForever(new C48886Nci(2, context, liveDataAU7, threadKey, messengerBugReporterMenuBottomSheetDialogFragment));
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(80);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        boolean z;
        int iOrdinal;
        C25363BvP c25363BvP = new C25363BvP();
        C46124Lre c46124Lre = new C46124Lre(c25363BvP, c41681s6, 0, 0);
        c46124Lre.A03 = new String[]{"appName", "callerContext", "closeButtonClickListener", "colorScheme", "fbUserSession", "isBuildOutdated", "isDebugLogAvailable", "menuItems", "params", "reportButtonClickListener", "setLOISClickListener", "setSandboxButtonClickListener", "updateBuildButtonClickListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(13);
        c46124Lre.A02 = bitSetA1D;
        c46124Lre.A01 = c25363BvP;
        c46124Lre.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        c46124Lre.A01.A00 = fbUserSession;
        c46124Lre.A02.set(4);
        MigColorScheme migColorSchemeA1U = A1U();
        C25363BvP c25363BvP2 = c46124Lre.A01;
        c25363BvP2.A08 = migColorSchemeA1U;
        BitSet bitSet = c46124Lre.A02;
        bitSet.set(3);
        c25363BvP2.A0A = this.A04;
        bitSet.set(7);
        c25363BvP2.A03 = this.A0A;
        bitSet.set(2);
        c25363BvP2.A04 = this.A0B;
        bitSet.set(9);
        c25363BvP2.A07 = this.A0E;
        bitSet.set(12);
        c25363BvP2.A06 = this.A0D;
        bitSet.set(11);
        c25363BvP2.A05 = this.A0C;
        bitSet.set(10);
        AnonymousClass066.A00(this.A00);
        if (C18N.A1X(C1CO.A08(), 36314725877949187L)) {
            z = ((InAppUpdater) this.A02.get()).A00;
            if (z) {
                C48703NLp c48703NLpA0L = AbstractC44810L6p.A0L(this.A01);
                AnonymousClass066.A00(this.A00);
                C48703NLp.A01(c48703NLpA0L, "build_version", "outdated");
            }
        } else {
            z = false;
        }
        C25363BvP c25363BvP3 = c46124Lre.A01;
        c25363BvP3.A0B = z;
        BitSet bitSet2 = c46124Lre.A02;
        bitSet2.set(5);
        c25363BvP3.A02 = A0K;
        bitSet2.set(1);
        c46124Lre.A01.A01 = this.A0H;
        c46124Lre.A02.set(8);
        c46124Lre.A01.A09 = AbstractC65092x8.A01(requireContext(), (C45661za) this.A0F.get());
        c46124Lre.A02.set(0);
        NE8 ne8 = this.A0H;
        boolean z2 = true;
        if (ne8 != null && (iOrdinal = ne8.A05.ordinal()) != 45 && iOrdinal != 40) {
            z2 = false;
        }
        c46124Lre.A01.A0C = z2;
        BitSet bitSet3 = c46124Lre.A02;
        bitSet3.set(6);
        AbstractC88894Cm.A05(bitSet3, c46124Lre.A03, 13);
        c46124Lre.A0D();
        return c46124Lre.A01;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2092031133);
        super.onCreate(bundle);
        this.A00 = ECJ.A09(this);
        this.addNestedScrollContainer = true;
        this.A03 = C271918d.A00(98759);
        this.A01 = C271818c.A00(132456);
        this.A02 = C271818c.A00(100619);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = ((InterfaceC50562OYs) this.A0G.get()).Aec(this.A0H).iterator();
        while (it.hasNext()) {
            ChooserOption chooserOption = (ChooserOption) it.next();
            DRR drr = new DRR(this, chooserOption, 35);
            C24750yX.A0G(chooserOption, 1);
            C26121CSs c26121CSs = new C26121CSs();
            c26121CSs.A00 = chooserOption;
            c26121CSs.A01 = drr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c26121CSs);
        }
        this.A04 = ImmutableList.copyOf((Collection) arrayListA0t);
        C0DX.A08(2143088382, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1423148068);
        if (this.A05) {
            AbstractC44810L6p.A0L(this.A01).A02();
        }
        super.onPause();
        C0DX.A08(2120899065, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        int iA02 = C0DX.A02(1702418183);
        super.onResume();
        Activity activityA1J = A1J();
        if (activityA1J == null) {
            i = 112857478;
        } else {
            InAppUpdater inAppUpdater = (InAppUpdater) this.A02.get();
            Activity activityA1J2 = A1J();
            C24750yX.A0G(activityA1J2, 0);
            inAppUpdater.A01.AZW().A03(new C49906O3o(new ED7(48, activityA1J2, inAppUpdater), 3), C41O.A00);
            if (this.A0H == null) {
                N3P n3p = new N3P();
                n3p.A00(activityA1J);
                n3p.A01(FN1.A0Q);
                this.A0H = new NE8(n3p);
            }
            Preconditions.checkNotNull(this.A0H, "params null.");
            AbstractC44810L6p.A0L(this.A01).A03(this.A0H.A05);
            i = 787737951;
        }
        C0DX.A08(i, iA02);
    }
}
