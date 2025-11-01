package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.LLp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45047LLp extends ViewModel {
    public Bundle A00;
    public LiveData A01;
    public MediatorLiveData A02;
    public MediatorLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public LLs A06;

    public static String A00(C45047LLp c45047LLp) {
        String string = c45047LLp.A00.getString("PAYMENT_TYPE");
        return TextUtils.isEmpty(string) ? "fbpay_hub" : string;
    }
}
