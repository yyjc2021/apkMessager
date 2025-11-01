package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.tiles.UserTileView;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hrv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37500Hrv extends C4K7 {
    public Context A00;
    public View.OnClickListener A01;
    public InterfaceC76673fl A02;
    public InterfaceC44265Ktm A03;
    public List A04;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C37587HtL c37587HtL = (C37587HtL) c44c;
        AbstractC36437HSs.A1Q(this.A02);
        AccountCandidateModel accountCandidateModel = (AccountCandidateModel) this.A04.get(i);
        UserTileView userTileView = c37587HtL.A02;
        userTileView.A03(C53512a1.A05(new PicSquare(ImmutableList.m411of((Object) new PicSquareUrlWithSize(userTileView.getWidth(), accountCandidateModel.profilePictureUri)))));
        c37587HtL.A01.setText(accountCandidateModel.name);
        c37587HtL.A00.setText(accountCandidateModel.networkName);
        c37587HtL.A0I.setTag(accountCandidateModel);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        View viewA0C = ECF.A0C(LayoutInflater.from(this.A00), viewGroup, C01932._name_removed__res_0x7f1e06f5);
        C37587HtL c37587HtL = new C37587HtL(viewA0C);
        c37587HtL.A02 = (UserTileView) viewA0C.requireViewById(R.id._name_removed__res_0x7f0b180c);
        c37587HtL.A01 = AbstractC165607oQ.A0B(viewA0C, R.id._name_removed__res_0x7f0b1803);
        c37587HtL.A00 = AbstractC165607oQ.A0B(viewA0C, R.id._name_removed__res_0x7f0b1801);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewA0C.setOnClickListener(this.A01);
        return c37587HtL;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A04.size();
    }
}
