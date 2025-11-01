package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B51 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "AvatarDetailFragment";
    public int A00;
    public BSk A01;
    public BT6 A02;
    public LithoView A03;
    public LithoView A04;
    public C30318EHz A05;
    public C133746Pz A06;
    public C137236bs A07;
    public String A08;
    public C26280Cap A09;
    public HU6 A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C26752Ciz A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;

    public B51() {
        Integer num = C0RG.A0C;
        this.A0F = AnonymousClass016.A00(num, new C22396Akw(this, 10));
        C22396Akw c22396Akw = new C22396Akw(this, 16);
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C22396Akw(new C22396Akw(this, 11), 12));
        this.A0I = AbstractC22352AkD.A0C(new C22396Akw(c0k4A00, 13), c22396Akw, C22408Al8.A08(null, c0k4A00, 12), AbstractC93734aB.A1G(AvatarDetailActivityViewModel.class));
        this.A01 = new BSk(false, false);
        this.A0G = C22396Akw.A00(this, 14);
        this.A0H = C22396Akw.A00(this, 15);
        this.A0B = AbstractC22354AkF.A0W(this);
        this.A0D = C273518x.A00(82645);
        this.A0C = C273518x.A00(82647);
        this.A08 = "";
        this.A0E = new C26752Ciz(this);
    }

    public static final void A01(BSk bSk, B51 b51) {
        C43961wV c43961wV;
        C137236bs c137236bs;
        View view;
        boolean z = bSk.A00;
        C30318EHz c30318EHz = b51.A05;
        if (z) {
            if (c30318EHz != null) {
                c30318EHz.A01();
            }
        } else if (c30318EHz != null && (c43961wV = c30318EHz.A09) != null) {
            c43961wV.A03();
        }
        if (b51.A01.A02 && !bSk.A02 && (view = b51.mView) != null) {
            AbstractC1072652a.A01(view);
        }
        if (b51.A01.A01 && !bSk.A01 && (c137236bs = b51.A07) != null) {
            AbstractC167517se.A02(c137236bs, DeactivateAllEvent.A03);
        }
        b51.A01 = bSk;
        A02(b51);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(B51 b51) {
        C22455Alv c22455Alv;
        int i;
        BT6 bt6 = b51.A02;
        if (bt6 != null) {
            if (bt6.A02 != null) {
                C27626Cys c27626Cys = (C27626Cys) C273418w.A0D(b51.A0D);
                b51.A0F.getValue();
                c27626Cys.A01(C0O.A00);
            }
            LithoView lithoView = b51.A04;
            C22455Alv c22455Alv2 = null;
            if (lithoView == null) {
                C24750yX.A0O("contentView");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b51.A0F);
            BTS bts = (BTS) bt6.A02;
            if (bts != null) {
                c22455Alv = (C22455Alv) bts.A01;
                c22455Alv2 = (C22455Alv) bts.A00;
            } else {
                c22455Alv = null;
            }
            String str = b51.A08;
            Boolean boolValueOf = Boolean.valueOf(bt6.A03);
            List list = (List) bt6.A01;
            List list2 = (List) bt6.A00;
            C0K4 c0k4 = b51.A0I;
            boolean z = ((AvatarDetailActivityViewModel) c0k4.getValue()).A0H;
            boolean z2 = b51.A01.A00;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b51.A0B);
            C26752Ciz c26752Ciz = b51.A0E;
            C24750yX.A0G(fbUserSessionA0C, 1);
            AbstractC22360AkL.A1P(list, list2);
            AbstractC165617oR.A1V(migColorSchemeA0o, 10, c26752Ciz);
            C25118Bql c25118Bql = new C25118Bql();
            c25118Bql.A00 = fbUserSessionA0C;
            c25118Bql.A02 = c22455Alv;
            c25118Bql.A01 = c22455Alv2;
            c25118Bql.A06 = str;
            c25118Bql.A05 = boolValueOf;
            c25118Bql.A08 = list;
            c25118Bql.A07 = list2;
            c25118Bql.A09 = z;
            c25118Bql.A0A = z2;
            c25118Bql.A04 = migColorSchemeA0o;
            c25118Bql.A03 = c26752Ciz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25118Bql);
            LithoView lithoView2 = b51.A03;
            if (lithoView2 != null) {
                if (!((AvatarDetailActivityViewModel) c0k4.getValue()).A0H) {
                    i = bts == null ? 4 : 0;
                }
                lithoView2.setVisibility(i);
            }
        }
    }

    public static final void A03(B51 b51, Message message, String str) {
        Object obj;
        String str2;
        ImmutableList immutableList = message.A10;
        C24750yX.A0C(immutableList);
        Attachment attachment = (Attachment) AbstractC12100Xa.A0V(immutableList);
        EnumC55002cn enumC55002cn = attachment != null ? attachment.A04 : null;
        if (message.A1w == null && enumC55002cn != EnumC55002cn.STICKER && enumC55002cn != EnumC55002cn.IMAGE) {
            AbstractC29281Ij.A0A(message.A0F().A00);
        }
        if (b51.A09 == null) {
            str2 = "avatarDetailAnalytics";
        } else {
            C133746Pz c133746Pz = b51.A06;
            if (c133746Pz != null) {
                AbstractC165617oR.A1T(c133746Pz, 2132018961);
                A01(new BSk(false, false), b51);
                AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) b51.A0I.getValue();
                C29960E3b c29960E3bA00 = C29960E3b.A00(b51, 43);
                BT6 bt6 = (BT6) avatarDetailActivityViewModel.A0E.getValue();
                if (bt6 == null || (obj = bt6.A02) == null) {
                    return;
                }
                AbstractC42681u7.A02(null, null, new C29050DmC(message, obj, c29960E3bA00, avatarDetailActivityViewModel, str, null, 3), ViewModelKt.getViewModelScope(avatarDetailActivityViewModel), 3);
                return;
            }
            str2 = "toaster";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C27626Cys c27626Cys = (C27626Cys) C273418w.A0D(this.A0D);
        C0P c0p = C0P.A00;
        C0K4 c0k4 = this.A0I;
        c27626Cys.A02(c0p, ((AvatarDetailActivityViewModel) c0k4.getValue()).A0H);
        C27099Coq c27099Coq = (C27099Coq) C273418w.A0D(this.A0C);
        boolean z = ((AvatarDetailActivityViewModel) c0k4.getValue()).A0H;
        if (c27099Coq.A00) {
            C273418w.A0C(c27099Coq.A01).markerEnd(744824309, (short) 4);
        }
        C0M4 c0m4 = c27099Coq.A01.A00;
        C18N.A0W(c0m4).markerStart(744824309);
        C18N.A0W(c0m4).markerAnnotate(744824309, "is_self_avatar", z);
        c27099Coq.A00 = true;
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        BSk bSk = this.A01;
        if (!bSk.A00) {
            return false;
        }
        A01(new BSk(bSk.A02, false), this);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1866320352);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0098, viewGroup, false);
        LithoView lithoViewA0R = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b01c5);
        this.A04 = lithoViewA0R;
        if (lithoViewA0R == null) {
            C24750yX.A0O("contentView");
            throw C0RU.createAndThrow();
        }
        lithoViewA0R.A11(new C24867Bmi());
        C0DX.A08(1552217012, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(787046542);
        super.onDestroy();
        C27626Cys c27626Cys = (C27626Cys) C273418w.A0D(this.A0D);
        this.A0F.getValue();
        c27626Cys.A01(C0N.A00);
        C27099Coq c27099Coq = (C27099Coq) C273418w.A0D(this.A0C);
        C273418w.A0C(c27099Coq.A01).markerEnd(744824309, (short) 2);
        c27099Coq.A00 = false;
        C0DX.A08(-2023636327, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1522265942);
        super.onDestroyView();
        this.A07 = null;
        C0DX.A08(-212309160, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A06 = (C133746Pz) AbstractC22356AkH.A0l(this, 49494);
        this.A09 = (C26280Cap) AbstractC272018e.A05(82646);
        HU6 hu6 = new HU6(view);
        this.A0A = hu6;
        DW7.A00(hu6, this, 1);
        AbstractC42681u7.A02(null, null, new C22429AlT(this, null, 31), AbstractC22355AkG.A0E(this), 3);
        C0K4 c0k4 = this.A0I;
        AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c0k4.getValue();
        C22429AlT.A0D(avatarDetailActivityViewModel, ViewModelKt.getViewModelScope(avatarDetailActivityViewModel), avatarDetailActivityViewModel.A0H ? 25 : 26);
        ThreadKey threadKey = (ThreadKey) this.A0G.getValue();
        if (((AvatarDetailActivityViewModel) c0k4.getValue()).A0H || threadKey == null) {
            return;
        }
        AbstractC272018e.A05(101331);
        C0K4 c0k42 = this.A0F;
        DGL.A00(getViewLifecycleOwner(), new C23112AxO(requireContext(), AbstractC165607oQ.A0C(c0k42), threadKey, C0RG.A01), C29960E3b.A00(this, 42), 3);
        this.A09 = (C26280Cap) AbstractC272018e.A05(82646);
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b053d);
        C41681s6 c41681s6 = lithoViewA0J.A0A;
        C137236bs c137236bs = new C137236bs(C41681s6.A00(c41681s6));
        C866641o c866641o = (C866641o) AbstractC272018e.A05(32913);
        C43961wV c43961wVA0e = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b01c6);
        C1071651o c1071651o = new C1071651o(C0RG.A00);
        C27458CvS c27458CvS = (C27458CvS) AbstractC272018e.A05(82696);
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k42);
        FrameLayout frameLayout = (FrameLayout) AbstractC93744aC.A09(c43961wVA0e);
        EnumC143056mU enumC143056mU = EnumC143056mU.A06;
        requireContext();
        C81463qK c81463qK = (C81463qK) AbstractC272018e.A05(83179);
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A0O = true;
        c147906v1.A0L = true;
        c147906v1.A00 = threadKey;
        MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A05 = threadKey;
        builder.A0U = false;
        builder.A0D = C6HY.A02;
        builder.A04(AbstractC147896v0.A07(c81463qK));
        builder.A0A = C6HZ.A02;
        c0k42.getValue();
        C6HV c6hv = C6HV.A04;
        builder.A03(AbstractC147896v0.A08(c81463qK, c6hv));
        builder.A0W = false;
        builder.A02 = mediaPickerEnvironment;
        builder.A0E = c6hv;
        c27458CvS.A00(frameLayout, this, fbUserSessionA0C, c41681s6, lithoViewA0J, c1071651o, c866641o, threadKey, builder.A00(), new DOX(this, 1), new DOY(), enumC143056mU, Capabilities.A01.A02(3), c137236bs, "");
        this.A07 = c137236bs;
        C26753Cj0 c26753Cj0 = new C26753Cj0(this);
        synchronized (lithoViewA0J) {
            ((BaseMountingView) lithoViewA0J).A05 = c26753Cj0;
        }
        this.A03 = lithoViewA0J;
        AbstractC272018e.A05(164227);
        C30318EHz c30318EHz = new C30318EHz(view.getContext(), AbstractC165607oQ.A0C(c0k42), null, AbstractC22364AkP.A0a(view, R.id._name_removed__res_0x7f0b01d0));
        c30318EHz.A00 = new C28154DOe(this);
        AbstractC42681u7.A02(null, null, new C22429AlT(c30318EHz, null, 32), AbstractC22355AkG.A0E(this), 3);
        this.A05 = c30318EHz;
    }
}
