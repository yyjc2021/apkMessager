package p000X;

import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.dsp.core.ColorData;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NP3 {
    public static final C44938LDg A00(C44944LDo c44944LDo) {
        EnumC46564MFr enumC46564MFr = EnumC46564MFr.A02;
        C48180MvQ c48180MvQ = c44944LDo.A02;
        C03R c03rA00 = (C03R) c48180MvQ.A06.get(enumC46564MFr);
        if (c03rA00 == null) {
            c03rA00 = C48180MvQ.A00(null, c48180MvQ, enumC46564MFr);
        }
        InterfaceC50492OVf interfaceC50492OVf = (InterfaceC50492OVf) c03rA00.first;
        C24750yX.A0K(interfaceC50492OVf, "null cannot be cast to non-null type com.bloks.foa.cds.bottomsheet.intf.CdsBloksBottomSheetBehavior");
        return (C44938LDg) interfaceC50492OVf;
    }

    public static final InterfaceC50568OZd A01(Context context, OZN ozn, C44938LDg c44938LDg, HYD hyd, OSV osv, String str) {
        C24750yX.A0G(c44938LDg, 1);
        String strB1b = ozn.B1b();
        boolean zEquals = strB1b.equals("screen_query");
        if (!zEquals && !strB1b.equals("legacy_screen")) {
            throw C18O.A0W("Trying to create a CDS screen of an unknown type: ", strB1b);
        }
        if (zEquals) {
            C48951Ndv c48951Ndv = (C48951Ndv) ozn;
            LD7 ld7A00 = LGQ.A00(c44938LDg.A00, (C47653Mly) C273418w.A0D(c44938LDg.A04), c44938LDg.A05, null, c44938LDg.A06, 24);
            C24750yX.A0J(c48951Ndv, ld7A00);
            C44976LFn c44976LFn = new C44976LFn();
            c44976LFn.A09 = C22974Aul.A00;
            c44976LFn.A00 = context;
            c44976LFn.A01 = new LifecycleRegistry(c44976LFn);
            c44976LFn.A03 = new C36590Ha1(c44976LFn.A00);
            c44976LFn.A08 = c48951Ndv.A07;
            c44976LFn.A07 = c48951Ndv.A05;
            c44976LFn.A05 = EnumC46564MFr.A02;
            c44976LFn.A02 = NED.A00(c44976LFn.A00, c48951Ndv, c44976LFn, ld7A00, C0RG.A00);
            c44976LFn.A01.setCurrentState(Lifecycle.State.CREATED);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c44976LFn;
        }
        if (!strB1b.equals("legacy_screen")) {
            throw C18O.A0T("No implementation bound to key: %s", new Object[]{strB1b});
        }
        C24750yX.A0G(str, 1);
        C36590Ha1 c36590Ha1 = new C36590Ha1(context);
        C44936LDe c44936LDe = new C44936LDe();
        c44936LDe.A04 = str;
        c44936LDe.A00 = AbstractC93734aB.A0B(c36590Ha1);
        c44936LDe.A01 = c36590Ha1;
        c44936LDe.A03 = EnumC46564MFr.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0419, c44936LDe);
        LGO lgo = (LGO) ozn;
        LD4 ld4A00 = LD4.A00(context, sparseArrayA0f, lgo, hyd, LGQ.A00(c44938LDg.A00, (C47653Mly) C273418w.A0D(c44938LDg.A04), c44938LDg.A05, null, c44938LDg.A06, 24), osv);
        ld4A00.A07(context, c44938LDg);
        C4D5 c4d5 = ld4A00.A01;
        if (c4d5 == null) {
            C06D.A02(c4d5);
            throw C0RU.createAndThrow();
        }
        c4d5.Bib("cds_bottomsheet", true);
        c44936LDe.A02 = ld4A00;
        return c44936LDe;
    }

    public static final void A02(Context context, Interpolator interpolator, ColorData colorData, EnumC44982LFw enumC44982LFw, Integer num) {
        C24750yX.A0G(context, 0);
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot update bottom sheet without an existing bottom sheet.");
        }
        if (c44944LDoA00.A01.A08.A0G instanceof LE0) {
            throw AnonymousClass001.A0P("Cannot update a full screen using the UpdateBottomSheet action.");
        }
        C24750yX.A0G(C44945LDp.A05, 0);
        c44944LDoA00.A01.A09(c44944LDoA00.A00.requireContext(), C44943LDn.A00(interpolator, colorData, null, enumC44982LFw != null ? AbstractC47446MiG.A00(enumC44982LFw, false) : null, null, null, num, null));
    }

    public static final void A03(Context context, MEZ mez) {
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot pop without an existing bottom sheet.");
        }
        C49954O5r c49954O5r = c44944LDoA00.A04;
        if (c49954O5r.A00.A0D((Context) c49954O5r.A02.invoke(), mez.A00)) {
            return;
        }
        C36687Hba.A01();
        AbstractC36971HgL.A02("CDSBloksBottomSheetController", "Failed to pop bottom sheet.");
    }

    public static final void A04(Context context, MEZ mez, String str, boolean z) {
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot pop without an existing bottom sheet.");
        }
        if (c44944LDoA00.Chg(mez, str, z)) {
            return;
        }
        C36687Hba.A01();
        AbstractC36971HgL.A02("CDSBloksBottomSheetController", AbstractC10760Rg.A0k("Failed to pop to ", str, " bottom sheet."));
    }

    public static final void A05(Context context, InterfaceC50496OVj interfaceC50496OVj) {
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot update back button override without an existing bottom sheet.");
        }
        C44937LDf c44937LDf = (C44937LDf) c44944LDoA00.A01.A0O.peek();
        if (c44937LDf != null) {
            c44937LDf.A02 = interfaceC50496OVj;
        }
    }

    public static final void A06(C09Z c09z, FragmentActivity fragmentActivity, OZN ozn, HYD hyd, OSV osv, LE7 le7, String str) {
        C24750yX.A0G(fragmentActivity, 0);
        NKK.A00(c09z, fragmentActivity, OQM.A00, true);
        RunnableC50182OFq runnableC50182OFq = new RunnableC50182OFq(c09z, fragmentActivity, ozn, hyd, osv, le7, str);
        Handler handlerA09 = AnonymousClass001.A09();
        handlerA09.post(new RunnableC93134Xz(handlerA09, c09z, runnableC50182OFq));
    }
}
