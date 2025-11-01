package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import kotlin.jvm.functions.Function1;

/* renamed from: X.FfB */
/* loaded from: classes7.dex */
public final class C32926FfB {
    public long A00;
    public MutableLiveData A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC76223ei A05;

    public final MutableLiveData A00(long j) {
        C29968E3j c29968E3j = new C29968E3j(this, 6);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "447151659733423");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        ((C52742Wq) C273418w.A0D(this.A03)).A01(new ECr((Function1) c29968E3j, 15), privacyContextNewPrivacyContextNative, j);
        return this.A01;
    }
}
