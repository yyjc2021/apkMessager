package com.facebook.messaging.ignore;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.CancelReason;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33418FpJ;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0X0;
import p000X.C1072752b;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C34447GSv;
import p000X.C56332fO;
import p000X.C93784aG;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.FNA;
import p000X.Fk8;
import p000X.GTc;
import p000X.GUS;
import p000X.HP1;

/* loaded from: classes7.dex */
public final class IgnoreMessagesDialogFragment extends AbstractC48312Ay {
    public static final Fk8 A0F = new Fk8();
    public long A00;
    public HP1 A01;
    public ThreadKey A02;
    public FNA A03;
    public MigColorScheme A04;
    public String A05;
    public boolean A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C34447GSv A0B;
    public final Context A0C;
    public final FbUserSession A0D;
    public boolean A06 = true;
    public final C19p A0E = (C19p) C272118f.A01(66011);

    public IgnoreMessagesDialogFragment() {
        Context contextA0D = C18N.A0D();
        this.A0C = contextA0D;
        FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(this);
        this.A0D = fbUserSessionA0I;
        ECG.A19(100607);
        this.A0B = new C34447GSv(fbUserSessionA0I, contextA0D);
        this.A09 = C27791Ba.A01(this, 49494);
        this.A0A = AbstractC22354AkF.A0B();
        this.A08 = C273318u.A00(147825);
    }

    @Override // p000X.C09Z
    public void A0s(C0A7 c0a7, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C09Z
    public void A0x(C0X0 c0x0, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        ThreadKey threadKey = this.A02;
        FNA fna = this.A03;
        if (threadKey != null && fna != null && !this.A07) {
            C34447GSv c34447GSv = this.A0B;
            String str = this.A05;
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34447GSv.A01), "messenger_integrity_ignore_started"), 106);
            if (C0JZ.A00(c56332fOA0I)) {
                C34447GSv.A06(c56332fOA0I, threadKey, c34447GSv, fna);
                c56332fOA0I.A0C(TraceFieldType.RequestID, str);
                if (ThreadKey.A0q(threadKey) || ThreadKey.A0k(threadKey)) {
                    ECH.A1E(c56332fOA0I, threadKey.A02);
                }
                c56332fOA0I.Beo();
            }
            this.A07 = true;
        }
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        MigColorScheme migColorScheme = this.A04;
        C23061AwO c23061AwOA0V = migColorScheme == null ? AbstractC22355AkG.A0V(this, c93784aGA0l) : new C23061AwO(requireContext(), migColorScheme);
        C273418w.A0G(this.A08);
        c23061AwOA0V.A0D(new GTc(2, fna, fbUserSessionA0L, threadKey, this), 2132023681);
        C273418w.A0G(this.A08);
        c23061AwOA0V.A0B(GUS.A00(this, 37), 2132023680);
        ThreadKey threadKey2 = this.A02;
        if (threadKey2 != null) {
            if (threadKey2.A1L() || threadKey2.A1P()) {
                C273418w.A0G(this.A08);
                c23061AwOA0V.A0M(2132023677);
                C273418w.A0G(this.A08);
                c23061AwOA0V.A05(2132023676);
            } else {
                C1072752b c1072752b = (C1072752b) AbstractC29061Hl.A06(fbUserSessionA0L, 49244);
                C273418w.A0G(this.A08);
                c23061AwOA0V.A0M(2132023683);
                Resources resourcesA05 = AbstractC93744aC.A05(this);
                C273418w.A0G(this.A08);
                c23061AwOA0V.A0J(AbstractC93744aC.A0l(resourcesA05, c1072752b.A02.A01(c1072752b.A02(threadKey2)), 2132023682));
            }
        }
        return c23061AwOA0V.A0L();
    }

    @Override // p000X.C4C1
    public void A1G(C0A7 c0a7, String str, boolean z) {
        throw AnonymousClass001.A0p();
    }

    public final void A1R(C0X0 c0x0, long j) {
        C24750yX.A0G(c0x0, 0);
        if (c0x0.A0a("ignore_messages_dialog_fragment") == null) {
            this.A00 = j;
            super.A0x(c0x0, "ignore_messages_dialog_fragment");
            this.A07 = false;
            this.A05 = C18O.A0e();
        }
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        AbstractC93744aC.A0O(this.A0A).flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(335867231);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle != null) {
            this.A07 = bundle.getBoolean("arg_ignore_start_logged");
            this.A05 = bundle.getString("arg_logged_request_id");
            this.A04 = (MigColorScheme) bundle.getParcelable("arg_color_scheme");
        }
        if (bundle2 != null) {
            this.A02 = AbstractC22352AkD.A0a(bundle2, "arg_thread_key");
            this.A03 = AbstractC33418FpJ.A00(bundle2.getInt("arg_entry_point"));
            this.A04 = (MigColorScheme) bundle2.getParcelable("arg_color_scheme");
        }
        C0DX.A08(-193934011, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("arg_ignore_start_logged", this.A07);
        bundle.putString("arg_logged_request_id", this.A05);
        bundle.putParcelable("arg_color_scheme", this.A04);
    }
}
