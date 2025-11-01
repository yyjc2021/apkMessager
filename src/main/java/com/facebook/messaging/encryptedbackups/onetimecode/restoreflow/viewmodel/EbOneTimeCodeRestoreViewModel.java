package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.SavedStateHandle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.Lce;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26031CPa;
import p000X.AbstractC42681u7;
import p000X.AbstractC42901uW;
import p000X.AbstractC43261vF;
import p000X.AbstractC43451vZ;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22378Ake;
import p000X.C22388Ako;
import p000X.C22438Alc;
import p000X.C22458Aly;
import p000X.C22I;
import p000X.C24750yX;
import p000X.C25676C3j;
import p000X.C25677C3k;
import p000X.C273418w;
import p000X.C27850D9t;
import p000X.C27990DHm;
import p000X.C29007Dkx;
import p000X.C29306DqV;
import p000X.C3T;
import p000X.C56253Rz5;
import p000X.C5LH;
import p000X.C5LI;
import p000X.C93844aN;
import p000X.CPZ;
import p000X.DkY;
import p000X.E3Y;
import p000X.EnumC118325hV;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC89424Fb;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbOneTimeCodeRestoreViewModel extends AndroidViewModel {
    public long A00;
    public Application A01;
    public SavedStateHandle A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C27850D9t A0C;
    public String A0D;
    public WeakReference A0E;
    public AtomicReference A0F;
    public InterfaceC12030Wt A0G;
    public C0WC A0H;
    public C0WC A0I;
    public C0WC A0J;
    public C0WC A0K;
    public C0WC A0L;
    public C0WC A0M;
    public C0WC A0N;
    public C0WC A0O;
    public C0WC A0P;
    public C0WC A0Q;
    public C0WC A0R;
    public C0WC A0S;
    public C0WC A0T;
    public InterfaceC12090Wz A0U;
    public C0WF A0V;
    public C0WF A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel, InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq) {
        C29007Dkx c29007Dkx;
        InterfaceC89424Fb interfaceC89424Fb;
        if (C29007Dkx.A03(14, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(ebOneTimeCodeRestoreViewModel, interfaceC09350Kg, 14);
            }
        }
        Object obj = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            long j = ebOneTimeCodeRestoreViewModel.A00;
            C29007Dkx.A00(ebOneTimeCodeRestoreViewModel, interfaceC43091uq, c29007Dkx, 1);
            interfaceC89424Fb = interfaceC43091uq;
            if (AbstractC43451vZ.A01(c29007Dkx, j) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            InterfaceC89424Fb interfaceC89424Fb2 = (InterfaceC89424Fb) c29007Dkx.A02;
            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) c29007Dkx.A01;
            C0AX.A01(obj);
            interfaceC89424Fb = interfaceC89424Fb2;
        }
        AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_TIMEOUT");
        ViewState.Error error = new ViewState.Error(C0RG.A0j);
        C29007Dkx.A02(c29007Dkx, 2);
        if (interfaceC89424Fb.Cuo(error, c29007Dkx) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static final void A01(ViewState viewState, EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel) {
        C0WC c0wc = ebOneTimeCodeRestoreViewModel.A0L;
        Object value = c0wc.getValue();
        c0wc.D60(viewState);
        if (!C24750yX.areEqual(viewState, ViewState.Success.A00)) {
            C0WC c0wc2 = ebOneTimeCodeRestoreViewModel.A0H;
            c0wc2.D60(AbstractC22360AkL.A0m(c0wc2.getValue()));
        } else {
            if (C24750yX.areEqual(viewState, value)) {
                return;
            }
            AbstractC22361AkM.A1C(ebOneTimeCodeRestoreViewModel.A05, ebOneTimeCodeRestoreViewModel.A0Z ? EnumC25999CMt.A0L : EnumC25999CMt.A0Y);
        }
    }

    public static final void A02(EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel, Function0 function0, Function1 function1) {
        AbstractC42681u7.A02(null, null, new C22378Ake(function0, function1, ebOneTimeCodeRestoreViewModel, (InterfaceC09350Kg) null, 5), AbstractC22361AkM.A0w(ebOneTimeCodeRestoreViewModel), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:28:0x00a8, B:36:0x00e5], limit reached: 47 */
    /* JADX WARN: Path cross not found for [B:36:0x00e5, B:28:0x00a8], limit reached: 47 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0101 -> B:14:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        DkY dkY;
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel;
        int iA1U;
        boolean zA1a;
        InterfaceC12030Wt interfaceC12030Wt;
        C3T c3t;
        C93844aN c93844aN;
        if (interfaceC09350Kg instanceof DkY) {
            dkY = (DkY) interfaceC09350Kg;
            int i = dkY.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dkY.label = i - Integer.MIN_VALUE;
            } else {
                dkY = new DkY(this, interfaceC09350Kg);
            }
        }
        Object objA01 = dkY.result;
        C0AY c0ay = C0AY.A02;
        int i2 = dkY.label;
        if (i2 == 0) {
            C0AX.A01(objA01);
            this.A02.set("keyCheckAllowEnterCode", true);
            ebOneTimeCodeRestoreViewModel = this;
        } else if (i2 == 1) {
            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) dkY.L$0;
            C0AX.A01(objA01);
            zA1a = AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel.A0M);
            C5LH c5lh = (C5LH) C273418w.A0D(ebOneTimeCodeRestoreViewModel.A08);
            EnumC118325hV enumC118325hV = EnumC118325hV.A03;
            C22I c22iA00 = C22I.A00();
            C5LI c5li = c5lh.A02;
            Integer numValueOf = Integer.valueOf(enumC118325hV.f384id);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c5li, 2);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C56253Rz5(14, c5li, numValueOf, mailboxFutureImplA04));
            C22388Ako.A04(mailboxFutureImplA04, c22iA00, 9);
            dkY.L$0 = ebOneTimeCodeRestoreViewModel;
            dkY.Z$0 = zA1a;
            dkY.label = 2;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA00, dkY);
            if (objA01 == c0ay) {
                return c0ay;
            }
            if (objA01 instanceof C93844aN) {
            }
            if (!zA1a) {
                AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_DEVICE_LIST_AUTO_NAVIGATE_ENTER_CODE");
                interfaceC12030Wt = ebOneTimeCodeRestoreViewModel.A0G;
                EnumC26000CMu enumC26000CMu = EnumC26000CMu.A0H;
                C25676C3j c25676C3j = new C25676C3j();
                c25676C3j.A00 = enumC26000CMu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3t = new C3T();
                c3t.A00 = c25676C3j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                dkY.L$0 = ebOneTimeCodeRestoreViewModel;
                dkY.I$0 = iA1U;
                dkY.label = 3;
                if (interfaceC12030Wt.emit(c3t, dkY) == c0ay) {
                }
            }
            AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel.A0M, AnonymousClass001.A1N(iA1U));
            dkY.L$0 = ebOneTimeCodeRestoreViewModel;
            dkY.label = 4;
            if (AbstractC22357AkI.A0m(dkY) == c0ay) {
            }
        } else if (i2 == 2) {
            zA1a = dkY.Z$0;
            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) dkY.L$0;
            C0AX.A01(objA01);
            iA1U = ((objA01 instanceof C93844aN) || (c93844aN = (C93844aN) objA01) == null) ? 0 : AnonymousClass001.A1U(c93844aN.A00);
            if (!zA1a && iA1U != 0) {
                AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_DEVICE_LIST_AUTO_NAVIGATE_ENTER_CODE");
                interfaceC12030Wt = ebOneTimeCodeRestoreViewModel.A0G;
                EnumC26000CMu enumC26000CMu2 = EnumC26000CMu.A0H;
                C25676C3j c25676C3j2 = new C25676C3j();
                c25676C3j2.A00 = enumC26000CMu2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3t = new C3T();
                c3t.A00 = c25676C3j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                dkY.L$0 = ebOneTimeCodeRestoreViewModel;
                dkY.I$0 = iA1U;
                dkY.label = 3;
                if (interfaceC12030Wt.emit(c3t, dkY) == c0ay) {
                    return c0ay;
                }
            }
            AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel.A0M, AnonymousClass001.A1N(iA1U));
            dkY.L$0 = ebOneTimeCodeRestoreViewModel;
            dkY.label = 4;
            if (AbstractC22357AkI.A0m(dkY) == c0ay) {
            }
        } else if (i2 == 3) {
            iA1U = dkY.I$0;
            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) dkY.L$0;
            C0AX.A01(objA01);
            AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel.A0M, AnonymousClass001.A1N(iA1U));
            dkY.L$0 = ebOneTimeCodeRestoreViewModel;
            dkY.label = 4;
            if (AbstractC22357AkI.A0m(dkY) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 4) {
                throw AnonymousClass001.A0N();
            }
            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) dkY.L$0;
            C0AX.A01(objA01);
        }
        if (AbstractC42901uW.A04(dkY.getContext()) || !C18O.A1Y(ebOneTimeCodeRestoreViewModel.A02.get("keyCheckAllowEnterCode"), true)) {
            return C0Es.A00;
        }
        dkY.L$0 = ebOneTimeCodeRestoreViewModel;
        dkY.label = 1;
        if (AbstractC43261vF.A00(dkY) == c0ay) {
            return c0ay;
        }
        zA1a = AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel.A0M);
        C5LH c5lh2 = (C5LH) C273418w.A0D(ebOneTimeCodeRestoreViewModel.A08);
        EnumC118325hV enumC118325hV2 = EnumC118325hV.A03;
        C22I c22iA002 = C22I.A00();
        C5LI c5li2 = c5lh2.A02;
        Integer numValueOf2 = Integer.valueOf(enumC118325hV2.f384id);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c5li2, 2);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A19(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C56253Rz5(14, c5li2, numValueOf2, mailboxFutureImplA042));
        C22388Ako.A04(mailboxFutureImplA042, c22iA002, 9);
        dkY.L$0 = ebOneTimeCodeRestoreViewModel;
        dkY.Z$0 = zA1a;
        dkY.label = 2;
        objA01 = CompletableFutureExtensionsKt.A01(c22iA002, dkY);
        if (objA01 == c0ay) {
        }
        if (objA01 instanceof C93844aN) {
        }
        if (!zA1a) {
        }
        AbstractC22355AkG.A1W(ebOneTimeCodeRestoreViewModel.A0M, AnonymousClass001.A1N(iA1U));
        dkY.L$0 = ebOneTimeCodeRestoreViewModel;
        dkY.label = 4;
        if (AbstractC22357AkI.A0m(dkY) == c0ay) {
        }
        if (AbstractC42901uW.A04(dkY.getContext())) {
        }
        return C0Es.A00;
    }

    public final void A04() {
        AbstractC22356AkH.A0T(this.A09).A08("OTC_VIEW_ALL_DEVICES_SCREEN_DISMISS_HALF_SHEET");
        AbstractC22356AkH.A1U(this.A0I, C18N.A0g());
    }

    public final void A05() {
        Lce.Content content;
        if (!this.A0Y) {
            AbstractC22356AkH.A1U(this.A0S, true);
        }
        Object value = this.A0J.getValue();
        if (!(value instanceof Lce.Content) || (content = (Lce.Content) value) == null || content.A00 == null) {
            return;
        }
        A08(true);
    }

    public final void A06() {
        C0WC c0wc = this.A0I;
        Boolean boolA0K = AnonymousClass001.A0K();
        C0VW.A00(null, boolA0K, (C0VW) c0wc);
        Lce lce = (Lce) this.A0J.getValue();
        if (lce instanceof Lce.Content) {
            List list = (List) ((Lce.Content) lce).A00;
            AbstractC22352AkD.A1W(this.A0I, null, boolA0K);
            if (list.isEmpty()) {
                AbstractC22356AkH.A0T(this.A09).A08("OTC_VIEW_ALL_DEVICES_SCREEN_EMPTY_LIST");
                return;
            }
            return;
        }
        if ((lce instanceof Lce.Failure) || lce == null) {
            A02(this, C29306DqV.A00, E3Y.A00(this, 9));
        } else if (!lce.equals(Lce.Loading.A00)) {
            throw C18N.A16();
        }
    }

    public final void A07(AbstractC26031CPa abstractC26031CPa) {
        if (abstractC26031CPa == null) {
            throw C18N.A0j();
        }
        A04();
        AbstractC22356AkH.A0T(this.A09).A08("OTC_VIEW_ALL_DEVICES_SECONDARY_ACTION");
        CPZ cpzA02 = this.A0C.A02(abstractC26031CPa, false);
        if (cpzA02 instanceof C25677C3k) {
            AbstractC22356AkH.A0T(this.A09).A08("RESTORE_OPEN_HELP_CENTER");
        }
        AbstractC22352AkD.A1W(this.A0I, null, false);
        C22458Aly.A03(cpzA02, this, AbstractC22361AkM.A0w(this), 15);
    }

    public final void A08(boolean z) {
        C22438Alc.A00(this, AbstractC22355AkG.A0z(this.A0S, AnonymousClass001.A0K()), AbstractC22361AkM.A0w(this), 14, z);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        ((C5LH) C273418w.A0D(this.A08)).A00(EnumC118325hV.A03, C0RG.A00, AbstractC22361AkM.A0s(this.A0B)).A04(C27990DHm.A00);
    }
}
