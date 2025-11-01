package p000X;

import android.os.CancellationSignal;
import android.text.InputFilter;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.FlowLiveDataConversions;
import com.facebook.acra.util.JavaProcFileReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbConfirmRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsResetYourRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;
import com.facebook.messaging.encryptedbackups.utils.debug.EncryptedBackupDebugActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E3Y extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1549$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E3Y(Object obj, int i) {
        super(1);
        this.f1549$t = i;
        this.A00 = obj;
    }

    public static E3Y A00(Object obj, int i) {
        return new E3Y(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:353:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06eb  */
    /* JADX WARN: Type inference failed for: r1v101, types: [X.22G] */
    /* JADX WARN: Type inference failed for: r1v59, types: [com.facebook.messaging.encryptedbackups.basefragment.BaseFragment] */
    /* JADX WARN: Type inference failed for: r5v18, types: [X.CoY, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        E9S e9s;
        C22877At9 c22877At9A2N;
        String str2;
        boolean z;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2;
        C22877At9 c22877At9A2N2;
        String strA0b;
        String str3;
        UserFlowLogger userFlowLoggerA0O;
        long jA0C;
        String str4;
        String str5;
        C27480Cvp c27480CvpA0I;
        Function2 c22476AmG;
        Class cls;
        C27480Cvp c27480CvpA0I2;
        Object obj2;
        int i;
        Function2 c29996E4l;
        switch (this.f1549$t) {
            case 0:
                c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                c29996E4l = C22602AoL.A01(this.A00, 48);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 1:
                c27480CvpA0I = (C27480Cvp) obj;
                C24750yX.A0G(c27480CvpA0I, 0);
                Object obj3 = this.A00;
                c27480CvpA0I.A00(C22602AoL.A01(obj3, 49));
                E4T e4t = E4T.A00;
                C24750yX.A0G(e4t, 0);
                c27480CvpA0I.A00.A02.add(new HTW(e4t, 19));
                C27833D8q.A00(c27480CvpA0I, D5G.class, new C22476AmG(29, obj3, c27480CvpA0I));
                C27833D8q.A00(c27480CvpA0I, D5K.class, new C22476AmG(30, obj3, c27480CvpA0I));
                c22476AmG = new C22476AmG(31, obj3, c27480CvpA0I);
                cls = D5J.class;
                C27833D8q.A00(c27480CvpA0I, cls, c22476AmG);
                return C0Es.A00;
            case 2:
                c27480CvpA0I2 = (C27480Cvp) obj;
                C24750yX.A0G(c27480CvpA0I2, 0);
                c29996E4l = new C29996E4l(this.A00, 0);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 3:
                c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                obj2 = this.A00;
                i = 1;
                c29996E4l = new C29996E4l(obj2, i);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 4:
                c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                obj2 = this.A00;
                i = 2;
                c29996E4l = new C29996E4l(obj2, i);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 5:
                c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                obj2 = this.A00;
                i = 3;
                c29996E4l = new C29996E4l(obj2, i);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 6:
                c27480CvpA0I = AbstractC22356AkH.A0I(obj);
                C27833D8q.A00(c27480CvpA0I, C23914BQr.class, new C22476AmG(32, this.A00, c27480CvpA0I));
                C27833D8q.A00(c27480CvpA0I, D5I.class, new C29996E4l(c27480CvpA0I, 4));
                c22476AmG = new C29996E4l(c27480CvpA0I, 5);
                cls = D5M.class;
                C27833D8q.A00(c27480CvpA0I, cls, c22476AmG);
                return C0Es.A00;
            case 7:
                CPA cpa = (CPA) obj;
                C24750yX.A0G(cpa, 0);
                if (cpa instanceof B6M) {
                    EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) this.A00;
                    ?? r5 = (AbstractC27081CoY) ((B6M) cpa).A03;
                    AbstractC22357AkI.A0G(ebOneTimeCodeGenerateFlowViewData.A07).A01(ebOneTimeCodeGenerateFlowViewData.A03, r5);
                    if (r5 instanceof E7Y) {
                        userFlowLoggerA0O = AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData.A08);
                        jA0C = ((E7Y) r5).B8I();
                        str4 = "CURRENT_STATE";
                        str5 = r5.A00;
                        userFlowLoggerA0O.flowAnnotateWithCrucialData(jA0C, str4, str5);
                    }
                    return C0Es.A00;
                }
                if (!(cpa instanceof B6L)) {
                    throw C18N.A16();
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Invalid state transition: ");
                B6L b6l = (B6L) cpa;
                sbA0k.append(b6l.A01);
                sbA0k.append(JavaProcFileReader.LS_SYMLINK_ARROW);
                strA0b = AnonymousClass001.A0b(b6l.A00, sbA0k);
                str3 = "EbOneTimeCodeGenerateFlowViewData";
                C18960nH.A0E(str3, strA0b);
                return C0Es.A00;
            case 8:
                C24600BiP c24600BiP = (C24600BiP) this.A00;
                c24600BiP.A01.BvA(c24600BiP.A03);
                return C0Es.A00;
            case 9:
            case 10:
                List listA0x = AbstractC22355AkG.A0x(obj);
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A00;
                if (AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel.A0I)) {
                    AbstractC22356AkH.A1U(ebOneTimeCodeRestoreViewModel.A0I, AnonymousClass001.A0K());
                    if (listA0x.isEmpty()) {
                        AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_VIEW_ALL_DEVICES_SCREEN_EMPTY_LIST");
                    }
                }
                return C0Es.A00;
            case 11:
            case 12:
                ((CancellationSignal) this.A00).cancel();
                return C0Es.A00;
            case 13:
                C0DK c0dk = (C0DK) obj;
                C24750yX.A0G(c0dk, 0);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(AbstractC165627oS.A0o(((CVM) this.A00).A03).Amk());
                C29842DzN c29842DzN = C29842DzN.A00;
                c0dk.A05(foregroundColorSpan, 33);
                C0DK c0dk2 = (C0DK) c29842DzN.invoke(c0dk);
                c0dk2.A01();
                return c0dk2;
            case 14:
                CVM cvm = (CVM) this.A00;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = cvm.A01;
                if (dialogInterfaceC37358Hog == null) {
                    str = "confirmationDialog";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C27369Ctb c27369Ctb = cvm.A06;
                if (c27369Ctb != null) {
                    if (C24750yX.areEqual(c27369Ctb.A03.getValue(), C25668C3b.A00)) {
                        if (!dialogInterfaceC37358Hog.isShowing()) {
                            dialogInterfaceC37358Hog.show();
                        }
                    } else if (dialogInterfaceC37358Hog.isShowing()) {
                        dialogInterfaceC37358Hog.dismiss();
                    }
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                if (AnonymousClass001.A1U(obj)) {
                    CVM cvm2 = (CVM) this.A00;
                    C26860Ckk c26860Ckk = cvm2.A05;
                    if (c26860Ckk != null) {
                        c26860Ckk.A00.finishAndRemoveTask();
                    }
                    cvm2.A05 = null;
                }
                return C0Es.A00;
            case 16:
                c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                obj2 = this.A00;
                i = 6;
                c29996E4l = new C29996E4l(obj2, i);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 17:
                c27480CvpA0I = AbstractC22356AkH.A0I(obj);
                Object obj4 = this.A00;
                c27480CvpA0I.A00(new C29996E4l(obj4, 7));
                C27833D8q.A00(c27480CvpA0I, C27721D1g.class, new C22476AmG(36, obj4, c27480CvpA0I));
                c22476AmG = new C22476AmG(37, obj4, c27480CvpA0I);
                cls = D1h.class;
                C27833D8q.A00(c27480CvpA0I, cls, c22476AmG);
                return C0Es.A00;
            case 18:
                c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                obj2 = this.A00;
                i = 8;
                c29996E4l = new C29996E4l(obj2, i);
                c27480CvpA0I2.A00(c29996E4l);
                return C0Es.A00;
            case 19:
                c27480CvpA0I = AbstractC22356AkH.A0I(obj);
                c22476AmG = new C22476AmG(38, this.A00, c27480CvpA0I);
                cls = C23892BPt.class;
                C27833D8q.A00(c27480CvpA0I, cls, c22476AmG);
                return C0Es.A00;
            case 20:
                CPA cpa2 = (CPA) obj;
                C24750yX.A0G(cpa2, 0);
                if (cpa2 instanceof B6M) {
                    C27369Ctb c27369Ctb2 = (C27369Ctb) this.A00;
                    AbstractC27082CoZ abstractC27082CoZ = (AbstractC27082CoZ) ((B6M) cpa2).A03;
                    Map map = C27369Ctb.A0B;
                    AbstractC22357AkI.A0G(c27369Ctb2.A06).A01(c27369Ctb2.A03, abstractC27082CoZ);
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27369Ctb2.A07);
                    jA0C = AbstractC22358AkJ.A0C(c27369Ctb2.A0A);
                    str4 = "CURRENT_STATE";
                    str5 = abstractC27082CoZ.A00;
                    userFlowLoggerA0O.flowAnnotateWithCrucialData(jA0C, str4, str5);
                    return C0Es.A00;
                }
                if (!(cpa2 instanceof B6L)) {
                    throw C18N.A16();
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Invalid state transition: ");
                B6L b6l2 = (B6L) cpa2;
                sbA0k2.append(b6l2.A01);
                sbA0k2.append(JavaProcFileReader.LS_SYMLINK_ARROW);
                strA0b = AnonymousClass001.A0b(b6l2.A00, sbA0k2);
                str3 = "EbPinResetFlowViewData";
                C18960nH.A0E(str3, strA0b);
                return C0Es.A00;
            case 21:
                C27209Cqe c27209Cqe = (C27209Cqe) obj;
                C24750yX.A0G(c27209Cqe, 0);
                Object obj5 = this.A00;
                Map map2 = C27369Ctb.A0B;
                C25669C3c c25669C3c = C25669C3c.A00;
                C24750yX.A0G(c25669C3c, 0);
                c27209Cqe.A00 = c25669C3c;
                C27833D8q.A01(c27209Cqe, C25669C3c.class, A00(obj5, 19));
                C27833D8q.A01(c27209Cqe, C25668C3b.class, A00(obj5, 17));
                C27833D8q.A01(c27209Cqe, C25667C3a.class, A00(obj5, 18));
                C27833D8q.A01(c27209Cqe, C3Z.class, A00(obj5, 16));
                c27209Cqe.A01.add(A00(obj5, 20));
                return C0Es.A00;
            case 22:
                ((C25158BrP) this.A00).A01.A00.A0z();
                return C0Es.A00;
            case 23:
                str2 = (String) obj;
                z = false;
                C24750yX.A0G(str2, 0);
                encryptedBackupsBaseFragment = ((C24729BkU) this.A00).A03.A00;
                EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q = encryptedBackupsBaseFragment.A1q();
                encryptedBackupsNuxViewDataA1q.A01 = str2;
                AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(encryptedBackupsNuxViewDataA1q.A09), encryptedBackupsNuxViewDataA1q.A04, z);
                if (str2.length() == 40) {
                    EncryptedBackupsNuxViewData.A00(encryptedBackupsNuxViewDataA1q, z);
                }
                return C0Es.A00;
            case 24:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C24729BkU c24729BkU = (C24729BkU) this.A00;
                FbUserSession fbUserSession = c24729BkU.A01;
                C28u c28u = C28u.CENTER;
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
                long jA07 = AbstractC22359AkK.A07();
                EnumC45451zD enumC45451zD = EnumC45451zD.A06;
                C29X c29xA0K = AbstractC165637oT.A0K(c29xA0d, AbstractC165607oQ.A0r(0, jA07), 0, C18O.A05(enumC45451zD));
                C41681s6 c41681s6 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
                c2heA0o.A2h(2132031010);
                c2heA0o.A2p(c24729BkU.A04);
                c2heA0o.A2a();
                c2heA0o.A2D(true);
                c2heA0o.A2U();
                float f = AbstractC26689Chx.A01;
                c2heA0o.A0s(f);
                c2heA0o.A2Q();
                C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA0o, 0);
                c2heA0e.A2v(false);
                c2heA0e.A2h(2132031009);
                c2heA0e.A2p(c24729BkU.A04);
                c2heA0e.A2Z();
                c2heA0e.A2V();
                c2heA0e.A0s(f);
                c2heA0e.A2Q();
                AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
                C29X c29xA0K2 = AbstractC22363AkO.A0K(C61692qy.A01(null, num, C28u.STRETCH, 1), enumC45451zD, 0);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
                C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0P(c29xA0K2, AbstractC22352AkD.A00(enumC45451zD2), 0), num, c24729BkU.A00, 2);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                MigColorScheme migColorScheme = c24729BkU.A04;
                C57162hE c57162hE = c24729BkU.A02;
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132031488);
                E3Y e3yA00 = A00(c24729BkU, 23);
                ArrayList arrayListA1D = AbstractC16250gj.A1D(new InputFilter.AllCaps());
                AbstractC165617oR.A1U(fbUserSession, 1, arrayListA1D);
                C24750yX.A0G(migColorScheme, 12);
                C25128Bqv c25128Bqv = new C25128Bqv();
                c25128Bqv.A04 = fbUserSession;
                c25128Bqv.A02 = 4;
                c25128Bqv.A03 = 2;
                c25128Bqv.A01 = 5;
                c25128Bqv.A0C = true;
                c25128Bqv.A07 = null;
                c25128Bqv.A05 = c57162hE;
                c25128Bqv.A09 = arrayListA1D;
                c25128Bqv.A00 = 4097;
                c25128Bqv.A08 = strA08;
                c25128Bqv.A06 = migColorScheme;
                c25128Bqv.A0B = e3yA00;
                c25128Bqv.A0A = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22358AkJ.A1D(c25128Bqv, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
                AnonymousClass271 anonymousClass271A0Y = null;
                if (c24729BkU.A05) {
                    C29X c29xA012 = C61692qy.A01(null, num, c28u, 1);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                    C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
                    c2heA0p.A2Q();
                    AbstractC165617oR.A1I(c2heA0p, enumC45451zD2);
                    AbstractC93744aC.A1E(c2heA0p, EnumC45451zD.A05);
                    c2heA0p.A2p(c24729BkU.A04);
                    c2heA0p.A2h(2132022124);
                    c2heA0p.A2W();
                    c2heA0p.A2n(C29V.A06);
                    AbstractC93744aC.A1H(c2h4A0V3, c2heA0p);
                    anonymousClass271A0Y = C2H5.A0Y(c41681s62, c2h4A0V3, c29xA012);
                }
                c2h4A0V.A00(anonymousClass271A0Y);
                if (c24729BkU.A07) {
                    C22876At8 c22876At8A05 = C22877At9.A05(c41681s62);
                    c22876At8A05.A27("EbConfirmRecoveryCodeComponent-progressIndicator");
                    c22876At8A05.A2P(25.0f);
                    c22876At8A05.A2Q(c24729BkU.A04);
                    c22877At9A2N2 = c22876At8A05.A2N();
                } else {
                    c22877At9A2N2 = null;
                }
                AbstractC22358AkJ.A1C(c22877At9A2N2, c41681s6, c2h4A0V, c2h4, c29xA0K);
                return C0Es.A00;
            case 25:
            case 26:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                encryptedBackupsBaseFragment2 = (BaseFragment) this.A00;
                encryptedBackupsBaseFragment2.A1g();
                return C0Es.A00;
            case 27:
                EnumC25895CIt enumC25895CIt = (EnumC25895CIt) obj;
                if (enumC25895CIt != null) {
                    int iOrdinal = enumC25895CIt.ordinal();
                    if (iOrdinal == 0) {
                        E9S e9s2 = ((EbConfirmRecoveryCodeFragment) this.A00).A01;
                        if (e9s2 != null) {
                            e9s2.CQD();
                            return C0Es.A00;
                        }
                        str = "backupRestoreResultListener";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (iOrdinal == 1) {
                        EbConfirmRecoveryCodeFragment ebConfirmRecoveryCodeFragment = (EbConfirmRecoveryCodeFragment) this.A00;
                        AbstractC22357AkI.A0T(ebConfirmRecoveryCodeFragment.A02).A09("CONFIRM_40C_CODE_API_FAILURE");
                        e9s = ebConfirmRecoveryCodeFragment.A01;
                        if (e9s != null) {
                            e9s.CQB();
                            return C0Es.A00;
                        }
                        str = "backupRestoreResultListener";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                throw C18N.A16();
            case 28:
                EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment = (EbEmployeeRecoveryCodeMigrationFragment) this.A00;
                AbstractC93754aD.A1J(obj);
                if (!(obj instanceof C25675C3i)) {
                    if (obj instanceof C25674C3h) {
                        ebEmployeeRecoveryCodeMigrationFragment.A1g();
                    } else {
                        if (!(obj instanceof C25672C3f)) {
                            if (!(obj instanceof C25673C3g)) {
                                throw C18N.A16();
                            }
                            AbstractC22354AkF.A1S(EnumC26000CMu.A0s, ebEmployeeRecoveryCodeMigrationFragment);
                            CX3 cx3 = ebEmployeeRecoveryCodeMigrationFragment.A00;
                            if (cx3 != null) {
                                AbstractC22357AkI.A0G(cx3.A02).A01(cx3.A00, C25675C3i.A00);
                            }
                            str = "viewData";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        ebEmployeeRecoveryCodeMigrationFragment.A1g();
                        AbstractC22357AkI.A0T(ebEmployeeRecoveryCodeMigrationFragment.A04).A09("DELETE_BACKUP_FAILURE_DIALOG_IMPRESSION");
                        ebEmployeeRecoveryCodeMigrationFragment.A1l(AbstractC22354AkF.A0x(ebEmployeeRecoveryCodeMigrationFragment, 2132018599), AbstractC22354AkF.A0x(ebEmployeeRecoveryCodeMigrationFragment, 2132022120), AbstractC22354AkF.A0x(ebEmployeeRecoveryCodeMigrationFragment, 2132022204), AbstractC22354AkF.A0x(ebEmployeeRecoveryCodeMigrationFragment, 2132022121), C22452Als.A00(ebEmployeeRecoveryCodeMigrationFragment, 39), C22452Als.A00(ebEmployeeRecoveryCodeMigrationFragment, 40));
                    }
                }
                return C0Es.A00;
            case 29:
                C2H4 c2h42 = (C2H4) obj;
                C24750yX.A0G(c2h42, 0);
                C24223BcK c24223BcK = (C24223BcK) this.A00;
                C28u c28u2 = C28u.CENTER;
                C29Y c29y2 = C29X.A02;
                C29X c29xA0K3 = AbstractC165637oT.A0K(AbstractC165637oT.A0V(C0RG.A00, c28u2, 1), AbstractC165607oQ.A0r(0, AbstractC22359AkK.A07()), 0, C18O.A05(EnumC45451zD.A06));
                C41681s6 c41681s63 = c2h42.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                C41681s6 c41681s64 = c2h4A0V4.A00;
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s64, false);
                c2heA0o2.A2h(2132031772);
                c2heA0o2.A2p(c24223BcK.A02);
                c2heA0o2.A2a();
                c2heA0o2.A2D(true);
                c2heA0o2.A2U();
                float f2 = AbstractC26689Chx.A01;
                c2heA0o2.A0s(f2);
                c2heA0o2.A2Q();
                C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s64, c2h4A0V4, c2heA0o2, 0);
                c2heA0e2.A2v(false);
                c2heA0e2.A2h(2132031770);
                c2heA0e2.A2p(c24223BcK.A02);
                c2heA0e2.A2Z();
                c2heA0e2.A2V();
                c2heA0e2.A0s(f2);
                c2heA0e2.A2Q();
                AbstractC22358AkJ.A1C(c2heA0e2.A2N(), c41681s63, c2h4A0V4, c2h42, c29xA0K3);
                return C0Es.A00;
            case 30:
                str2 = (String) obj;
                z = false;
                C24750yX.A0G(str2, 0);
                encryptedBackupsBaseFragment = ((C24812Blp) this.A00).A03.A01;
                EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q2 = encryptedBackupsBaseFragment.A1q();
                encryptedBackupsNuxViewDataA1q2.A01 = str2;
                AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(encryptedBackupsNuxViewDataA1q2.A09), encryptedBackupsNuxViewDataA1q2.A04, z);
                if (str2.length() == 40) {
                }
                return C0Es.A00;
            case 31:
                C2H4 c2h43 = (C2H4) obj;
                C24750yX.A0G(c2h43, 0);
                C24812Blp c24812Blp = (C24812Blp) this.A00;
                FbUserSession fbUserSession2 = c24812Blp.A01;
                C28u c28u3 = C28u.CENTER;
                C29Y c29y3 = C29X.A02;
                Integer num2 = C0RG.A00;
                C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num2, c28u3, 1));
                long jA072 = AbstractC22359AkK.A07();
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A06;
                C29X c29xA0K4 = AbstractC165637oT.A0K(c29xA0d2, AbstractC165607oQ.A0r(0, jA072), 0, C18O.A05(enumC45451zD3));
                C41681s6 c41681s65 = c2h43.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
                C41681s6 c41681s66 = c2h4A0V5.A00;
                C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s66, false);
                c2heA0o3.A2h(2132031490);
                c2heA0o3.A2p(c24812Blp.A05);
                c2heA0o3.A2a();
                c2heA0o3.A2D(true);
                c2heA0o3.A2U();
                c2heA0o3.A0s(AbstractC26689Chx.A01);
                c2heA0o3.A0u(AbstractC26689Chx.A00);
                c2heA0o3.A2Q();
                AbstractC93744aC.A1H(c2h4A0V5, c2heA0o3);
                C29X c29xA0K5 = AbstractC22363AkO.A0K(C61692qy.A01(null, num2, C28u.STRETCH, 1), enumC45451zD3, 0);
                EnumC45451zD enumC45451zD4 = EnumC45451zD.A04;
                C29X c29xA013 = C61692qy.A01(AbstractC22362AkN.A0P(c29xA0K5, AbstractC22352AkD.A00(enumC45451zD4), 0), num2, c24812Blp.A00, 2);
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                MigColorScheme migColorScheme2 = c24812Blp.A05;
                C57162hE c57162hE2 = c24812Blp.A02;
                String strA082 = AbstractC480029j.A08(c2h4A0V6, 2132031488);
                E3Y e3yA002 = A00(c24812Blp, 30);
                ArrayList arrayListA1D2 = AbstractC16250gj.A1D(new InputFilter.AllCaps());
                AbstractC165617oR.A1U(fbUserSession2, 1, arrayListA1D2);
                C24750yX.A0G(migColorScheme2, 12);
                C25128Bqv c25128Bqv2 = new C25128Bqv();
                c25128Bqv2.A04 = fbUserSession2;
                c25128Bqv2.A02 = 4;
                c25128Bqv2.A03 = 2;
                c25128Bqv2.A01 = 5;
                c25128Bqv2.A0C = true;
                c25128Bqv2.A07 = null;
                c25128Bqv2.A05 = c57162hE2;
                c25128Bqv2.A09 = arrayListA1D2;
                c25128Bqv2.A00 = 4097;
                c25128Bqv2.A08 = strA082;
                c25128Bqv2.A06 = migColorScheme2;
                c25128Bqv2.A0B = e3yA002;
                c25128Bqv2.A0A = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22358AkJ.A1D(c25128Bqv2, c41681s66, c2h4A0V6, c2h4A0V5, c29xA013);
                AnonymousClass271 anonymousClass271A0Y2 = null;
                if (c24812Blp.A06) {
                    C29X c29xA014 = C61692qy.A01(null, num2, c28u3, 1);
                    C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s66);
                    C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V7, 0);
                    c2heA0p2.A2Q();
                    AbstractC165617oR.A1I(c2heA0p2, enumC45451zD4);
                    AbstractC93744aC.A1E(c2heA0p2, EnumC45451zD.A05);
                    c2heA0p2.A2p(c24812Blp.A05);
                    c2heA0p2.A2h(c24812Blp.A0A ? 2132023485 : 2132022124);
                    c2heA0p2.A2W();
                    c2heA0p2.A2n(C29V.A06);
                    AbstractC93744aC.A1H(c2h4A0V7, c2heA0p2);
                    anonymousClass271A0Y2 = C2H5.A0Y(c41681s66, c2h4A0V7, c29xA014);
                }
                c2h4A0V5.A00(anonymousClass271A0Y2);
                if (c24812Blp.A08) {
                    C22876At8 c22876At8A052 = C22877At9.A05(c41681s66);
                    c22876At8A052.A27("EncryptedBackupsNuxEnterRecoveryCodeComponent-progressIndicator");
                    c22876At8A052.A2P(25.0f);
                    c22876At8A052.A2Q(c24812Blp.A05);
                    c22877At9A2N = c22876At8A052.A2N();
                } else {
                    c22877At9A2N = null;
                }
                AbstractC22358AkJ.A1C(c22877At9A2N, c41681s65, c2h4A0V5, c2h43, c29xA0K4);
                return C0Es.A00;
            case 32:
                EncryptedBackupsResetYourRecoveryCodeFragment encryptedBackupsResetYourRecoveryCodeFragment = ((C24364Beb) this.A00).A02.A00;
                CSV csv = encryptedBackupsResetYourRecoveryCodeFragment.A00;
                if (csv != null) {
                    AbstractC22356AkH.A0T(csv.A01).A08("RESTORE_BACKUP_ENTER_NEW_RECOVERY_CODE_BUTTON_CLICK");
                    AbstractC22353AkE.A1A(encryptedBackupsResetYourRecoveryCodeFragment);
                    return C0Es.A00;
                }
                str = "resetYourRecoveryCodeViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                EncryptedBackupsResetYourRecoveryCodeFragment encryptedBackupsResetYourRecoveryCodeFragment2 = ((C24364Beb) this.A00).A02.A00;
                CSV csv2 = encryptedBackupsResetYourRecoveryCodeFragment2.A00;
                if (csv2 != null) {
                    AbstractC22356AkH.A0T(csv2.A01).A08("RESTORE_BACKUP_CANT_RESET_RECOVERY_CODE_BUTTON_CLICK");
                    encryptedBackupsResetYourRecoveryCodeFragment2.A1t(encryptedBackupsResetYourRecoveryCodeFragment2.A1a(), EnumC26000CMu.A09);
                    return C0Es.A00;
                }
                str = "resetYourRecoveryCodeViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                EnumC25895CIt enumC25895CIt2 = (EnumC25895CIt) obj;
                if (enumC25895CIt2 != null) {
                    int iOrdinal2 = enumC25895CIt2.ordinal();
                    if (iOrdinal2 == 0) {
                        EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = (EbRestoreRecoveryCodeFragment) this.A00;
                        E9S e9s3 = ebRestoreRecoveryCodeFragment.A02;
                        if (e9s3 != null) {
                            e9s3.CQD();
                            AbstractC22361AkM.A1C(ebRestoreRecoveryCodeFragment.A1q().A06, ebRestoreRecoveryCodeFragment.A1n() ? EnumC25999CMt.A0L : EnumC25999CMt.A0Y);
                            return C0Es.A00;
                        }
                        str = "backupRestoreResultListener";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (iOrdinal2 == 1) {
                        e9s = ((EbRestoreRecoveryCodeFragment) this.A00).A02;
                        if (e9s != null) {
                        }
                        str = "backupRestoreResultListener";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                throw C18N.A16();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                CIq cIq = (CIq) obj;
                C24750yX.A0G(cIq, 0);
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment = (EncryptedBackupsGdriveRestoreFailureFragment) this.A00;
                GoogleDriveViewData googleDriveViewData = encryptedBackupsGdriveRestoreFailureFragment.A02;
                if (googleDriveViewData != null) {
                    googleDriveViewData.A0K(cIq);
                    EncryptedBackupsGdriveRestoreFailureFragment.A08(encryptedBackupsGdriveRestoreFailureFragment, false);
                    return C0Es.A00;
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (obj instanceof C1k) {
                    EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment2 = (EncryptedBackupsGdriveRestoreFailureFragment) this.A00;
                    AbstractC22363AkO.A13(encryptedBackupsGdriveRestoreFailureFragment2);
                    GoogleDriveViewData googleDriveViewData2 = encryptedBackupsGdriveRestoreFailureFragment2.A02;
                    str = "googleDriveViewData";
                    if (googleDriveViewData2 != null) {
                        googleDriveViewData2.A0F();
                        GoogleDriveViewData googleDriveViewData3 = encryptedBackupsGdriveRestoreFailureFragment2.A02;
                        if (googleDriveViewData3 != null) {
                            googleDriveViewData3.A0I();
                            encryptedBackupsGdriveRestoreFailureFragment2.A1i();
                            AbstractC22352AkD.A1M(EnumC26000CMu.A0F, encryptedBackupsGdriveRestoreFailureFragment2);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (obj instanceof C1h) {
                    EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment3 = (EncryptedBackupsGdriveRestoreFailureFragment) this.A00;
                    C4D0 c4d0 = encryptedBackupsGdriveRestoreFailureFragment3.A05;
                    if (c4d0 != null) {
                        C22458Aly.A03(obj, encryptedBackupsGdriveRestoreFailureFragment3, c4d0, 35);
                    }
                    str = "viewBoundBackgroundScope";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if ((obj instanceof C1g) || (obj instanceof C1l)) {
                    EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment4 = (EncryptedBackupsGdriveRestoreFailureFragment) this.A00;
                    CTu cTu = encryptedBackupsGdriveRestoreFailureFragment4.A03;
                    if (cTu != null) {
                        cTu.A03 = false;
                        encryptedBackupsGdriveRestoreFailureFragment4.A1g();
                    }
                    str = "viewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ((BaseFragment) this.A00).A1g();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment3 = (EncryptedBackupsBaseFragment) this.A00;
                AbstractC93754aD.A1J(obj);
                if ((obj instanceof C25682C3t) || (obj instanceof C3s)) {
                    encryptedBackupsBaseFragment3.A1g();
                    encryptedBackupsBaseFragment2 = encryptedBackupsBaseFragment3;
                } else if (obj instanceof C3q) {
                    encryptedBackupsBaseFragment3.A1m(C29690Dwj.A01(encryptedBackupsBaseFragment3, 20), C29690Dwj.A01(encryptedBackupsBaseFragment3, 21), 2132022272, 2132022271, 2132022270, 2132022269);
                    encryptedBackupsBaseFragment2 = encryptedBackupsBaseFragment3;
                } else {
                    if (!(obj instanceof C3r)) {
                        throw C18N.A16();
                    }
                    AbstractC22352AkD.A1M(EnumC26000CMu.A0s, encryptedBackupsBaseFragment3);
                    encryptedBackupsBaseFragment2 = encryptedBackupsBaseFragment3;
                }
                encryptedBackupsBaseFragment2.A1g();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                CIq cIq2 = (CIq) obj;
                C24750yX.A0G(cIq2, 0);
                HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = (HighFrictionRestoreIntroFragment) this.A00;
                GoogleDriveViewData googleDriveViewData4 = highFrictionRestoreIntroFragment.A02;
                if (googleDriveViewData4 != null) {
                    googleDriveViewData4.A0K(cIq2);
                    HighFrictionRestoreIntroFragment.A09(highFrictionRestoreIntroFragment, false);
                    return C0Es.A00;
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CPP cpp = (CPP) obj;
                if (cpp instanceof C1k) {
                    HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment2 = (HighFrictionRestoreIntroFragment) this.A00;
                    AbstractC22363AkO.A13(highFrictionRestoreIntroFragment2);
                    GoogleDriveViewData googleDriveViewData5 = highFrictionRestoreIntroFragment2.A02;
                    str = "googleDriveViewData";
                    if (googleDriveViewData5 != null) {
                        googleDriveViewData5.A0F();
                        GoogleDriveViewData googleDriveViewData6 = highFrictionRestoreIntroFragment2.A02;
                        if (googleDriveViewData6 != null) {
                            googleDriveViewData6.A0I();
                            highFrictionRestoreIntroFragment2.A1i();
                            AbstractC22354AkF.A1S(EnumC26000CMu.A0F, highFrictionRestoreIntroFragment2);
                            return C0Es.A00;
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (cpp instanceof C1h) {
                    HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment3 = (HighFrictionRestoreIntroFragment) this.A00;
                    C4D0 c4d02 = highFrictionRestoreIntroFragment3.A06;
                    if (c4d02 != null) {
                        C22458Aly.A03(cpp, highFrictionRestoreIntroFragment3, c4d02, 37);
                    }
                    str = "viewBoundBackgroundScope";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (!(cpp instanceof C1g)) {
                    if (cpp instanceof C1l) {
                        HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment4 = (HighFrictionRestoreIntroFragment) this.A00;
                        highFrictionRestoreIntroFragment4.A1g();
                        boolean zA0B = highFrictionRestoreIntroFragment4.A1e().A0B();
                        str = "errorDialogHandler";
                        C27640CzA c27640CzA = highFrictionRestoreIntroFragment4.A00;
                        if (zA0B) {
                            if (c27640CzA != null) {
                                highFrictionRestoreIntroFragment4.A1b();
                                c27640CzA.A04(highFrictionRestoreIntroFragment4.requireActivity(), C29690Dwj.A01(highFrictionRestoreIntroFragment4, 35));
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (c27640CzA != null) {
                            highFrictionRestoreIntroFragment4.A1b();
                            c27640CzA.A02(highFrictionRestoreIntroFragment4.requireActivity(), AbstractC22354AkF.A0x(highFrictionRestoreIntroFragment4, 2132023073), AbstractC22354AkF.A0x(highFrictionRestoreIntroFragment4, 2132023101), C29690Dwj.A01(highFrictionRestoreIntroFragment4, 36));
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    return C0Es.A00;
                }
                HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment5 = (HighFrictionRestoreIntroFragment) this.A00;
                String str6 = ((C1g) cpp).A00;
                highFrictionRestoreIntroFragment5.A1g();
                boolean zA0B2 = highFrictionRestoreIntroFragment5.A1e().A0B();
                str = "errorDialogHandler";
                C27640CzA c27640CzA2 = highFrictionRestoreIntroFragment5.A00;
                if (zA0B2) {
                    if (c27640CzA2 != null) {
                        highFrictionRestoreIntroFragment5.A1b();
                        c27640CzA2.A04(highFrictionRestoreIntroFragment5.requireActivity(), C29690Dwj.A01(highFrictionRestoreIntroFragment5, 33));
                        return C0Es.A00;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (c27640CzA2 != null) {
                    highFrictionRestoreIntroFragment5.A1b();
                    c27640CzA2.A03(highFrictionRestoreIntroFragment5.requireActivity(), str6, C29690Dwj.A01(highFrictionRestoreIntroFragment5, 34));
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                ((BaseFragment) this.A00).A1g();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C24992Boj) this.A00).A02.CQA();
                return C0Es.A00;
            case 44:
            case 45:
            case 46:
            default:
                ((AbstractC25831CFz) this.A00).A1d();
                return C0Es.A00;
            case 47:
                EncryptedBackupDebugActivity encryptedBackupDebugActivity = (EncryptedBackupDebugActivity) this.A00;
                C27856DAm c27856DAm = encryptedBackupDebugActivity.A01;
                str = "pinViewData";
                if (c27856DAm != null) {
                    C0WC c0wc = c27856DAm.A0J;
                    C0AR c0ar = C0AR.A00;
                    FlowLiveDataConversions.asLiveData(c0wc, c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT).getValue();
                    C27856DAm c27856DAm2 = encryptedBackupDebugActivity.A01;
                    if (c27856DAm2 != null) {
                        if (C24750yX.areEqual(FlowLiveDataConversions.asLiveData(c27856DAm2.A0J, c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT).getValue(), C1z.A00)) {
                            encryptedBackupDebugActivity.A04.post(new RunnableC28723Dfk(encryptedBackupDebugActivity, "(pin) VD created"));
                            EncryptedBackupDebugActivity.A1A(encryptedBackupDebugActivity);
                        } else {
                            encryptedBackupDebugActivity.A04.postDelayed(new DdR(encryptedBackupDebugActivity), 500L);
                        }
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                EncryptedBackupDebugActivity encryptedBackupDebugActivity2 = (EncryptedBackupDebugActivity) this.A00;
                C27609CyX c27609CyX = encryptedBackupDebugActivity2.A02;
                if (c27609CyX != null) {
                    Object value = c27609CyX.A02.getValue();
                    if (C24750yX.areEqual(value, C38.A00)) {
                        C27609CyX c27609CyX2 = encryptedBackupDebugActivity2.A02;
                        if (c27609CyX2 != null) {
                            c27609CyX2.A00();
                        }
                        str = "rcViewData";
                    } else if (C24750yX.areEqual(value, C39.A00)) {
                        C27609CyX c27609CyX3 = encryptedBackupDebugActivity2.A02;
                        str = "rcViewData";
                        if (c27609CyX3 != null) {
                            AbstractC18000lS.A02(encryptedBackupDebugActivity2, c27609CyX3.A00, null);
                            encryptedBackupDebugActivity2.A04.post(new RunnableC28723Dfk(encryptedBackupDebugActivity2, "continueSetupFlow"));
                            C27609CyX c27609CyX4 = encryptedBackupDebugActivity2.A02;
                            if (c27609CyX4 != null) {
                                c27609CyX4.A01(false);
                            }
                        }
                    } else if (C24750yX.areEqual(value, C3B.A00)) {
                        AbstractC165607oQ.A1G(encryptedBackupDebugActivity2, "(RC) VD created", 0);
                        EncryptedBackupDebugActivity.A1A(encryptedBackupDebugActivity2);
                    }
                    return C0Es.A00;
                }
                str = "rcViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                ((C24228BcP) this.A00).A01.A00.A0z();
                return C0Es.A00;
        }
    }
}
