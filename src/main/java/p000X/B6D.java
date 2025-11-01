package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6D extends C62082rd implements C4H5, InterfaceC90084Ig, C47E {
    public static final String __redex_internal_original_name = "PinnedMessagesListViewFragment";
    public InterfaceC30151EAl actionBarTitleDelegate;
    public LithoView lithoView;
    public InterfaceC30139E9z pinnedMessageRepository;
    public InterfaceC30126E9m threadActionHandler;
    public final SurfaceKey surfaceKey = new SurfaceKey(SurfaceKey.A01.incrementAndGet());
    public final C34921ew threadViewSurface = new C34921ew(this, "PinnedMessagesListViewFragment");

    public static final void A01(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, B6D b6d, MigColorScheme migColorScheme, C168337u4 c168337u4, Integer num, List list) {
        C0X0 c0x0BjJ = b6d.BjJ();
        if (c0x0BjJ != null) {
            LithoView lithoView = b6d.lithoView;
            if (lithoView == null) {
                AbstractC22352AkD.A12();
                throw C0RU.createAndThrow();
            }
            C6BA c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            EnumC26007CNh enumC26007CNh = EnumC26007CNh.THREAD_DETAILS_PINNED_MESSAGES_LIST;
            Integer numValueOf = Integer.valueOf(AbstractC204029mN.A00(c41681s6).CsH(C0RG.A0u));
            C22549AnT c22549AnT = new C22549AnT(42, fbUserSession, threadKey, b6d);
            C24750yX.A0G(c41681s6, 1);
            AbstractC22363AkO.A1V(threadKey, fbUserSession, migColorScheme, list, num);
            C24750yX.A0G(c168337u4, 7);
            C24836BmD c24836BmD = new C24836BmD();
            c24836BmD.A03 = c41681s6;
            c24836BmD.A04 = threadKey;
            c24836BmD.A02 = fbUserSession;
            c24836BmD.A06 = migColorScheme;
            c24836BmD.A0A = list;
            c24836BmD.A09 = num;
            c24836BmD.A07 = c168337u4;
            c24836BmD.A00 = c0x0BjJ;
            c24836BmD.A05 = c6ba;
            c24836BmD.A01 = enumC26007CNh;
            c24836BmD.A08 = numValueOf;
            c24836BmD.A0C = false;
            c24836BmD.A0B = c22549AnT;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24836BmD);
        }
    }

    @Override // p000X.C4H5
    public void ARf(ComposerEvent composerEvent) {
    }

    @Override // p000X.C47E
    public int BEh() {
        return 0;
    }

    @Override // p000X.C47E
    public boolean BYe() {
        return false;
    }

    @Override // p000X.InterfaceC90084Ig
    public C0X0 BjJ() {
        if (getContext() == null || !isAdded()) {
            return null;
        }
        return getChildFragmentManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1207443863);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setId(R.id._name_removed__res_0x7f0b18b9);
        this.lithoView = lithoViewA0Q;
        lithoViewA0Q.setOnTouchListener(DFV.A00);
        LithoView lithoView = this.lithoView;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C0DX.A08(1947619798, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-784952970);
        super.onDestroyView();
        LithoView lithoView = this.lithoView;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        lithoView.A12(null);
        C0DX.A08(1942992900, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1299611586);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.actionBarTitleDelegate;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132030549);
        }
        C0DX.A08(-1424794199, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Parcelable parcelable;
        Object c28455Db3;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C146086rt c146086rt = (C146086rt) AbstractC272018e.A05(66062);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (parcelable = bundle2.getParcelable("thread_key")) == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelable;
        MailboxThreadSourceKey mailboxThreadSourceKey = new MailboxThreadSourceKey(threadKey, this.surfaceKey);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        Context contextRequireContext = requireContext();
        C6BA c6ba = C6BA.A00;
        C24750yX.A0D(c6ba);
        CxA cxA = new CxA(contextRequireContext, fbUserSessionA0L, c6ba, mailboxThreadSourceKey);
        if (threadKey.A15()) {
            Context contextRequireContext2 = requireContext();
            long j = threadKey.A01;
            long j2 = threadKey.A03;
            Db1 db1 = new Db1();
            db1.A02 = contextRequireContext2;
            db1.A01 = j;
            db1.A00 = j2;
            db1.A03 = cxA;
            C17700kr c17700kr = C17700kr.A00;
            db1.A04 = c17700kr;
            db1.A05 = c17700kr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28455Db3 = db1;
        } else {
            c28455Db3 = threadKey.A1S() ? new C28455Db3(requireContext(), cxA, threadKey.A0w(), threadKey.A03) : new C28454Db2();
        }
        this.pinnedMessageRepository = (InterfaceC30139E9z) c28455Db3;
        C41681s6 c41681s6A00 = AbstractC144326od.A00(requireContext());
        C143536nK c143536nK = new C143536nK();
        C144736pJ c144736pJ = new C144736pJ(c143536nK.A05, 0);
        Context contextRequireContext3 = requireContext();
        C28477DbS c28477DbS = new C28477DbS();
        C34921ew c34921ew = this.threadViewSurface;
        C28441Dam c28441Dam = C28441Dam.A00;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C168337u4 c168337u4A00 = c146086rt.A00(contextRequireContext3, fbUserSessionA0L, this, c34921ew, threadKey, null, null, c6ba, this, this, c28441Dam, C35811gf.A02(), new C28452Dax(), c143536nK, c28477DbS, mailboxThreadSourceKey, this, c144736pJ, null, true);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        A01(fbUserSessionA0L, c41681s6A00, threadKey, this, migColorSchemeA0V, c168337u4A00, C0RG.A01, C17700kr.A00);
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22378Ake(new Db0(fbUserSessionA0L, c41681s6A00, threadKey, this, migColorSchemeA0V, c168337u4A00), fbUserSessionA0L, this, (InterfaceC09350Kg) null, 39), AbstractC22356AkH.A13(getViewLifecycleOwner()), 2);
    }
}
