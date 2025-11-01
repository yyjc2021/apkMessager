package com.facebook.messaging.encryptedbackups.gdrive.viewdata;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC07450Ay;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC26371CcN;
import p000X.AbstractC26688Chw;
import p000X.AbstractC29061Hl;
import p000X.AbstractC43111us;
import p000X.AbstractC56223RyW;
import p000X.AbstractC62132rj;
import p000X.AbstractC63672uT;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.BVO;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0F9;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C1f;
import p000X.C1g;
import p000X.C1h;
import p000X.C1i;
import p000X.C1j;
import p000X.C1k;
import p000X.C1l;
import p000X.C1m;
import p000X.C22451Alr;
import p000X.C22463Am3;
import p000X.C22A;
import p000X.C22B;
import p000X.C22E;
import p000X.C22G;
import p000X.C22I;
import p000X.C22W;
import p000X.C22X;
import p000X.C23225AzJ;
import p000X.C23227AzL;
import p000X.C23J;
import p000X.C24750yX;
import p000X.C25;
import p000X.C25665C1b;
import p000X.C26203CYk;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27443CvC;
import p000X.C27841D9g;
import p000X.C27992DHo;
import p000X.C28998Dko;
import p000X.C29007Dkx;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.C29717DxA;
import p000X.C29970E3l;
import p000X.C43121ut;
import p000X.C66142z3;
import p000X.C682739i;
import p000X.C93844aN;
import p000X.CIq;
import p000X.CLG;
import p000X.CLS;
import p000X.COz;
import p000X.CP8;
import p000X.CPO;
import p000X.CSU;
import p000X.CTK;
import p000X.CX2;
import p000X.D92;
import p000X.DMH;
import p000X.DMI;
import p000X.DMJ;
import p000X.DMK;
import p000X.DML;
import p000X.DMM;
import p000X.DMN;
import p000X.DMR;
import p000X.DMU;
import p000X.E6W;
import p000X.EnumC25941CKn;
import p000X.EnumC25963CLj;
import p000X.EnumC25992CMm;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC43091uq;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class GoogleDriveViewData {
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C23J A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final EnumC25941CKn A0L;
    public final EnumC25963CLj A0M;
    public final Integer A0N;
    public final C0K4 A0O;
    public final InterfaceC43091uq A0P;
    public final InterfaceC17500kW A0Q;
    public final boolean A0R;

    public GoogleDriveViewData(Context context, FbUserSession fbUserSession, EnumC25963CLj enumC25963CLj, Integer num) {
        AbstractC93764aE.A0k(1, fbUserSession, enumC25963CLj, num);
        this.A05 = fbUserSession;
        this.A0M = enumC25963CLj;
        this.A0N = num;
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66213);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 82186);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 82195);
        this.A0H = AbstractC22354AkF.A0L();
        this.A0I = AbstractC22354AkF.A0K();
        this.A0J = AbstractC22354AkF.A0M();
        this.A0F = AbstractC22354AkF.A0F();
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 82320);
        this.A0E = C273318u.A01(context, 82323);
        this.A0D = AbstractC22354AkF.A0E();
        this.A09 = C273318u.A01(context, 82322);
        this.A0K = AbstractC29061Hl.A00(context, fbUserSession, 82162);
        this.A0B = C273318u.A01(context, 82170);
        this.A0G = C273318u.A01(context, 67914);
        this.A0L = enumC25963CLj.flowType;
        this.A0R = enumC25963CLj.isFromSettingToggle;
        this.A06 = AbstractC22352AkD.A0D(C1i.A00);
        this.A01 = "";
        this.A00 = "";
        this.A0O = C29687Dwg.A00(C0RG.A0C, this, 39);
        C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, 0);
        this.A0P = c43121utA00;
        this.A0Q = AbstractC07450Ay.A03(c43121utA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(CPO cpo, GoogleDriveViewData googleDriveViewData, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        if (C22451Alr.A01(32, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(googleDriveViewData, interfaceC09350Kg, 32);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            InterfaceC43091uq interfaceC43091uq = googleDriveViewData.A0P;
            c22451AlrA00.A01 = googleDriveViewData;
            c22451AlrA00.A00 = 1;
            if (interfaceC43091uq.Cuo(cpo, c22451AlrA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            googleDriveViewData = (GoogleDriveViewData) c22451AlrA00.A01;
            C0AX.A01(obj);
        }
        googleDriveViewData.A03 = true;
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(CTK ctk, GoogleDriveViewData googleDriveViewData, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        boolean z;
        C22I c22iA0D;
        String str = null;
        String str2 = null;
        if (C22451Alr.A01(31, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(googleDriveViewData, interfaceC09350Kg, 31);
            }
        }
        Object objA00 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        boolean z2 = true;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str3 = ctk.A02;
            String str4 = ctk.A01;
            if (str3 == null || str4 == null) {
                A06(googleDriveViewData, "GDRIVE_NO_SELECTED_ACCOUNT_INFO", "GDRIVE_NO_SELECTED_ACCOUNT_INFO");
                z = false;
            } else {
                z = true;
                str = str4;
                str2 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(googleDriveViewData.A0D), 2342158735823874057L) && z) {
                C22A c22aA0M = AbstractC22358AkJ.A0M(googleDriveViewData.A08);
                CLS cls = CLS.A06;
                String strA0b = AbstractC10760Rg.A0b(str, str2, ':');
                C24750yX.A0G(strA0b, 1);
                C22B c22b = c22aA0M.A00;
                C66142z3 c66142z3 = new C66142z3(c22aA0M.A02, 1021655643, c22aA0M.A03.getAndIncrement());
                c66142z3.A06("GOOGLE_DRIVE", "generateRecoveryCodeWith3PAccount");
                c22iA0D = C22I.A00();
                if (c22b.A03.A00()) {
                    c66142z3.A02.markerPoint(1021655643, c66142z3.A01, C18M.A00(1240));
                    c22b.A04.A02(C22463Am3.A00(c22iA0D, c66142z3, 1), cls.type, null, strA0b, null);
                } else {
                    c66142z3.A04(C18M.A00(941));
                    C22B.A04(c22iA0D);
                }
                c22451AlrA00.A01 = googleDriveViewData;
                c22451AlrA00.A00 = 1;
            } else {
                c22iA0D = AbstractC22358AkJ.A0M(googleDriveViewData.A08).A0D(CLS.A06);
                c22451AlrA00.A01 = googleDriveViewData;
                c22451AlrA00.A00 = 2;
            }
            objA00 = CompletableFutureExtensionsKt.A00(c22iA0D, c22451AlrA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            googleDriveViewData = (GoogleDriveViewData) c22451AlrA00.A01;
            C0AX.A01(objA00);
        }
        CP8 cp8 = (CP8) objA00;
        boolean z3 = cp8 instanceof C93844aN;
        CX2 cx2 = (CX2) C273418w.A0D(googleDriveViewData.A0A);
        if (z3) {
            cx2.A00("SETUP_WITH_GDRIVE_GENERATE_RC_SUCCESS");
            googleDriveViewData.A00 = (String) ((C93844aN) cp8).A00;
        } else {
            cx2.A00("SETUP_WITH_GDRIVE_GENERATE_RC_ERROR");
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C26203CYk c26203CYk, GoogleDriveViewData googleDriveViewData, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        if (C29007Dkx.A03(7, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(googleDriveViewData, interfaceC09350Kg, 7);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_ADD_VD_API_START");
            C22I c22iA0E = AbstractC22358AkJ.A0M(googleDriveViewData.A08).A0E(CLS.A06, str, AbstractC22361AkM.A0s(googleDriveViewData.A0J), null, null);
            C29007Dkx.A00(googleDriveViewData, c26203CYk, c29007Dkx, 1);
            objA01 = CompletableFutureExtensionsKt.A01(c22iA0E, c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c26203CYk = (C26203CYk) c29007Dkx.A02;
            googleDriveViewData = (GoogleDriveViewData) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        if (cp8 instanceof C23227AzL) {
            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_ADD_VD_ERROR");
            Exception exc = ((C23227AzL) cp8).A00;
            if (exc instanceof WrongRecoveryCodeException) {
                AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_ADD_VD_WRONG_RC");
                googleDriveViewData.A04(c26203CYk);
            }
            if (exc != null) {
                C22G c22gA0G = AbstractC22357AkI.A0G(googleDriveViewData.A0F);
                C23J c23j = googleDriveViewData.A06;
                C1h c1h = new C1h();
                c1h.A00 = exc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22gA0G.A01(c23j, c1h);
                googleDriveViewData.A03 = true;
            }
        } else {
            if (!(cp8 instanceof C93844aN)) {
                throw C18N.A16();
            }
            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_ADD_VD_SUCCESS");
            AbstractC22357AkI.A0G(googleDriveViewData.A0F).A01(googleDriveViewData.A06, C1k.A00);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C26203CYk c26203CYk, GoogleDriveViewData googleDriveViewData, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        EnumC25999CMt enumC25999CMt;
        if (C29007Dkx.A03(8, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(googleDriveViewData, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00("CREATE_VD_API_START");
            C22I c22iA04 = C22A.A04(AbstractC22358AkJ.A0M(googleDriveViewData.A08), AbstractC22361AkM.A0s(googleDriveViewData.A0J));
            C29007Dkx.A00(googleDriveViewData, c26203CYk, c29007Dkx, 1);
            objA00 = CompletableFutureExtensionsKt.A00(c22iA04, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c26203CYk = (C26203CYk) c29007Dkx.A02;
            googleDriveViewData = (GoogleDriveViewData) c29007Dkx.A01;
            C0AX.A01(objA00);
        }
        ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00("CREATE_VD_API_END");
        if (objA00 instanceof C93844aN) {
            ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00("SETUP_WITH_GDRIVE_CREATE_VD_SUCCESS");
            if (googleDriveViewData.A0R) {
                enumC25999CMt = EnumC25999CMt.A0Y;
            } else {
                DMU dmuA0T = AbstractC22357AkI.A0T(googleDriveViewData.A0I);
                if (dmuA0T.A00 == EnumC25999CMt.A0f) {
                    C273418w.A0G(dmuA0T.A07);
                }
                enumC25999CMt = dmuA0T.A00;
            }
            AbstractC22361AkM.A1C(googleDriveViewData.A07, enumC25999CMt);
            ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00("SETUP_WITH_GDRIVE_SUCCESS");
            D92 d92 = (D92) C273418w.A0D(googleDriveViewData.A0C);
            CLG clg = CLG.A04;
            D92.A01(d92, new C29970E3l(31, clg, d92));
            if (!googleDriveViewData.A0R) {
                AbstractC22357AkI.A0T(googleDriveViewData.A0I).A05(clg);
            }
            AbstractC22357AkI.A0G(googleDriveViewData.A0F).A01(googleDriveViewData.A06, C1m.A00);
        } else {
            AbstractC22357AkI.A0G(googleDriveViewData.A0F).A01(googleDriveViewData.A06, C1i.A00);
            ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00("SETUP_WITH_GDRIVE_CREATE_VD_ERROR");
            googleDriveViewData.A04(c26203CYk);
        }
        return C0Es.A00;
    }

    private final void A04(C26203CYk c26203CYk) {
        AbstractC63672uT c22w;
        Object obj;
        A06(this, "GDRIVE_API_DELETE_FILE_START", "GDRIVE_API_DELETE_FILE_START");
        try {
            c22w = new C22X(C29677DwW.A00(this, c26203CYk, 25).invoke());
        } catch (Exception e) {
            c22w = new C22W(e);
        }
        if (c22w instanceof C22X) {
            obj = null;
        } else {
            if (!(c22w instanceof C22W)) {
                throw C18N.A16();
            }
            obj = ((C22W) c22w).A00;
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            C18960nH.A0I("GoogleDriveViewData", "Error deleting file", th);
        }
        A06(this, "GDRIVE_API_DELETE_FILE_END", "GDRIVE_API_DELETE_FILE_END");
    }

    public static final void A05(GoogleDriveViewData googleDriveViewData, String str) {
        if (googleDriveViewData.A0L != EnumC25941CKn.A03) {
            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08(str);
        } else {
            ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00(str);
            D92.A00((D92) C273418w.A0D(googleDriveViewData.A0C), str, 9);
        }
    }

    public static final void A06(GoogleDriveViewData googleDriveViewData, String str, String str2) {
        int iOrdinal = googleDriveViewData.A0L.ordinal();
        if (iOrdinal == 0) {
            ((CX2) C273418w.A0D(googleDriveViewData.A0A)).A00(str);
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08(str2);
        }
    }

    private final boolean A07() {
        return this.A0M == EnumC25963CLj.A03 && AbstractC22357AkI.A0V(this.A0D).A0L(this.A05);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(FragmentActivity fragmentActivity, GoogleAuthController googleAuthController, InterfaceC09350Kg interfaceC09350Kg, Function0 function0, boolean z) {
        C29007Dkx c29007Dkx;
        String str;
        GoogleDriveViewData googleDriveViewData;
        EnumC25999CMt enumC25999CMt;
        AbstractC63672uT abstractC63672uT;
        String str2;
        Object objCuo;
        Object objA09;
        CPO cpoA00;
        C1f c1f;
        if (C29007Dkx.A03(10, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 10);
            }
        }
        Object objA06 = c29007Dkx.A03;
        Object obj = C0AY.A02;
        switch (c29007Dkx.A00) {
            case 0:
                C0AX.A01(objA06);
                boolean z2 = this.A0L == EnumC25941CKn.A03;
                if (z2) {
                    boolean z3 = this.A0R;
                    if (!z3) {
                        D92 d92 = (D92) C273418w.A0D(this.A0C);
                        if (this.A0R) {
                            enumC25999CMt = EnumC25999CMt.A0Y;
                        } else {
                            DMU dmuA0T = AbstractC22357AkI.A0T(this.A0I);
                            if (dmuA0T.A00 == EnumC25999CMt.A0f) {
                                C273418w.A0G(dmuA0T.A07);
                            }
                            enumC25999CMt = dmuA0T.A00;
                        }
                        d92.A03(enumC25999CMt, z3);
                    }
                    ((CX2) C273418w.A0D(this.A0A)).A03 = Boolean.valueOf(z2);
                }
                if (z2) {
                    CX2 cx2 = (CX2) C273418w.A0D(this.A0A);
                    D92 d922 = (D92) C273418w.A0D(cx2.A01);
                    D92.A01(d922, new C29717DxA(d922, "AuthorizationClient", "GDRIVE_AUTH_METHOD", 4));
                    Boolean bool = cx2.A03;
                    if (bool == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (bool.booleanValue()) {
                        AbstractC22357AkI.A0T(cx2.A02).A0C("GDRIVE_AUTH_METHOD", "AuthorizationClient");
                    }
                } else {
                    AbstractC22356AkH.A0T(this.A0H).A03(this.A05, "GDRIVE_AUTH_METHOD", "AuthorizationClient");
                }
                A06(this, "SETUP_WITH_GDRIVE_PRIMARY_BUTTON_TAP", "RESTORE_WITH_GDRIVE_PRIMARY_BUTTON_TAP");
                AbstractC22357AkI.A0G(this.A0F).A01(this.A06, C1j.A00);
                c29007Dkx.A01 = this;
                c29007Dkx.A02 = function0;
                c29007Dkx.A00 = 1;
                if (z2) {
                    objA06 = googleAuthController.A06(fragmentActivity, c29007Dkx, z);
                } else if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(this.A0D), 2342158735824922638L)) {
                    CSU csu = AbstractC22357AkI.A0U(this.A0K).A00;
                    if (csu != null) {
                        str = csu.A00;
                        if (str != null) {
                            AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_WITH_PRE_SELECTED_ACCOUNT");
                        }
                        if (this.A04) {
                            this.A04 = true;
                            objA06 = googleAuthController.A05(fragmentActivity, str, c29007Dkx);
                        } else {
                            AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_PRE_SELECTED_IGNORE_AS_NO_ACCOUNT_FOUND");
                            objA06 = googleAuthController.A05(fragmentActivity, null, c29007Dkx);
                        }
                    } else {
                        str = null;
                    }
                    AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_PRE_SELECTED_ACCOUNT_EMPTY");
                    if (this.A04) {
                    }
                } else {
                    AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_WITH_ACCOUNT_PRE_SELECTION_DISABLED");
                    objA06 = googleAuthController.A06(fragmentActivity, c29007Dkx, true);
                }
                if (objA06 == obj) {
                    return obj;
                }
                googleDriveViewData = this;
                abstractC63672uT = (AbstractC63672uT) objA06;
                if (abstractC63672uT instanceof C22X) {
                    if (!(abstractC63672uT instanceof C22W)) {
                        throw C18N.A16();
                    }
                    E6W e6w = (E6W) ((C22W) abstractC63672uT).A00;
                    C22G c22gA0G = AbstractC22357AkI.A0G(googleDriveViewData.A0F);
                    C23J c23j = googleDriveViewData.A06;
                    c22gA0G.A01(c23j, C1i.A00);
                    if (e6w instanceof DMI) {
                        function0.invoke();
                    } else if (!(e6w instanceof DMN) && !(e6w instanceof DMJ)) {
                        if (e6w instanceof BVO) {
                            BVO bvo = (BVO) e6w;
                            if (bvo.f1123$t == 0) {
                                C682739i c682739i = (C682739i) bvo.A00;
                                c29007Dkx.A01 = null;
                                c29007Dkx.A02 = null;
                                c29007Dkx.A00 = 3;
                                C24750yX.A0G(c682739i, 0);
                                String str3 = (String) AbstractC93744aC.A0h(AbstractC26688Chw.A00, c682739i.mStatus.A00);
                                if (str3 == null) {
                                    str3 = "SETUP_WITH_GDRIVE_SIGN_IN_ERROR";
                                }
                                A06(googleDriveViewData, str3, str3);
                                C18960nH.A0H("GoogleDriveViewData", "signInResult failed", c682739i);
                                C273418w.A0G(googleDriveViewData.A09);
                                boolean z4 = googleDriveViewData.A0L == EnumC25941CKn.A03;
                                boolean z5 = googleDriveViewData.A02;
                                boolean zA07 = googleDriveViewData.A07();
                                if (c682739i.mStatus.A00 != 8 || z5) {
                                    c682739i.getMessage();
                                    if (c682739i.mStatus.A00 == 7) {
                                        C1f c1f2 = new C1f();
                                        c1f2.A01 = 2132023075;
                                        c1f2.A00 = 2132023074;
                                        c1f = c1f2;
                                    } else {
                                        cpoA00 = C27443CvC.A00(z4, zA07);
                                        if ((cpoA00 instanceof C25665C1b) && ((C25665C1b) cpoA00).A00 == CIq.A02) {
                                            googleDriveViewData.A02 = true;
                                        }
                                        objCuo = A00(cpoA00, googleDriveViewData, c29007Dkx);
                                    }
                                } else {
                                    CIq cIq = CIq.A02;
                                    C25665C1b c25665C1b = new C25665C1b();
                                    c25665C1b.A00 = cIq;
                                    c1f = c25665C1b;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                cpoA00 = c1f;
                                if (cpoA00 instanceof C25665C1b) {
                                    googleDriveViewData.A02 = true;
                                }
                                objCuo = A00(cpoA00, googleDriveViewData, c29007Dkx);
                            } else {
                                Exception exc = (Exception) bvo.A00;
                                c29007Dkx.A01 = null;
                                c29007Dkx.A02 = null;
                                c29007Dkx.A00 = 4;
                                if (googleDriveViewData.A0L != EnumC25941CKn.A03) {
                                    AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_IO_ERROR");
                                }
                                objCuo = googleDriveViewData.A0D(exc, c29007Dkx);
                            }
                        } else if (e6w instanceof DMM) {
                            C18960nH.A0E("GoogleDriveViewData", "Auth token is null");
                            A06(googleDriveViewData, "SETUP_WITH_GDRIVE_AUTH_TOKEN_NULL", "RESTORE_WITH_GDRIVE_AUTH_TOKEN_NULL");
                        } else if (e6w instanceof DML) {
                            c29007Dkx.A01 = null;
                            c29007Dkx.A02 = null;
                            c29007Dkx.A00 = 5;
                            objCuo = A00(((C27443CvC) C273418w.A0D(googleDriveViewData.A09)).A01(new RuntimeException(), googleDriveViewData.A0L == EnumC25941CKn.A03, googleDriveViewData.A07()), googleDriveViewData, c29007Dkx);
                        } else if (!(e6w instanceof DMH)) {
                            if (!(e6w instanceof DMK)) {
                                throw C18N.A16();
                            }
                            c29007Dkx.A01 = null;
                            c29007Dkx.A02 = null;
                            c29007Dkx.A00 = 7;
                            InterfaceC43091uq interfaceC43091uq = googleDriveViewData.A0P;
                            CIq cIq2 = CIq.A03;
                            C25665C1b c25665C1b2 = new C25665C1b();
                            c25665C1b2.A00 = cIq2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            objCuo = interfaceC43091uq.Cuo(c25665C1b2, c29007Dkx);
                        }
                        if (objCuo == obj) {
                            return obj;
                        }
                        objA09 = C0Es.A00;
                    } else if (!C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(googleDriveViewData.A0D), 2342158735824922638L) || googleDriveViewData.A0L == EnumC25941CKn.A03) {
                        C18960nH.A0F("GoogleDriveViewData", "Google Drive sign in cancelled by user");
                        A06(googleDriveViewData, "SETUP_WITH_GDRIVE_CANCEL_SIGN_IN_DIALOG", "RESTORE_WITH_GDRIVE_CANCEL_SIGN_IN_DIALOG");
                        EnumC25963CLj enumC25963CLj = googleDriveViewData.A0M;
                        if (enumC25963CLj == EnumC25963CLj.A05 || enumC25963CLj == EnumC25963CLj.A03) {
                            D92.A00((D92) C273418w.A0D(googleDriveViewData.A0C), "SETUP_WITH_GDRIVE_CANCEL_SIGN_IN_DIALOG", 9);
                        }
                    } else {
                        CSU csu2 = AbstractC22357AkI.A0U(googleDriveViewData.A0K).A00;
                        if (csu2 == null || (str2 = csu2.A00) == null) {
                            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_CANCEL_SIGN_IN_DIALOG");
                        } else {
                            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_PRE_SELECTED_ACCOUNT_NOT_SIGN_IN");
                            C22G c22gA0G2 = AbstractC22357AkI.A0G(googleDriveViewData.A0F);
                            C1g c1g = new C1g();
                            c1g.A00 = str2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c22gA0G2.A01(c23j, c1g);
                            googleDriveViewData.A03 = true;
                        }
                    }
                    return C0Es.A00;
                }
                CTK ctk = (CTK) ((C22X) abstractC63672uT).A00;
                c29007Dkx.A01 = null;
                c29007Dkx.A02 = null;
                c29007Dkx.A00 = 2;
                objA09 = googleDriveViewData.A09(ctk, c29007Dkx);
                if (objA09 == obj) {
                    return obj;
                }
                return C0Es.A00;
            case 1:
                function0 = (Function0) c29007Dkx.A02;
                googleDriveViewData = (GoogleDriveViewData) c29007Dkx.A01;
                C0AX.A01(objA06);
                abstractC63672uT = (AbstractC63672uT) objA06;
                if (abstractC63672uT instanceof C22X) {
                }
                if (objA09 == obj) {
                }
                return C0Es.A00;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C0AX.A01(objA06);
                return C0Es.A00;
            default:
                throw AnonymousClass001.A0N();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(CTK ctk, InterfaceC09350Kg interfaceC09350Kg) throws ProtocolException {
        C29007Dkx c29007Dkx;
        GoogleDriveViewData googleDriveViewData;
        Object objA0B;
        DMR dmrA0T;
        String str;
        if (C29007Dkx.A03(9, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 9);
            }
        }
        Object objA0A = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA0A);
            C18960nH.A0F("GoogleDriveViewData", "Fetch TPID and generate recovery code started");
            String strA00 = AbstractC56223RyW.A00(22);
            A06(this, strA00, strA00);
            boolean z = this.A0L == EnumC25941CKn.A03;
            C29007Dkx.A00(this, ctk, c29007Dkx, 1);
            objA0A = A0A(ctk, c29007Dkx, z);
            if (objA0A == c0ay) {
                return c0ay;
            }
            googleDriveViewData = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0A);
                return C0Es.A00;
            }
            ctk = (CTK) c29007Dkx.A02;
            googleDriveViewData = (GoogleDriveViewData) c29007Dkx.A01;
            C0AX.A01(objA0A);
        }
        boolean zA1U = AnonymousClass001.A1U(objA0A);
        A06(googleDriveViewData, "FETCH_TPID_API_END", "FETCH_TPID_API_END");
        if (zA1U) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("flowType = ");
            EnumC25941CKn enumC25941CKn = googleDriveViewData.A0L;
            C18960nH.A0F("GoogleDriveViewData", AnonymousClass001.A0b(enumC25941CKn, sbA0k));
            C26203CYk c26203CYk = ctk.A00;
            int iOrdinal = enumC25941CKn.ordinal();
            if (iOrdinal == 0) {
                AbstractC22357AkI.A0T(googleDriveViewData.A0I).A06(CLG.A04);
                C29007Dkx.A02(c29007Dkx, 2);
                objA0B = googleDriveViewData.A0B(c26203CYk, c29007Dkx);
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                AbstractC22356AkH.A0T(googleDriveViewData.A0H).A00(googleDriveViewData.A05, C0RG.A0Y);
                CSU csu = AbstractC22357AkI.A0U(googleDriveViewData.A0K).A00;
                String str2 = ctk.A02;
                String str3 = ctk.A01;
                if (str2 == null || str3 == null) {
                    A06(googleDriveViewData, "GDRIVE_NO_SELECTED_ACCOUNT_INFO", "GDRIVE_NO_SELECTED_ACCOUNT_INFO");
                } else {
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (csu == null || str2.equals(csu.A01)) {
                        dmrA0T = AbstractC22356AkH.A0T(googleDriveViewData.A0H);
                        str = "RESTORE_WITH_GDRIVE_ACCOUNT_MATCHED";
                    }
                    dmrA0T.A08(str);
                    C29007Dkx.A02(c29007Dkx, 3);
                    objA0B = googleDriveViewData.A0C(c26203CYk, c29007Dkx);
                }
                dmrA0T = AbstractC22356AkH.A0T(googleDriveViewData.A0H);
                str = "RESTORE_WITH_GDRIVE_ACCOUNT_NOT_MATCH";
                dmrA0T.A08(str);
                C29007Dkx.A02(c29007Dkx, 3);
                objA0B = googleDriveViewData.A0C(c26203CYk, c29007Dkx);
            }
            if (objA0B == c0ay) {
                return c0ay;
            }
        } else {
            A06(googleDriveViewData, "SETUP_WITH_GDRIVE_FETCH_TPID_EERROR", "RESTORE_WITH_GDRIVE_FETCH_TPID_EERROR");
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b2, code lost:
    
        if (r2 == r5) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0A(CTK ctk, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28998Dko c28998Dko;
        C22I c22iA00;
        C27992DHo c27992DHo;
        GoogleDriveViewData googleDriveViewData;
        boolean z2 = z;
        if (C28998Dko.A00(3, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(this, interfaceC09350Kg, 3);
            }
        }
        Object objA01 = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28998Dko.A00;
        boolean z3 = false;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22A c22aA0M = AbstractC22358AkJ.A0M(this.A08);
            C22I c22iA002 = C22I.A00();
            C23225AzJ c23225AzJ = new C23225AzJ(c22aA0M.A02, 1021653501, c22aA0M.A03.getAndIncrement());
            c23225AzJ.A05(null);
            if (c22aA0M.A05) {
                c22iA00 = C22E.A00(EnumC25992CMm.GOOGLE_DRIVE, c22aA0M.A01, "fetchTPIDForGDrive");
                c27992DHo = new C27992DHo(c23225AzJ, c22iA002, 3);
            } else {
                c22iA00 = C22B.A00(c22aA0M.A00, 3);
                c27992DHo = new C27992DHo(c23225AzJ, c22iA002, 4);
            }
            c22iA00.A04(c27992DHo);
            c28998Dko.A01 = this;
            c28998Dko.A02 = ctk;
            c28998Dko.A04 = z2;
            c28998Dko.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA002, c28998Dko);
            if (objA01 != c0ay) {
                googleDriveViewData = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
            if (AnonymousClass001.A1U(objA01)) {
                z3 = true;
            }
            return Boolean.valueOf(z3);
        }
        z2 = c28998Dko.A04;
        ctk = (CTK) c28998Dko.A02;
        googleDriveViewData = (GoogleDriveViewData) c28998Dko.A01;
        C0AX.A01(objA01);
        CP8 cp8 = (CP8) objA01;
        if (cp8 instanceof C93844aN) {
            googleDriveViewData.A01 = (String) ((C93844aN) cp8).A00;
            if (z2) {
                c28998Dko.A01 = null;
                c28998Dko.A02 = null;
                c28998Dko.A00 = 2;
                objA01 = A01(ctk, googleDriveViewData, c28998Dko);
            }
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x01eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0B(C26203CYk c26203CYk, InterfaceC09350Kg interfaceC09350Kg) throws ProtocolException {
        C22451Alr c22451AlrA00;
        GoogleDriveViewData googleDriveViewData;
        String str;
        String str2;
        boolean zA1X;
        AbstractC63672uT c22w;
        Exception runtimeException;
        C22G c22gA0G;
        C23J c23j;
        List listA0N;
        String str3;
        Object objA03;
        HttpURLConnection httpURLConnectionA12;
        AbstractC63672uT c22w2;
        if (C22451Alr.A01(30, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 30);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                googleDriveViewData = (GoogleDriveViewData) c22451AlrA00.A01;
                try {
                    C0AX.A01(obj);
                } catch (IOException e) {
                    e = e;
                }
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        }
        C0AX.A01(obj);
        try {
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            ((CX2) C273418w.A0D(this.A0A)).A00("BACKUP_TO_GDRIVE_API_START");
            C27841D9g c27841D9g = (C27841D9g) C273418w.A0D(this.A0E);
            str = this.A01;
            str2 = this.A00;
            zA1X = AbstractC165627oS.A1X(1, c26203CYk, str);
            C24750yX.A0G(str2, 2);
            try {
                c27841D9g.A03(c26203CYk, str);
                httpURLConnectionA12 = AbstractC22362AkN.A12("https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart");
                httpURLConnectionA12.setRequestMethod("POST");
                httpURLConnectionA12.setUseCaches(zA1X);
                httpURLConnectionA12.setDoInput(true);
                AbstractC26371CcN.A00(c26203CYk, httpURLConnectionA12, true);
                httpURLConnectionA12.setRequestProperty(AnonymousClass000.A00(170), "multipart/form-data; boundary=*****");
            } catch (IOException e2) {
                c22w = new C22W(e2);
            }
        } catch (IOException e3) {
            e = e3;
            googleDriveViewData = this;
        }
        try {
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(C0F9.A01(httpURLConnectionA12, 317528044));
                dataOutputStream.writeBytes("--*****\r\n");
                dataOutputStream.writeBytes("Content-Type: application/json\r\n\r\n");
                dataOutputStream.writeBytes(AbstractC10760Rg.A0k("{\"name\": \"", str, "\",\"parents\":[\"appDataFolder\"]}\r\n"));
                dataOutputStream.writeBytes("--*****\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"\r\n\r\n");
                dataOutputStream.writeBytes(str2);
                dataOutputStream.writeBytes("\r\n");
                dataOutputStream.writeBytes("--*****--\r\n");
                dataOutputStream.writeBytes("\r\n");
                C18960nH.A0F("GoogleDriveIntegration", AbstractC10760Rg.A0Z("response data for uploading :", C27841D9g.A02(httpURLConnectionA12, httpURLConnectionA12.getResponseCode())));
                c22w2 = new C22X(Boolean.valueOf(httpURLConnectionA12.getResponseCode() == 200));
            } catch (IOException e4) {
                c22w2 = new C22W(e4);
            }
            httpURLConnectionA12.disconnect();
            c22w = c22w2;
            ((CX2) C273418w.A0D(this.A0A)).A00("BACKUP_TO_GDRIVE_API_END");
            if (c22w instanceof C22X) {
                if (AnonymousClass001.A1U(((C22X) c22w).A00)) {
                    ((CX2) C273418w.A0D(this.A0A)).A00("SETUP_WITH_GDRIVE_SAVE_SUCCESS");
                    C18960nH.A0F("GoogleDriveViewData", "Create gDrive virtual device started");
                    objA03 = A03(c26203CYk, this, c22451AlrA00);
                    if (objA03 != c0ay) {
                        objA03 = C0Es.A00;
                    }
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                ((CX2) C273418w.A0D(this.A0A)).A00("SETUP_WITH_GDRIVE_SAVE_ERROR");
                c22gA0G = AbstractC22357AkI.A0G(this.A0F);
                c23j = this.A06;
                runtimeException = new RuntimeException();
            } else {
                if (!(c22w instanceof C22W)) {
                    throw C18N.A16();
                }
                runtimeException = (Exception) ((C22W) c22w).A00;
                D92 d92 = (D92) C273418w.A0D(this.A0C);
                String message = runtimeException.getMessage();
                if (message != null) {
                    C18960nH.A0E("GoogleDriveViewData", AbstractC10760Rg.A0Z("exception message: ", message));
                    String message2 = runtimeException.getMessage();
                    if (message2 != null && (listA0N = AbstractC18130li.A0N(message2, new String[]{":"}, zA1X ? 1 : 0)) != null && (str3 = (String) AbstractC12100Xa.A0V(listA0N)) != null) {
                        D92.A00(d92, str3, 10);
                        if (str3.equals("403")) {
                            String message3 = runtimeException.getMessage();
                            String str4 = "rateLimitExceeded";
                            if (message3 == null || !AbstractC18130li.A0V(message3, "rateLimitExceeded", zA1X)) {
                                String message4 = runtimeException.getMessage();
                                str4 = "storageQuotaExceeded";
                                if (message4 != null && AbstractC18130li.A0V(message4, "storageQuotaExceeded", zA1X)) {
                                    D92.A00(d92, str4, 8);
                                }
                            } else {
                                D92.A00(d92, str4, 8);
                            }
                            return C0Es.A00;
                        }
                    }
                }
                ((CX2) C273418w.A0D(this.A0A)).A00("SETUP_WITH_GDRIVE_SAVE_ERROR");
                C18960nH.A0H("GoogleDriveViewData", "Failed to save recovery code into google drive", runtimeException);
                c22gA0G = AbstractC22357AkI.A0G(this.A0F);
                c23j = this.A06;
            }
            C1h c1h = new C1h();
            c1h.A00 = runtimeException;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22gA0G.A01(c23j, c1h);
            objA03 = C0Es.A00;
            if (objA03 == c0ay) {
            }
            return C0Es.A00;
        } finally {
        }
        c22451AlrA00.A01 = null;
        c22451AlrA00.A00 = 2;
        objA03 = googleDriveViewData.A0D(e, c22451AlrA00);
        if (objA03 == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0C(C26203CYk c26203CYk, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        GoogleDriveViewData googleDriveViewData;
        AbstractC63672uT c22w;
        C23J c23j;
        C22G c22g;
        Object obj;
        Object objA02;
        if (C22451Alr.A01(33, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 33);
            }
        }
        Object obj2 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                googleDriveViewData = (GoogleDriveViewData) c22451AlrA00.A01;
                try {
                    C0AX.A01(obj2);
                } catch (IOException e) {
                    e = e;
                }
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj2);
            }
            return C0Es.A00;
        }
        C0AX.A01(obj2);
        try {
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            AbstractC22356AkH.A0T(this.A0H).A08("GDRIVE_API_FETCH_RC_START");
            try {
                c22w = new C22X(C29677DwW.A00(this, c26203CYk, 24).invoke());
            } catch (Exception e2) {
                c22w = new C22W(e2);
            }
            AbstractC22356AkH.A0T(this.A0H).A08("GDRIVE_API_FETCH_RC_END");
        } catch (IOException e3) {
            e = e3;
            googleDriveViewData = this;
        }
        if (c22w instanceof C22X) {
            String str = (String) ((C22X) c22w).A00;
            C18960nH.A0F("GoogleDriveViewData", "Add GDrive device by recovery code started");
            objA02 = A02(c26203CYk, this, str, c22451AlrA00);
            if (objA02 == c0ay) {
            }
            if (objA02 == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        }
        if (!(c22w instanceof C22W)) {
            throw C18N.A16();
        }
        Exception exc = (Exception) ((C22W) c22w).A00;
        C18960nH.A0H("GoogleDriveViewData", "Failed to fetch recovery code from google drive", exc);
        this.A03 = true;
        if (exc instanceof COz) {
            AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_FILE_NOT_EXIST_ERROR");
            if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(this.A0D), 2342158735824922638L)) {
                C22G c22gA0G = AbstractC22357AkI.A0G(this.A0F);
                c23j = this.A06;
                obj = C1l.A00;
                c22g = c22gA0G;
            }
            c22g.A01(c23j, obj);
        } else {
            AbstractC22356AkH.A0T(this.A0H).A08(exc instanceof IOException ? "RESTORE_WITH_GDRIVE_IO_ERROR" : "RESTORE_WITH_GDRIVE_DOWNLOAD_ERROR");
        }
        C22G c22gA0G2 = AbstractC22357AkI.A0G(this.A0F);
        c23j = this.A06;
        C24750yX.A0G(exc, 1);
        C1h c1h = new C1h();
        c1h.A00 = exc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        obj = c1h;
        c22g = c22gA0G2;
        c22g.A01(c23j, obj);
        objA02 = C0Es.A00;
        if (objA02 == c0ay) {
        }
        return C0Es.A00;
        c22451AlrA00.A01 = null;
        c22451AlrA00.A00 = 2;
        if (!(googleDriveViewData.A0L == EnumC25941CKn.A03)) {
            AbstractC22356AkH.A0T(googleDriveViewData.A0H).A08("RESTORE_WITH_GDRIVE_IO_ERROR");
        }
        objA02 = googleDriveViewData.A0D(e, c22451AlrA00);
        if (objA02 != c0ay) {
            objA02 = C0Es.A00;
        }
        if (objA02 == c0ay) {
        }
        return C0Es.A00;
    }

    public final Object A0D(Exception exc, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = A00(((C27443CvC) C273418w.A0D(this.A09)).A01(exc, this.A0L == EnumC25941CKn.A03, A07()), this, interfaceC09350Kg);
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    public final void A0E() {
        if (this.A0M.flowType != EnumC25941CKn.A03 || C24750yX.areEqual(this.A06.getValue(), C1m.A00)) {
            return;
        }
        D92 d92 = (D92) C273418w.A0D(this.A0C);
        synchronized (d92.A03) {
            if (d92.A00 instanceof C25) {
                D92.A00(d92, "SETUP_WITH_GDRIVE_OTHER_CANCEL", 9);
            }
        }
    }

    public final void A0F() {
        AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_SUCCESS");
        AbstractC22356AkH.A0T(this.A0H).A06(C0RG.A0Y);
    }

    public final void A0G() {
        int iOrdinal = this.A0L.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            AbstractC22356AkH.A0T(this.A0H).A01(this.A05, "RESTORE_WITH_GDRIVE_BACK_BUTTON_TAP");
        } else if (this.A0R) {
            D92.A00((D92) C273418w.A0D(this.A0C), "SETUP_WITH_GDRIVE_CLOSE_BUTTON_TAP", 9);
        } else {
            AbstractC22357AkI.A0T(this.A0I).A07("SETUP_WITH_GDRIVE_CLOSE_BUTTON_TAP");
        }
    }

    public final void A0H() {
        int iOrdinal = this.A0L.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            AbstractC22356AkH.A0T(this.A0H).A08("RESTORE_WITH_GDRIVE_SCREEN_IMPRESSION");
        } else if (this.A0R) {
            D92 d92 = (D92) C273418w.A0D(this.A0C);
            int iIntValue = this.A0N.intValue();
            D92.A00(d92, iIntValue != 0 ? iIntValue != 1 ? "SETUP_WITH_HIGH_FRICTION_RESTORE_SCREEN_IMPRESSION" : "SETUP_WITH_ADVANCE_SCREEN_IMPRESSION" : "SETUP_WITH_GDRIVE_SCREEN_IMPRESSION", 11);
        } else {
            DMU dmuA0T = AbstractC22357AkI.A0T(this.A0I);
            int iIntValue2 = this.A0N.intValue();
            dmuA0T.A09(iIntValue2 != 0 ? iIntValue2 != 1 ? "SETUP_WITH_HIGH_FRICTION_RESTORE_SCREEN_IMPRESSION" : "SETUP_WITH_ADVANCE_SCREEN_IMPRESSION" : "SETUP_WITH_GDRIVE_SCREEN_IMPRESSION");
        }
    }

    public final void A0I() {
        AbstractC22361AkM.A1C(this.A07, this.A0R ? EnumC25999CMt.A0Y : AbstractC22356AkH.A0T(this.A0H).A00);
    }

    public final void A0J(CPO cpo) {
        C24750yX.A0G(cpo, 0);
        if (cpo instanceof C25665C1b) {
            return;
        }
        if (this.A0L == EnumC25941CKn.A03) {
            ((CX2) C273418w.A0D(this.A0A)).A00("GDRIVE_ERROR_DIALOG_IMPRESSION");
        } else {
            AbstractC22356AkH.A0T(this.A0H).A08("GDRIVE_ERROR_DIALOG_IMPRESSION");
        }
    }

    public final void A0K(CIq cIq) {
        String str;
        int iOrdinal = cIq.ordinal();
        if (iOrdinal == 1) {
            str = "AUTO_RETRY_AFTER_INTERNAL_ERROR";
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            str = "AUTO_RETRY_AFTER_NO_GDRIVE_PERMISSION";
        }
        A05(this, str);
    }

    public final boolean A0L() {
        return C24750yX.areEqual(this.A06.getValue(), C1j.A00);
    }
}
