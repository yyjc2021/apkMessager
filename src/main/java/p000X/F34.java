package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F34 extends F3C implements HR4, HPJ {
    public Context A00;
    public LiveData A01;
    public MutableLiveData A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C31775EtA A09;
    public C34308GHm A0A;
    public AbstractC89654Ge A0B;
    public C1q9 A0C;
    public FDJ A0D;
    public C0K4 A0E;
    public C0K4 A0F;
    public Function0 A0G;

    public static final String A00(F34 f34) {
        CallModel callModelA01;
        if (AbstractC165627oS.A0j(f34.A08).A07() != 5 || (callModelA01 = AbstractC186988qx.A01(((C40561pr) AbstractC165627oS.A0j(f34.A08).A0G.get()).A01())) == null) {
            return null;
        }
        return callModelA01.selfParticipant.userId;
    }

    public static final String A01(F34 f34) {
        Resources resourcesA06;
        int i;
        if (AbstractC165627oS.A0j(f34.A08).A07() != 8) {
            if (A03(f34)) {
                Iterator<E> it = ((C4FH) C273418w.A0D(f34.A05)).AdI().iterator();
                while (it.hasNext()) {
                    C8MC c8mc = (C8MC) it.next();
                    if (c8mc.A03.A00() == C1q6.RINGING) {
                        String strA01 = C8MF.A01(c8mc);
                        if (strA01 == null) {
                            strA01 = "";
                        }
                        return AbstractC22359AkK.A11(AbstractC93744aC.A06(f34.A06), strA01, 2132032191);
                    }
                }
                throw new NoSuchElementException(AbstractC22351AkC.A00(5));
            }
            String strA05 = AbstractC34557GbU.A06(f34).A05();
            if (strA05 != null && !AbstractC18130li.A0Q(strA05)) {
                AbstractC165627oS.A0j(f34.A08);
                C80113nm c80113nmA00 = f34.A0C.A00();
                CallModel callModel = (CallModel) (c80113nmA00 != null ? ((C80023nd) c80113nmA00.getState()).A00(CallModel.class) : null);
                if (callModel != null && callModel.inCallState == 6) {
                    resourcesA06 = AbstractC93744aC.A06(f34.A06);
                    i = 2132032194;
                }
            }
            F3B f3bA06 = AbstractC34557GbU.A06(f34);
            String strA052 = f3bA06.A05();
            if (strA052 != null) {
                return AbstractC93744aC.A0l(AbstractC93744aC.A06(f3bA06.A07), strA052, 2132024545);
            }
            return null;
        }
        resourcesA06 = AbstractC93744aC.A06(f34.A06);
        i = 2132035455;
        return resourcesA06.getString(i);
    }

    @NeverInline
    public static final void A02(C31775EtA c31775EtA, F34 f34) {
        f34.A09 = c31775EtA;
        f34.A02.postValue(c31775EtA);
    }

    public static final boolean A03(F34 f34) {
        if (AbstractC165627oS.A0j(f34.A08).A07() != 5) {
            return false;
        }
        ImmutableList immutableListAdI = ((C4FH) C273418w.A0D(f34.A05)).AdI();
        if ((immutableListAdI instanceof Collection) && immutableListAdI.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableListAdI.iterator();
        while (it.hasNext()) {
            if (((C8MC) it.next()).A03.A00() == C1q6.RINGING) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.HPJ
    public Integer AQk(boolean z) {
        return ((C9RT) this.A0F.getValue()).AQk(z);
    }

    @Override // p000X.HR4
    public C34195GBy B7v() {
        return AbstractC34557GbU.A06(this).A0J;
    }

    @Override // p000X.HR4
    public C34195GBy B7w() {
        return AbstractC34557GbU.A06(this).A0K;
    }

    @Override // p000X.HR4
    public void BPg() {
        AbstractC34557GbU.A06(this).BPg();
    }

    @Override // p000X.HR4
    public void BQR() {
        AbstractC34557GbU.A06(this).BQR();
    }

    @Override // p000X.HR4
    public void Bct() {
        AbstractC34557GbU.A06(this).Bct();
    }

    @Override // p000X.HR4
    public void Bdd() {
        AbstractC34557GbU.A06(this).Bdd();
    }

    @Override // p000X.HR4
    public void Csu(String str) {
        AbstractC34557GbU.A06(this).Csu(str);
    }

    @Override // p000X.HPJ
    public ListenableFuture DEO() {
        return ((C9RT) this.A0F.getValue()).DEO();
    }

    @Override // p000X.HR4
    public ListenableFuture DFK() {
        return AbstractC34557GbU.A06(this).DFK();
    }

    @Override // p000X.AbstractC34557GbU
    public void onAttach() {
        AbstractC165627oS.A0j(this.A08).A0C(this.A0B);
        this.A0G = this.A0C.A02(new C22819AsD(this, 21), true);
        ((InterfaceC89804Gu) C273418w.A0D(this.A05)).A6Q(this.A0D);
        Fe8 fe8 = (Fe8) C273418w.A0D(this.A04);
        C34308GHm c34308GHm = this.A0A;
        C24750yX.A0G(c34308GHm, 0);
        fe8.A02.add(c34308GHm);
        C31775EtA c31775EtA = this.A09;
        boolean zA1P = AnonymousClass001.A1P(AbstractC165627oS.A0j(this.A08).A07(), 5);
        String strA00 = A00(this);
        boolean zA03 = A03(this);
        boolean zA1P2 = AnonymousClass001.A1P(AbstractC165627oS.A0j(this.A08).A07(), 8);
        String strA06 = AbstractC34557GbU.A06(this).A06();
        String strA01 = A01(this);
        C31773Et8 c31773Et8A04 = AbstractC34557GbU.A06(this).A04();
        boolean zA0G = AbstractC165627oS.A0j(AbstractC34557GbU.A06(this).A0G).A0G();
        VideoChatLink videoChatLinkA02 = F3B.A02(AbstractC34557GbU.A06(this));
        C31275Ejv c31275Ejv = videoChatLinkA02 != null ? videoChatLinkA02.A05 : null;
        C80113nm c80113nmA00 = this.A0C.A00();
        CallModel callModel = (CallModel) (c80113nmA00 != null ? ((C80023nd) c80113nmA00.getState()).A00(CallModel.class) : null);
        boolean z = false;
        if (callModel != null && callModel.inCallState == 6) {
            z = true;
        }
        VideoChatLink videoChatLink = AbstractC165627oS.A0j(this.A08).A01;
        boolean z2 = videoChatLink != null ? videoChatLink.A0X : false;
        VideoChatLink videoChatLink2 = AbstractC165627oS.A0j(this.A08).A01;
        boolean z3 = videoChatLink2 != null ? videoChatLink2.A0R : false;
        int i = c31775EtA.A00;
        InterfaceC36379HQe interfaceC36379HQe = c31775EtA.A03;
        HPI hpi = c31775EtA.A02;
        AbstractC22357AkI.A1Q(interfaceC36379HQe, 12, c31773Et8A04);
        C24750yX.A0G(hpi, 14);
        C31775EtA c31775EtA2 = new C31775EtA();
        c31775EtA2.A08 = zA1P2;
        c31775EtA2.A0A = zA03;
        c31775EtA2.A09 = zA1P;
        c31775EtA2.A05 = strA00;
        c31775EtA2.A07 = strA06;
        c31775EtA2.A06 = strA01;
        c31775EtA2.A0C = zA0G;
        c31775EtA2.A04 = c31275Ejv;
        c31775EtA2.A0D = z;
        c31775EtA2.A0B = z2;
        c31775EtA2.A0E = z3;
        c31775EtA2.A00 = i;
        c31775EtA2.A03 = interfaceC36379HQe;
        c31775EtA2.A01 = c31773Et8A04;
        c31775EtA2.A02 = hpi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(c31775EtA2, this);
    }

    @Override // p000X.AbstractC34557GbU
    public void onDetach() {
        C176318La c176318La = (C176318La) C273418w.A0D(this.A07);
        ((C176398Lm) C273418w.A0D(c176318La.A07)).A07();
        ((C8BY) c176318La.A02.get()).A0d();
        AbstractC165627oS.A0j(this.A08).A0D(this.A0B);
        ((InterfaceC89804Gu) C273418w.A0D(this.A05)).Coy(this.A0D);
        Fe8 fe8 = (Fe8) C273418w.A0D(this.A04);
        C34308GHm c34308GHm = this.A0A;
        C24750yX.A0G(c34308GHm, 0);
        fe8.A02.remove(c34308GHm);
        Function0 function0 = this.A0G;
        if (function0 != null) {
            function0.invoke();
        }
        this.A0G = null;
    }
}
