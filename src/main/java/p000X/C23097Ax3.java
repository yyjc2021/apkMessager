package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ax3 */
/* loaded from: classes6.dex */
public final class C23097Ax3 extends AndroidViewModel {
    public FbUserSession A00;
    public BRG A01;
    public String A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final CVS A07;
    public final C0WC A08;
    public final C0WC A09;
    public final C0WC A0A;
    public final C0WC A0B;
    public final C0WC A0C;
    public final C0WC A0D;
    public final C0WF A0E;
    public final C0WF A0F;
    public final C0WF A0G;
    public final C0WF A0H;
    public final C0WF A0I;
    public final C0WF A0J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23097Ax3(Application application) {
        super(application);
        C24750yX.A0G(application, 1);
        C273418w c273418wA00 = C273318u.A00(82663);
        this.A03 = c273418wA00;
        this.A04 = C273318u.A00(82662);
        C27457CvR c27457CvR = (C27457CvR) C273418w.A0D(c273418wA00);
        C26454Cdl c26454Cdl = (C26454Cdl) C273418w.A0D(this.A04);
        C24750yX.A0G(c26454Cdl, 1);
        CRM crm = new CRM();
        crm.A00 = c26454Cdl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(c27457CvR, 1);
        CVS cvs = new CVS();
        cvs.A02 = c27457CvR;
        cvs.A01 = crm;
        cvs.A00 = new C4W(null);
        C17700kr c17700kr = C17700kr.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(c17700kr);
        cvs.A05 = c0vwA00;
        cvs.A04 = AbstractC22355AkG.A0c(new C22380Akg(cvs, null, 6), C22440Alf.A00(cvs, new C22479AmJ(new C07400Ar(new C22380Akg(c0vwA00, (InterfaceC09350Kg) null, 5, 42)), 14), 18));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = cvs;
        this.A06 = C273518x.A00(82703);
        this.A05 = C27791Ba.A00(AbstractC22353AkE.A08(application), 81944);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BSk(5, false, false, false));
        this.A09 = c0vwA10;
        this.A0F = AbstractC22352AkD.A0z(c0vwA10);
        C0VW c0vwA102 = AbstractC22352AkD.A10(new C23962BSz(null, 6));
        this.A0B = c0vwA102;
        this.A0H = AbstractC22352AkD.A0z(c0vwA102);
        C0VW c0vwA002 = AbstractC07270Ab.A00(C25689C4k.A00);
        this.A0D = c0vwA002;
        this.A0J = AbstractC22352AkD.A0z(c0vwA002);
        C0VW c0vwA003 = AbstractC07270Ab.A00(c17700kr);
        this.A0A = c0vwA003;
        this.A0G = AbstractC22352AkD.A0z(c0vwA003);
        C0VW c0vwA16 = AbstractC22357AkI.A16(false);
        this.A08 = c0vwA16;
        this.A0E = AbstractC22352AkD.A0z(c0vwA16);
        C0VW c0vwA103 = AbstractC22352AkD.A10("");
        this.A0C = c0vwA103;
        this.A0I = AbstractC22352AkD.A0z(c0vwA103);
        C22589Ao8.A09(this, ViewModelKt.getViewModelScope(this), 0);
    }
}
