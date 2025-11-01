package com.facebook.messaging.threadview.summary.bottomsheet;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.bottomsheet.viewmodel.MetaAiThreadSummaryViewModel$getOpenThreadSummary$1;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC17160jp;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC42681u7;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BR9;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WF;
import p000X.C140686i6;
import p000X.C144886pY;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C22371AkX;
import p000X.C22411AlB;
import p000X.C22443Alj;
import p000X.C23139Axq;
import p000X.C24115Baa;
import p000X.C24431Bfg;
import p000X.C24750yX;
import p000X.C27019CnV;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29021Dlj;
import p000X.D8O;
import p000X.DPQ;
import p000X.E97;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MetaAiThreadSummaryBottomSheet extends MigBottomSheetDialogFragment {
    public C1GB A00;
    public C1GB A01;
    public final C273418w A02 = C273318u.A00(99412);
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public MetaAiThreadSummaryBottomSheet() {
        Integer num = C0RG.A0C;
        this.A04 = AnonymousClass016.A00(num, new C22443Alj(this, 27));
        this.A03 = AnonymousClass016.A00(num, new C22443Alj(this, 23));
        C22443Alj c22443Alj = new C22443Alj(this, 29);
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C22443Alj(new C22443Alj(this, 24), 25));
        this.A05 = AbstractC22352AkD.A0C(new C22443Alj(c0k4A00, 26), c22443Alj, new C22371AkX(34, null, c0k4A00), AbstractC93734aB.A1G(C23139Axq.class));
    }

    public static final C1GB A06(MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet) {
        C1GB c1gb = metaAiThreadSummaryBottomSheet.A01;
        C1GB c1gb2 = c1gb;
        if (c1gb == null) {
            FbUserSession fbUserSession = metaAiThreadSummaryBottomSheet.fbUserSession;
            C23139Axq c23139AxqA0U = AbstractC22355AkG.A0U(metaAiThreadSummaryBottomSheet);
            MigColorScheme migColorSchemeA1U = metaAiThreadSummaryBottomSheet.A1U();
            C27019CnV c27019CnV = new C27019CnV(metaAiThreadSummaryBottomSheet);
            C18Q.A0W(fbUserSession, c23139AxqA0U, migColorSchemeA1U);
            C24431Bfg c24431Bfg = new C24431Bfg();
            c24431Bfg.A00 = fbUserSession;
            c24431Bfg.A02 = c23139AxqA0U;
            c24431Bfg.A03 = migColorSchemeA1U;
            c24431Bfg.A01 = c27019CnV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            DPQ dpq = new DPQ(metaAiThreadSummaryBottomSheet);
            C24115Baa c24115Baa = new C24115Baa();
            c24115Baa.A00 = c24431Bfg;
            c24115Baa.A01 = dpq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gb2 = c24115Baa;
        }
        metaAiThreadSummaryBottomSheet.A01 = c1gb2;
        return c1gb2;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-394897248);
        super.onCreate(bundle);
        C144886pY c144886pY = (C144886pY) this.A03.getValue();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c144886pY.A00.iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj == null) {
                it.remove();
            } else {
                arrayListA0t.add(obj);
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            ((E97) it2.next()).CFR();
        }
        C0DX.A08(569850637, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        short s;
        int iA02 = C0DX.A02(1366282303);
        C23139Axq c23139AxqA0U = AbstractC22355AkG.A0U(this);
        C0WF c0wf = c23139AxqA0U.A0G;
        if (((BR9) c0wf.getValue()).A01 != null) {
            s = 3;
        } else {
            s = 2;
            if (((BR9) c0wf.getValue()).A04) {
                s = 4;
            }
        }
        D8O d8o = (D8O) C273418w.A0D(c23139AxqA0U.A03);
        C273418w.A0C(d8o.A01).markerEnd(814300990, d8o.A00, s);
        super.onDestroyView();
        C0DX.A08(-1948943795, iA02);
    }

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0Kg, X.0Lf, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ?? r5;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0K4 c0k4 = this.A05;
        C23139Axq c23139Axq = (C23139Axq) c0k4.getValue();
        D8O d8o = (D8O) C273418w.A0D(c23139Axq.A03);
        boolean zA15 = c23139Axq.A04.A15();
        String strA01 = C140686i6.A01(c23139Axq.A00);
        String strA03 = C24750yX.A03(c23139Axq.A05.A01);
        String str = c23139Axq.A07;
        C24750yX.A0G(str, 3);
        d8o.A00 = AbstractC17160jp.A00();
        C273418w.A0C(d8o.A01).markerStart(814300990, d8o.A00);
        D8O.A01(d8o, "total_chunk_rendered", String.valueOf(0));
        D8O.A01(d8o, "is_e2ee", String.valueOf(zA15));
        D8O.A01(d8o, "entrypoint", strA01);
        D8O.A01(d8o, "thread_session_id", strA03);
        D8O.A01(d8o, "creation_session_id", str);
        boolean zA152 = ((ThreadKey) this.A04.getValue()).A15();
        C23139Axq c23139Axq2 = (C23139Axq) c0k4.getValue();
        Bundle bundleRequireArguments = requireArguments();
        if (zA152) {
            long j = bundleRequireArguments.getLong("UNREAD_TIMESTAMP_MS_ARG");
            int i = requireArguments().getInt("UNREAD_MESSAGES_COUNT_ARG");
            r5 = 0;
            AbstractC42681u7.A02(null, null, new C29021Dlj(c23139Axq2, null, i, j), ViewModelKt.getViewModelScope(c23139Axq2), 3);
        } else {
            long j2 = bundleRequireArguments.getLong(AbstractC76793hO.A00(333));
            double d = requireArguments().getDouble("START_TIMESTAMP_MS_ARG");
            r5 = 0;
            AbstractC42681u7.A02(null, null, new MetaAiThreadSummaryViewModel$getOpenThreadSummary$1(c23139Axq2, null, d, j2), ViewModelKt.getViewModelScope(c23139Axq2), 3);
        }
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
        AbstractC42681u7.A02(r5, r5, new C22411AlB(viewModelA0J, r5, 48), ViewModelKt.getViewModelScope(viewModelA0J), 3);
        AbstractC42681u7.A02(r5, r5, new C22411AlB(this, r5, 47), AbstractC22355AkG.A0E(this), 3);
    }
}
