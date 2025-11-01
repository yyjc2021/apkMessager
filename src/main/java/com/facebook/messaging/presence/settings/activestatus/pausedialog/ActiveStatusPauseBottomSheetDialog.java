package com.facebook.messaging.presence.settings.activestatus.pausedialog;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.Calendar;
import java.util.Date;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass214;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C26967CmV;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27523Cwf;
import p000X.C27594CyF;
import p000X.C27791Ba;
import p000X.C31951Xi;
import p000X.CU4;
import p000X.D0r;
import p000X.DPT;
import p000X.DPU;
import p000X.DPV;
import p000X.DPW;
import p000X.DSI;
import p000X.S2B;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ActiveStatusPauseBottomSheetDialog extends MigBottomSheetDialogFragment {
    public int A00;
    public C0M4 A01;
    public ImmutableList A02;
    public String A03;
    public final C273418w A07 = C27791Ba.A01(this, 82410);
    public final C273418w A06 = C273318u.A00(82412);
    public final C273418w A08 = C273518x.A00(83206);
    public final C273418w A04 = AbstractC93734aB.A0d();
    public final C273418w A05 = C273318u.A00(82417);
    public final C273418w A09 = C273518x.A00(82418);
    public final C26967CmV A0A = new C26967CmV(this);
    public final S2B A0B = DSI.A01(this, 77);

    public static final void A06(ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog, long j) {
        C0M4 c0m4 = activeStatusPauseBottomSheetDialog.A08.A00;
        ((C31951Xi) c0m4.get()).A06(false);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC165617oR.A0l(activeStatusPauseBottomSheetDialog, 65552));
        ((C31951Xi) c0m4.get()).A03(fbUserSessionA08, j);
        ((C27594CyF) C273418w.A0D(activeStatusPauseBottomSheetDialog.A09)).A01(fbUserSessionA08, j);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:142|(3:(3:(2:147|(3:218|149|150))(2:157|(2:159|236))|160|237)(2:161|235)|162|143)|206|163|164|140) */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0348, code lost:
    
        ((p000X.AnonymousClass214) p000X.AbstractC22359AkK.A0y(r7, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [X.DPV] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v28, types: [X.DPV, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v7, types: [X.DPW, java.lang.Object] */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        ImmutableList immutableListM415of;
        Object dpw;
        String quantityString;
        long j;
        DPV dpv;
        int iA02 = C0DX.A02(-137848718);
        super.onCreate(bundle);
        this.A01 = AbstractC22354AkF.A0O();
        this.A03 = "change.default_hours.1_hours.8_time.08:00_custom";
        C0M4 c0m4 = this.A07.A00;
        CU4 cu4 = (CU4) c0m4.get();
        FbUserSession fbUserSession = this.fbUserSession;
        String str = this.A03;
        if (str == null) {
            C24750yX.A0O("paramValueForPauseOptions");
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        C24750yX.A0G(fbUserSession, 0);
        int length = str.length();
        if (length != 0) {
            ImmutableList.Builder builder = ImmutableList.builder();
            int i = length - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= i) {
                int i3 = i;
                if (!z) {
                    i3 = i2;
                }
                boolean zA1K = AbstractC93764aE.A1K(str, i3);
                if (z) {
                    if (!zA1K) {
                        break;
                    } else {
                        i--;
                    }
                } else if (zA1K) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String[] strArr = (String[]) AbstractC93744aC.A0x(str.subSequence(i2, i + 1).toString(), "_", 0).toArray(new String[0]);
            int length2 = strArr.length;
            for (int i4 = 0; i4 < length2; i4++) {
                String[] strArrA1M = AbstractC93764aE.A1M(strArr[i4], "\\.", 0);
                int length3 = strArrA1M.length;
                String str2 = "";
                String str3 = str2;
                for (int i5 = 0; i5 < length3; i5++) {
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                                cu4.A00 = 0;
                                C0M4 c0m42 = cu4.A03;
                                c0m42.get();
                                String strA0t = C18N.A0t(contextRequireContext, 2132030092);
                                DPU dpu = new DPU();
                                dpu.A00 = strA0t;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c0m42.get();
                                String strA0r = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                                C24750yX.A0C(strA0r);
                                DPV dpv2 = new DPV();
                                dpv2.A01 = strA0r;
                                dpv2.A00 = 1800000L;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c0m42.get();
                                DPV dpvA00 = D0r.A00(contextRequireContext, 1);
                                c0m42.get();
                                DPV dpvA002 = D0r.A00(contextRequireContext, 8);
                                c0m42.get();
                                immutableListM415of = ImmutableList.m415of((Object) dpu, (Object) dpv2, (Object) dpvA00, (Object) dpvA002, (Object) D0r.A00(contextRequireContext, 24));
                                C24750yX.A0C(immutableListM415of);
                            }
                        } else if (!C24750yX.areEqual(strArrA1M[1], "default")) {
                            str3 = strArrA1M[1];
                        }
                        cu4.A00 = i4;
                    } else {
                        str2 = strArrA1M[0];
                    }
                }
                switch (str2.hashCode()) {
                    case -1640863024:
                        if (!str2.equals("midnight")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m422 = cu4.A03;
                            c0m422.get();
                            String strA0t2 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu2 = new DPU();
                            dpu2.A00 = strA0t2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m422.get();
                            String strA0r2 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r2);
                            DPV dpv22 = new DPV();
                            dpv22.A01 = strA0r2;
                            dpv22.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m422.get();
                            DPV dpvA003 = D0r.A00(contextRequireContext, 1);
                            c0m422.get();
                            DPV dpvA0022 = D0r.A00(contextRequireContext, 8);
                            c0m422.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu2, (Object) dpv22, (Object) dpvA003, (Object) dpvA0022, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            C27523Cwf c27523Cwf = (C27523Cwf) cu4.A02.get();
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(C273418w.A00(c27523Cwf.A00));
                            calendar.add(5, 1);
                            calendar.set(11, 0);
                            AbstractC22362AkN.A1W(calendar);
                            long timeInMillis = calendar.getTimeInMillis();
                            String strA0t3 = C18N.A0t(contextRequireContext, 2132030093);
                            dpw = new DPW();
                            dpw.A01 = strA0t3;
                            dpw.A00 = timeInMillis;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                    case -1361636432:
                        if (!str2.equals("change")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m4222 = cu4.A03;
                            c0m4222.get();
                            String strA0t22 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu22 = new DPU();
                            dpu22.A00 = strA0t22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m4222.get();
                            String strA0r22 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r22);
                            DPV dpv222 = new DPV();
                            dpv222.A01 = strA0r22;
                            dpv222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m4222.get();
                            DPV dpvA0032 = D0r.A00(contextRequireContext, 1);
                            c0m4222.get();
                            DPV dpvA00222 = D0r.A00(contextRequireContext, 8);
                            c0m4222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu22, (Object) dpv222, (Object) dpvA0032, (Object) dpvA00222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            String strA0t4 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu3 = new DPU();
                            dpu3.A00 = strA0t4;
                            dpw = dpu3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                    case -1349088399:
                        if (!str2.equals("custom")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m42222 = cu4.A03;
                            c0m42222.get();
                            String strA0t222 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu222 = new DPU();
                            dpu222.A00 = strA0t222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m42222.get();
                            String strA0r222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r222);
                            DPV dpv2222 = new DPV();
                            dpv2222.A01 = strA0r222;
                            dpv2222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m42222.get();
                            DPV dpvA00322 = D0r.A00(contextRequireContext, 1);
                            c0m42222.get();
                            DPV dpvA002222 = D0r.A00(contextRequireContext, 8);
                            c0m42222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu222, (Object) dpv2222, (Object) dpvA00322, (Object) dpvA002222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            String strA0t5 = C18N.A0t(contextRequireContext, 2132030090);
                            DPT dpt = new DPT();
                            dpt.A00 = strA0t5;
                            dpw = dpt;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                    case 3076183:
                        if (!str2.equals("days")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m422222 = cu4.A03;
                            c0m422222.get();
                            String strA0t2222 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu2222 = new DPU();
                            dpu2222.A00 = strA0t2222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m422222.get();
                            String strA0r2222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r2222);
                            DPV dpv22222 = new DPV();
                            dpv22222.A01 = strA0r2222;
                            dpv22222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m422222.get();
                            DPV dpvA003222 = D0r.A00(contextRequireContext, 1);
                            c0m422222.get();
                            DPV dpvA0022222 = D0r.A00(contextRequireContext, 8);
                            c0m422222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu2222, (Object) dpv22222, (Object) dpvA003222, (Object) dpvA0022222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            int i6 = Integer.parseInt(str3);
                            quantityString = contextRequireContext.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200e0, i6, Integer.valueOf(i6));
                            C24750yX.A0C(quantityString);
                            j = i6 * 86400000;
                            dpv = new DPV();
                            dpv.A01 = quantityString;
                            dpv.A00 = j;
                            dpw = dpv;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                    case 3560141:
                        if (!str2.equals("time")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m4222222 = cu4.A03;
                            c0m4222222.get();
                            String strA0t22222 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu22222 = new DPU();
                            dpu22222.A00 = strA0t22222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m4222222.get();
                            String strA0r22222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r22222);
                            DPV dpv222222 = new DPV();
                            dpv222222.A01 = strA0r22222;
                            dpv222222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m4222222.get();
                            DPV dpvA0032222 = D0r.A00(contextRequireContext, 1);
                            c0m4222222.get();
                            DPV dpvA00222222 = D0r.A00(contextRequireContext, 8);
                            c0m4222222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu22222, (Object) dpv222222, (Object) dpvA0032222, (Object) dpvA00222222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            C24750yX.A0G(str3, 0);
                            Calendar calendar2 = Calendar.getInstance();
                            C0M4 c0m43 = cu4.A01;
                            calendar2.setTimeInMillis(C18P.A0D(c0m43));
                            String[] strArrA1M2 = AbstractC93764aE.A1M(str3, ":", 0);
                            String str4 = strArrA1M2[0];
                            if (strArrA1M2.length != 2 || str4.length() == 0 || C24750yX.areEqual(strArrA1M2[1], "")) {
                                throw AnonymousClass001.A0L("Incorrectly formatted time in config");
                            }
                            calendar2.set(11, Integer.parseInt(str4));
                            calendar2.set(12, Integer.parseInt(strArrA1M2[1]));
                            calendar2.set(13, 0);
                            calendar2.set(14, 0);
                            if (calendar2.getTimeInMillis() < C18P.A0D(c0m43)) {
                                calendar2.add(5, 1);
                            }
                            long timeInMillis2 = calendar2.getTimeInMillis();
                            String strReplace = ((C27523Cwf) cu4.A02.get()).A02.format(new Date(timeInMillis2)).replace(' ', '\u00a0');
                            C24750yX.A0C(strReplace);
                            cu4.A03.get();
                            String string = contextRequireContext.getString(2132030094, strReplace);
                            C24750yX.A0C(string);
                            DPW dpw2 = new DPW();
                            dpw2.A01 = string;
                            dpw2.A00 = timeInMillis2;
                            dpw = dpw2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                        break;
                    case 99469071:
                        if (!str2.equals("hours")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m42222222 = cu4.A03;
                            c0m42222222.get();
                            String strA0t222222 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu222222 = new DPU();
                            dpu222222.A00 = strA0t222222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m42222222.get();
                            String strA0r222222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r222222);
                            DPV dpv2222222 = new DPV();
                            dpv2222222.A01 = strA0r222222;
                            dpv2222222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m42222222.get();
                            DPV dpvA00322222 = D0r.A00(contextRequireContext, 1);
                            c0m42222222.get();
                            DPV dpvA002222222 = D0r.A00(contextRequireContext, 8);
                            c0m42222222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu222222, (Object) dpv2222222, (Object) dpvA00322222, (Object) dpvA002222222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            dpw = D0r.A00(contextRequireContext, Integer.parseInt(str3));
                            builder.add(dpw);
                        }
                    case 113008383:
                        if (!str2.equals("weeks")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m422222222 = cu4.A03;
                            c0m422222222.get();
                            String strA0t2222222 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu2222222 = new DPU();
                            dpu2222222.A00 = strA0t2222222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m422222222.get();
                            String strA0r2222222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r2222222);
                            DPV dpv22222222 = new DPV();
                            dpv22222222.A01 = strA0r2222222;
                            dpv22222222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m422222222.get();
                            DPV dpvA003222222 = D0r.A00(contextRequireContext, 1);
                            c0m422222222.get();
                            DPV dpvA0022222222 = D0r.A00(contextRequireContext, 8);
                            c0m422222222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu2222222, (Object) dpv22222222, (Object) dpvA003222222, (Object) dpvA0022222222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            int i7 = Integer.parseInt(str3);
                            quantityString = contextRequireContext.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200e3, i7, Integer.valueOf(i7));
                            C24750yX.A0C(quantityString);
                            j = i7 * 604800000;
                            dpv = new DPV();
                            dpv.A01 = quantityString;
                            dpv.A00 = j;
                            dpw = dpv;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                    case 1064901855:
                        if (!str2.equals("minutes")) {
                            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                            cu4.A00 = 0;
                            C0M4 c0m4222222222 = cu4.A03;
                            c0m4222222222.get();
                            String strA0t22222222 = C18N.A0t(contextRequireContext, 2132030092);
                            DPU dpu22222222 = new DPU();
                            dpu22222222.A00 = strA0t22222222;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m4222222222.get();
                            String strA0r22222222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r22222222);
                            DPV dpv222222222 = new DPV();
                            dpv222222222.A01 = strA0r22222222;
                            dpv222222222.A00 = 1800000L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0m4222222222.get();
                            DPV dpvA0032222222 = D0r.A00(contextRequireContext, 1);
                            c0m4222222222.get();
                            DPV dpvA00222222222 = D0r.A00(contextRequireContext, 8);
                            c0m4222222222.get();
                            immutableListM415of = ImmutableList.m415of((Object) dpu22222222, (Object) dpv222222222, (Object) dpvA0032222222, (Object) dpvA00222222222, (Object) D0r.A00(contextRequireContext, 24));
                            C24750yX.A0C(immutableListM415of);
                            break;
                        } else {
                            cu4.A03.get();
                            int i8 = Integer.parseInt(str3);
                            String strA0r3 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), i8, R.plurals._name_removed__res_0x7f1200e2);
                            C24750yX.A0C(strA0r3);
                            long j2 = i8 * 60000;
                            dpw = new DPV();
                            dpw.A01 = strA0r3;
                            dpw.A00 = j2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add(dpw);
                        }
                    default:
                        ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
                        cu4.A00 = 0;
                        C0M4 c0m42222222222 = cu4.A03;
                        c0m42222222222.get();
                        String strA0t222222222 = C18N.A0t(contextRequireContext, 2132030092);
                        DPU dpu222222222 = new DPU();
                        dpu222222222.A00 = strA0t222222222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c0m42222222222.get();
                        String strA0r222222222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
                        C24750yX.A0C(strA0r222222222);
                        DPV dpv2222222222 = new DPV();
                        dpv2222222222.A01 = strA0r222222222;
                        dpv2222222222.A00 = 1800000L;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c0m42222222222.get();
                        DPV dpvA00322222222 = D0r.A00(contextRequireContext, 1);
                        c0m42222222222.get();
                        DPV dpvA002222222222 = D0r.A00(contextRequireContext, 8);
                        c0m42222222222.get();
                        immutableListM415of = ImmutableList.m415of((Object) dpu222222222, (Object) dpv2222222222, (Object) dpvA00322222222, (Object) dpvA002222222222, (Object) D0r.A00(contextRequireContext, 24));
                        C24750yX.A0C(immutableListM415of);
                        break;
                }
            }
            immutableListM415of = C1C4.A01(builder);
        } else {
            ((AnonymousClass214) AbstractC22359AkK.A0y(fbUserSession, 66117)).A03("ActiveStatusPauseDialogOptions", "Error parsing (%s)", str);
            cu4.A00 = 0;
            C0M4 c0m422222222222 = cu4.A03;
            c0m422222222222.get();
            String strA0t2222222222 = C18N.A0t(contextRequireContext, 2132030092);
            DPU dpu2222222222 = new DPU();
            dpu2222222222.A00 = strA0t2222222222;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0m422222222222.get();
            String strA0r2222222222 = AbstractC22360AkL.A0r(contextRequireContext.getResources(), 30, R.plurals._name_removed__res_0x7f1200e2);
            C24750yX.A0C(strA0r2222222222);
            DPV dpv22222222222 = new DPV();
            dpv22222222222.A01 = strA0r2222222222;
            dpv22222222222.A00 = 1800000L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0m422222222222.get();
            DPV dpvA003222222222 = D0r.A00(contextRequireContext, 1);
            c0m422222222222.get();
            DPV dpvA0022222222222 = D0r.A00(contextRequireContext, 8);
            c0m422222222222.get();
            immutableListM415of = ImmutableList.m415of((Object) dpu2222222222, (Object) dpv22222222222, (Object) dpvA003222222222, (Object) dpvA0022222222222, (Object) D0r.A00(contextRequireContext, 24));
            C24750yX.A0C(immutableListM415of);
        }
        this.A02 = immutableListM415of;
        this.A00 = bundle != null ? bundle.getInt("SelectedOptionKey") : ((CU4) c0m4.get()).A00;
        C0DX.A08(-159547430, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putInt("SelectedOptionKey", this.A00);
    }
}
