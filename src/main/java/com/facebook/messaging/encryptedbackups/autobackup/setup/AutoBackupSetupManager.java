package com.facebook.messaging.encryptedbackups.autobackup.setup;

import android.content.SharedPreferences;
import com.encryptedbackups.statemanager.model.C0065xdf9712c4;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C18N;
import p000X.C22451Alr;
import p000X.C22A;
import p000X.C22I;
import p000X.C23227AzL;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27590CyB;
import p000X.C29007Dkx;
import p000X.C30851Pw;
import p000X.C93844aN;
import p000X.CLS;
import p000X.CP8;
import p000X.DMS;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AutoBackupSetupManager {
    public C22A A00;
    public C30851Pw A01;
    public DMS A02;
    public C27590CyB A03;

    /* JADX WARN: Removed duplicated region for block: B:108:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AutoBackupSetupManager autoBackupSetupManager, EnumC25999CMt enumC25999CMt, Map map, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        DMS dms;
        String str;
        CP8 cp8;
        String str2;
        if (C29007Dkx.A03(2, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(autoBackupSetupManager, interfaceC09350Kg, 2);
            }
        }
        Object objA03 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            DMS dms2 = autoBackupSetupManager.A02;
            C24750yX.A0G(enumC25999CMt, 0);
            C0M4 c0m4 = dms2.A01.A00;
            long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(231349576);
            Long lValueOf = Long.valueOf(jGenerateNewFlowId);
            dms2.A00 = lValueOf;
            if (lValueOf != null) {
                UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m4);
                String string = enumC25999CMt.toString();
                AbstractC22355AkG.A1T(userFlowLoggerA0b, string, jGenerateNewFlowId, false);
                AbstractC22360AkL.A17(c0m4, string, jGenerateNewFlowId);
            }
            dms2.AV3("GENERATE_RECOVERY_CODE_START");
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    dms2.AV0(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            }
            c29007Dkx.A01 = autoBackupSetupManager;
            c29007Dkx.A00 = 1;
            objA03 = autoBackupSetupManager.A03(c29007Dkx);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    autoBackupSetupManager = (AutoBackupSetupManager) c29007Dkx.A01;
                    C0AX.A01(objA03);
                    cp8 = (CP8) objA03;
                    if (cp8 instanceof C93844aN) {
                        dms = autoBackupSetupManager.A02;
                        str = "GENERATE_RECOVERY_CODE_FAILURE";
                        DMS.A00(dms, str);
                        return C0Es.A00;
                    }
                    autoBackupSetupManager.A02.AV3("GENERATE_RECOVERY_CODE_SUCCESS");
                    C29007Dkx.A00(autoBackupSetupManager, cp8, c29007Dkx, 3);
                    objA03 = A02(autoBackupSetupManager, c29007Dkx);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    str2 = (String) objA03;
                    if (str2 != null) {
                    }
                    return C0Es.A00;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                cp8 = (CP8) c29007Dkx.A02;
                autoBackupSetupManager = (AutoBackupSetupManager) c29007Dkx.A01;
                C0AX.A01(objA03);
                str2 = (String) objA03;
                if (str2 != null) {
                    String str3 = (String) ((C93844aN) cp8).A00;
                    C27590CyB c27590CyB = autoBackupSetupManager.A03;
                    C24750yX.A0G(str3, 1);
                    synchronized (c27590CyB) {
                        String strA0b = AbstractC10760Rg.A0b("encrypted_backups_recovery_code", str2, '_');
                        long jA00 = C273418w.A00(c27590CyB.A01);
                        try {
                            SharedPreferences.Editor editorEdit = c27590CyB.A00.edit();
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("1:");
                            sbA0k.append(str3);
                            sbA0k.append(':');
                            sbA0k.append(jA00);
                            editorEdit.putString(strA0b, sbA0k.toString()).apply();
                        } catch (Exception unused) {
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    C29007Dkx.A02(c29007Dkx, 4);
                    if (A01(autoBackupSetupManager, str2, c29007Dkx) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            autoBackupSetupManager = (AutoBackupSetupManager) c29007Dkx.A01;
            C0AX.A01(objA03);
        }
        if (objA03 == null) {
            dms = autoBackupSetupManager.A02;
            str = "USER_OPT_OUT_STATUS_UNAVAILABLE";
        } else {
            boolean zEquals = objA03.equals(C18N.A0g());
            dms = autoBackupSetupManager.A02;
            if (zEquals) {
                dms.AV3("AUTO_BACKUP_OPTED_IN");
                C22I c22iA0D = autoBackupSetupManager.A00.A0D(CLS.A07);
                c29007Dkx.A01 = autoBackupSetupManager;
                c29007Dkx.A00 = 2;
                objA03 = CompletableFutureExtensionsKt.A01(c22iA0D, c29007Dkx);
                if (objA03 == c0ay) {
                    return c0ay;
                }
                cp8 = (CP8) objA03;
                if (cp8 instanceof C93844aN) {
                }
            } else {
                str = "USER_OPTED_OUT_OF_ANDROID_AUTO_BACKUP";
            }
        }
        DMS.A00(dms, str);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(AutoBackupSetupManager autoBackupSetupManager, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        if (C29007Dkx.A03(1, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(autoBackupSetupManager, interfaceC09350Kg, 1);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            autoBackupSetupManager.A02.AV3("SAVE_RECOVERY_CODE_SUCCESS");
            C22I c22iA04 = C22A.A04(autoBackupSetupManager.A00, autoBackupSetupManager.A01.A03());
            C29007Dkx.A00(autoBackupSetupManager, str, c29007Dkx, 1);
            objA01 = CompletableFutureExtensionsKt.A01(c22iA04, c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str = (String) c29007Dkx.A02;
            autoBackupSetupManager = (AutoBackupSetupManager) c29007Dkx.A01;
            C0AX.A01(objA01);
        }
        if (objA01 instanceof C93844aN) {
            DMS dms = autoBackupSetupManager.A02;
            dms.AV3("CREATE_VIRTUAL_DEVICE_SUCCESS");
            Long l = dms.A00;
            if (l != null) {
                AbstractC22360AkL.A1A(dms.A01, l.longValue());
                dms.A00 = null;
            }
        } else {
            DMS.A00(autoBackupSetupManager.A02, "CREATE_VIRTUAL_DEVICE_FAILURE");
            autoBackupSetupManager.A03.A01(str);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(AutoBackupSetupManager autoBackupSetupManager, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        if (C22451Alr.A01(27, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(autoBackupSetupManager, interfaceC09350Kg, 27);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            autoBackupSetupManager.A02.AV3(AbstractC56223RyW.A00(22));
            C22I c22iA01 = C22A.A01(autoBackupSetupManager.A00);
            c22451AlrA00.A01 = autoBackupSetupManager;
            c22451AlrA00.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA01, c22451AlrA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            autoBackupSetupManager = (AutoBackupSetupManager) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        DMS dms = autoBackupSetupManager.A02;
        dms.AV3("FETCH_TPID_API_END");
        if (cp8 instanceof C93844aN) {
            dms.AV3("FETCH_TPID_SUCCESS");
            return ((C93844aN) cp8).A00;
        }
        DMS.A00(dms, "FETCH_TPID_FAILURE");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        AutoBackupSetupManager autoBackupSetupManager;
        if (C22451Alr.A01(28, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 28);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22I c22iA08 = this.A00.A08();
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA08, c22451AlrA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
            autoBackupSetupManager = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            autoBackupSetupManager = (AutoBackupSetupManager) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        boolean z = cp8 instanceof C93844aN;
        DMS dms = autoBackupSetupManager.A02;
        if (z) {
            dms.AV3("AUTO_BACKUP_OPTED_OUT_STATUS_FETCH_SUCCESS");
            return ((C93844aN) cp8).A00;
        }
        dms.AV3("AUTO_BACKUP_OPTED_OUT_STATUS_FETCH_FAILURE");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        AutoBackupSetupManager autoBackupSetupManager;
        String strA00;
        if (C22451Alr.A01(29, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 29);
            }
        }
        Object objA02 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA02 = A02(this, c22451AlrA00);
            if (objA02 != c0ay) {
                autoBackupSetupManager = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA02);
            return objA02;
        }
        autoBackupSetupManager = (AutoBackupSetupManager) c22451AlrA00.A01;
        C0AX.A01(objA02);
        String str = (String) objA02;
        if (str != null && (strA00 = autoBackupSetupManager.A03.A00(str)) != null) {
            C22I c22iA05 = C22A.A05(autoBackupSetupManager.A00, strA00);
            c22451AlrA00.A01 = null;
            c22451AlrA00.A00 = 2;
            Object objA01 = CompletableFutureExtensionsKt.A01(c22iA05, c22451AlrA00);
            return objA01 != c0ay ? objA01 : c0ay;
        }
        return C23227AzL.A00(new C0065xdf9712c4());
    }
}
