package p000X;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A5X {
    public BTJ A00;
    public C201089gN A01;
    public Function0 A02;
    public final LiveData A03;
    public final MutableLiveData A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C9HS A09;
    public final Function1 A0A;
    public final Function1 A0B;
    public final Context A0C;

    public A5X(Context context, FbUserSession fbUserSession, C9HS c9hs) {
        C18P.A1I(c9hs, fbUserSession);
        this.A09 = c9hs;
        this.A05 = fbUserSession;
        this.A0C = context;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 16670);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 65584);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68174);
        MutableLiveData mutableLiveData = new MutableLiveData(C9RX.A00);
        this.A04 = mutableLiveData;
        this.A03 = mutableLiveData;
        this.A0B = new C190528y9(this, 27);
        this.A0A = new C190528y9(this, 26);
        if (c9hs.A03) {
            A03();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(BTJ btj, A5X a5x) {
        C9RV c9rv;
        a5x.A00 = btj;
        C9HS c9hs = a5x.A09;
        boolean z = false;
        State stateA0j = AbstractC165637oT.A0j(AbstractC79973nY.A02(c9hs.A01));
        if (stateA0j != null && stateA0j.callState > 2) {
            z = true;
        }
        if (c9hs.A03 || z || (a5x.A04.getValue() instanceof C9RV)) {
            C9RV c9rv2 = new C9RV();
            c9rv2.A00 = btj;
            c9rv = c9rv2;
        } else {
            C9RU c9ru = new C9RU();
            c9ru.A00 = btj;
            c9rv = c9ru;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(a5x, c9rv);
    }

    public static final void A01(A5X a5x) {
        C201089gN c201089gN = a5x.A01;
        if (c201089gN != null) {
            State stateA0j = AbstractC165637oT.A0j(AbstractC79973nY.A01(null, a5x.A09.A01, false));
            if (stateA0j == null || stateA0j.callState != 2) {
                c201089gN.A02 = false;
                c201089gN.A01.invoke(c201089gN, false, c201089gN.A00, null, null);
            } else {
                c201089gN.A00(null, "MultiCallPresenter", false);
            }
        }
        a5x.A01 = null;
    }

    public static final void A02(A5X a5x, AbstractC201259gm abstractC201259gm) {
        MutableLiveData mutableLiveData = a5x.A04;
        if (C24750yX.areEqual(mutableLiveData.getValue(), abstractC201259gm)) {
            return;
        }
        if (abstractC201259gm instanceof C9RW) {
            A01(a5x);
        }
        if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            mutableLiveData.setValue(abstractC201259gm);
        } else {
            mutableLiveData.postValue(abstractC201259gm);
        }
    }

    public final void A03() {
        C201089gN c201089gN = this.A01;
        if (c201089gN != null) {
            c201089gN.A02 = false;
            c201089gN.A01.invoke(c201089gN, false, c201089gN.A00, null, null);
        }
        this.A01 = null;
        BTJ btj = this.A00;
        C9RV c9rv = new C9RV();
        c9rv.A00 = btj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(this, c9rv);
        C9HS c9hs = this.A09;
        String str = c9hs.A00;
        Function1 function1 = AbstractC79973nY.A01(null, str, false).A00;
        boolean z = c9hs.A04;
        C184798mc c184798mc = new C184798mc(false);
        c184798mc.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c184798mc);
        String str2 = c9hs.A01;
        boolean z2 = c9hs.A03;
        C18P.A1I(str2, str);
        AbstractC78323kT.A00(z2 ? EnumC78313kS.A1E : EnumC78313kS.A1F, null, str, null, C18O.A0x("ongoing_local_call_id", str2));
        Object objInvoke = C8S7.A01.invoke(str);
        if (objInvoke != null) {
            C8SI.A00.invoke(objInvoke);
        }
    }
}
