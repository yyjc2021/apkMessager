package com.facebook.messaging.pinnedmessages.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import java.util.List;
import p000X.AbstractC144326od;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BTS;
import p000X.C0X0;
import p000X.C143536nK;
import p000X.C144736pJ;
import p000X.C146086rt;
import p000X.C168337u4;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C22378Ake;
import p000X.C22597AoG;
import p000X.C24750yX;
import p000X.C24836BmD;
import p000X.C28442Dan;
import p000X.C28452Dax;
import p000X.C28455Db3;
import p000X.C28477DbS;
import p000X.C34921ew;
import p000X.C35811gf;
import p000X.C41681s6;
import p000X.C47E;
import p000X.C4H5;
import p000X.C62082rd;
import p000X.C6BA;
import p000X.CxA;
import p000X.Daz;
import p000X.Db1;
import p000X.EnumC26007CNh;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30139E9z;
import p000X.InterfaceC90084Ig;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MsysPinnedMessagesListBottomSheet extends MigBottomSheetDialogFragment implements C4H5, InterfaceC90084Ig, C47E {
    public MigColorScheme migColorScheme;
    public InterfaceC30139E9z pinnedMessageRepository;
    public final C34921ew fragmentSurface = new C34921ew(this, "PinnedMessagesListBottomSheet");
    public final SurfaceKey surfaceKey = new SurfaceKey(SurfaceKey.A01.incrementAndGet());

    public static final void A06(FbUserSession fbUserSession, BTS bts, ThreadKey threadKey, MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet, C168337u4 c168337u4) {
        Context context;
        C0X0 c0x0BjJ = msysPinnedMessagesListBottomSheet.BjJ();
        if (c0x0BjJ == null || (context = msysPinnedMessagesListBottomSheet.getContext()) == null) {
            return;
        }
        try {
            C41681s6 c41681s6A00 = AbstractC144326od.A00(context);
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
            LithoView lithoViewA1d = msysPinnedMessagesListBottomSheet.A1d();
            List list = (List) bts.A00;
            Integer num = (Integer) bts.A01;
            C6BA c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            EnumC26007CNh enumC26007CNh = EnumC26007CNh.BOTTOM_SHEET_PINNED_MESSAGES_LIST;
            C22597AoG c22597AoGA00 = C22597AoG.A00(msysPinnedMessagesListBottomSheet, 39);
            C24750yX.A0G(c41681s6A00, 1);
            AbstractC22363AkO.A1V(threadKey, fbUserSession, migColorSchemeA0Y, list, num);
            C24750yX.A0G(c168337u4, 7);
            C24836BmD c24836BmD = new C24836BmD();
            c24836BmD.A03 = c41681s6A00;
            c24836BmD.A04 = threadKey;
            c24836BmD.A02 = fbUserSession;
            c24836BmD.A06 = migColorSchemeA0Y;
            c24836BmD.A0A = list;
            c24836BmD.A09 = num;
            c24836BmD.A07 = c168337u4;
            c24836BmD.A00 = c0x0BjJ;
            c24836BmD.A05 = c6ba;
            c24836BmD.A01 = enumC26007CNh;
            c24836BmD.A08 = null;
            c24836BmD.A0C = true;
            c24836BmD.A0B = c22597AoGA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoViewA1d.A11(c24836BmD);
        } catch (NullPointerException e) {
            C18960nH.A0H("PinnedMessagesListBottomSheet", "NPE in MsysPinnedMessagesListBottomSheet", e);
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
        if (isAdded()) {
            return getChildFragmentManager();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C6BA c6ba;
        C28455Db3 c28455Db3;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Object objA0x = AbstractC22359AkK.A0x(AbstractC22359AkK.A0B(this));
        if (objA0x == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) objA0x;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        MailboxThreadSourceKey mailboxThreadSourceKey = new MailboxThreadSourceKey(threadKey, this.surfaceKey);
        if (threadKey.A15()) {
            Context contextRequireContext = requireContext();
            long j = threadKey.A01;
            long j2 = threadKey.A03;
            Context contextRequireContext2 = requireContext();
            c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            CxA cxA = new CxA(contextRequireContext2, fbUserSessionA0L, c6ba, mailboxThreadSourceKey);
            Db1 db1 = new Db1();
            db1.A02 = contextRequireContext;
            db1.A01 = j;
            db1.A00 = j2;
            db1.A03 = cxA;
            C17700kr c17700kr = C17700kr.A00;
            db1.A04 = c17700kr;
            db1.A05 = c17700kr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28455Db3 = db1;
        } else {
            Context contextRequireContext3 = requireContext();
            long jA0w = threadKey.A0w();
            long j3 = threadKey.A03;
            Context contextRequireContext4 = requireContext();
            c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            c28455Db3 = new C28455Db3(contextRequireContext3, new CxA(contextRequireContext4, fbUserSessionA0L, c6ba, mailboxThreadSourceKey), jA0w, j3);
        }
        this.pinnedMessageRepository = c28455Db3;
        Fragment fragmentRequireParentFragment = requireParentFragment();
        C24750yX.A0K(fragmentRequireParentFragment, "null cannot be cast to non-null type com.facebook.base.fragment.FbFragment");
        C143536nK c143536nK = new C143536nK();
        C146086rt c146086rt = (C146086rt) AbstractC272018e.A05(66062);
        Context contextRequireContext5 = requireContext();
        C28477DbS c28477DbS = new C28477DbS();
        C144736pJ c144736pJ = new C144736pJ(c143536nK.A05, 0);
        C34921ew c34921ew = this.fragmentSurface;
        C28442Dan c28442Dan = C28442Dan.A00;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        Daz daz = new Daz(fbUserSessionA0L, threadKey, this, c146086rt.A00(contextRequireContext5, fbUserSessionA0L, (C62082rd) fragmentRequireParentFragment, c34921ew, threadKey, null, null, c6ba, this, this, c28442Dan, C35811gf.A02(), new C28452Dax(), c143536nK, c28477DbS, mailboxThreadSourceKey, this, c144736pJ, null, true));
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22378Ake(daz, fbUserSessionA0L, this, (InterfaceC09350Kg) null, 47), AbstractC22356AkH.A13(getViewLifecycleOwner()), 2);
    }
}
