package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.messages.repository.MessageSearchRepositoryImpl;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWE extends C62082rd implements HQF, InterfaceC36304HNf {
    public static final String __redex_internal_original_name = "MsysMessageSearchMessageListFragment";
    public LithoView A00;
    public C44101wk A01;
    public ThreadKey A02;
    public ThreadSummary A03;
    public AbstractC34230GDr A04;
    public C23122AxY A05;
    public Integer A06;
    public Long A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public C6VF A0E;
    public GE7 A0F;
    public final C273418w A0H = C273318u.A00(68036);
    public final C273418w A0I = AbstractC22354AkF.A0A();
    public final C273418w A0J = ECG.A0H();
    public final FbUserSession A0G = C18P.A0L(this);
    public final List A0M = AnonymousClass001.A0t();
    public final C1CI A0N = AbstractC165627oS.A0N();
    public Integer A07 = C0RG.A0C;
    public final C33897Fxm A0K = new C33897Fxm(this);
    public final C33898Fxn A0L = new C33898Fxn(this);

    public static final void A01(Bundle bundle, EWE ewe) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(ewe.A0H);
        if (C41331rM.A0A()) {
            A02(ewe);
        } else {
            c0m4A0I.get();
            C41331rM.A08(ewe.A0G, new GnC(bundle, ewe, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(EWE ewe) {
        int i;
        C32163F3b c32163F3b;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(ewe.A0J);
        FbUserSession fbUserSession = ewe.A0G;
        if (C18N.A1X(C1CO.A05(fbUserSession), 72341615930252590L)) {
            ThreadSummary threadSummary = ewe.A03;
            String str = ewe.A0A;
            if (str != null && threadSummary != null && ewe.A05 == null) {
                C41331rM c41331rM = (C41331rM) C273418w.A0D(ewe.A0H);
                C24750yX.A0G(c41331rM, 4);
                MessageSearchRepositoryImpl messageSearchRepositoryImpl = new MessageSearchRepositoryImpl();
                messageSearchRepositoryImpl.A00 = fbUserSession;
                messageSearchRepositoryImpl.A01 = threadSummary;
                messageSearchRepositoryImpl.A06 = str;
                messageSearchRepositoryImpl.A02 = c41331rM;
                messageSearchRepositoryImpl.A03 = new C35418Gri(fbUserSession, threadSummary, c41331rM, str, 2, C18N.A1X(C41321rL.A01(ECH.A0R(ECG.A0H())), 36320652932301439L));
                messageSearchRepositoryImpl.A05 = threadSummary.A0i.A15() ? threadSummary.A2L ? C0RG.A0C : C0RG.A01 : C0RG.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DGU dgu = new DGU();
                dgu.A00 = messageSearchRepositoryImpl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ewe.A05 = (C23122AxY) new ViewModelProvider(ewe, dgu).get(C23122AxY.class);
            }
        } else {
            ThreadSummary threadSummary2 = ewe.A03;
            String str2 = ewe.A0A;
            AbstractC34230GDr abstractC34230GDr = ewe.A04;
            if (str2 != null && threadSummary2 != null && abstractC34230GDr == null) {
                if (threadSummary2.A0i.A15()) {
                    boolean zA1X = C18N.A1X(C41321rL.A01((C41321rL) c0m4A0I.get()), 36320652932301439L);
                    boolean z = threadSummary2.A2L;
                    C41331rM c41331rM2 = (C41331rM) C273418w.A0D(ewe.A0H);
                    if (z) {
                        C33897Fxm c33897Fxm = ewe.A0K;
                        AbstractC93754aD.A1M(c41331rM2, c33897Fxm);
                        C32162F3a c32162F3a = new C32162F3a();
                        c32162F3a.A00 = fbUserSession;
                        c32162F3a.A02 = threadSummary2;
                        c32162F3a.A08 = str2;
                        c32162F3a.A03 = c41331rM2;
                        c32162F3a.A07 = c33897Fxm;
                        C273418w c273418wA0H = ECG.A0H();
                        c32162F3a.A01 = c273418wA0H;
                        c32162F3a.A0B = C18N.A1X(AbstractC165617oR.A0Q(c273418wA0H), 72343123464103504L);
                        C33895Fxk c33895Fxk = new C33895Fxk(c32162F3a);
                        c32162F3a.A05 = c33895Fxk;
                        C32164F3c c32164F3c = new C32164F3c();
                        ((F3Z) c32164F3c).A00 = null;
                        ((F3Z) c32164F3c).A03 = true;
                        i = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32164F3c.A00 = fbUserSession;
                        c32164F3c.A01 = threadSummary2;
                        c32164F3c.A06 = str2;
                        c32164F3c.A02 = c41331rM2;
                        c32164F3c.A07 = zA1X;
                        c32164F3c.A03 = c33895Fxk;
                        c32164F3c.A05 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32162F3a.A04 = c32164F3c;
                        c32163F3b = c32162F3a;
                    } else {
                        C33897Fxm c33897Fxm2 = ewe.A0K;
                        String str3 = ewe.A09;
                        C24750yX.A0G(c41331rM2, 4);
                        C32164F3c c32164F3c2 = new C32164F3c();
                        ((F3Z) c32164F3c2).A00 = c33897Fxm2;
                        ((F3Z) c32164F3c2).A03 = true;
                        i = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32164F3c2.A00 = fbUserSession;
                        c32164F3c2.A01 = threadSummary2;
                        c32164F3c2.A06 = str2;
                        c32164F3c2.A02 = c41331rM2;
                        c32164F3c2.A07 = zA1X;
                        c32164F3c2.A03 = null;
                        c32164F3c2.A05 = str3;
                        c32163F3b = c32164F3c2;
                    }
                } else {
                    C41331rM c41331rM3 = (C41331rM) C273418w.A0D(ewe.A0H);
                    Long lA0j = AbstractC165617oR.A0j(threadSummary2.A0i);
                    C33897Fxm c33897Fxm3 = ewe.A0K;
                    C24750yX.A0G(c41331rM3, 4);
                    C32163F3b c32163F3b2 = new C32163F3b();
                    ((F3Z) c32163F3b2).A00 = c33897Fxm3;
                    ((F3Z) c32163F3b2).A03 = true;
                    i = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32163F3b2.A00 = fbUserSession;
                    c32163F3b2.A01 = threadSummary2;
                    c32163F3b2.A06 = str2;
                    c32163F3b2.A02 = c41331rM3;
                    c32163F3b2.A05 = lA0j;
                    c32163F3b2.A03 = null;
                    c32163F3b = c32163F3b2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                ewe.A04 = c32163F3b;
            }
        }
        C23122AxY c23122AxY = ewe.A05;
        AbstractC34230GDr abstractC34230GDr2 = ewe.A04;
        if (c23122AxY != null && !c23122AxY.A07) {
            c23122AxY.A07 = true;
            AbstractC42681u7.A02(null, null, new C22411AlB(c23122AxY, null, 29), ViewModelKt.getViewModelScope(c23122AxY), 3);
        } else if (abstractC34230GDr2 != null) {
            if (!(abstractC34230GDr2 instanceof C32162F3a ? ((C32162F3a) abstractC34230GDr2).A09 : ((F3Z) abstractC34230GDr2).A01)) {
                abstractC34230GDr2.A01();
            }
        }
        A03(ewe);
    }

    public static final void A03(EWE ewe) {
        if (ewe.A05 == null && ewe.A04 == null) {
            return;
        }
        String str = ewe.A0A;
        ThreadSummary threadSummary = ewe.A03;
        GE7 ge7 = ewe.A0F;
        AbstractC34230GDr abstractC34230GDr = ewe.A04;
        if (abstractC34230GDr != null) {
            boolean z = abstractC34230GDr instanceof C32162F3a;
            ewe.A0D = z ? ((C32162F3a) abstractC34230GDr).A0B : ((F3Z) abstractC34230GDr).A03;
            ewe.A0C = z ? ((C32162F3a) abstractC34230GDr).A0A : ((F3Z) abstractC34230GDr).A02;
        }
        ewe.A0N.A06(new RunnableC36092HEi(threadSummary, ge7, ewe, str));
        C6VF c6vf = ewe.A0E;
        if (c6vf != null) {
            Iterator it = ewe.A0M.iterator();
            while (it.hasNext()) {
                c6vf.A03(new C31752Erz(ewe.A03, C0RG.A01, null, null, null, ((MessageSearchMessageModel) it.next()).A09, ewe.A0A));
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Integer num;
        if (bundle != null) {
            this.A0A = bundle.getString("query_key");
            Parcelable parcelable = bundle.getParcelable("thread_key");
            Parcelable.Creator creator = ThreadKey.CREATOR;
            C24750yX.A0D(creator);
            ThreadKey threadKey = (ThreadKey) AbstractC08260Ek.A01(creator, parcelable, ThreadKey.class);
            this.A02 = threadKey;
            if (threadKey != null) {
                LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKey);
                liveDataAU7.observe(this, new C34559GbW(liveDataAU7, this, 16));
            }
            String string = bundle.getString("surface_key");
            Integer[] numArrA1b = AbstractC22354AkF.A1b();
            int length = numArrA1b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    num = C0RG.A0C;
                    break;
                }
                num = numArrA1b[i];
                if (C24750yX.areEqual(C3DZ.A00(num), string)) {
                    break;
                } else {
                    i++;
                }
            }
            this.A07 = num;
        }
        this.A0E = (C6VF) AbstractC29061Hl.A06(this.A0G, 67823);
    }

    @Override // p000X.HQF
    public ImmutableList Asg() {
        return C18N.A0c();
    }

    @Override // p000X.InterfaceC36304HNf
    public void BTU(FbUserSession fbUserSession, C30236EEi c30236EEi, GLF glf, GE7 ge7, Integer num) {
        C24750yX.A0G(num, 3);
        this.A0F = ge7;
        this.A07 = num;
    }

    @Override // p000X.HQF
    public void Cyl(String str) {
        C24750yX.A0G(str, 0);
        this.A09 = str;
    }

    @Override // p000X.HQF
    public void D3m(ThreadSummary threadSummary, String str) {
        this.A0A = str;
        this.A03 = threadSummary;
        this.A02 = threadSummary.A0i;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1327114733);
        LithoView lithoViewA0J = ECI.A0J(this);
        C41681s6 c41681s6 = lithoViewA0J.A0A;
        C24750yX.A0C(c41681s6);
        this.A01 = new C44101wk(c41681s6);
        this.A00 = lithoViewA0J;
        A03(this);
        LithoView lithoView = this.A00;
        C0DX.A08(1777573818, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1954118698);
        super.onDestroy();
        C23122AxY c23122AxY = this.A05;
        if (c23122AxY != null) {
            c23122AxY.A00.A04();
        }
        AbstractC34230GDr abstractC34230GDr = this.A04;
        if (abstractC34230GDr != null) {
            abstractC34230GDr.A00();
        }
        C0DX.A08(-1297669166, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A0A;
        if (str != null) {
            bundle.putString("query_key", str);
        }
        ThreadKey threadKey = this.A02;
        if (threadKey != null) {
            ECF.A1K(bundle, new OpaqueParcelable(threadKey));
        }
        bundle.putString("surface_key", C3DZ.A00(this.A07));
        AbstractC34230GDr abstractC34230GDr = this.A04;
        if (abstractC34230GDr != null) {
            abstractC34230GDr.A03(bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.mView != null && getContext() != null && (view2 = this.mView) != null) {
            C18P.A11(view2, AbstractC22361AkM.A0V(this));
        }
        if (getContext() != null) {
            GwR.A00(this, ECI.A0a(), 14);
        }
        C273418w.A0G(this.A0H);
        boolean zA0A = C41331rM.A0A();
        FbUserSession fbUserSession = this.A0G;
        if (!AbstractC123785sD.A01(fbUserSession, zA0A)) {
            if (!zA0A) {
                A01(bundle, this);
            }
            if (fbUserSession != null) {
                throw AnonymousClass001.A0O();
            }
            C21y c21y = (C21y) C1C7.A02(null, fbUserSession, 82163);
            C21y.A04(c21y);
            ECG.A1C(this, (LiveData) c21y.A0D.getValue(), new C22540AnK(this, 5), 26);
            C23122AxY c23122AxY = this.A05;
            if (c23122AxY != null) {
                AbstractC42681u7.A02(null, null, new C22556Anb(c23122AxY, this, (InterfaceC09350Kg) null, 11), LifecycleKt.getCoroutineScope(getLifecycle()), 3);
                return;
            }
            return;
        }
        this.A06 = C0RG.A01;
        A02(this);
        if (fbUserSession != null) {
        }
    }
}
