package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.facebook.widget.listview.BetterListView;
import com.facebook.widget.listview.EmptyListViewItem;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVp */
/* loaded from: classes7.dex */
public final class C30601EVp extends C62082rd {
    public static final String __redex_internal_original_name = "NeueContactPickerFragment";
    public int A00;
    public View.OnClickListener A01;
    public InputMethodManager A02;
    public FbUserSession A03;
    public C4G2 A04;
    public C35872H5k A05;
    public EY9 A06;
    public C32401FFp A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C34078G3q A0D;
    public FhC A0E;
    public ContactPickerParams A0F;
    public InterfaceC44298KuJ A0G;
    public InterfaceC44448Kwq A0H;
    public C32704FZe A0I;
    public InterfaceC36418HRy A0J;
    public InterfaceC182428iC A0K;
    public ImmutableList A0L;
    public Runnable A0M;
    public C51S A0Q;
    public FVH A0R;
    public C34208GCm A0S;
    public ImmutableList A0T;
    public String A0U = "";
    public final C0M4 A0X = C271918d.A00(99275);
    public final C0M4 A0V = C271918d.A00(164261);
    public final C0M4 A0W = ECF.A0V(this, 66203);
    public Context A0P = null;
    public Set A0N = AnonymousClass001.A0x();
    public Set A0O = AnonymousClass001.A0x();
    public final Predicate A0Z = new EEX(this, 11);
    public final Predicate A0Y = new EEX(this, 12);

