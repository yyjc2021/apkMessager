package p000X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Osp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51413Osp extends ViewModel {
    public static final CKN A0B = CKN.A07;
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public C273418w A04;
    public C273418w A05;
    public C41668JlR A06;
    public String A07;
    public Function0 A08;
    public boolean A09;
    public boolean A0A;

    public final void A00() {
        C41668JlR c41668JlR = this.A06;
        if (c41668JlR != null) {
            c41668JlR.A01();
        }
        AbstractC22357AkI.A0G(this.A04).A00(this.A00, true);
    }

    public final void A01(CKN ckn) {
        AbstractC22357AkI.A0G(this.A04).A00(this.A01, ckn);
    }

    public final void A02(Integer num) {
        AbstractC22357AkI.A0G(this.A04).A00(this.A02, Integer.valueOf(C18P.A03(num)));
    }

    public final void A03(Integer num, String str, Function0 function0, boolean z, boolean z2) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A05);
        C41668JlR c41668JlR = this.A06;
        if (c41668JlR != null) {
            c41668JlR.A01();
        }
        C41668JlR c41668JlR2 = this.A06;
        if (c41668JlR2 != null) {
            c41668JlR2.A00 = null;
        }
        this.A07 = str;
        this.A09 = z;
        this.A08 = function0;
        this.A06 = new C41668JlR();
        this.A0A = z2;
        A01(A0B);
        A02(num);
        A04(false);
        AbstractC22357AkI.A0G(this.A04).A00(this.A00, false);
    }

    public final void A04(boolean z) {
        AbstractC22357AkI.A0G(this.A04).A00(this.A03, Boolean.valueOf(z));
    }
}
