package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.cameracore.view.CompositeCapturePreviewView;
import com.facebook.messaging.montage.composer.model.CameraPreviewConfig;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IYw extends AbstractC37789HxV {
    public static final String __redex_internal_original_name = "MessengerCameraFragment";
    public FbUserSession A00;
    public C39193IiO A01;
    public J3K A02;
    public CameraPreviewConfig A03;
    public InterfaceC55626Rlo A04;
    public ImmutableMap A05;
    public final C273418w A07 = C273318u.A00(99980);
    public final C273418w A08 = AbstractC165607oQ.A0O();
    public final C273418w A06 = C273318u.A00(545);
    public final C273418w A0A = C273318u.A00(100811);
    public final C273418w A0B = AbstractC36436HSr.A0e();
    public final C273418w A0C = AbstractC93734aB.A0c();
    public final C273418w A0D = C273318u.A00(49243);
    public final C273418w A0E = C273518x.A00(16426);
    public final C273418w A09 = C273318u.A00(114870);

    public static final String A01(C6HY c6hy) {
        switch (AbstractC22359AkK.A03(c6hy)) {
            case 0:
            case 1:
                return AbstractC165597oP.A00(618);
            case 2:
                return AbstractC165597oP.A00(616);
            case 3:
            case 4:
                return AbstractC165597oP.A00(617);
            case 5:
                return "messenger_camera_preview";
            case 6:
                return "qr_code";
            case 7:
                return "messenger_eb_network_verification_qr_code";
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0465  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02() {
        J8Q j8q;
        String str;
        boolean z;
        int i;
        if (this.A02 == null && (j8q = super.A01) != null && j8q.A00.A1G.A04() == C6HZ.A02) {
            C273418w.A0G(this.A07);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (((C49W) C1C7.A05(fbUserSession, 65713)).BYq()) {
                C39193IiO c39193IiO = this.A01;
                if (c39193IiO != null) {
                    c39193IiO.A0V(2);
                    return;
                }
                return;
            }
            if (super.A02 != null && EnumC40731qI.A03 == AbstractC40711qG.A00(getContext())) {
                C41976Jt4 c41976Jt4 = super.A02;
                if (c41976Jt4 != null) {
                    c41976Jt4.A03();
                    return;
                }
                return;
            }
            J8Q j8q2 = super.A01;
            C24750yX.A0F(j8q2);
            if (C6HW.A06(j8q2.A01.A0A)) {
                if (this.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Context contextRequireContext = requireContext();
                J8Q j8q3 = super.A01;
                C24750yX.A0F(j8q3);
                J8Q j8q4 = super.A01;
                C24750yX.A0F(j8q4);
                int iA0D = AbstractC36436HSr.A0D(j8q4.A01.A0A, 0);
                EnumC39769Iuc enumC39769Iuc = iA0D != 64 ? iA0D != 65 ? EnumC39769Iuc.A04 : EnumC39769Iuc.A03 : EnumC39769Iuc.A02;
                C24750yX.A0G(j8q3, 3);
                C40829JUg c40829JUg = new C40829JUg();
                c40829JUg.A01 = contextRequireContext;
                c40829JUg.A09 = j8q3;
                c40829JUg.A0A = enumC39769Iuc;
                c40829JUg.A08 = (C56522fu) C272118f.A01(66946);
                c40829JUg.A04 = C273518x.A00(16436);
                c40829JUg.A02 = new C23J(false);
                c40829JUg.A07 = AbstractC165607oQ.A0J();
                c40829JUg.A06 = C27791Ba.A00(contextRequireContext, 65901);
                c40829JUg.A05 = C273318u.A00(99091);
                j8q3.A01.A0B.A0K.get("qr_code_hash");
                c40829JUg.A00 = C18N.A0B(C1CO.A03(), 72622962058396897L);
                c40829JUg.A03 = AbstractC165607oQ.A0P();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A04 = new C58794Tcm(c40829JUg, this);
            }
            C4MP c4mp = (C4MP) C273418w.A0D(this.A06);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C40760JRf c40760JRf = super.A09;
            C39193IiO c39193IiO2 = this.A01;
            JY3 jy3 = super.A0A;
            JNL jnl = super.A0D;
            C40761JRg c40761JRg = super.A0B;
            InterfaceC165107nL interfaceC165107nLA01 = ((C51p) C273418w.A0D(this.A0D)).A01(this);
            J8Q j8q5 = super.A01;
            C24750yX.A0F(j8q5);
            C6HY c6hy = j8q5.A01.A0B.A0D;
            J8Q j8q6 = super.A01;
            C24750yX.A0F(j8q6);
            C6HU c6hu = j8q6.A01.A09;
            J8Q j8q7 = super.A01;
            C24750yX.A0F(j8q7);
            C6HV c6hv = j8q7.A01.A0A;
            InterfaceC55626Rlo interfaceC55626Rlo = this.A04;
            FragmentActivity activity = getActivity();
            ImmutableMap immutableMap = this.A05;
            AbstractC272018e.A0F(c4mp);
            try {
                C24750yX.A0G(c40760JRf, 3);
                AbstractC93764aE.A14(jy3, jnl, c40761JRg);
                AbstractC93744aC.A1L(c6hy, 9, c6hu);
                C24750yX.A0G(c6hv, 12);
                J3K j3k = new J3K();
                AbstractC272018e.A05(114891);
                if (c39193IiO2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA01 = A01(c6hy);
                C41793Jng c41793Jng = new C41793Jng();
                c41793Jng.A03 = fbUserSession2;
                c41793Jng.A0k = strA01;
                c41793Jng.A0V = c40760JRf;
                c41793Jng.A0T = c39193IiO2;
                c41793Jng.A0W = jy3;
                c41793Jng.A0Z = jnl;
                c41793Jng.A0X = c40761JRg;
                c41793Jng.A0e = interfaceC165107nLA01;
                c41793Jng.A0Y = c6hv;
                c41793Jng.A05 = interfaceC55626Rlo;
                c41793Jng.A01 = activity;
                c41793Jng.A0f = immutableMap;
                Context contextA0B = AbstractC93734aB.A0B(c39193IiO2);
                c41793Jng.A02 = contextA0B;
                c41793Jng.A0A = C273518x.A00(16709);
                c41793Jng.A0C = C273518x.A00(131745);
                c41793Jng.A0D = C273518x.A00(66471);
                c41793Jng.A0E = C273518x.A00(114890);
                c41793Jng.A0K = C273518x.A00(16421);
                c41793Jng.A0J = C273318u.A01(contextA0B, 66331);
                c41793Jng.A0H = C273318u.A01(c41793Jng.A02, 67667);
                c41793Jng.A0G = C273518x.A00(65727);
                c41793Jng.A0I = C273318u.A01(c41793Jng.A02, 68403);
                c41793Jng.A0B = C273318u.A01(c41793Jng.A02, 533);
                Context context = c41793Jng.A02;
                C24750yX.A0G(context, 1);
                J4N j4n = new J4N();
                j4n.A00 = context;
                j4n.A01 = C273518x.A00(16414);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41793Jng.A0Q = j4n;
                c41793Jng.A0F = C273318u.A01(c41793Jng.A02, 100811);
                c41793Jng.A0m = AbstractC36435HSq.A1K(false);
                c41793Jng.A0g = new RunnableC42945KRx(c41793Jng);
                c41793Jng.A0h = new RunnableC43017KUr(c41793Jng, 2);
                c41793Jng.A0i = new RunnableC43017KUr(c41793Jng, 4);
                c41793Jng.A0a = (GLO) AbstractC272018e.A05(99091);
                if (immutableMap == null || (str = (String) immutableMap.get("qr_code_hash")) == null) {
                    str = "";
                }
                c41793Jng.A0l = str;
                String[] strArr = ((J2B) C273418w.A0D(c41793Jng.A0E)).A00;
                C24750yX.A0G(strArr, 1);
                if (C6HW.A06(c6hv)) {
                    strArr = new String[]{"android.permission.CAMERA"};
                }
                c41793Jng.A0q = strArr;
                Activity activity2 = c41793Jng.A01;
                if (activity2 != null) {
                    L77 l77 = (L77) C272118f.A01(65777);
                    for (String str2 : strArr) {
                        if (!l77.A08(str2) && !l77.A05(activity2, str2)) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                } else {
                    z = true;
                }
                c41793Jng.A0p = z;
                c41793Jng.A0j = C24750yX.A04(c6hv.toString());
                c41793Jng.A02 = contextA0B;
                C273318u.A05(contextA0B, 147829);
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                JVZ jvz = new JVZ(c41793Jng);
                c41793Jng.A0R = jvz;
                c41793Jng.A04 = new K48(fbUserSession2, c41793Jng);
                IZZ izz = new IZZ(c41793Jng);
                Set set = jy3.A04;
                set.add(izz);
                c41793Jng.A09 = C27791Ba.A00(c41793Jng.A02, 49494);
                c41793Jng.A0d = fbSharedPreferencesA0W;
                C40803JTe c40803JTe = new C40803JTe();
                c40803JTe.A00 = c39193IiO2;
                c40803JTe.A01 = C273318u.A00(49282);
                c40803JTe.A02 = new RunnableC43126KYw(c40803JTe);
                c40803JTe.A03 = AbstractC36439HSu.A0f(c39193IiO2, R.id._name_removed__res_0x7f0b08c6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41793Jng.A0S = c40803JTe;
                c41793Jng.A0L = ((C40265J7g) AbstractC93744aC.A0c(c41793Jng.A02, 1, 114881)).A04;
                c39193IiO2.A02 = jvz;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                R7L r7lA00 = AbstractC53628QTy.A00(c41793Jng.A02, new QHH(timeUnit.toNanos(71L), timeUnit.toNanos(50L)), c41793Jng.A0k);
                c41793Jng.A07 = r7lA00;
                r7lA00.A08(2073600);
                Context context2 = c41793Jng.A02;
                if (c6hu == C6HU.A04) {
                    FbSharedPreferences fbSharedPreferences = c41793Jng.A0d;
                    C24750yX.A0G(context2, 0);
                    C24750yX.A0G(fbSharedPreferences, 1);
                    i = 1;
                    if (!fbSharedPreferences.Ac7(AbstractC40562JJd.A00, true) || !QV5.A00(context2.getPackageManager()).contains(EnumC174368Cd.FRONT)) {
                    }
                } else if (c6hu == C6HU.A03) {
                    i = 1;
                    if (!QV5.A00(context2.getPackageManager()).contains(EnumC174368Cd.FRONT)) {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                r7lA00.A07(i);
                R7L.A00(r7lA00).D2n(2097152);
                R7L.A00(r7lA00).D6Q(2073600);
                ((C51678OxX) R7L.A00(r7lA00)).A0U = true;
                ((C51678OxX) R7L.A00(r7lA00)).A0R = true;
                View view = new View(c41793Jng.A02);
                view.setBackgroundColor(-1);
                R7L.A00(r7lA00).CzP(view);
                P3F p3f = InterfaceC56152Rwr.A00;
                InterfaceC55976Rtc interfaceC55976Rtc = r7lA00.A00;
                c41793Jng.A0c = (InterfaceC56152Rwr) interfaceC55976Rtc.AfJ(p3f);
                InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC55976Rtc.AfJ(L6J.A01);
                C24750yX.A0C(interfaceC56160RwzAfJ);
                L6J l6j = (L6J) interfaceC56160RwzAfJ;
                Context context3 = c41793Jng.A02;
                C41657JlG c41657JlG = new C41657JlG(c41793Jng);
                C24750yX.A0G(context3, 1);
                C24750yX.A0G(l6j, 2);
                J5A j5a = new J5A();
                j5a.A00 = context3;
                j5a.A01 = l6j;
                j5a.A03 = c41657JlG;
                j5a.A02 = C273318u.A01(context3, 100811);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41793Jng.A0N = j5a;
                InterfaceC56160Rwz interfaceC56160RwzAfJ2 = interfaceC55976Rtc.AfJ(InterfaceC56147Rwm.A00);
                C24750yX.A0C(interfaceC56160RwzAfJ2);
                InterfaceC56147Rwm interfaceC56147Rwm = (InterfaceC56147Rwm) interfaceC56160RwzAfJ2;
                InterfaceC56160Rwz interfaceC56160RwzAfJ3 = interfaceC55976Rtc.AfJ(InterfaceC56128RwT.A00);
                C24750yX.A0C(interfaceC56160RwzAfJ3);
                InterfaceC56128RwT interfaceC56128RwT = (InterfaceC56128RwT) interfaceC56160RwzAfJ3;
                Context context4 = c41793Jng.A02;
                C40848JVa c40848JVa = new C40848JVa(c41793Jng);
                C18O.A1L(context4, 2, interfaceC56147Rwm);
                C24750yX.A0G(interfaceC56128RwT, 4);
                J6X j6x = new J6X();
                j6x.A01 = fbUserSession2;
                j6x.A00 = context4;
                j6x.A04 = interfaceC56147Rwm;
                j6x.A03 = interfaceC56128RwT;
                j6x.A0A = c40848JVa;
                j6x.A08 = C273518x.A00(16421);
                j6x.A07 = C273518x.A00(65727);
                j6x.A06 = C273318u.A01(context4, 100811);
                j6x.A05 = C27791Ba.A00(context4, 49494);
                j6x.A02 = new K4D(fbUserSession2, j6x);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41793Jng.A0P = j6x;
                c41793Jng.A08 = (L6I) interfaceC55976Rtc.AfJ(L6I.A00);
                Context context5 = c41793Jng.A02;
                C41657JlG c41657JlG2 = new C41657JlG(c41793Jng);
                JNC jnc = new JNC(c41793Jng);
                C24750yX.A0G(context5, 1);
                J5B j5b = new J5B();
                j5b.A00 = l6j;
                j5b.A01 = c41657JlG2;
                j5b.A02 = jnc;
                C273318u.A01(context5, 100811);
                j5b.A03 = AbstractC93734aB.A1C(context5);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41793Jng.A0O = j5b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                j3k.A00 = c41793Jng;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A02 = j3k;
                if (super.A03 != null) {
                    if (this.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41793Jng c41793Jng2 = j3k.A00;
                    if (!AbstractC21079A2c.A02(c41793Jng2.A0Y, c41793Jng2.A0e, ((J2B) C273418w.A0D(c41793Jng2.A0E)).A00)) {
                        C40912JXp c40912JXp = (C40912JXp) C273418w.A0D(this.A09);
                        FbUserSession fbUserSession3 = this.A00;
                        if (fbUserSession3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str3 = super.A03;
                        if (str3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!c40912JXp.A01.A00(fbUserSession3)) {
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40912JXp.A00), C18M.A00(1838));
                            if (c62112rgA0A.isSampled()) {
                                AbstractC36437HSs.A1O(c62112rgA0A, str3);
                            }
                        }
                    }
                }
                set.add(new C38780IZa(this));
                J8Q j8q8 = super.A01;
                if (j8q8 != null) {
                    jy3.A00(j8q8.A01());
                }
                super.A08 = ((C81463qK) C273418w.A0D(this.A0B)).A07();
                J3K j3k2 = this.A02;
                C24750yX.A0F(j3k2);
                JND jnd = new JND(this);
                j3k2.A00.A0U = new JNE(j3k2);
                j3k2.A01 = jnd;
                A1Y();
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z && isAdded()) {
            A02();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle != null) {
            super.A03 = bundle.getString("MONTAGE_CREATION_SESSION_ID");
            this.A03 = (CameraPreviewConfig) bundle.getParcelable("MONTAGE_CAMERA_PREVIEW_CONFIG");
        } else if (bundle2 != null) {
            super.A03 = bundle2.getString("MONTAGE_CREATION_SESSION_ID");
            this.A03 = (CameraPreviewConfig) bundle2.getParcelable("MONTAGE_CAMERA_PREVIEW_CONFIG");
            this.A05 = (ImmutableMap) bundle2.getSerializable("MONTAGE_CAMERA_LOGGING_EXTRAS");
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0094  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C39193IiO c39193IiO;
        Float f;
        C39193IiO c39193IiO2;
        ImmutableMap immutableMap;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(165064546);
        J8Q j8q = super.A01;
        if (j8q == null || !C6HW.A06(j8q.A01.A0A)) {
            c39193IiO = new C39193IiO(requireContext(), RegularImmutableMap.A03, null, false);
        } else {
            String strA01 = A01(j8q.A01.A0B.A0D);
            Context contextRequireContext = requireContext();
            if (this.A05 == null) {
                C273418w.A0G(this.A0B);
                if (this.A00 == null) {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -1042504104;
                    C0DX.A08(i, iA02);
                    throw illegalStateExceptionA0P;
                }
                if (C18N.A1X(C1CO.A03(), 72341328168688409L)) {
                    immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap);
                } else {
                    immutableMap = this.A05;
                    if (immutableMap == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = 1794033507;
                        C0DX.A08(i, iA02);
                        throw illegalStateExceptionA0P;
                    }
                }
                c39193IiO = new C39193IiO(contextRequireContext, immutableMap, strA01, true);
            }
        }
        this.A01 = c39193IiO;
        AbstractC22359AkK.A19(c39193IiO);
        CameraPreviewConfig cameraPreviewConfig = this.A03;
        if (cameraPreviewConfig != null && (f = cameraPreviewConfig.A00) != null && (c39193IiO2 = this.A01) != null) {
            C40282J8c c40282J8c = c39193IiO2.A08;
            if (!C24750yX.A0S(c40282J8c.A02, f)) {
                c40282J8c.A02 = f;
                c40282J8c.A01.requestLayout();
            }
            C43961wV c43961wV = c39193IiO2.A0B;
            if (c43961wV.A05()) {
                C40282J8c c40282J8c2 = ((CompositeCapturePreviewView) c43961wV.A01()).A00;
                if (!C24750yX.A0S(c40282J8c2.A02, f)) {
                    c40282J8c2.A02 = f;
                    c40282J8c2.A01.requestLayout();
                }
            }
        }
        C0DX.A08(-1778780281, iA02);
        return c39193IiO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-110987059);
        J3K j3k = this.A02;
        if (j3k != null) {
            if (this.A00 == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-1817581562, iA02);
                throw illegalStateExceptionA0O;
            }
            j3k.A00.A07.destroy();
        }
        super.onDestroy();
        C0DX.A08(928718913, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2031480455);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1927133080, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1413999012);
        J3K j3k = this.A02;
        if (j3k != null) {
            if (this.A00 == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(1256784283, iA02);
                throw illegalStateExceptionA0O;
            }
            C41793Jng c41793Jng = j3k.A00;
            AbstractC21079A2c.A00();
            C39193IiO c39193IiO = c41793Jng.A0T;
            if (c39193IiO != null) {
                c39193IiO.A0U();
                c39193IiO.A0G.A03();
            }
        }
        super.onPause();
        C0DX.A08(-438293094, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(199881253);
        super.onResume();
        C0DX.A08(257558371, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putString("MONTAGE_CREATION_SESSION_ID", super.A03);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A02();
    }
}
