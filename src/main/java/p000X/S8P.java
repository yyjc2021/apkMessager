package p000X;

import android.content.DialogInterface;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final class S8P extends ViewModel {
    public DialogInterface.OnClickListener A02;
    public C57134Sfy A03;
    public AbstractC57294Skh A04;
    public C58563TSr A05;
    public C46883MUi A06;
    public TCM A07;
    public MutableLiveData A08;
    public MutableLiveData A09;
    public MutableLiveData A0A;
    public MutableLiveData A0B;
    public MutableLiveData A0C;
    public MutableLiveData A0D;
    public MutableLiveData A0E;
    public MutableLiveData A0F;
    public CharSequence A0G;
    public Executor A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0M;
    public boolean A0N;
    public int A00 = 0;
    public boolean A0L = true;
    public int A01 = 0;

    public static void A00(MutableLiveData mutableLiveData, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mutableLiveData.setValue(obj);
        } else {
            mutableLiveData.postValue(obj);
        }
    }

    public void A01(int i) {
        MutableLiveData mutableLiveDataA0A = this.A0C;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            this.A0C = mutableLiveDataA0A;
        }
        A00(mutableLiveDataA0A, Integer.valueOf(i));
    }

    public void A02(CharSequence charSequence) {
        MutableLiveData mutableLiveDataA0A = this.A0B;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            this.A0B = mutableLiveDataA0A;
        }
        A00(mutableLiveDataA0A, charSequence);
    }

    public void A03(boolean z) {
        MutableLiveData mutableLiveDataA0A = this.A0F;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            this.A0F = mutableLiveDataA0A;
        }
        A00(mutableLiveDataA0A, Boolean.valueOf(z));
    }
}
