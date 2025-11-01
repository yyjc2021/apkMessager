package p000X;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.lifecycle.MutableLiveData;
import com.fbpay.w3c.FBPaymentServiceAddressCallback;
import com.fbpay.w3c.FBPaymentServiceCardDetailsCallback;
import com.fbpay.w3c.FBPaymentServiceContactCallback;
import com.fbpay.w3c.client.W3CClient$fbPaymentServiceAddressCallback$1;
import com.fbpay.w3c.client.W3CClient$fbPaymentServiceCardDetailsCallback$1;
import com.fbpay.w3c.client.W3CClient$fbPaymentServiceContactCallback$1;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class NE0 {
    public static final C0U1 A0B = C48871NcS.A00;
    public ServiceConnection A00;
    public IBinder A01;
    public final Context A02;
    public final MutableLiveData A03;
    public final MutableLiveData A04;
    public final MutableLiveData A05;
    public final MutableLiveData A06;
    public final FBPaymentServiceAddressCallback A07;
    public final FBPaymentServiceCardDetailsCallback A08;
    public final FBPaymentServiceContactCallback A09;
    public final ArrayList A0A;

    public NE0(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A0A = AbstractC16250gj.A1D("https://www.facebook.com/basiccard");
        this.A05 = new C45039LLh(this);
        this.A06 = new C45039LLh(this);
        this.A04 = new C45039LLh(this);
        this.A08 = new W3CClient$fbPaymentServiceCardDetailsCallback$1(this);
        this.A09 = new W3CClient$fbPaymentServiceContactCallback$1(this);
        this.A07 = new W3CClient$fbPaymentServiceAddressCallback$1(this);
        this.A03 = new C45038LLg(this);
    }
}
