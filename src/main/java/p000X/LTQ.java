package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.accountrecovery.MessengerAccountRecoverySelectionItem;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.tiles.UserTileView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes9.dex */
public final class LTQ extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerConfirmationSelectionFragment";
    public View A00;
    public View A01;
    public AccountCandidateModel A02;
    public BlueServiceOperationFactory A03;
    public MessengerAccountRecoverySelectionItem A04;
    public MessengerAccountRecoverySelectionItem A05;
    public InterfaceC50412ORn A06;
    public C5LB A07;
    public boolean A08 = false;
    public boolean A09 = true;
    public TextView A0A;
    public UserTileView A0B;

    public static void A01(MessengerAccountRecoverySelectionItem messengerAccountRecoverySelectionItem, List list) {
        if (list.isEmpty()) {
            messengerAccountRecoverySelectionItem.setVisibility(8);
            return;
        }
        StringBuilder sbA0o = AnonymousClass001.A0o((String) C18N.A0p(list));
        if (list.size() > 1) {
            sbA0o.append("\n");
            sbA0o.append(C18N.A0w(list, 1));
        }
        messengerAccountRecoverySelectionItem.A00.setText(sbA0o.toString());
    }

    public static void A02(LTQ ltq) {
        UserTileView userTileView = ltq.A0B;
        int width = userTileView.getWidth();
        AccountCandidateModel accountCandidateModel = ltq.A02;
        Preconditions.checkNotNull(accountCandidateModel);
        userTileView.A03(C53512a1.A05(new PicSquare(ImmutableList.m411of((Object) new PicSquareUrlWithSize(width, accountCandidateModel.profilePictureUri)))));
        ltq.A0A.setText(AbstractC22356AkH.A0q(ltq, ltq.A02.name, 2132029633));
        A01(ltq.A04, ltq.A02.A00());
        A01(ltq.A05, ltq.A02.A02());
        A03(ltq, ltq.A09 && !ltq.A02.A00().isEmpty());
    }

    public static void A03(LTQ ltq, boolean z) {
        ltq.A09 = z;
        ltq.A04.A02.setChecked(z);
        ltq.A05.A02.setChecked(!z);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A07 = AbstractC44814L6t.A0d();
        this.A03 = AbstractC44811L6q.A09();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1077691141);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e041c);
        C0DX.A08(-1095396539, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2146160408);
        this.A07.A02();
        super.onDestroy();
        C0DX.A08(2091580510, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        boolean z;
        int iA02 = C0DX.A02(1699426100);
        super.onResume();
        if (this.A09) {
            AccountCandidateModel accountCandidateModel = this.A02;
            Preconditions.checkNotNull(accountCandidateModel);
            z = accountCandidateModel.A01().isEmpty() ? false : true;
        }
        A03(this, z);
        C0DX.A08(1749007824, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A0B = (UserTileView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b180c);
        this.A00 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        MessengerAccountRecoverySelectionItem messengerAccountRecoverySelectionItem = (MessengerAccountRecoverySelectionItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0786);
        this.A04 = messengerAccountRecoverySelectionItem;
        messengerAccountRecoverySelectionItem.A01.setText(2132029784);
        MessengerAccountRecoverySelectionItem messengerAccountRecoverySelectionItem2 = (MessengerAccountRecoverySelectionItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b14b5);
        this.A05 = messengerAccountRecoverySelectionItem2;
        messengerAccountRecoverySelectionItem2.A01.setText(2132029785);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1436);
        this.A0A = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0047);
        ViewOnClickListenerC48818NbV.A01(this.A04, this, 58);
        ViewOnClickListenerC48818NbV.A01(this.A05, this, 59);
        ViewOnClickListenerC48818NbV.A01(this.A01, this, 60);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            AccountCandidateModel accountCandidateModel = (AccountCandidateModel) bundle2.getParcelable("selected_account");
            this.A02 = accountCandidateModel;
            Preconditions.checkNotNull(accountCandidateModel);
            accountCandidateModel.A03();
            this.A08 = bundle2.getBoolean("extra_from_switch_account");
            A02(this);
        }
    }
}