    public static ThreadKey A01(C30601EVp c30601EVp, User user) {
        try {
            return (ThreadKey) c30601EVp.A0Q.A06(user.A0n).get(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            throw new RuntimeException("Error during resolve thread key in NeueContactPickerFragment: ", e);
        }
    }

    public static C30601EVp A02(ContactPickerParams contactPickerParams) {
        AnonymousClass066.A00(contactPickerParams);
        C30601EVp c30601EVp = new C30601EVp();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("params", contactPickerParams);
        c30601EVp.setArguments(bundleA0G);
        return c30601EVp;
    }

    public static C32797Fc5 A03(C30601EVp c30601EVp) {
        ContactPickerParams contactPickerParams = c30601EVp.A0F;
        boolean z = contactPickerParams.A0F;
        SingleTapActionConfig singleTapActionConfig = contactPickerParams.A02;
        ImmutableList immutableList = c30601EVp.A0L;
        View.OnClickListener onClickListener = c30601EVp.A01;
        ImmutableList immutableList2 = contactPickerParams.A07;
        ImmutableList immutableList3 = immutableList2 != null ? immutableList2 : null;
        ImmutableList immutableList4 = contactPickerParams.A06;
        ImmutableList immutableList5 = immutableList4 != null ? immutableList4 : null;
        Bundle bundle = contactPickerParams.A01;
        Bundle bundle2 = bundle != null ? bundle : null;
        C32797Fc5 c32797Fc5 = new C32797Fc5();
        c32797Fc5.A06 = z;
        c32797Fc5.A05 = immutableList3;
        c32797Fc5.A04 = immutableList;
        c32797Fc5.A03 = immutableList5;
        c32797Fc5.A00 = bundle2;
        c32797Fc5.A02 = singleTapActionConfig;
        c32797Fc5.A01 = onClickListener;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32797Fc5;
    }

    private void A04() {
        C34795GfS c34795GfS = new C34795GfS(this);
        EY9 ey9 = this.A06;
        if (ey9 != null) {
            ey9.A02().D4E(c34795GfS);
            InterfaceC36424HSe interfaceC36424HSeA02 = this.A06.A02();
            ImmutableList immutableList = this.A0F.A05;
            ImmutableList.Builder builder = ImmutableList.builder();
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    ThreadKey threadKeyA0m = ECF.A0m(it);
                    if (ThreadKey.A0q(threadKeyA0m)) {
                        builder.add((Object) new UserFbidIdentifier(UserKey.A00(AbstractC165617oR.A0j(threadKeyA0m)).f3830id));
                    }
                }
            }
            interfaceC36424HSeA02.Cw2(builder.build());
        }
    }

    private void A05(EON eon, ThreadKey threadKey, boolean z) {
        for (int i = 0; i < eon.getCount(); i++) {
            if (eon.getItem(i) instanceof AbstractC34804Gfb) {
                AbstractC34804Gfb abstractC34804Gfb = (AbstractC34804Gfb) eon.getItem(i);
                if (threadKey != null && abstractC34804Gfb != null && threadKey.equals(this.A0E.A00(abstractC34804Gfb))) {
                    abstractC34804Gfb.A01(z);
                    if (!this.A0F.A0A) {
                        break;
                    }
                }
            }
        }
        AbstractC17590kg.A00(eon, -895844526);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(EON eon, C30601EVp c30601EVp) {
        AbstractC34804Gfb abstractC34804Gfb;
        if (eon == null || eon.isEmpty()) {
            return;
        }
        for (int i = 0; i < eon.getCount(); i++) {
            if ((eon.getItem(i) instanceof AbstractC34804Gfb) && (abstractC34804Gfb = (AbstractC34804Gfb) eon.getItem(i)) != null) {
                ThreadKey threadKeyA00 = c30601EVp.A0E.A00(abstractC34804Gfb);
                if (threadKeyA00 != null) {
                    boolean z = c30601EVp.A0N.contains(threadKeyA00);
                    abstractC34804Gfb.A01(z);
                    if (c30601EVp.A0F.A0F) {
                        boolean z2 = !z;
                        if (abstractC34804Gfb instanceof EYC) {
                            ((EYC) abstractC34804Gfb).A00 = z2;
                        }
                    }
                }
            }
        }
        AbstractC17590kg.A00(eon, -1610465802);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(C30601EVp c30601EVp) {
        Predicate predicate;
        if (c30601EVp.A0T != null) {
            EON eon = (EON) c30601EVp.A0C.get();
            ImmutableList immutableList = c30601EVp.A0T;
            if (c30601EVp.A0F.A03 == FL0.MONTAGE_AUDIENCE) {
                AnonymousClass066.A00(c30601EVp.A03);
                predicate = C18N.A1X(C1CO.A03(), 2378183852050421708L) ? c30601EVp.A0Y : c30601EVp.A0Z;
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(predicate, immutableList));
            EY8 ey8 = (EY8) eon;
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(ey8.A04);
            ImmutableList immutableListA02 = C1C4.A02(builder, immutableListCopyOf);
            ey8.A03 = immutableListA02;
            ey8.A05 = immutableListA02;
            EY8.A01(ey8);
            AbstractC17590kg.A00(ey8, 428139249);
        }
    }

    public static void A08(C30601EVp c30601EVp, C33847Fwp c33847Fwp, boolean z) {
        Integer num;
        String str;
        c30601EVp.A07.A01();
        FVH fvh = c30601EVp.A0R;
        ContactPickerParams contactPickerParams = c30601EVp.A0F;
        ImmutableList immutableListA14 = c33847Fwp.A00;
        if (contactPickerParams.A0H && C0DB.A00(contactPickerParams.A06)) {
            Preconditions.checkNotNull(immutableListA14);
            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableListA14);
            C36120HFk c36120HFk = null;
            int i = -1;
            for (int i2 = 0; i2 < immutableListA14.size(); i2++) {
                E e = immutableListA14.get(i2);
                if (i == -1) {
                    if (!(e instanceof C34806Gfd)) {
                        i = i2;
                    }
                } else if (i2 == ECF.A06(immutableListA14) || (e instanceof C34806Gfd)) {
                    if (c36120HFk == null) {
                        HTL htl = fvh.A00;
                        Context contextA0A = ECF.A0A(fvh.A01);
                        AbstractC272018e.A0F(htl);
                        try {
                            FhC fhC = (FhC) AbstractC272018e.A07(contextA0A, 98803);
                            c36120HFk = new C36120HFk();
                            c36120HFk.A01 = contactPickerParams;
                            c36120HFk.A00 = fhC;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } finally {
                            AbstractC272018e.A0D();
                        }
                    }
                    Collections.sort(arrayListA0v.subList(i, i2), c36120HFk);
                    i = -1;
                }
            }
            immutableListA14 = ImmutableList.copyOf((Collection) arrayListA0v);
        }
        C4GG it = immutableListA14.iterator();
        while (it.hasNext()) {
            InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) it.next();
            if (interfaceC36419HRz instanceof AbstractC34804Gfb) {
                ListenableFuture listenableFutureA02 = c30601EVp.A0E.A02(interfaceC36419HRz);
                AnonymousClass066.A00(listenableFutureA02);
                C2AH c2ahA02 = C2AA.A02(new C30351EJj(c30601EVp, interfaceC36419HRz, 5), listenableFutureA02, (Executor) C272118f.A01(16421));
                G2S g2s = new G2S(interfaceC36419HRz, (AbstractC34804Gfb) interfaceC36419HRz, c30601EVp);
                c2ahA02.addListener(new HE6(g2s, c30601EVp, c2ahA02), (Executor) C272118f.A01(16421));
            }
        }
        if (immutableListA14.isEmpty()) {
            C32401FFp c32401FFp = c30601EVp.A07;
            if (z) {
                num = C0RG.A00;
                str = null;
            } else {
                num = C0RG.A01;
                str = c30601EVp.A0F.A09;
            }
            c32401FFp.A02(num, str);
            return;
        }
        c30601EVp.A07.A01();
        if (z) {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(immutableListA14);
            immutableListA14 = ECF.A14(builder, AbstractC33506Fql.A00);
        }
        EY8 ey8 = (EY8) ((EON) c30601EVp.A0C.get());
        ImmutableList.Builder builder2 = ImmutableList.builder();
        builder2.addAll(ey8.A04);
        ImmutableList immutableListA02 = C1C4.A02(builder2, immutableListA14);
        ey8.A03 = immutableListA02;
        ey8.A05 = immutableListA02;
        EY8.A01(ey8);
        AbstractC17590kg.A00(ey8, 428139249);
        c30601EVp.A0T = immutableListA14;
        A07(c30601EVp);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:98:0x014d. Please report as an issue. */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0141  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        boolean z;
        C0M4 c0m4;
        EY9 ey8;
        ArrayList<String> stringArrayList;
        ArrayList parcelableArrayList;
        ArrayList parcelableArrayList2;
        this.A03 = ECJ.A09(this);
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(requireContext(), R.attr._name_removed__res_0x7f040311, C01942._name_removed__res_0x7f1f035c);
        this.A0P = contextThemeWrapperA06;
        this.A0D = (C34078G3q) AbstractC272018e.A07(contextThemeWrapperA06, 99398);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(479);
        Context context = this.A0P;
        FbUserSession fbUserSession = this.A03;
        AbstractC272018e.A0F(c4mp);
        try {
            C32704FZe c32704FZe = new C32704FZe();
            c32704FZe.A00 = AbstractC22352AkD.A0J(context, 99444);
            c32704FZe.A01 = AbstractC22352AkD.A0J(context, 99445);
            c32704FZe.A03 = (Go0) AbstractC272018e.A07(context, 99446);
            AbstractC272018e.A0F((HTL) AbstractC93744aC.A0a(480));
            try {
                C34686Gde c34686Gde = new C34686Gde();
                c34686Gde.A05 = C271818c.A00(99344);
                c34686Gde.A09 = ECK.A0N();
                c34686Gde.A06 = C271818c.A00(16397);
                c34686Gde.A07 = AbstractC93744aC.A0G();
                c34686Gde.A00 = context;
                c34686Gde.A01 = fbUserSession;
                c34686Gde.A08 = AbstractC22352AkD.A0J(context, 99399);
                c34686Gde.A04 = AbstractC22352AkD.A0J(context, 82799);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c32704FZe.A02 = c34686Gde;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A0I = c32704FZe;
                this.A0R = (FVH) AbstractC272018e.A07(this.A0P, 98694);
                this.A02 = (InputMethodManager) C28231Dh.A01(this.A0P, 131209);
                this.A0Q = (C51S) C28231Dh.A01(this.A0P, 65901);
                this.A0E = (FhC) AbstractC272018e.A07(this.A0P, 98803);
                this.A05 = (C35872H5k) AbstractC272018e.A07(this.A0P, 99749);
                this.A0S = (C34208GCm) AbstractC272018e.A05(101166);
                Context context2 = this.A0P;
                this.A0C = AbstractC22352AkD.A0J(context2, 99266);
                this.A08 = AbstractC22352AkD.A0J(context2, 99265);
                this.A0A = AbstractC22352AkD.A0J(context2, 99268);
                this.A0B = AbstractC22352AkD.A0J(context2, 99269);
                this.A09 = AbstractC22352AkD.A0J(context2, 99267);
                Parcelable parcelable = requireArguments().getParcelable("params");
                AnonymousClass066.A00(parcelable);
                ContactPickerParams contactPickerParams = (ContactPickerParams) parcelable;
                this.A0F = contactPickerParams;
                ImmutableList immutableList = contactPickerParams.A06;
                if (immutableList == null || immutableList.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                    if (!this.A0F.A0F) {
                    }
                }
                AnonymousClass066.A04(z);
                ContactPickerParams contactPickerParams2 = this.A0F;
                switch (contactPickerParams2.A03) {
                    case MONTAGE_AUDIENCE:
                        c0m4 = this.A0A;
                        ey8 = (EY9) c0m4.get();
                        this.A06 = ey8;
                        break;
                    case TOP_FRIENDS_FOR_BLOCK_LIST:
                    case NOTES:
                    case NOTES_TOP_FRIENDS:
                        c0m4 = contactPickerParams2.A0D ? this.A0B : this.A08;
                        ey8 = (EY9) c0m4.get();
                        this.A06 = ey8;
                        break;
                    case GROUP_CREATE:
                        c0m4 = this.A09;
                        ey8 = (EY9) c0m4.get();
                        this.A06 = ey8;
                        break;
                    case CHAT_CREATE:
                        AnonymousClass066.A00(Long.valueOf(contactPickerParams2.A00));
                        this.A0V.get();
                        Context contextRequireContext = requireContext();
                        FbUserSession fbUserSession2 = this.A03;
                        AnonymousClass066.A00(fbUserSession2);
                        final long j = this.A0F.A00;
                        final C271918d c271918dA0J = AbstractC22352AkD.A0J(contextRequireContext, 99283);
                        final C271918d c271918dA0J2 = AbstractC22352AkD.A0J(contextRequireContext, 99432);
                        ey8 = new EY8((C34808Gff) C272118f.A01(99400), new C34807Gfe(fbUserSession2, contextRequireContext), new InterfaceC12750aj() { // from class: X.HGY
                            @Override // p000X.InterfaceC12750aj
                            public final Object get() {
                                C0M4 c0m42 = c271918dA0J;
                                return ((C32921Fes) c0m42.get()).A00((InterfaceC36289HMp) c271918dA0J2.get(), j);
                            }
                        });
                        this.A06 = ey8;
                        break;
                }
                A04();
                int i = this.A00;
                if (i != 0) {
                    this.A00 = i;
                    if (this.A0C.get() instanceof EY8) {
                        EY8 ey82 = (EY8) this.A0C.get();
                        if (ey82.A00 != i) {
                            ey82.A00 = i;
                            ey82.A08.A00 = i;
                            AbstractC17590kg.A00(ey82, -1617279938);
                        }
                    }
                    EY9 ey9 = this.A06;
                    if (ey9 instanceof EY8) {
                        EY8 ey83 = (EY8) ey9;
                        if (ey83.A00 != i) {
                            ey83.A00 = i;
                            ey83.A08.A00 = i;
                            AbstractC17590kg.A00(ey83, -1617279938);
                        }
                    }
                }
                this.A0N = AnonymousClass001.A0x();
                if (bundle != null) {
                    if (bundle.containsKey("picked_threads_key") && (parcelableArrayList2 = bundle.getParcelableArrayList("picked_threads_key")) != null) {
                        A1Z(parcelableArrayList2);
                    }
                    if (bundle.containsKey("picked_users_key") && (parcelableArrayList = bundle.getParcelableArrayList("picked_users_key")) != null) {
                        this.A0O = C18N.A0y(parcelableArrayList);
                    }
                    if (!bundle.containsKey("specific_users_id") || (stringArrayList = bundle.getStringArrayList("specific_users_id")) == null) {
                        return;
                    }
                    this.A0L = ImmutableList.copyOf((Collection) stringArrayList);
                    return;
                }
                ImmutableList immutableList2 = this.A0F.A06;
                if (immutableList2 != null && !immutableList2.isEmpty()) {
                    A1Z(this.A0F.A06);
                }
                ImmutableList immutableList3 = this.A0F.A07;
                if (immutableList3 == null || immutableList3.isEmpty()) {
                    return;
                }
                ContactPickerParams contactPickerParams3 = this.A0F;
                if (contactPickerParams3.A0K) {
                    return;
                }
                ImmutableList immutableList4 = contactPickerParams3.A07;
                AnonymousClass066.A00(immutableList4);
                this.A0N.addAll(immutableList4);
                A07(this);
                A06((EON) this.A0C.get(), this);
                EY9 ey92 = this.A06;
                if (ey92 != null) {
                    A06(ey92, this);
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC272018e.A0D();
            throw th2;
        }
    }

    public void A1X(ThreadKey threadKey, boolean z) {
        Set set = this.A0N;
        if (z) {
            set.add(threadKey);
        } else {
            set.remove(threadKey);
        }
        A07(this);
        A05((EON) this.A0C.get(), threadKey, z);
        EY9 ey9 = this.A06;
        if (ey9 != null) {
            A05(ey9, threadKey, z);
        }
    }

    public void A1Y(String str) {
        this.A0U = str;
        EY9 ey9 = this.A06;
        if (ey9 == null || this.A07 == null) {
            return;
        }
        InterfaceC36424HSe interfaceC36424HSeA02 = ey9.A02();
        String strTrim = str.trim();
        if (AbstractC29281Ij.A0A(strTrim)) {
            interfaceC36424HSeA02.ATy("");
            C32401FFp.A00(this.A07, this);
            return;
        }
        C32401FFp c32401FFp = this.A07;
        EY9 ey92 = this.A06;
        c32401FFp.A00 = ey92;
        c32401FFp.A03.setAdapter((ListAdapter) ey92);
        interfaceC36424HSeA02.ATy(strTrim);
    }

    public void A1Z(List list) {
        AnonymousClass066.A00(list);
        this.A0N.clear();
        AnonymousClass066.A00(list);
        this.A0N.addAll(list);
        A07(this);
        A06((EON) this.A0C.get(), this);
        EY9 ey9 = this.A06;
        if (ey9 != null) {
            A06(ey9, this);
        }
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        Context context = this.A0P;
        return context == null ? super.getContext() : context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        InterfaceC36418HRy interfaceC36418HRy;
        C0M4 c0m4;
        int iA02 = C0DX.A02(-1753282455);
        super.onActivityCreated(bundle);
        AnonymousClass066.A00(this.A0F);
        C32704FZe c32704FZe = this.A0I;
        switch (this.A0F.A03) {
            case MONTAGE_AUDIENCE:
            case NOTES:
                interfaceC36418HRy = c32704FZe.A02;
                this.A0J = interfaceC36418HRy;
                AnonymousClass066.A00(interfaceC36418HRy);
                this.A0J.Cwp(new C34692Gdk(this, 9));
                this.A0J.DCN(A03(this));
                C0DX.A08(-2116487161, iA02);
                return;
            case TOP_FRIENDS_FOR_BLOCK_LIST:
            case NOTES_TOP_FRIENDS:
                interfaceC36418HRy = c32704FZe.A03;
                this.A0J = interfaceC36418HRy;
                AnonymousClass066.A00(interfaceC36418HRy);
                this.A0J.Cwp(new C34692Gdk(this, 9));
                this.A0J.DCN(A03(this));
                C0DX.A08(-2116487161, iA02);
                return;
            case GROUP_CREATE:
                c0m4 = c32704FZe.A01;
                interfaceC36418HRy = (InterfaceC36418HRy) c0m4.get();
                this.A0J = interfaceC36418HRy;
                AnonymousClass066.A00(interfaceC36418HRy);
                this.A0J.Cwp(new C34692Gdk(this, 9));
                this.A0J.DCN(A03(this));
                C0DX.A08(-2116487161, iA02);
                return;
            case CHAT_CREATE:
                c0m4 = c32704FZe.A00;
                interfaceC36418HRy = (InterfaceC36418HRy) c0m4.get();
                this.A0J = interfaceC36418HRy;
                AnonymousClass066.A00(interfaceC36418HRy);
                this.A0J.Cwp(new C34692Gdk(this, 9));
                this.A0J.DCN(A03(this));
                C0DX.A08(-2116487161, iA02);
                return;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C32401FFp c32401FFp;
        C34304GHi c34304GHi;
        List list;
        int iA02 = C0DX.A02(1350516360);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C01932._name_removed__res_0x7f1e06f6, viewGroup, false);
        Context context = this.A0P;
        AnonymousClass066.A00(context);
        C32401FFp c32401FFp2 = new C32401FFp(context);
        c32401FFp2.setContentView(C01932._name_removed__res_0x7f1e059e);
        c32401FFp2.A03 = (BetterListView) AbstractC07540Bh.A02(c32401FFp2, R.id._name_removed__res_0x7f0b0909);
        c32401FFp2.A04 = (EmptyListViewItem) AbstractC07540Bh.A02(c32401FFp2, R.id._name_removed__res_0x7f0b090a);
        c32401FFp2.A03.setDividerHeight(0);
        BetterListView betterListView = c32401FFp2.A03;
        AbsListView.OnScrollListener onScrollListener = betterListView.A03;
        if (onScrollListener == null) {
            C24750yX.A0O("interactionListener");
            throw C0RU.createAndThrow();
        }
        betterListView.A04(onScrollListener);
        BetterListView betterListView2 = c32401FFp2.A03;
        betterListView2.setOnScrollListener(new C48843Nbu(c32401FFp2, 0));
        betterListView2.setOnItemClickListener(new K1H(c32401FFp2, 1));
        this.A07 = c32401FFp2;
        C32401FFp.A00(c32401FFp2, this);
        if (this.A0F.A0I && (this.A0C.get() instanceof EY8)) {
            EY8 ey8 = (EY8) this.A0C.get();
            ey8.A07 = true;
            EY8.A01(ey8);
        }
        ContactPickerParams contactPickerParams = this.A0F;
        if (!contactPickerParams.A0G) {
            c32401FFp = this.A07;
            c32401FFp.A03.setFastScrollEnabled(false);
        } else {
            if (contactPickerParams.A0E || contactPickerParams.A0F) {
                C32401FFp c32401FFp3 = this.A07;
                c32401FFp3.A03.setFastScrollEnabled(false);
                c32401FFp3.A03.setFastScrollAlwaysVisible(false);
                this.A07.A01 = new NCK(this);
                viewGroup2.addView(this.A07);
                C32401FFp c32401FFp4 = this.A07;
                c32401FFp4.A02 = new C33846Fwo(this);
                C18P.A11(c32401FFp4, ECF.A0v(this.A0W));
                A04();
                C35872H5k c35872H5k = this.A05;
                c34304GHi = new C34304GHi(this);
                list = c35872H5k.A0C;
                if (!list.contains(c34304GHi)) {
                    list.add(c34304GHi);
                }
                C32401FFp c32401FFp5 = this.A07;
                AnonymousClass066.A00(this.A03);
                BetterListView betterListView3 = c32401FFp5.A03;
                C24750yX.A0G(betterListView3, 1);
                C35874H5m c35874H5m = new C35874H5m();
                c35874H5m.A00 = betterListView3;
                c35874H5m.A01 = AnonymousClass001.A0w();
                betterListView3.setTag(R.id._name_removed__res_0x7f0b13b9, AbstractC93734aB.A1C(c35874H5m));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0K = c35874H5m;
                C35873H5l c35873H5l = new C35873H5l(this);
                C34525Gax c34525Gax = new C34525Gax();
                c34525Gax.A01 = c35873H5l;
                c34525Gax.A00 = c35874H5m;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35874H5m.A00.A04(c34525Gax);
                c35874H5m.A01.put(c35873H5l, c34525Gax);
                C0DX.A08(-847543526, iA02);
                return viewGroup2;
            }
            c32401FFp = this.A07;
            c32401FFp.A03.setFastScrollEnabled(true);
        }
        c32401FFp.A03.setFastScrollAlwaysVisible(false);
        viewGroup2.addView(this.A07);
        C32401FFp c32401FFp42 = this.A07;
        c32401FFp42.A02 = new C33846Fwo(this);
        C18P.A11(c32401FFp42, ECF.A0v(this.A0W));
        A04();
        C35872H5k c35872H5k2 = this.A05;
        c34304GHi = new C34304GHi(this);
        list = c35872H5k2.A0C;
        if (!list.contains(c34304GHi)) {
        }
        C32401FFp c32401FFp52 = this.A07;
        AnonymousClass066.A00(this.A03);
        BetterListView betterListView32 = c32401FFp52.A03;
        C24750yX.A0G(betterListView32, 1);
        C35874H5m c35874H5m2 = new C35874H5m();
        c35874H5m2.A00 = betterListView32;
        c35874H5m2.A01 = AnonymousClass001.A0w();
        betterListView32.setTag(R.id._name_removed__res_0x7f0b13b9, AbstractC93734aB.A1C(c35874H5m2));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0K = c35874H5m2;
        C35873H5l c35873H5l2 = new C35873H5l(this);
        C34525Gax c34525Gax2 = new C34525Gax();
        c34525Gax2.A01 = c35873H5l2;
        c34525Gax2.A00 = c35874H5m2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c35874H5m2.A00.A04(c34525Gax2);
        c35874H5m2.A01.put(c35873H5l2, c34525Gax2);
        C0DX.A08(-847543526, iA02);
        return viewGroup2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1961170460);
        super.onDestroy();
        InterfaceC36418HRy interfaceC36418HRy = this.A0J;
        if (interfaceC36418HRy != null) {
            interfaceC36418HRy.AEA();
        }
        Runnable runnable = this.A0M;
        if (runnable != null) {
            this.A07.removeCallbacks(runnable);
        }
        C0DX.A08(-43867592, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-2065507089);
        super.onPause();
        C35872H5k c35872H5k = this.A05;
        InterfaceC182428iC interfaceC182428iC = this.A0K;
        C24750yX.A0G(interfaceC182428iC, 0);
        if (interfaceC182428iC.getCount() != 0) {
            C35874H5m c35874H5m = (C35874H5m) interfaceC182428iC;
            c35872H5k.A00 = c35874H5m.A00.getFirstVisiblePosition();
            c35872H5k.A01 = c35874H5m.A00.getLastVisiblePosition();
            int count = interfaceC182428iC.getCount();
            int i = c35872H5k.A00;
            if (i != -1) {
                while (i <= c35872H5k.A01 && i < count) {
                    FbUserSession fbUserSession = C19p.A07;
                    AbstractC93754aD.A1E(c35872H5k.A0A);
                    Object itemAtPosition = c35874H5m.A00.getItemAtPosition(i);
                    if (itemAtPosition != null && c35872H5k.A02.remove(itemAtPosition) != null) {
                        List list = c35872H5k.A0C;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            list.get(i2);
                        }
                    }
                    i++;
                }
            }
            c35872H5k.A02.clear();
            List list2 = c35872H5k.A0C;
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                list2.get(i3);
            }
        }
        C0DX.A08(1036480209, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1384875684);
        super.onResume();
        C35872H5k c35872H5k = this.A05;
        InterfaceC182428iC interfaceC182428iC = this.A0K;
        C24750yX.A0G(interfaceC182428iC, 1);
        boolean zA0A = c35872H5k.A08.A0A();
        if (!zA0A) {
            Preconditions.checkState(zA0A, "BaseViewportMonitor should only be used on the UI thread");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c35872H5k.A0A);
        C35874H5m c35874H5m = (C35874H5m) interfaceC182428iC;
        BetterListView betterListView = c35874H5m.A00;
        if (betterListView != null && betterListView.getAdapter() != null) {
            c35874H5m.A00.post(new HDV(fbUserSessionA04, c35872H5k, interfaceC182428iC));
        }
        c35872H5k.A0D = true;
        C0DX.A08(-1690197948, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!this.A0N.isEmpty()) {
            bundle.putParcelableArrayList("picked_threads_key", AbstractC29301Ir.A02(this.A0N));
        }
        if (!this.A0O.isEmpty()) {
            bundle.putParcelableArrayList("picked_users_key", AbstractC29301Ir.A02(this.A0O));
        }
        ImmutableList immutableList = this.A0L;
        if (immutableList != null) {
            bundle.putStringArrayList("specific_users_id", AbstractC29301Ir.A02(immutableList));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-763431783);
        super.onStart();
        if (this.A06 != null) {
            C34208GCm c34208GCm = this.A0S;
            FbUserSession fbUserSession = this.A03;
            AnonymousClass066.A00(fbUserSession);
            c34208GCm.A00(this.A06, fbUserSession);
        }
        C34208GCm c34208GCm2 = this.A0S;
        FbUserSession fbUserSession2 = this.A03;
        AnonymousClass066.A00(fbUserSession2);
        c34208GCm2.A00((BaseAdapter) this.A0C.get(), fbUserSession2);
        C0DX.A08(1787746719, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1415163613);
        super.onStop();
        if (this.A06 != null) {
            C34208GCm c34208GCm = this.A0S;
            FbUserSession fbUserSession = this.A03;
            AnonymousClass066.A00(fbUserSession);
            c34208GCm.A01(this.A06, fbUserSession);
        }
        C34208GCm c34208GCm2 = this.A0S;
        FbUserSession fbUserSession2 = this.A03;
        AnonymousClass066.A00(fbUserSession2);
        c34208GCm2.A01((BaseAdapter) this.A0C.get(), fbUserSession2);
        C0DX.A08(1982280828, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        String str = this.A0U;
        if (Platform.stringIsNullOrEmpty(str)) {
            return;
        }
        A1Y(str);
    }
}
