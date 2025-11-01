package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D3T {
    public static final C22571Anq A07 = new C22571Anq((Object) null, 8);
    public Context A00;
    public MutableLiveData A01;
    public FbUserSession A02;
    public C273418w A03;
    public ThreadKey A04;
    public InterfaceC76223ei A05;
    public Function1 A06;

    public static final void A00(D3T d3t) {
        CSL csl = (CSL) AbstractC29061Hl.A06(d3t.A02, 82790);
        long j = d3t.A04.A04;
        Function1 function1 = d3t.A06;
        C24750yX.A0G(function1, 1);
        ((CBN) C273418w.A0D(csl.A01)).A00(new C22388Ako(function1, 50), 21, j);
    }
}
