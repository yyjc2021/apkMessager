package p000X;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.LTc */
/* loaded from: classes9.dex */
public final class C45148LTc extends C4ON {
    public static final String __redex_internal_original_name = "MessengerPayHistoryFragment";
    public View A00;
    public ListView A01;
    public C4EB A02;
    public C28251Dj A03;
    public LJM A04;
    public C49206Njk A05;
    public MessengerPayHistoryLoaderResult A06;
    public EnumC46559MFm A07;
    public MZF A08;
    public MJ0 A09;
    public J8T A0A;
    public FbTextView A0B;
    public FbUserSession A0C;
    public C1A9 A0D;
    public C186188pa A0E;
    public C48401N2t A0F;
    public final C0M4 A0G = AbstractC93744aC.A0G();

    public static void A02(C45148LTc c45148LTc) {
        c45148LTc.A01.removeFooterView(c45148LTc.A00);
        LJM ljm = c45148LTc.A04;
        MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult = c45148LTc.A06;
        ImmutableList immutableList = messengerPayHistoryLoaderResult.A01;
        if (immutableList == null) {
            immutableList = messengerPayHistoryLoaderResult.A00;
        }
        ljm.A01 = immutableList;
        AbstractC17590kg.A00(ljm, -1232862849);
        c45148LTc.A04(AnonymousClass001.A1N(c45148LTc.A04.getCount()));
    }

    public static void A03(C45148LTc c45148LTc) {
        MJ0 mj0;
        MFS mfs;
        EnumC46559MFm enumC46559MFm = c45148LTc.A07;
        int iOrdinal = enumC46559MFm.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                mfs = MFS.INCOMING;
            } else {
                if (iOrdinal != 2) {
                    throw AnonymousClass002.A05(enumC46559MFm, AbstractC36434HSp.A00(90), AnonymousClass001.A0k());
                }
                mfs = MFS.OUTGOING;
            }
            mj0 = null;
        } else {
            mj0 = c45148LTc.A09;
            mfs = null;
        }
        MFQ mfq = MFQ.LIST;
        MXP mxp = new MXP();
        mxp.A01 = mj0;
        mxp.A02 = mfs;
        mxp.A00 = mfq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45148LTc.A05.A01(mxp);
    }

    private void A04(boolean z) {
        J8T j8t;
        int i;
        if (z) {
            this.A01.setVisibility(0);
            this.A0B.setVisibility(8);
            return;
        }
        MJ0 mj0 = this.A09;
        if (mj0 != null) {
            int iOrdinal = mj0.ordinal();
            if (iOrdinal == 1) {
                j8t = this.A0A;
                i = 2132023833;
            } else if (iOrdinal == 2) {
                j8t = this.A0A;
                i = 2132029930;
            }
            j8t.A00(this.A0B, "[[learn_more_link]]", getString(2132034663), AbstractC36434HSp.A00(46), i);
        }
        this.A01.setVisibility(8);
        this.A0B.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(1338859913);
        super.onActivityCreated(bundle);
        this.A01.addFooterView(this.A00);
        this.A01.setAdapter((ListAdapter) this.A04);
        this.A01.setOnScrollListener(new C48842Nbt(this));
        EnumC46559MFm enumC46559MFm = (EnumC46559MFm) this.mArguments.get(AbstractC36434HSp.A00(347));
        this.A07 = enumC46559MFm;
        if (enumC46559MFm == EnumC46559MFm.PAYMENT_TRANSACTIONS) {
            this.A09 = (MJ0) this.mArguments.get(AbstractC36434HSp.A00(383));
        }
        FbUserSession fbUserSession = this.A0C;
        this.A05.A02 = new C42359K4n(fbUserSession, this, 0);
        this.A01.setOnItemClickListener(new K1J(this, fbUserSession, 4));
        if (bundle != null) {
            C49206Njk c49206Njk = this.A05;
            c49206Njk.A03 = (MessengerPayHistoryLoaderResult) bundle.getParcelable("current_result");
            c49206Njk.A04 = bundle.getBoolean("initial_loading_done");
            MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult = (MessengerPayHistoryLoaderResult) bundle.getParcelable("messenger_pay_history_loader_result");
            this.A06 = messengerPayHistoryLoaderResult;
            if (messengerPayHistoryLoaderResult != null) {
                A02(this);
            }
        }
        if (this.A06 == null) {
            A03(this);
            if (this.A05.A04) {
                this.A01.removeFooterView(this.A00);
                A04(AnonymousClass001.A1N(this.A04.getCount()));
            }
        }
        C0DX.A08(-364781310, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        FbUserSession fbUserSession = this.A0C;
        if (i == 1 && i2 == -1 && intent != null) {
            C48108Mts.A00(fbUserSession, (NuxFollowUpAction) intent.getParcelableExtra("nux_follow_up_action"), this.A0E.A0A(getContext(), this.mFragmentManager, fbUserSession), 2132032859, 2132032858);
        }
    }

    @Override // p000X.C4ON, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1575176407);
        super.onCreate(bundle);
        this.A04 = (LJM) AbstractC165617oR.A0l(this, 132164);
        this.A05 = (C49206Njk) AbstractC272018e.A05(132163);
        this.A0A = (J8T) AbstractC165617oR.A0l(this, 115242);
        this.A0E = (C186188pa) AbstractC272018e.A05(65545);
        this.A08 = (MZF) AbstractC165617oR.A0l(this, 132091);
        this.A0D = (C1A9) C272118f.A01(66220);
        this.A03 = (C28251Dj) AbstractC22356AkH.A0l(this, 66847);
        this.A0F = (C48401N2t) AbstractC22356AkH.A0l(this, 132177);
        this.A0C = ECJ.A09(this);
        LAW law = new LAW(this, 17);
        C1Dq c1Dq = new C1Dq(this.A03);
        c1Dq.A05(law, "com.facebook.messaging.payment.ACTION_PAYMENT_TRANSACTION_CACHE_UPDATED");
        c1Dq.A05(law, "com.facebook.messaging.payment.ACTION_NEW_TRANSFER");
        this.A02 = AbstractC93734aB.A0N(c1Dq, law, "com.facebook.messaging.payment.ACTION_PAYMENT_REQUEST_CACHE_UPDATED");
        C0DX.A08(-1550496932, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1268193175);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e042e);
        this.A01 = (ListView) viewA0C.findViewById(R.id.list);
        this.A0B = AbstractC36435HSq.A0z(viewA0C, com.facebook.orca.R.id._name_removed__res_0x7f0b0e43);
        this.A00 = AbstractC44810L6p.A06(layoutInflater, C01932._name_removed__res_0x7f1e042f);
        C0DX.A08(-639628223, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(303860339);
        super.onDestroy();
        C49206Njk c49206Njk = this.A05;
        if (c49206Njk != null) {
            c49206Njk.AEA();
        }
        this.A02.DGl();
        C0DX.A08(1478526858, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1265431116);
        super.onResume();
        this.A02.Cm1();
        C0DX.A08(2130367725, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C49206Njk c49206Njk = this.A05;
        bundle.putParcelable("current_result", c49206Njk.A03);
        bundle.putBoolean("initial_loading_done", c49206Njk.A04);
        bundle.putParcelable("messenger_pay_history_loader_result", this.A06);
    }
}
