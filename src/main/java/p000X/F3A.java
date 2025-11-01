package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F3A extends AbstractC34557GbU {
    public Context A00;
    public LifecycleOwner A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C9RB A0A;
    public F35 A0B;
    public C4JB A0C;
    public C1q9 A0D;
    public int A0E;
    public Function0 A0F;

    public F3A() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final MediatorLiveData A00(LiveData liveData, Function2 function2, LiveData[] liveDataArr) {
        C24750yX.A0G(liveData, 0);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C03G c03g = new C03G();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ECG.A1D(liveData, mediatorLiveData, new C29979E3u(10, function2, linkedHashMapA10, mediatorLiveData, c03g), 5);
        for (LiveData liveData2 : liveDataArr) {
            ECG.A1D(liveData2, mediatorLiveData, new C22419AlJ(4, mediatorLiveData, linkedHashMapA10, function2, c03g, liveData2), 5);
        }
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(F3A f3a) {
        F33 f33;
        MutableLiveData mutableLiveData;
        int iA07 = AbstractC165627oS.A0j(f3a.A09).A07();
        if (AbstractC165627oS.A0j(f3a.A09).A0H() && f3a.A0E != iA07) {
            f3a.A0E = iA07;
            MutableLiveData mutableLiveData2 = f3a.A03;
            FXo fXo = (FXo) C273418w.A0D(f3a.A07);
            LifecycleOwner lifecycleOwner = f3a.A01;
            FbUserSession fbUserSession = f3a.A04;
            int iA04 = AbstractC93754aD.A04(lifecycleOwner, fbUserSession, 0);
            if (iA07 == 1 || iA07 == 4) {
                C273418w.A0G(fXo.A01);
                Context context = (Context) AbstractC93744aC.A0f(fXo.A00, 66026);
                C24750yX.A0G(context, 1);
                F33 f332 = new F33();
                f332.A00 = context;
                f332.A01 = lifecycleOwner;
                f332.A04 = fbUserSession;
                f332.A0B = C273518x.A00(16776);
                f332.A08 = AbstractC165607oQ.A0N();
                Integer num = C0RG.A0C;
                f332.A0H = EGH.A00(num, f332, 49);
                f332.A0I = AnonymousClass016.A00(C0RG.A01, new C187138rF(f332, 0));
                f332.A0G = EGH.A00(num, f332, 48);
                f332.A07 = C273318u.A01(context, 68145);
                f332.A03 = AbstractC22352AkD.A0A();
                f332.A0C = AbstractC29061Hl.A00(context, fbUserSession, 66479);
                f332.A05 = AbstractC29061Hl.A00(context, fbUserSession, 65714);
                f332.A09 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
                f332.A06 = AbstractC29061Hl.A00(context, fbUserSession, 100575);
                f332.A0A = AbstractC29061Hl.A02(fbUserSession, 65744);
                f332.A02 = A00(f332.A03, new C22595AoE(f332, 49), new LiveData[]{AbstractC34557GbU.A05(f332).A00, ((C35271GpE) f332.A0H.getValue()).A00, ((C9RT) f332.A0I.getValue()).A02});
                f332.A0D = new C31774Et9(null, null, null, null, null, null, null, null, null, DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER, false, false, false, false, false, false);
                f332.A0E = new F35(f332, 3);
                f332.A0F = new FDJ(f332, 1);
                lifecycleOwner.getLifecycle().addObserver((AbstractC34557GbU) f332.A0G.getValue());
                lifecycleOwner.getLifecycle().addObserver((AbstractC34557GbU) f332.A0I.getValue());
                lifecycleOwner.getLifecycle().addObserver(f332);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                f33 = f332;
                mutableLiveData = mutableLiveData2;
            } else {
                AbstractC272018e.A0F((C4MP) C273418w.A0D(fXo.A02));
                try {
                    F34 f34 = new F34();
                    f34.A03 = fbUserSession;
                    f34.A00 = C18N.A0D();
                    f34.A06 = AbstractC165607oQ.A0N();
                    f34.A0F = AnonymousClass016.A00(C0RG.A01, new C187138rF(f34, iA04));
                    f34.A0E = AnonymousClass016.A00(C0RG.A0C, new C187138rF(f34, 1));
                    f34.A05 = AbstractC29061Hl.A02(fbUserSession, 65714);
                    f34.A08 = AbstractC29061Hl.A02(fbUserSession, 66479);
                    f34.A07 = AbstractC29061Hl.A02(fbUserSession, 68125);
                    f34.A04 = AbstractC29061Hl.A02(fbUserSession, 100574);
                    f34.A02 = AbstractC22352AkD.A0A();
                    f34.A0C = new C1q9(fbUserSession);
                    f34.A01 = A00(f34.A02, new C22446Alm(f34, 0), new LiveData[]{AbstractC34557GbU.A06(f34).A00, ((C9RT) f34.A0F.getValue()).A02});
                    f34.A09 = new C31775EtA(null, null, null, null, null, null, null, null, 0, 32767, false, false, false, false, false, false, false);
                    f34.A0B = new F35(f34, 4);
                    f34.A0A = new C34308GHm(f34);
                    f34.A0D = new FDJ(f34, iA04);
                    lifecycleOwner.getLifecycle().addObserver(AbstractC34557GbU.A06(f34));
                    lifecycleOwner.getLifecycle().addObserver((C9RT) f34.A0F.getValue());
                    lifecycleOwner.getLifecycle().addObserver(f34);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    f33 = f34;
                    mutableLiveData = mutableLiveData2;
                } finally {
                    AbstractC272018e.A0D();
                }
            }
        } else {
            if (f3a.A0E == iA07) {
                return;
            }
            f3a.A0E = iA07;
            f33 = null;
            mutableLiveData = f3a.A03;
        }
        mutableLiveData.postValue(f33);
    }

    public static final boolean A02(F3A f3a) {
        return ((AbstractC191428zf) C273418w.A0D(f3a.A06)).A00 && ((C8GR) AbstractC165627oS.A0d(f3a.A05)).A08 == null && ((C8GR) AbstractC165627oS.A0d(f3a.A05)).A05 != 4 && !AbstractC165637oT.A1X(f3a.A08);
    }

    @Override // p000X.AbstractC34557GbU
    public void onAttach() {
        AbstractC165627oS.A0j(this.A09).A0C(this.A0B);
        AbstractC165627oS.A0d(this.A05).A6M(this.A0A);
        AbstractC165617oR.A0P(this.A08).A02(this.A0C);
        this.A0F = this.A0D.A02(new C22819AsD(this, 22), true);
        this.A02.postValue(Boolean.valueOf(A02(this)));
        A01(this);
    }

    @Override // p000X.AbstractC34557GbU
    public void onDetach() {
        AbstractC165627oS.A0j(this.A09).A0D(this.A0B);
        AbstractC165627oS.A0d(this.A05).Cov(this.A0A);
        AbstractC165617oR.A0P(this.A08).A03(this.A0C);
        Function0 function0 = this.A0F;
        if (function0 != null) {
            function0.invoke();
        }
        this.A0F = null;
    }
}
