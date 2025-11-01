package com.facebook.presence.note.p096ui.nux.controller;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.note.p096ui.nux.launcher.NotesMigNuxBottomSheet;
import com.facebook.presence.note.p096ui.nux.model.NuxStatus;
import com.facebook.presence.note.p096ui.shared.NotesNuxStatusManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26053CPw;
import p000X.AbstractC26631Cgw;
import p000X.AbstractC272018e;
import p000X.AbstractC27526Cwi;
import p000X.AbstractC27649CzK;
import p000X.AbstractC58461THe;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.BM5;
import p000X.BR3;
import p000X.BTP;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C22477AmH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28991Dkh;
import p000X.C44004Koz;
import p000X.C48877NcY;
import p000X.C59874Tz5;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CHG;
import p000X.CJB;
import p000X.CLO;
import p000X.CWO;
import p000X.DG6;
import p000X.E4A;
import p000X.E8Z;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60214UDw;
import p000X.InterfaceC60216UDy;
import p000X.S83;
import p000X.TSj;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NotesNuxController {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(Fragment fragment) {
        if (!(fragment instanceof E8Z)) {
            throw AnonymousClass001.A0L("Fragment must implement NotesNuxResultHandler");
        }
        fragment.getChildFragmentManager().A1M(new DG6(fragment, 22), fragment, "notes_nux_result_key");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x026f  */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v56, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Fragment fragment, CJB cjb, List list, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C28991Dkh c28991Dkh;
        Context contextRequireContext;
        NotesNuxStatusManager notesNuxStatusManager;
        String str;
        Object next;
        Integer num;
        GraphQlQueryParamSet graphQlQueryParamSetA0E;
        Object obj;
        Fragment fragment2 = fragment;
        List<NuxStatus> list2 = list;
        CJB cjb2 = cjb;
        Function1 function12 = function1;
        NotesNuxController notesNuxController = this;
        if (interfaceC09350Kg instanceof C28991Dkh) {
            c28991Dkh = (C28991Dkh) interfaceC09350Kg;
            int i = c28991Dkh.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28991Dkh.label = i - Integer.MIN_VALUE;
            } else {
                c28991Dkh = new C28991Dkh(notesNuxController, interfaceC09350Kg);
            }
        }
        Object obj2 = c28991Dkh.result;
        Object obj3 = C0AY.A02;
        int i2 = c28991Dkh.label;
        boolean z = false;
        if (i2 == 0) {
            C0AX.A01(obj2);
            C273418w.A0G(notesNuxController.A03);
            FbUserSession fbUserSession = notesNuxController.A00;
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340576555701801L)) {
                contextRequireContext = fragment2.requireContext();
                AbstractC272018e.A05(83300);
                notesNuxStatusManager = new NotesNuxStatusManager();
                notesNuxStatusManager.A01 = fbUserSession;
                notesNuxStatusManager.A00 = contextRequireContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (list == null) {
                    List listA02 = notesNuxController.A02(cjb2);
                    c28991Dkh.L$0 = notesNuxController;
                    c28991Dkh.L$1 = fragment2;
                    c28991Dkh.L$2 = cjb2;
                    c28991Dkh.L$3 = function12;
                    c28991Dkh.L$4 = contextRequireContext;
                    c28991Dkh.L$5 = notesNuxStatusManager;
                    c28991Dkh.label = 1;
                    Object objA00 = notesNuxStatusManager.A00(listA02, c28991Dkh);
                    obj = objA00;
                    if (objA00 == obj3) {
                        return obj3;
                    }
                    list2 = (List) obj;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            int i3 = c28991Dkh.I$0;
            C0AX.A01(obj2);
            if (i3 != 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        notesNuxStatusManager = (NotesNuxStatusManager) c28991Dkh.L$5;
        contextRequireContext = (Context) c28991Dkh.L$4;
        function12 = (Function1) c28991Dkh.L$3;
        cjb2 = (CJB) c28991Dkh.L$2;
        fragment2 = (Fragment) c28991Dkh.L$1;
        notesNuxController = (NotesNuxController) c28991Dkh.L$0;
        C0AX.A01(obj2);
        obj = obj2;
        list2 = (List) obj;
        for (NuxStatus nuxStatus : list2) {
            if (!nuxStatus.A01 && (str = nuxStatus.A00) != null) {
                Iterator<E> it = CLO.A00.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C24750yX.areEqual(((CLO) next).value, str)) {
                        break;
                    }
                }
                CLO clo = (CLO) next;
                if (clo != null) {
                    if (((AbstractC27526Cwi) C273418w.A0D(notesNuxController.A01)).A00(contextRequireContext, cjb2, clo)) {
                        AbstractC27526Cwi abstractC27526Cwi = (AbstractC27526Cwi) C273418w.A0D(notesNuxController.A01);
                        FbUserSession fbUserSession2 = notesNuxController.A00;
                        C24750yX.A0G(fragment2, 1);
                        C24750yX.A0G(fbUserSession2, 2);
                        Context contextRequireContext2 = fragment2.requireContext();
                        AbstractC27649CzK abstractC27649CzKA00 = ((CWO) C273418w.A0D(abstractC27526Cwi.A01)).A00(clo);
                        if (abstractC27649CzKA00 == null) {
                            throw AnonymousClass001.A0L("Unsupported Nux Type");
                        }
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putSerializable("notes_nux_result_type", clo);
                        String strA05 = abstractC27649CzKA00.A05(contextRequireContext2);
                        String strA04 = abstractC27649CzKA00.A04(contextRequireContext2);
                        AbstractC26053CPw abstractC26053CPwA03 = abstractC27649CzKA00.A03();
                        InterfaceC60214UDw<BTP> interfaceC60214UDwA02 = abstractC27649CzKA00.A02(contextRequireContext2, new C22477AmH(1, bundleA0G, fragment2), new C22477AmH(2, bundleA0G, fragment2));
                        ArrayList arrayListA1R = AnonymousClass177.A1R(interfaceC60214UDwA02);
                        for (BTP btp : interfaceC60214UDwA02) {
                            int iA01 = AnonymousClass001.A01(btp.A01);
                            if (iA01 == 0) {
                                num = C0RG.A00;
                            } else {
                                if (iA01 != 1) {
                                    throw C18N.A16();
                                }
                                num = C0RG.A01;
                            }
                            arrayListA1R.add(new BR3(num, btp.A02, new C22477AmH(0, abstractC27649CzKA00, btp)));
                        }
                        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA1R);
                        AbstractC22363AkO.A0u(3, strA05, strA04, abstractC26053CPwA03, interfaceC60216UDyA00);
                        int i4 = AbstractC26631Cgw.A00;
                        C59874Tz5 c59874Tz5A01 = AbstractC58461THe.A01(new E4A(interfaceC60216UDyA00, abstractC26053CPwA03, strA04, strA05, 0), 459035683, true);
                        FragmentActivity fragmentActivityRequireActivity = fragment2.requireActivity();
                        int i5 = AbstractC26631Cgw.A00;
                        S83 s83 = (S83) fragmentActivityRequireActivity.findViewById(i5);
                        if (s83 == null) {
                            s83 = new S83(fragmentActivityRequireActivity);
                            s83.setId(i5);
                            AbstractC22355AkG.A15(s83, -1);
                            View viewA0B = AbstractC22355AkG.A0B(fragmentActivityRequireActivity);
                            C24750yX.A0K(viewA0B, "null cannot be cast to non-null type android.view.ViewGroup");
                            ((ViewGroup) viewA0B).addView(s83, new ViewGroup.LayoutParams(-1, -1));
                        }
                        C48877NcY c48877NcY = new C48877NcY(s83, fragment2, 2);
                        fragment2.getLifecycle().addObserver(c48877NcY);
                        s83.A08(AbstractC58461THe.A01(new C44004Koz(fbUserSession2, s83, fragment2, c48877NcY, c59874Tz5A01, "NotesComposeNux", 0), -234669635, true));
                    } else if (((AbstractC27526Cwi) C273418w.A0D(notesNuxController.A02)).A00(contextRequireContext, cjb2, clo)) {
                        AbstractC165617oR.A19(notesNuxController.A02, fragment2, 1);
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putSerializable("arg_nux_type", clo);
                        NotesMigNuxBottomSheet notesMigNuxBottomSheet = new NotesMigNuxBottomSheet();
                        notesMigNuxBottomSheet.setArguments(bundleA0G2);
                        C0X0 c0x0A0C = AbstractC22355AkG.A0C(fragment2);
                        if (!c0x0A0C.A1S() && !c0x0A0C.A0B) {
                            AbstractC22359AkK.A1B(notesMigNuxBottomSheet, c0x0A0C, "NotesMigNuxBottomSheet");
                        }
                    } else if (function12 != null && (iA1Z = AbstractC165627oS.A1Z(clo, function12)) != 0) {
                        c28991Dkh.L$0 = null;
                        c28991Dkh.L$1 = null;
                        c28991Dkh.L$2 = null;
                        c28991Dkh.L$3 = null;
                        c28991Dkh.L$4 = null;
                        c28991Dkh.L$5 = null;
                        c28991Dkh.I$0 = iA1Z;
                        c28991Dkh.label = 2;
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        String str2 = clo.value;
                        C06T c06tA02 = anonymousClass067.A02();
                        graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str2, "notes_nux_type");
                        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "params");
                        if (C5L7.A00(AbstractC93744aC.A0T(notesNuxStatusManager.A01, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BM5.class, "MessengerNotesNuxStatusMutation", null, null, "fbandroid", 1836969993, 0, 4276088904L, 4276088904L, false, true))), c28991Dkh) == obj3) {
                            return obj3;
                        }
                        z = true;
                        return Boolean.valueOf(z);
                    }
                    int iA1Z = 1;
                    c28991Dkh.L$0 = null;
                    c28991Dkh.L$1 = null;
                    c28991Dkh.L$2 = null;
                    c28991Dkh.L$3 = null;
                    c28991Dkh.L$4 = null;
                    c28991Dkh.L$5 = null;
                    c28991Dkh.I$0 = iA1Z;
                    c28991Dkh.label = 2;
                    AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
                    String str22 = clo.value;
                    C06T c06tA022 = anonymousClass0672.A02();
                    graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA022, str22, "notes_nux_type");
                    GraphQlQueryParamSet.A00(c06tA022, graphQlQueryParamSetA0E, "params");
                    if (C5L7.A00(AbstractC93744aC.A0T(notesNuxStatusManager.A01, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BM5.class, "MessengerNotesNuxStatusMutation", null, null, "fbandroid", 1836969993, 0, 4276088904L, 4276088904L, false, true))), c28991Dkh) == obj3) {
                    }
                    z = true;
                    return Boolean.valueOf(z);
                }
                continue;
            }
        }
        return Boolean.valueOf(z);
    }

    public final List A02(CJB cjb) {
        C24750yX.A0G(cjb, 0);
        CLO[] cloArrValues = CLO.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (CLO clo : cloArrValues) {
            AbstractC27649CzK abstractC27649CzKA00 = ((CWO) C273418w.A0D(this.A04)).A00(clo);
            if (abstractC27649CzKA00 != null && cjb == abstractC27649CzKA00.A02 && abstractC27649CzKA00.A07()) {
                arrayListA0t.add(clo);
            }
        }
        return arrayListA0t;
    }
}
