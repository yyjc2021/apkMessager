package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Date;
import java.util.concurrent.Executor;

/* renamed from: X.Hwx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37757Hwx extends C62082rd {
    public static final String __redex_internal_original_name = "MediaViewInfoFragment";
    public TextView A00;
    public JML A01;
    public MediaMessageItem A02;
    public C51282Os A03;
    public C2VJ A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A06 = AbstractC165607oQ.A0M();
    public final C273418w A07 = C273318u.A00(147549);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A04 = (C2VJ) C28231Dh.A01(requireContext(), 68519);
        this.A03 = (C51282Os) AbstractC29061Hl.A06(fbUserSessionA0L, 16785);
        Parcelable parcelable = requireArguments().getParcelable("media_item");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = (MediaMessageItem) parcelable;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-434872090);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03e9, false);
        C0DX.A08(-631033029, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strAzM;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C18P.A11(view, AbstractC165627oS.A0o(this.A05));
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0dad);
        C0M4 c0m4 = this.A06.A00;
        toolbar.A0O(AbstractC22356AkH.A09(EnumC34131dQ.A0h, (C45761zk) c0m4.get(), AbstractC165627oS.A0o(this.A05)));
        toolbar.A0P(new ViewOnClickListenerC42200JzJ(this));
        C18P.A11(toolbar, AbstractC165627oS.A0o(this.A05));
        toolbar.A0L(2132025394);
        toolbar.A0M(AbstractC165627oS.A0o(this.A05).B7S());
        C273418w.A0G(this.A07);
        requireContext();
        TextView textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0dac);
        ECG.A1B(textView, AbstractC165627oS.A0o(this.A05));
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d7b);
        MediaMessageItem mediaMessageItem = this.A02;
        String str = "mediaMessageItem";
        if (mediaMessageItem != null) {
            UserKey userKeyBDY = mediaMessageItem.BDY();
            if (userKeyBDY == null) {
                textView.setVisibility(8);
                viewA07.setVisibility(8);
            } else {
                UserTileView userTileView = (UserTileView) AbstractC07540Bh.A02(((ViewStub) AbstractC07540Bh.A02(viewA07, R.id._name_removed__res_0x7f0b0d7e)).inflate(), R.id._name_removed__res_0x7f0b0d7d);
                C51282Os c51282Os = this.A03;
                if (c51282Os == null) {
                    str = "userTileViewParamsFactory";
                } else {
                    userTileView.A03(c51282Os.A01(userKeyBDY));
                    ((C53472Zx) ECG.A0t(userTileView.A00)).A07(AbstractC36436HSr.A08(AbstractC93744aC.A05(this)));
                    TextView textView2 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d7c);
                    AbstractC22355AkG.A16(textView2, AbstractC165627oS.A0o(this.A05));
                    MediaMessageItem mediaMessageItem2 = this.A02;
                    if (mediaMessageItem2 != null) {
                        textView2.setText(mediaMessageItem2.BDX());
                        MediaMessageItem mediaMessageItem3 = this.A02;
                        if (mediaMessageItem3 != null) {
                            if (mediaMessageItem3.BDX().length() == 0 && (strAzM = mediaMessageItem3.AzM()) != null) {
                                C1738789y c1738789y = (C1738789y) AbstractC29061Hl.A06(fbUserSessionA0L, 66896);
                                Executor executorA1F = AbstractC93734aB.A1F(16436);
                                SettableFuture settableFutureA0f = C18N.A0f();
                                MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c1738789y.A02);
                                KEH keh = new KEH(settableFutureA0f, 0);
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                mailboxFutureImpl.D4A(keh);
                                C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new S0X(mailboxFeature, mailboxFutureImpl, strAzM, 3), false);
                                C1E6.A0E(new HXI(2, userTileView, this, textView2), settableFutureA0f, executorA1F);
                            }
                            TextView textView3 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d7a);
                            AbstractC22355AkG.A16(textView3, AbstractC165627oS.A0o(this.A05));
                            C2VJ c2vj = this.A04;
                            if (c2vj == null) {
                                str = "messagingDateUtil";
                            } else {
                                MediaMessageItem mediaMessageItem4 = this.A02;
                                if (mediaMessageItem4 != null) {
                                    long j = mediaMessageItem4.Ayd().A06;
                                    int iA00 = C2VJ.A00(c2vj, j);
                                    Date date = new Date(j);
                                    C56862gg c56862gg = (C56862gg) C273418w.A0D(c2vj.A01);
                                    textView3.setText(AbstractC10760Rg.A0b((iA00 < 180 ? c56862gg.A04() : c56862gg.A05()).format(date), DateFormat.getTimeFormat(c2vj.A00).format(date), ' '));
                                }
                            }
                        }
                    }
                }
            }
            ECG.A1B((TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d76), AbstractC165627oS.A0o(this.A05));
            AbstractC36436HSr.A1H((ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d79), EnumC34131dQ.A5e, (C45761zk) c0m4.get(), AbstractC165627oS.A0o(this.A05).B7P());
            TextView textView4 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d78);
            this.A00 = textView4;
            str = "filename";
            if (textView4 != null) {
                AbstractC22355AkG.A16(textView4, AbstractC165627oS.A0o(this.A05));
                TextView textView5 = this.A00;
                if (textView5 != null) {
                    MediaMessageItem mediaMessageItem5 = this.A02;
                    str = "mediaMessageItem";
                    if (mediaMessageItem5 != null) {
                        textView5.setText(mediaMessageItem5.AsZ().getLastPathSegment());
                        TextView textView6 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d77);
                        AbstractC22355AkG.A16(textView6, AbstractC165627oS.A0o(this.A05));
                        Resources resourcesA05 = AbstractC93744aC.A05(this);
                        MediaMessageItem mediaMessageItem6 = this.A02;
                        if (mediaMessageItem6 != null) {
                            textView6.setText(AbstractC165617oR.A0t(resourcesA05, String.valueOf(mediaMessageItem6.B3e()), String.valueOf(mediaMessageItem6.B3h()), 2132025446));
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
