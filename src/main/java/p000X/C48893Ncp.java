package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import java.util.concurrent.Executor;

/* renamed from: X.Ncp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48893Ncp implements Observer {

    /* renamed from: $t */
    public final int f2864$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public C48893Ncp(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, int i) {
        this.f2864$t = i;
        this.A00 = obj5;
        this.A02 = obj2;
        this.A06 = str;
        this.A03 = obj4;
        this.A01 = obj;
        this.A04 = obj6;
        this.A05 = obj3;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Throwable {
        int i;
        Object obj2;
        C48701NLn c48701NLn;
        NPO npo = (NPO) obj;
        if (this.f2864$t != 0) {
            if (NPO.A07(npo)) {
                AbstractC44810L6p.A19(this, this.A02);
                ((NLX) this.A00).A06.execute(new OCV(this, npo));
                return;
            } else {
                if (NPO.A05(npo)) {
                    AbstractC44810L6p.A19(this, this.A02);
                    NLX.A02((OVC) this.A04, (NLX) this.A00, null, npo.A02, (Executor) this.A01);
                    return;
                }
                return;
            }
        }
        Throwable th = npo.A02;
        boolean z = th instanceof OKA;
        if (!z || ((i = ((OKA) th).code) != 7 && i != 9 && i != 13)) {
            if (z && ((OKA) th).code == 104) {
                return;
            }
            ((LiveData) this.A05).postValue(npo);
            return;
        }
        AbstractC44810L6p.A19(this, this.A02);
        NNO nno = (NNO) this.A00;
        ND8 nd8 = (ND8) nno.A02.A04.getValue();
        if (nd8 != null && (obj2 = nd8.A01) != null && (c48701NLn = ((C48371N0o) obj2).A03) != null) {
            c48701NLn.A01();
        }
        String str = this.A06;
        NNO.A00((C0L8) this.A01, (MediatorLiveData) this.A05, (MPX) this.A03, nno, this.A04, str);
    }
}
