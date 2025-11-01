package p000X;

import android.app.AlertDialog;
import android.content.Context;
import android.util.SparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.LUk */
/* loaded from: classes9.dex */
public final class C45168LUk extends AbstractC48413N3w {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public MutableLiveData A06;
    public MutableLiveData A07;
    public NG9 A08;
    public BTK A09;
    public C1GB A0A;
    public List A0B;
    public List A0C;
    public Function0 A0D;
    public Function0 A0E;
    public boolean A0F;

    /* JADX WARN: Removed duplicated region for block: B:57:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C45168LUk c45168LUk) {
        int i;
        String message;
        List<Throwable> list = c45168LUk.A0B;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (Throwable th : list) {
            boolean z = th instanceof OKO;
            if (z) {
                i = ((OKO) th).errorCode;
            } else if (th instanceof M7M) {
                i = ((M7M) th).paymentErrorCode;
            } else if (!(th instanceof M7K)) {
                i = 0;
            }
            if (z || (th instanceof M7M) || (th instanceof M7K)) {
                message = ((OKO) th).errorTitle;
            } else if (th == null || (message = th.getMessage()) == null) {
                message = "Unknown error type";
            }
            arrayListA1R.add(AbstractC10760Rg.A0E(i, ", ", message));
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        return AnonymousClass001.A0a(arrayListA1R, sbA0k);
    }

    public static final void A01(C45168LUk c45168LUk, Throwable th) {
        C0NX c0nx;
        String str;
        Function0 function0;
        c45168LUk.A05.setValue(false);
        c45168LUk.A0B = AbstractC12100Xa.A0f(th, c45168LUk.A0B);
        NG9 ng9 = c45168LUk.A08;
        Context context = ng9.A00;
        HashSet hashSet = C48196Mvl.A0C;
        C24750yX.A0G(context, 1);
        C48196Mvl c48196Mvl = new C48196Mvl();
        c48196Mvl.A00 = context;
        c48196Mvl.A01 = th;
        c48196Mvl.A02 = C50368OOe.A01(c48196Mvl, 9);
        c48196Mvl.A09 = C50368OOe.A01(c48196Mvl, 16);
        c48196Mvl.A08 = C50368OOe.A01(c48196Mvl, 15);
        c48196Mvl.A04 = C50368OOe.A01(c48196Mvl, 11);
        c48196Mvl.A03 = C50368OOe.A01(c48196Mvl, 10);
        c48196Mvl.A06 = C50368OOe.A01(c48196Mvl, 13);
        c48196Mvl.A07 = C50368OOe.A01(c48196Mvl, 14);
        c48196Mvl.A05 = C50368OOe.A01(c48196Mvl, 12);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA00 = A00(c45168LUk);
        List list = c45168LUk.A0C;
        MutableLiveData mutableLiveData = c45168LUk.A07;
        String str2 = ((CardDetails) list.get(C18P.A03((Number) mutableLiveData.getValue()))).A0B;
        BTK btk = c45168LUk.A09;
        C24750yX.A0G(btk, 3);
        String strA002 = AbstractC47055MbZ.A00(ng9.A07, ng9.A0D);
        LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m("FAILED_CVV_VERIFICATION_ERRORS", strA00, NEQ.A00.A00(ng9, null));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA0m);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (entryA13.getValue() != null) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        C48213Mw2 c48213Mw2 = ng9.A07;
        Integer num = C0RG.A00;
        EnumC99524kr enumC99524krA00 = NNm.A00(c48213Mw2, num);
        NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, strA002, enumC99524krA00 != null ? enumC99524krA00.value : null, linkedHashMapA10, false), ng9, "FAILED_CVV_VERIFICATION");
        C24750yX.A0G(num, 2);
        Integer num2 = C0RG.A0u;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A0Y, num, C0RG.A0C);
        BTP btpA00 = NG9.A00(ng9, c99544ktA00);
        AbstractC47039MbJ.A00(c99544ktA00, btk, null, num);
        NMT.A02(ng9, c99544ktA00, btpA00);
        c99544ktA00.A01("credential_id", str2);
        NG9.A01(ng9, c99544ktA00);
        if (C18P.A1Z(c48196Mvl.A08)) {
            c45168LUk.A04.setValue(true);
            function0 = c45168LUk.A0D;
        } else {
            if (!C18P.A1Z(c48196Mvl.A09)) {
                Number number = (Number) mutableLiveData.getValue();
                CardDetails cardDetails = (CardDetails) list.get(number != null ? number.intValue() : 0);
                if (!NQ7.A09(cardDetails)) {
                    EnumC46598MHg enumC46598MHg = EnumC46598MHg.A04;
                    C24750yX.A0G(cardDetails, 1);
                    C48372N0p c48372N0p = ng9.A0O;
                    if (c48372N0p != null) {
                        String str3 = cardDetails.A0B;
                        if (str3 == null) {
                            c0nx = ng9.A0N;
                            str = "credentialId is null in remove card";
                        } else {
                            C99434ki c99434ki = ng9.A0J;
                            String str4 = ng9.A07.A03.A03;
                            EnumC99524kr enumC99524kr = EnumC99524kr.A06;
                            C24750yX.A0G(c99434ki, 0);
                            C24750yX.A0G(str4, 1);
                            C99544kt c99544kt = new C99544kt(num2, C0RG.A08, num, num, str4);
                            c99544kt.A01("data_type", enumC99524kr.value);
                            c99544kt.A01("ent_id", str3);
                            c99544kt.A01(Property.SYMBOL_Z_ORDER_SOURCE, enumC46598MHg.value);
                            AbstractC44810L6p.A1D(c99544kt, c99434ki);
                            C48357Mzv c48357Mzv = c48372N0p.A06;
                            if (c48357Mzv == null) {
                                C24750yX.A0O("w3cAppRepo");
                                throw C0RU.createAndThrow();
                            }
                            N0Y n0y = (N0Y) c48357Mzv.A02.get();
                            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
                            sparseArrayA0f.put(20, str3);
                            FBCreditCardFormApi fBCreditCardFormApiA00 = n0y.A00.A00();
                            EZI ezi = new EZI(16);
                            Object obj = sparseArrayA0f.get(22);
                            ezi.A0A("credit_card_id", AbstractC44814L6t.A0k(sparseArrayA0f, 20));
                            ezi.A0A("disable_type", "HARD");
                            AbstractC44813L6s.A11(ezi, fBCreditCardFormApiA00.A08);
                            ezi.A0A("logging_id", String.valueOf(obj));
                            ((Lag) fBCreditCardFormApiA00.A05).A00 = AbstractC47330MgI.A00();
                            ListenableFuture listenableFutureA00 = L7R.A00(fBCreditCardFormApiA00.A07, fBCreditCardFormApiA00, ezi, 11);
                            C24750yX.A0C(listenableFutureA00);
                            L7T l7t = new L7T((Function1) C50372OPd.A00, 16);
                            C1E5 c1e5 = C1E5.A01;
                            C45033LLb c45033LLb = new C45033LLb(new C49870O1w(new C49872O1y(C49872O1y.A03, AbstractRunnableC48392Bg.A00(O49.A00, C2AA.A02(l7t, listenableFutureA00, c1e5), LGD.class, c1e5)), new C36872Heh(new C36872Heh(n0y, 22), 19)));
                            C48889Ncl c48889Ncl = new C48889Ncl(c48372N0p, enumC46598MHg, ng9, c45033LLb, str3, 0);
                            LifecycleOwner lifecycleOwner = ng9.A03;
                            if (lifecycleOwner != null) {
                                c45033LLb.observe(lifecycleOwner, c48889Ncl);
                            } else {
                                c0nx = ng9.A0N;
                                str = "lifecycleOwner is null";
                            }
                        }
                        NHD.A02(c0nx, str);
                    }
                }
                new AlertDialog.Builder(context).setTitle((String) c48196Mvl.A04.getValue()).setMessage((String) c48196Mvl.A03.getValue()).setPositiveButton(context.getString(R.string._name_removed__res_0x7f14003c), DialogInterfaceOnClickListenerC48749NQv.A01(c45168LUk, 4)).show();
                return;
            }
            c45168LUk.A02.setValue(true);
            function0 = c45168LUk.A0E;
        }
        function0.invoke();
    }
}
