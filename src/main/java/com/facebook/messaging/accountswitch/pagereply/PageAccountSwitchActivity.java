package com.facebook.messaging.accountswitch.pagereply;

import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC187008qz;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44809L6o;
import p000X.AbstractC63092tJ;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C06I;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C125865w9;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CL;
import p000X.C1GO;
import p000X.C23A;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C29131Ht;
import p000X.C2AO;
import p000X.C30721Ph;
import p000X.C30781Pp;
import p000X.C31833Eu8;
import p000X.C31993Ewx;
import p000X.C34002Fzp;
import p000X.C34155G9s;
import p000X.C34643Gcv;
import p000X.C34650Gd2;
import p000X.C34653Gd5;
import p000X.C34654Gd6;
import p000X.C34978GiW;
import p000X.C34981GiZ;
import p000X.C34982Gia;
import p000X.C36453HTn;
import p000X.C3MG;
import p000X.C40051os;
import p000X.C41681s6;
import p000X.C48c;
import p000X.C51672Qp;
import p000X.C62112rg;
import p000X.C79183m8;
import p000X.C85323yF;
import p000X.C85343yH;
import p000X.C93784aG;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.EEG;
import p000X.EGU;
import p000X.EZ5;
import p000X.EnumC32451FKt;
import p000X.EnumC37701k2;
import p000X.FhJ;
import p000X.GB7;
import p000X.GRP;
import p000X.GUS;
import p000X.H9U;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC36335HOk;
import p000X.InterfaceC36412HRm;
import p000X.ViewOnClickListenerC34502Gaa;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PageAccountSwitchActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public static final List A0W = AbstractC16250gj.A1H(EnumC32451FKt.A05, EnumC32451FKt.A04);
    public BlueServiceOperationFactory A00;
    public C85343yH A01;
    public MessengerAccountInfo A02;
    public C34650Gd2 A03;
    public C34653Gd5 A04;
    public C34654Gd6 A05;
    public MessengerAccountSwitchUiInfo A06;
    public C3MG A07;
    public C93784aG A08;
    public MigColorScheme A09;
    public C36453HTn A0A;
    public String A0B;
    public String A0C;
    public InterfaceC12750aj A0D;
    public C34002Fzp A0E;
    public GB7 A0F;
    public C34643Gcv A0G;
    public C125865w9 A0H;
    public final FbUserSession A0J = AbstractC22361AkM.A0B(this);
    public final C34155G9s A0R = (C34155G9s) C272118f.A01(98400);
    public final C2AO A0Q = (C2AO) C272118f.A01(66068);
    public final C30781Pp A0I = (C30781Pp) C272118f.A01(67075);
    public final FbSharedPreferences A0S = C18P.A0W();
    public final C0NH A0K = C18P.A0O();
    public final C06I A0T = AbstractC22359AkK.A0q();
    public final C29131Ht A0O = (C29131Ht) C272118f.A01(16545);
    public final C40051os A0P = (C40051os) C272118f.A01(68083);
    public final C51672Qp A0V = (C51672Qp) C272118f.A01(16791);
    public final FhJ A0U = (FhJ) C272118f.A01(101193);
    public final C85323yF A0L = (C85323yF) C272118f.A01(98427);
    public final InterfaceC36412HRm A0M = (InterfaceC36412HRm) C272118f.A01(98432);
    public final InterfaceC36335HOk A0N = new C34981GiZ(this);

    public static final EEG A1A(String str) {
        if (str.length() != 0) {
            for (EEG eeg : EEG.values()) {
                String str2 = eeg.sourceName;
                if (str2 != null && str2.equalsIgnoreCase(str)) {
                    return eeg;
                }
            }
        }
        return EEG.A0Z;
    }

    public static final MessengerAccountInfo A1B(PageAccountSwitchActivity pageAccountSwitchActivity, String str) {
        Object next;
        Iterator itA14 = ECH.A14(pageAccountSwitchActivity.A0M);
        while (true) {
            if (!itA14.hasNext()) {
                next = null;
                break;
            }
            next = itA14.next();
            MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) next;
            if (str.equals(messengerAccountInfo.A0A) && messengerAccountInfo.A04 != null) {
                break;
            }
        }
        return (MessengerAccountInfo) next;
    }

    public static final void A1C(AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult, PageAccountSwitchActivity pageAccountSwitchActivity) {
        String str;
        String strA00;
        GB7 gb7 = pageAccountSwitchActivity.A0F;
        if (gb7 == null) {
            str = "postLogoutHelper";
        } else {
            gb7.A00(accountSwitchingAuthenticationResult, pageAccountSwitchActivity.A0J, pageAccountSwitchActivity.A02, pageAccountSwitchActivity.A0B);
            MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = pageAccountSwitchActivity.A06;
            if ((messengerAccountSwitchUiInfo != null ? messengerAccountSwitchUiInfo.A00() : null) != EnumC32451FKt.A02) {
                C29131Ht.A00(pageAccountSwitchActivity.A0O, "login_start");
                C40051os c40051os = pageAccountSwitchActivity.A0P;
                String str2 = pageAccountSwitchActivity.A0C;
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (str2 != null) {
                    if (C24750yX.areEqual(A1A(str2).destinationName, C0RG.A00.intValue() != 0 ? "threadview" : "inbox")) {
                        C273418w.A0G(c40051os.A03);
                        c40051os.A09(531045818);
                        c40051os.A0D(jUptimeMillis);
                        QuickPerformanceLogger quickPerformanceLoggerA04 = AbstractC63092tJ.A04(c40051os);
                        Integer num = ((AbstractC63092tJ) c40051os).A02;
                        if (num == null) {
                            throw AnonymousClass001.A0O();
                        }
                        MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA04.withMarker(num.intValue());
                        markerEditorWithMarker.annotate(C18M.A00(1236), true);
                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c40051os.A01);
                        if (C1GO.A04()) {
                            strA00 = C18M.A00(1325);
                        } else {
                            c0m4A0I.get();
                            if (C1GO.A05()) {
                                strA00 = "first_run_on_upgrade";
                            }
                            markerEditorWithMarker.markerEditingCompleted();
                            c40051os.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                            c40051os.A0M("thread_list");
                        }
                        markerEditorWithMarker.annotate("app_run_state", strA00);
                        markerEditorWithMarker.markerEditingCompleted();
                        c40051os.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                        c40051os.A0M("thread_list");
                    }
                }
            }
            C34643Gcv c34643Gcv = pageAccountSwitchActivity.A0G;
            if (c34643Gcv != null) {
                C34982Gia c34982Gia = new C34982Gia(pageAccountSwitchActivity);
                C273418w.A0J(c34643Gcv.A01, new EZ5(c34982Gia, 7), ECG.A09(ECH.A0A(c34643Gcv.A00).newInstance_DEPRECATED("login", C18N.A0G(), 1, CallerContext.A06(C34643Gcv.class)), true));
                return;
            }
            str = "silentLoginHelper";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A1D(MessengerAccountInfo messengerAccountInfo, PageAccountSwitchActivity pageAccountSwitchActivity, EnumC32451FKt enumC32451FKt) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String str = messengerAccountInfo.A05;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = messengerAccountInfo.A0A;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        pageAccountSwitchActivity.A06 = new MessengerAccountSwitchUiInfo(enumC32451FKt, str, messengerAccountInfo.A06, str2, AbstractC93764aE.A0e("targetAccountType", hashSetA0x, hashSetA0x));
    }

    public static final void A1E(PageAccountSwitchActivity pageAccountSwitchActivity, String str) {
        C29131Ht c29131Ht = pageAccountSwitchActivity.A0O;
        if (c29131Ht.A00 != 0) {
            ECF.A0y(c29131Ht.A03).flowEndFail(c29131Ht.A00, "completion_failure", str);
            c29131Ht.A00 = 0L;
        }
        C40051os c40051os = pageAccountSwitchActivity.A0P;
        FbUserSession fbUserSession = pageAccountSwitchActivity.A0J;
        c40051os.A0I("ACCOUNT_SWITCH_FAILED");
        if (pageAccountSwitchActivity.A07 == null) {
            C24750yX.A0O("filtersLogger");
            throw C0RU.createAndThrow();
        }
        C3MG.A01(fbUserSession, pageAccountSwitchActivity.A0C, "completion_failure", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A1F(PageAccountSwitchActivity pageAccountSwitchActivity, Throwable th) {
        Throwable th2;
        ApiErrorResult apiErrorResult;
        String str;
        String str2;
        ServiceException serviceExceptionA00 = ServiceException.A00(th);
        pageAccountSwitchActivity.getResources();
        GUS gusA00 = null;
        MigColorScheme migColorScheme = pageAccountSwitchActivity.A09;
        if (migColorScheme == null) {
            str = "colorScheme";
        } else {
            int iAjy = migColorScheme.Ajy();
            if (!AbstractC44809L6o.A00(6).equals(pageAccountSwitchActivity.A0B) || (str2 = pageAccountSwitchActivity.A0C) == null || !C24750yX.areEqual(EEG.A0U.sourceName, str2)) {
                if (serviceExceptionA00 != null) {
                    OperationResult operationResult = serviceExceptionA00.result;
                    if ((operationResult != null ? operationResult.errorCode : null) == EnumC37701k2.HTTP_400_AUTHENTICATION || (operationResult != null && (th2 = operationResult.errorThrowable) != null && (th2 instanceof C79183m8) && (apiErrorResult = ((C79183m8) th2).result) != null && apiErrorResult.A00() == 190)) {
                        gusA00 = GUS.A00(pageAccountSwitchActivity, 4);
                    }
                }
                C125865w9 c125865w9 = pageAccountSwitchActivity.A0H;
                if (c125865w9 != null) {
                    c125865w9.A02(new GRP(pageAccountSwitchActivity, gusA00, serviceExceptionA00, null, null, iAjy));
                    String str3 = pageAccountSwitchActivity.A0B;
                    String str4 = pageAccountSwitchActivity.A0C;
                    if (str4 == null) {
                        str4 = StrictModeDI.empty;
                    }
                    pageAccountSwitchActivity.A0K.DBK("PageAccountSwitchActivity", AbstractC10760Rg.A0b(str3, str4, ','), th, 1);
                    return;
                }
                str = "errorDialogs";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0216  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String str;
        String str2;
        String str3;
        boolean z;
        String str4;
        String str5;
        C51672Qp c51672Qp;
        C62112rg c62112rgA0A;
        super.A31(bundle);
        this.A04 = (C34653Gd5) AbstractC272018e.A07(this, 101190);
        this.A05 = (C34654Gd6) AbstractC272018e.A07(this, 101191);
        this.A03 = (C34650Gd2) AbstractC272018e.A07(this, 101189);
        this.A0G = (C34643Gcv) AbstractC272018e.A07(this, 101192);
        this.A0F = (GB7) AbstractC272018e.A05(101302);
        this.A09 = AbstractC93754aD.A0Y(this);
        this.A0E = (C34002Fzp) AbstractC272018e.A05(101319);
        this.A00 = AbstractC22359AkK.A0J();
        this.A01 = (C85343yH) AbstractC272018e.A05(98431);
        this.A07 = (C3MG) AbstractC272018e.A05(69162);
        this.A0H = (C125865w9) C28231Dh.A01(this, 49309);
        this.A0D = EGU.A00(this, 0);
        FbUserSession fbUserSession = this.A0J;
        this.A0A = (C36453HTn) AbstractC29061Hl.A06(fbUserSession, 115244);
        this.A08 = AbstractC22358AkJ.A0l();
        AbstractC272018e.A05(66038);
        if (getIntent() == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = (MessengerAccountSwitchUiInfo) getIntent().getParcelableExtra("target_account_ui_info");
        this.A06 = messengerAccountSwitchUiInfo;
        if (messengerAccountSwitchUiInfo == null) {
            C18960nH.A0G("PageAccountSwitchActivity", "Target Account UI Info is null during page account switch.");
        }
        this.A02 = (MessengerAccountInfo) getIntent().getParcelableExtra("current_account_info");
        FbSharedPreferences fbSharedPreferences = this.A0S;
        this.A0C = fbSharedPreferences.BGH(C30721Ph.A02);
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo2 = this.A06;
        if (messengerAccountSwitchUiInfo2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A06 = messengerAccountSwitchUiInfo2;
        String str6 = messengerAccountSwitchUiInfo2.A00() == EnumC32451FKt.A03 ? messengerAccountSwitchUiInfo2.A04 : null;
        TraceLogger.broadcastEvent(10000008, 0, null);
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo3 = this.A06;
        if ((messengerAccountSwitchUiInfo3 != null ? messengerAccountSwitchUiInfo3.A00() : null) != EnumC32451FKt.A02) {
            C29131Ht c29131Ht = this.A0O;
            String str7 = this.A0C;
            if (str6 == null || str7 == null) {
                z = false;
                c29131Ht.A01 = z;
                if (str7 != null) {
                    str7 = XplatRemoteAsset.UNKNOWN;
                } else {
                    int iOrdinal = A1A(str7).ordinal();
                    if (iOrdinal == 8) {
                        str7 = "long_press";
                    } else if (iOrdinal == 27) {
                        str7 = "notification";
                    }
                }
                C0M4 c0m4 = c29131Ht.A03;
                c29131Ht.A00 = ECF.A0y(c0m4).generateNewFlowId(c29131Ht.A01 ? 531050074 : 531049674);
                C18O.A1I(ECF.A0y(c0m4), str7, c29131Ht.A00, true);
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                str4 = fbUserSessionImpl.A04 ? null : fbUserSessionImpl.A00;
                str5 = C1CL.A01(fbUserSession).mUserId;
                if (str5 != null) {
                    ECF.A0y(c0m4).flowAnnotate(c29131Ht.A00, "admin_id", str5);
                }
                if (str4 != null) {
                    ECF.A0y(c0m4).flowAnnotate(c29131Ht.A00, "current_page_id", str4);
                }
                if (str6 != null) {
                    ECF.A0y(c0m4).flowAnnotate(c29131Ht.A00, "target_page_id", str6);
                }
                UserFlowLogger userFlowLoggerA0y = ECF.A0y(c0m4);
                long j = c29131Ht.A00;
                c29131Ht.A02.get();
                userFlowLoggerA0y.flowAnnotate(j, "is_msys_enabled", true);
                c51672Qp = this.A0V;
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1632));
                if (c51672Qp.A00 != null && ((C51672Qp.A01(c51672Qp) || C51672Qp.A00(c51672Qp)) && c62112rgA0A.isSampled())) {
                    AbstractC93734aB.A1M(c62112rgA0A, c51672Qp.A01);
                    c62112rgA0A.A7f("page_id", c51672Qp.A00);
                    c62112rgA0A.A6Z("extra_data", null);
                    c62112rgA0A.Beo();
                }
                c51672Qp.A00 = null;
                c51672Qp.A01 = null;
            } else {
                z = true;
                if (!A1A(str7).destinationName.equals(C0RG.A01.intValue() != 0 ? "threadview" : "inbox")) {
                }
                c29131Ht.A01 = z;
                if (str7 != null) {
                }
                C0M4 c0m42 = c29131Ht.A03;
                c29131Ht.A00 = ECF.A0y(c0m42).generateNewFlowId(c29131Ht.A01 ? 531050074 : 531049674);
                C18O.A1I(ECF.A0y(c0m42), str7, c29131Ht.A00, true);
                FbUserSessionImpl fbUserSessionImpl2 = (FbUserSessionImpl) fbUserSession;
                if (fbUserSessionImpl2.A04) {
                }
                str5 = C1CL.A01(fbUserSession).mUserId;
                if (str5 != null) {
                }
                if (str4 != null) {
                }
                if (str6 != null) {
                }
                UserFlowLogger userFlowLoggerA0y2 = ECF.A0y(c0m42);
                long j2 = c29131Ht.A00;
                c29131Ht.A02.get();
                userFlowLoggerA0y2.flowAnnotate(j2, "is_msys_enabled", true);
                c51672Qp = this.A0V;
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1632));
                if (c51672Qp.A00 != null) {
                    AbstractC93734aB.A1M(c62112rgA0A, c51672Qp.A01);
                    c62112rgA0A.A7f("page_id", c51672Qp.A00);
                    c62112rgA0A.A6Z("extra_data", null);
                    c62112rgA0A.Beo();
                }
                c51672Qp.A00 = null;
                c51672Qp.A01 = null;
            }
        }
        boolean zA1O = C18P.A1O();
        FbUserSessionImpl fbUserSessionImpl3 = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl3.A04 && zA1O) {
            C48c c48cEdit = fbSharedPreferences.edit();
            C28051Cd c28051CdA0S = C18N.A0S(C23A.A0K, fbUserSessionImpl3.A00);
            C24750yX.A0C(c28051CdA0S);
            c48cEdit.CkB(c28051CdA0S, System.currentTimeMillis());
            c48cEdit.commit();
        }
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo4 = this.A06;
        if (messengerAccountSwitchUiInfo4 == null || (str3 = messengerAccountSwitchUiInfo4.A04) == null || str3.length() == 0) {
            C29131Ht c29131Ht2 = this.A0O;
            if (c29131Ht2.A00 != 0) {
                ECF.A0y(c29131Ht2.A03).flowEndFail(c29131Ht2.A00, "missing_info", "Missing target account info.");
                c29131Ht2.A00 = 0L;
            }
            if (this.A07 == null) {
                C24750yX.A0O("filtersLogger");
                throw C0RU.createAndThrow();
            }
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C3MG.A01(fbUserSession, this.A0C, "missing_info", "Missing target account info.");
        }
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo5 = this.A06;
        H9U h9u = new H9U(this);
        if (messengerAccountSwitchUiInfo5 == null || (str = messengerAccountSwitchUiInfo5.A04) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MessengerAccountInfo messengerAccountInfoA1B = A1B(this, str);
        if (AbstractC12100Xa.A15(A0W, messengerAccountSwitchUiInfo5.A00()) && (messengerAccountInfoA1B == null || messengerAccountInfoA1B.A04 == null)) {
            C85323yF c85323yF = this.A0L;
            c85323yF.A00 = new C34978GiW(this, h9u);
            C24750yX.A0G(fbUserSession, 0);
            c85323yF.A00(fbUserSession, C0RG.A01);
        } else {
            h9u.run();
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(getApplicationContext());
        LithoView lithoView = new LithoView(c41681s6A0L);
        setContentView(lithoView);
        C36453HTn c36453HTn = this.A0A;
        if (c36453HTn == null) {
            str2 = "systemBarUiActivitySubscriber";
        } else {
            c36453HTn.A01(this);
            C31993Ewx c31993Ewx = new C31993Ewx();
            C31833Eu8 c31833Eu8 = new C31833Eu8(c31993Ewx, c41681s6A0L, 0, 0);
            str2 = "colorScheme";
            c31833Eu8.A03 = new String[]{"accountUiInfo", "colorScheme", "fbUserSession", "fragmentManager"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            c31833Eu8.A02 = bitSetA1D;
            c31833Eu8.A01 = c31993Ewx;
            c31833Eu8.A00 = c41681s6A0L;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c31993Ewx.A01 = fbUserSession;
            bitSetA1D.set(2);
            C0X0 c0x0BH4 = BH4();
            C31993Ewx c31993Ewx2 = c31833Eu8.A01;
            c31993Ewx2.A00 = c0x0BH4;
            BitSet bitSet = c31833Eu8.A02;
            bitSet.set(3);
            c31993Ewx2.A02 = this.A06;
            bitSet.set(0);
            MigColorScheme migColorScheme = this.A09;
            if (migColorScheme != null) {
                c31993Ewx2.A03 = migColorScheme;
                bitSet.set(1);
                AbstractC88894Cm.A05(bitSet, c31833Eu8.A03, 4);
                c31833Eu8.A0D();
                lithoView.A10(c31833Eu8.A01);
                lithoView.setOnClickListener(ViewOnClickListenerC34502Gaa.A00);
                return;
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }
}
