package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleRegistry;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.MvQ */
/* loaded from: classes9.dex */
public final class C48180MvQ {
    public Fragment A00;
    public LifecycleRegistry A01;
    public C44944LDo A02;
    public LE5 A03;
    public InterfaceC50492OVf A04;
    public EnumC46564MFr A05;
    public Map A06;
    public boolean A07;

    /* JADX WARN: Multi-variable type inference failed */
    public static final C03R A00(Bundle bundle, C48180MvQ c48180MvQ, EnumC46564MFr enumC46564MFr) {
        EnumC39955Ixc enumC39955IxcValueOf;
        InterfaceC50855OfR kkk;
        C48878NcZ c48878NcZ;
        int i;
        OZN oznA00;
        C48881Ncc c48881Ncc = new C48881Ncc();
        String strName = enumC46564MFr.name();
        boolean zEquals = strName.equals("Native");
        if (!zEquals && !strName.equals("Bloks")) {
            EnumC46564MFr enumC46564MFr2 = EnumC46564MFr.A02;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("There is no corresponding behavior factory for type: ");
            sbA0k.append(enumC46564MFr);
            sbA0k.append('.');
            throw AnonymousClass001.A0M(enumC46564MFr == enumC46564MFr2 ? "The fallback bloks behavior was not used, because the fragment does not implement CDSBloksBottomSheet" : "", sbA0k);
        }
        C44944LDo c44944LDo = c48180MvQ.A02;
        Fragment fragment = c48180MvQ.A00;
        Context contextRequireContext = fragment.requireContext();
        LifecycleRegistry lifecycleRegistry = c48881Ncc.A00;
        boolean z = c48180MvQ.A07;
        if (zEquals) {
            AbstractC93754aD.A1L(c44944LDo, lifecycleRegistry);
            C48878NcZ c48878NcZ2 = new C48878NcZ();
            c48878NcZ2.A01 = c44944LDo;
            c48878NcZ2.A00 = fragment;
            lifecycleRegistry.addObserver(c48878NcZ2);
            if (bundle == null) {
                throw AnonymousClass001.A0q("Navigation from Bloks to Native is not yet supported.");
            }
            Object objA01 = N4H.A01(bundle, MZX.class, "containerArguments");
            C24750yX.A0K(objA01, "null cannot be cast to non-null type com.meta.foa.cds.bottomsheet.CdsBottomSheetOpenContainerArgs<com.meta.foa.screens.Args>");
            MZX mzx = (MZX) objA01;
            String string = bundle.getString("dark_mode_config");
            if (string == null || (enumC39955IxcValueOf = EnumC39955Ixc.valueOf(string)) == null) {
                throw AnonymousClass001.A0P("Dark mode config is missing from the bundle. Please check that 'dark_mode_config' field is set.");
            }
            boolean zA00 = enumC39955IxcValueOf.A00(contextRequireContext);
            String string2 = bundle.getString("containerType");
            if (string2 == null) {
                throw AnonymousClass001.A0P("Container type is missing from the bundle. Please check that 'containerType' field is set.");
            }
            AnonymousClass473 anonymousClass473 = mzx.A01;
            C24750yX.A0G(anonymousClass473, 2);
            if (string2.equals("FoaGenericContainer")) {
                kkk = new KKK(contextRequireContext, c44944LDo, anonymousClass473, zA00);
            } else {
                if (!string2.equals("FoaCdsContainer")) {
                    throw C18O.A0T("No implementation bound to key: %s", new Object[]{string2});
                }
                KKK kkk2 = new KKK(contextRequireContext, c44944LDo, anonymousClass473, zA00);
                KKJ kkj = new KKJ();
                kkj.A00 = kkk2;
                kkk2.A01 = kkj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kkk = kkj;
            }
            c48878NcZ2.A03 = kkk;
            kkk.AAW(fragment);
            if (z) {
                int iA00 = AbstractC42008Jth.A00(kkk);
                Iterator it = c44944LDo.A01.A0O.iterator();
                while (it.hasNext()) {
                    ((C44937LDf) it.next()).A03.DHo(iA00);
                }
                AbstractC42008Jth.A04(Integer.valueOf(iA00));
            }
            c48878NcZ2.A02 = mzx;
            c48878NcZ2.A04 = !z;
            c48878NcZ = c48878NcZ2;
        } else {
            if (!strName.equals("Bloks")) {
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strName});
            }
            AbstractC93754aD.A1L(c44944LDo, lifecycleRegistry);
            C44938LDg c44938LDg = new C44938LDg();
            c44938LDg.A01 = c44944LDo;
            c44938LDg.A00 = fragment;
            C1071251k c1071251kA00 = C1071251k.A00();
            c44938LDg.A06 = c1071251kA00;
            LDL ldl = new LDL();
            c44938LDg.A03 = ldl;
            c44938LDg.A04 = C273318u.A00(66311);
            InterfaceC50568OZd interfaceC50568OZdA01 = null;
            c44938LDg.A02 = fragment instanceof InterfaceC50440OSt ? (InterfaceC50440OSt) fragment : null;
            int iOrdinal = c44944LDo.A01.A08.A0H.ordinal();
            if (iOrdinal == 0) {
                i = 66204;
            } else if (iOrdinal == 1) {
                i = 66205;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                i = 66203;
            }
            c44938LDg.A05 = AbstractC165627oS.A0o(C273318u.A01(contextRequireContext, i));
            Integer numA00 = C0RG.A0C;
            c44938LDg.A09 = numA00;
            if (bundle != null) {
                if (bundle.getBoolean("new_full_screen_activity") && (c44944LDo.A01.A08.A0G instanceof LE0)) {
                    Bundle bundle2 = bundle.getBundle("app_data_config");
                    if (bundle2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C49946O5f c49946O5fA00 = N4M.A00(bundle2);
                    bundle.getBoolean("is_limited_theme");
                    c44938LDg.A08 = (InterfaceC50496OVj) AbstractC42008Jth.A03(InterfaceC50496OVj.class, AbstractC22356AkH.A0h(bundle, "back_button_override"));
                    String string3 = bundle.getString("initial_keyboard_mode");
                    if (string3 != null) {
                        numA00 = AbstractC48468N6i.A00(string3);
                    }
                    c44938LDg.A09 = numA00;
                    String string4 = bundle.getString("screen_id");
                    if (string4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String string5 = bundle.getString("__nav_data_type");
                    if (string5 != null) {
                        boolean zEquals2 = string5.equals("screen_query");
                        if (!zEquals2 && !string5.equals("legacy_screen")) {
                            throw C18O.A0W("No bundler found to create navigation data of type: ", string5);
                        }
                        if (zEquals2) {
                            oznA00 = NEE.A00(bundle);
                        } else {
                            if (!string5.equals("legacy_screen")) {
                                throw C18O.A0T("No implementation bound to key: %s", new Object[]{string5});
                            }
                            oznA00 = LGO.A02(bundle);
                        }
                        if (oznA00 != null) {
                            interfaceC50568OZdA01 = NP3.A01(contextRequireContext, oznA00, c44938LDg, c49946O5fA00.A04, c49946O5fA00, string4);
                        }
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c44938LDg.A07 = interfaceC50568OZdA01;
                c44938LDg.A0A = true;
            } else {
                c1071251kA00.A05(fragment.mView, ldl);
            }
            lifecycleRegistry.addObserver(c44938LDg);
            lifecycleRegistry.addObserver(ldl);
            c48878NcZ = c44938LDg;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C03R c03rA17 = C18N.A17(c48878NcZ, c48881Ncc);
        c48180MvQ.A06.put(enumC46564MFr, c03rA17);
        return c03rA17;
    }
}
