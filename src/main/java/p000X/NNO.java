package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.fbpay.auth.models.AuthTicketType;
import com.google.gson.Gson;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NNO {
    public static final C0L8 A07 = new C48857NcE(1);
    public final Fragment A00;
    public final FragmentActivity A01;
    public final LLs A02;
    public final NCU A03;
    public final C0L8 A04;
    public final N3L A05;
    public final List A06 = AnonymousClass001.A0t();

    public NNO(C0L8 c0l8, Fragment fragment, FragmentActivity fragmentActivity, N3L n3l, NCU ncu) {
        this.A03 = ncu;
        this.A01 = fragmentActivity;
        this.A05 = n3l;
        this.A00 = fragment;
        this.A04 = c0l8;
        LLs lLs = (LLs) C95914eP.A09().A01().create(LLs.class);
        this.A02 = lLs;
        MutableLiveData mutableLiveData = lLs.A04;
        LifecycleOwner lifecycleOwner = this.A00;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.A01;
            C06D.A02(lifecycleOwner);
        }
        LBf.A03(lifecycleOwner, mutableLiveData, LBf.A00(this, 45), 55);
    }

    public static void A00(C0L8 c0l8, MediatorLiveData mediatorLiveData, MPX mpx, NNO nno, Object obj, String str) {
        Bundle bundle = mpx.A00;
        String strA01 = AbstractC48731NOc.A01(bundle, 1);
        if ("VERIFY_BIO_TO_PAY".equalsIgnoreCase(strA01)) {
            AbstractC44814L6t.A14(bundle, "AUTH_FLOW_UTIL_AUTH_FLOW", "VERIFY_PIN_TO_PAY", 1);
        }
        if ("VERIFY_BIO_TO_DISABLE_BIO_HUB".equalsIgnoreCase(strA01)) {
            AbstractC44814L6t.A14(bundle, "AUTH_FLOW_UTIL_AUTH_FLOW", "VERIFY_PIN_TO_DISABLE_BIO_HUB", 1);
        }
        bundle.putString("AUTH_METHOD_TYPE", "PIN");
        LLs lLs = nno.A02;
        ND8.A00(lLs.A04, C48371N0o.A00(new C49848O1a(c0l8, mediatorLiveData, mpx, nno, obj, str, 0), mpx, nno.A03.A00.A03));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(OXA oxa, MPX mpx, NNO nno) {
        C0X0 childFragmentManager;
        N3L n3l = nno.A05;
        Bundle bundle = mpx.A00;
        C09Z c09z = (C09Z) n3l.A08.A00(bundle, "AUTH_CONTAINER");
        if (c09z instanceof OV6) {
            ((LLC) ((OV6) c09z)).A01 = oxa;
        }
        FragmentActivity fragmentActivity = nno.A01;
        if (fragmentActivity != null) {
            childFragmentManager = fragmentActivity.BH4();
        } else {
            Fragment fragment = nno.A00;
            C06D.A02(fragment);
            childFragmentManager = fragment.getChildFragmentManager();
        }
        C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
        String strA00 = AbstractC48731NOc.A00(bundle);
        if (!"FB_ACCESS_TOKEN".equalsIgnoreCase(strA00) && !"IG_ACCESS_TOKEN".equalsIgnoreCase(strA00)) {
            c09z.A0s(c0a7A0F, "AUTH_CONTAINER_FRAGMENT_TAG");
        } else {
            c0a7A0F.A0R(c09z, "AUTH_CONTAINER_FRAGMENT_TAG");
            c0a7A0F.A06();
        }
    }

    public MediatorLiveData A02(final MPX mpx, final Object obj, final String str) {
        final C48865NcM c48865NcM = C48865NcM.A00;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.postValue(NPO.A01(null));
        Bundle bundle = mpx.A00;
        String string = bundle.getString("AUTH_METHOD_TYPE");
        Set set = AuthTicketType.A00;
        if (string != null) {
            string = string.toUpperCase(Locale.US);
        }
        if (set.contains(string) && (AbstractC48731NOc.A05("BIO_OR_PIN", bundle) || AbstractC48731NOc.A05("BIO", bundle))) {
            LiveData liveData = this.A02.A01;
            LifecycleOwner lifecycleOwner = this.A00;
            if (lifecycleOwner == null) {
                lifecycleOwner = this.A01;
                C06D.A02(lifecycleOwner);
            }
            liveData.observe(lifecycleOwner, new C48897Nct(liveData, new Observer() { // from class: X.Ncm
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    String string2;
                    String string3;
                    String string4;
                    NNO nno = this;
                    String str2 = str;
                    MPX mpx2 = mpx;
                    C0L8 c0l8 = c48865NcM;
                    Object obj3 = obj;
                    MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                    NPO npo = (NPO) obj2;
                    if (!NPO.A07(npo)) {
                        NNO.A00(c0l8, mediatorLiveData2, mpx2, nno, obj3, str2);
                        return;
                    }
                    Object obj4 = npo.A01;
                    C06D.A02(obj4);
                    NCU ncu = nno.A03;
                    N0O n0oA0A = C95914eP.A0A();
                    HashSet hashSetA0o = AbstractC44815L6u.A0o((C48643NDz) obj4);
                    C49867O1t c49867O1t = new C49867O1t(nno.A02, mpx2);
                    Bundle bundle2 = mpx2.A00;
                    if (bundle2 != null) {
                        string2 = bundle2.getString("PAYMENT_ACCOUNT_ID");
                        string3 = bundle2.getString("PAYMENT_OTC_SESSION_ID");
                        string4 = bundle2.getString("PAYMENT_OTC_TYPE");
                    } else {
                        string2 = null;
                        string3 = null;
                        string4 = null;
                    }
                    Map mapA02 = NHS.A02(bundle2);
                    C24750yX.A0G(str2, 0);
                    C18O.A1P(obj3, 1, mapA02);
                    M7S m7sA01 = NHU.A01(c0l8, C95914eP.A03(), n0oA0A, ncu, AbstractC47415Mhk.A00(NHT.A00(c49867O1t, hashSetA0o), obj3, str2, string2, string3, string4, null, mapA02, hashSetA0o));
                    NKp.A03(m7sA01);
                    C45036LLe c45036LLe = ((NKp) m7sA01).A03;
                    LifecycleOwner lifecycleOwner2 = nno.A00;
                    if (lifecycleOwner2 == null) {
                        lifecycleOwner2 = nno.A01;
                        C06D.A02(lifecycleOwner2);
                    }
                    c45036LLe.observe(lifecycleOwner2, new C48893Ncp(c0l8, c45036LLe, mediatorLiveData2, mpx2, nno, obj3, str2, 0));
                }
            }, 18));
            return mediatorLiveData;
        }
        String string2 = bundle.getString("AUTH_METHOD_TYPE");
        if (string2 != null) {
            string2 = string2.toUpperCase(Locale.US);
        }
        if (set.contains(string2)) {
            A01(new C49848O1a(c48865NcM, mediatorLiveData, mpx, this, obj, str, 1), mpx, this);
            return mediatorLiveData;
        }
        new Gson().A06(bundle.getString("AUTH_EXCEPTION"), M7N.class);
        mediatorLiveData.postValue(NPO.A03(null, AnonymousClass001.A0T("Not supported auth type")));
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A03(OXA oxa, MPX mpx, Executor executor) {
        O1X o1x;
        if (executor == null || oxa == null) {
            o1x = new O1X();
        } else {
            O1W o1w = new O1W();
            o1w.A01 = executor;
            o1w.A00 = oxa;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            o1x = o1w;
        }
        A01(o1x, mpx, this);
    }
}
