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
import com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.S9u, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56482S9u extends C62082rd implements InterfaceC30064E7b, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "PollCreationLithoFragment";
    public FbUserSession A00;
    public LithoView A01;
    public InterfaceC44599KzJ A02;
    public TG3 A03;
    public C27329Csm A04;
    public C57237SjO A05;
    public final C273418w A07 = C273318u.A02(this, 98827);
    public final C273418w A08 = C273318u.A00(68088);
    public MigColorScheme A06 = LightColorScheme.A00();
    public final C58344TAs A09 = new C58344TAs(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        C24750yX.A0F(fbUserSessionA0L);
        TG3 tg3 = (TG3) AbstractC29061Hl.A06(fbUserSessionA0L, 163931);
        this.A03 = tg3;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        if (bundle == null) {
            bundle = bundle2;
        }
        Parcelable parcelable = bundle.getParcelable("thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        tg3.A04 = (ThreadKey) parcelable;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("thread_participants");
        if (parcelableArrayList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            tg3.A08.put(it.next(), AnonymousClass001.A0K());
        }
        tg3.A06 = bundle.getString("poll_question");
        long j = bundle.getLong(AbstractC22351AkC.A00(685));
        EnumC198449Za[] enumC198449ZaArrValues = EnumC198449Za.values();
        int length = enumC198449ZaArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            EnumC198449Za enumC198449Za = enumC198449ZaArrValues[i];
            if (Long.valueOf(enumC198449Za.mValue) == Long.valueOf(j)) {
                tg3.A01 = enumC198449Za;
                break;
            }
            i++;
        }
        List list = tg3.A07;
        list.clear();
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("poll_draft_options");
        if (parcelableArrayList2 != null) {
            list.addAll(parcelableArrayList2);
        } else {
            AbstractC56225RyY.A1M(tg3.A07);
        }
        tg3.A09 = TG3.A00(tg3);
        Bundle bundle3 = this.mArguments;
        C24750yX.A0F(bundle3);
        Parcelable parcelable2 = bundle3.getParcelable("thread_key");
        if (parcelable2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Context contextRequireContext = requireContext();
        Bundle bundle4 = this.mArguments;
        C24750yX.A0F(bundle4);
        PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride = bundle4.getBoolean(AbstractC22351AkC.A00(158)) ? PollMutationHandlerInterfaceSpec$MutationHandlerOverride.A03 : PollMutationHandlerInterfaceSpec$MutationHandlerOverride.A02;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0F(fbUserSession);
        TA6 ta6 = (TA6) C1Y5.A00("com_facebook_messaging_polling_plugins_interfaces_pollmutation_PollMutationHandlerInterfaceSpec", "All", new Object[]{contextRequireContext, pollMutationHandlerInterfaceSpec$MutationHandlerOverride, parcelable2, fbUserSession});
        C57237SjO c57237SjO = new C57237SjO();
        c57237SjO.A00 = ta6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c57237SjO;
    }

    public void A1X(String str, String str2) {
        if (getContext() != null) {
            if (str == null) {
                str = getString(2132030609);
                str2 = getString(2132030608);
            }
            Fe7 fe7 = (Fe7) C273418w.A0D(this.A07);
            if (this.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            Context context = getContext();
            C24750yX.A0F(context);
            fe7.A00(context, null, str, str2);
        }
    }

    @Override // p000X.InterfaceC30064E7b
    public void Ca3(ThreadViewColorScheme threadViewColorScheme) {
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        C24750yX.A0C(migColorScheme);
        if (C24750yX.areEqual(this.A06, migColorScheme)) {
            return;
        }
        this.A06 = migColorScheme;
        TG3 tg3 = this.A03;
        if (tg3 != null) {
            tg3.A01();
        }
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A02 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(193470815);
        C41681s6 c41681s6 = new C41681s6(requireContext());
        this.A01 = new LithoView(c41681s6);
        TG3 tg3 = this.A03;
        if (tg3 == null) {
            str = "presenter";
        } else {
            tg3.A05 = this;
            C8Ya c8Ya = (C8Ya) C273418w.A0D(this.A08);
            C58344TAs c58344TAs = this.A09;
            C24750yX.A0J(c8Ya, c58344TAs);
            C27329Csm c27329Csm = new C27329Csm();
            c27329Csm.A04 = c8Ya;
            c27329Csm.A03 = c58344TAs;
            c27329Csm.A00 = c41681s6;
            c27329Csm.A01 = new C52082Sn();
            c27329Csm.A02 = new C58966Tft(c27329Csm);
            c27329Csm.A05 = new C58985TgG(c27329Csm, 0);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A04 = c27329Csm;
            LithoView lithoView = this.A01;
            if (lithoView != null) {
                C0DX.A08(2041437426, iA02);
                return lithoView;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1976473547);
        super.onDestroyView();
        TG3 tg3 = this.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        tg3.A08.clear();
        tg3.A05 = null;
        C57237SjO c57237SjO = this.A05;
        C24750yX.A0F(c57237SjO);
        TRq tRq = c57237SjO.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tRq.A04;
        c1ye.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "cancelCreatePoll");
        try {
            if (TRq.A02(tRq)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.polling.core.tammutation.PollMutationTamImplementation", "cancelCreatePoll");
            } else {
                if (!TRq.A01(tRq)) {
                    if (TRq.A00(tRq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation", "cancelCreatePoll");
                        try {
                            try {
                                ECH.A0d(((C57160ShN) C273418w.A0D(tRq.A05.A04)).A03).A06("task_key_create_poll");
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    c1ye.A00();
                    C0DX.A08(-526241617, iA02);
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.polling.core.msysmutation.PollMutationMsysImplementation", "cancelCreatePoll");
            }
            C18P.A18(c1ye);
            c1ye.A00();
            C0DX.A08(-526241617, iA02);
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        TG3 tg3 = this.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("thread_key", tg3.A04);
        bundle.putString("poll_question", tg3.A06);
        bundle.putParcelableArrayList("poll_draft_options", AnonymousClass001.A0v(tg3.A07));
        bundle.putParcelableArrayList("thread_participants", AnonymousClass001.A0v(tg3.A08.keySet()));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        TG3 tg3 = this.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        tg3.A01();
    }
}
