package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtT */
/* loaded from: classes8.dex */
public final class C41998JtT {
    public ThreadKey A00;
    public String A01;
    public InterfaceC880948m A02;
    public final Context A03;
    public final LiveData A04;
    public final LiveData A05;
    public final MediatorLiveData A06;
    public final MutableLiveData A07;
    public final MutableLiveData A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final K5W A0H;
    public final Integer A0I;
    public final C0K4 A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final MutableLiveData A0M;
    public final C273418w A0N;
    public final JQZ A0O;

    public C41998JtT(Context context, ThreadKey threadKey, Integer num, boolean z) {
        C24750yX.A0G(threadKey, 2);
        this.A03 = context;
        this.A0I = num;
        this.A0K = threadKey.A1T();
        this.A0J = AnonymousClass016.A00(C0RG.A0C, new C50888OgQ(this, 16));
        this.A0D = C273518x.A00(67682);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.A07 = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.A08 = mutableLiveData2;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.A06 = mediatorLiveData;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.A0M = mutableLiveData3;
        this.A0G = AbstractC36436HSr.A0f(context);
        this.A0A = C273318u.A01(context, 115555);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A0G);
        this.A09 = fbUserSessionA04;
        this.A0N = AbstractC29061Hl.A00(context, fbUserSessionA04, 115560);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSessionA04, 67785);
        this.A0B = AbstractC29061Hl.A02(fbUserSessionA04, 115583);
        this.A0F = C273318u.A01(context, 69268);
        this.A0C = C273518x.A00(131098);
        C273418w.A0G(A00(this).A02);
        this.A0L = C141816kF.A02();
        this.A04 = mediatorLiveData;
        this.A01 = "";
        this.A00 = threadKey;
        this.A05 = mutableLiveData3;
        A00(this).A08 = z;
        mediatorLiveData.addSource(mutableLiveData, new HUD(new C187868si(this, 33), 30));
        mediatorLiveData.addSource(mutableLiveData2, new HUD(new C187868si(this, 34), 30));
        this.A0H = new K5W(this);
        this.A0O = new JQZ(threadKey, this);
    }

    public static final C40979Ja9 A00(C41998JtT c41998JtT) {
        return (C40979Ja9) C273418w.A0D(c41998JtT.A0N);
    }

    @NeverInline
    public static final J0S A01(C46408Lzd c46408Lzd, J0S j0s) {
        if (!(j0s instanceof C39051IfN)) {
            return j0s;
        }
        C39051IfN c39051IfN = (C39051IfN) j0s;
        List list = c39051IfN.A01;
        List list2 = c39051IfN.A02;
        boolean z = c39051IfN.A03;
        C24750yX.A0I(list, list2);
        C39051IfN c39051IfN2 = new C39051IfN();
        c39051IfN2.A01 = list;
        c39051IfN2.A02 = list2;
        c39051IfN2.A03 = z;
        c39051IfN2.A00 = c46408Lzd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39051IfN2;
    }

    public static final void A02(C41998JtT c41998JtT) {
        InterfaceC880948m interfaceC880948m = c41998JtT.A02;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c41998JtT.A02 = AbstractC22353AkE.A16(AbstractC43031uk.A02(C0RG.A0C), new C22416AlG(c41998JtT, null, 32), AbstractC93754aD.A10());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final void A03(C41998JtT c41998JtT, List list, boolean z) {
        ?? A0t;
        if (c41998JtT.A01.length() > 0) {
            A0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (AbstractC18130li.A0V(((C22641Ap3) obj).A05.A04, c41998JtT.A01, true)) {
                    A0t.add(obj);
                }
            }
        } else {
            A0t = list;
        }
        MutableLiveData mutableLiveData = c41998JtT.A07;
        Object value = mutableLiveData.getValue();
        if (!(value instanceof C39051IfN)) {
            value = null;
        }
        C18P.A1I(A0t, list);
        C39051IfN c39051IfN = new C39051IfN();
        c39051IfN.A01 = A0t;
        c39051IfN.A02 = list;
        c39051IfN.A03 = z;
        c39051IfN.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (C24750yX.areEqual(value, c39051IfN)) {
            return;
        }
        AbstractC22357AkI.A0G(c41998JtT.A0D).A00(mutableLiveData, c39051IfN);
    }

    public final void A04() {
        C39051IfN c39051IfN;
        C273418w.A0G(A00(this).A02);
        if (C141816kF.A02()) {
            return;
        }
        Object value = this.A04.getValue();
        if (!(value instanceof C39051IfN) || (c39051IfN = (C39051IfN) value) == null || c39051IfN.A03) {
            return;
        }
        C40979Ja9 c40979Ja9A00 = A00(this);
        ThreadKey threadKey = this.A00;
        C24750yX.A0G(threadKey, 0);
        ((C41700Jm2) C273418w.A0D(c40979Ja9A00.A04)).A01(threadKey, null, c40979Ja9A00.A08);
    }

    public final void A05() {
        C40979Ja9 c40979Ja9A00 = A00(this);
        K5W k5w = this.A0H;
        C24750yX.A0G(k5w, 0);
        c40979Ja9A00.A07.remove(k5w);
        C40979Ja9 c40979Ja9A002 = A00(this);
        JQZ jqz = this.A0O;
        C24750yX.A0G(jqz, 0);
        synchronized (c40979Ja9A002) {
            HashSet hashSet = new HashSet(c40979Ja9A002.A09);
            hashSet.remove(jqz);
            c40979Ja9A002.A09 = hashSet;
        }
        InterfaceC880948m interfaceC880948m = this.A02;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
    }

    public final void A06() {
        A00(this).A03(this.A0H, this.A00);
        MutableLiveData mutableLiveData = this.A08;
        C58342jQ c58342jQ = (C58342jQ) C273418w.A0D(this.A0C);
        FbUserSession fbUserSession = this.A09;
        mutableLiveData.setValue(c58342jQ.A0T(fbUserSession, new InterstitialTrigger(1082, (String) null), C46408Lzd.class));
        A00(this).A04(this.A00, this.A0I);
        ((C141246jD) C273418w.A0D(this.A0E)).A00(DisclaimerTriggerSource.StickerTrayOpen.A00, this.A00);
        if (((C208469vO) AbstractC272018e.A05(68508)).A00(this.A03, fbUserSession)) {
            AbstractC22357AkI.A0G(this.A0D).A00(this.A0M, AnonymousClass001.A0K());
        }
    }

    public final void A07(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        if (this.A0L) {
            A02(this);
        } else {
            A00(this).A03(this.A0H, threadKey);
        }
        A00(this).A04(threadKey, this.A0I);
        C40979Ja9 c40979Ja9A00 = A00(this);
        JQZ jqz = this.A0O;
        C24750yX.A0G(jqz, 0);
        synchronized (c40979Ja9A00) {
            HashSet hashSet = new HashSet(c40979Ja9A00.A09);
            hashSet.add(jqz);
            c40979Ja9A00.A09 = hashSet;
        }
    }

    public final void A08(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        C273418w.A0G(this.A0F);
        if (C174048Ar.A01(sticker)) {
            ((C141246jD) C273418w.A0D(this.A0E)).A00(DisclaimerTriggerSource.StickerSend.A00, this.A00);
        }
    }
}
