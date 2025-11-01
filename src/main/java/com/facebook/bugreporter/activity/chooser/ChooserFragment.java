package com.facebook.bugreporter.activity.chooser;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C271818c;
import p000X.C41804Jnv;
import p000X.C48409N3p;
import p000X.C52W;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.JXT;
import p000X.LJL;
import p000X.N3P;
import p000X.NE8;
import p000X.NNL;

/* loaded from: classes9.dex */
public class ChooserFragment extends AbstractC48312Ay {
    public Intent A00;
    public NE8 A01;
    public LJL A02;
    public NNL A03;
    public Boolean A04;
    public Boolean A05;
    public Boolean A06;
    public Long A07;
    public String A08;
    public final C0M4 A09 = C271818c.A00(131190);
    public final C0M4 A0A = C271818c.A00(132418);

    public ChooserFragment() {
        Boolean boolA0K = AnonymousClass001.A0K();
        this.A06 = boolA0K;
        this.A05 = C18N.A0g();
        this.A04 = boolA0K;
        this.A01 = new NE8(new N3P());
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        C41804Jnv c41804Jnv = new C41804Jnv(getContext());
        c41804Jnv.A03(2132019438);
        LJL ljl = this.A02;
        DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(this, 6);
        JXT jxt = c41804Jnv.A01;
        jxt.A0B = ljl;
        jxt.A04 = dialogInterfaceOnClickListenerC48749NQvA01;
        DialogC37024HhJ dialogC37024HhJA00 = c41804Jnv.A00();
        View view = this.mView;
        Preconditions.checkNotNull(view);
        onViewCreated(view, null);
        return dialogC37024HhJA00;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(784724748);
        super.onCreate(bundle);
        this.A03 = (NNL) AbstractC272018e.A05(132417);
        this.A00 = (Intent) AbstractC272018e.A07(requireContext(), 100718);
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList(AbstractC93724aA.A00(606));
        Preconditions.checkNotNull(parcelableArrayList);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) parcelableArrayList);
        LJL ljl = new LJL();
        ljl.A00 = immutableListCopyOf;
        this.A02 = ljl;
        if (bundle != null || (bundle = this.mArguments) != null) {
            if (bundle.containsKey("local_bug_report_id")) {
                this.A07 = Long.valueOf(bundle.getLong("local_bug_report_id"));
            }
            if (bundle.containsKey("client_server_join_key")) {
                this.A08 = bundle.getString("client_server_join_key");
            }
        }
        C0DX.A08(-1563680315, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1590147944);
        super.onStop();
        if (this.A05.booleanValue()) {
            if (this.A07 == null || this.A08 == null) {
                ((C52W) this.A09.get()).A0C(this.A01);
            } else {
                C52W c52w = (C52W) this.A09.get();
                long jLongValue = this.A07.longValue();
                c52w.A0D(this.A01, this.A08, jLongValue);
            }
        } else if (this.A06.booleanValue() && this.A07 != null) {
            boolean zBooleanValue = this.A04.booleanValue();
            C48409N3p c48409N3pA0B = AbstractC44810L6p.A0B(this.A0A);
            long jLongValue2 = this.A07.longValue();
            if (zBooleanValue) {
                c48409N3pA0B.A02(jLongValue2, "bug_report_menu_cancelled");
            } else {
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c48409N3pA0B.A00);
                userFlowLoggerA0O.flowEndSuccess(AbstractC44815L6u.A05(userFlowLoggerA0O, jLongValue2));
            }
        }
        C0DX.A08(-880497012, iA02);
    }
}
