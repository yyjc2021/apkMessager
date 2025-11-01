package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.22B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C22B {
    public InterfaceC76223ei A00;
    public InterfaceC76223ei A01;
    public final InterfaceC90874Lz A02;
    public final AnonymousClass226 A03;
    public final C22C A04;
    public final C22D A05;

    public C22B(InterfaceC90874Lz interfaceC90874Lz, AnonymousClass226 anonymousClass226, C4KV c4kv) {
        C22C c22c = new C22C(c4kv);
        C22D c22d = new C22D(c4kv);
        this.A04 = c22c;
        this.A05 = c22d;
        this.A03 = anonymousClass226;
        this.A02 = interfaceC90874Lz;
    }

    public static final C22I A00(C22B c22b, int i) {
        C22I c22iA00 = C22I.A00();
        if (c22b.A03.A00()) {
            C22C c22c = c22b.A04;
            Integer numValueOf = Integer.valueOf(i);
            C22366AkS c22366AkS = new C22366AkS(c22iA00, 1);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22366AkS);
            if (!interfaceExecutorC879147rARm.CtE(new C56241Ryq(2, c22c, numValueOf, 0, mailboxFutureImplA06))) {
                mailboxFutureImplA06.cancel(false);
                return c22iA00;
            }
        } else {
            A04(c22iA00);
        }
        return c22iA00;
    }

    public static final C22I A01(C22B c22b, EnumC25951CKx enumC25951CKx, CLS cls, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, int i) {
        C66142z3 c66142z3 = new C66142z3(lightweightQuickPerformanceLogger, 1021655643, i);
        c66142z3.A06(cls.name(), "generateRecoveryCodeAndVirtualDeviceId");
        C22I c22iA00 = C22I.A00();
        if (!c22b.A03.A00()) {
            c66142z3.A04("api disabled via gating");
            A04(c22iA00);
            return c22iA00;
        }
        Number number = enumC25951CKx == EnumC25951CKx.A04 ? null : enumC25951CKx.status;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c66142z3.A02;
        int i2 = c66142z3.A01;
        lightweightQuickPerformanceLogger2.markerAnnotate(1021655643, i2, "pin_normalization_status", enumC25951CKx.name());
        lightweightQuickPerformanceLogger2.markerPoint(1021655643, i2, "eb_manager_generate_recovery_code_and_virtual_device_id_begin");
        c22b.A04.A02(new C28284DTe(c66142z3, c22iA00, 4), cls.type, number, null, str);
        return c22iA00;
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "MCAMailboxEncryptedBackupsManagerVirtualDeviceCreationTimeDictKey";
            case 1:
                return "MCAMailboxEncryptedBackupsManagerVirtualDeviceIDDictKey";
            case 2:
                return "MCAMailboxEncryptedBackupsManagerVirtualDeviceCreatedOnDictKey";
            case 3:
                return "MCAMailboxEncryptedBackupsManagerVirtualDeviceTypeDictKey";
            case 4:
                return "MCAMailboxEncryptedBackupsManagerVirtualDeviceCloudServiceAccountKey";
            default:
                return "MCAMailboxEncryptedBackupsManagerVirtualDeviceRecoveryCodeKey";
        }
    }

    public static final ArrayList A03(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            String str = null;
            if (obj instanceof HashMap) {
                Map map = (Map) obj;
                String strA02 = A02(C0RG.A01);
                if (map.get(strA02) instanceof String) {
                    String strA022 = A02(C0RG.A0N);
                    if (map.get(strA022) instanceof Integer) {
                        Object obj2 = map.get(strA022);
                        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Int");
                        for (CLS cls : CLS.values()) {
                            if (C24750yX.areEqual(cls.type, obj2)) {
                                Object obj3 = map.get(strA022);
                                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Int");
                                Integer num = C0RG.A00;
                                Object obj4 = map.get(A02(num));
                                Long l = obj4 instanceof Long ? (Long) obj4 : null;
                                Object obj5 = map.get(strA02);
                                C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) obj5;
                                Object obj6 = map.get(A02(C0RG.A0C));
                                String str3 = obj6 instanceof String ? (String) obj6 : null;
                                for (CLS cls2 : CLS.values()) {
                                    if (C24750yX.areEqual(cls2.type, obj3)) {
                                        Object obj7 = map.get(A02(C0RG.A0Y));
                                        String str4 = obj7 instanceof String ? (String) obj7 : null;
                                        Object obj8 = map.get(A02(C0RG.A0j));
                                        if (obj8 instanceof String) {
                                            str = (String) obj8;
                                        }
                                        C18O.A1O(str2, 2, num);
                                        CZH czh = new CZH();
                                        czh.A02 = l;
                                        czh.A05 = str2;
                                        czh.A04 = str3;
                                        czh.A00 = cls2;
                                        czh.A03 = str4;
                                        czh.A01 = num;
                                        czh.A06 = str;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0t.add(czh);
                                    }
                                }
                                throw AnonymousClass001.A0O();
                            }
                        }
                    }
                }
            }
            return null;
        }
        return arrayListA0t;
    }

    @NeverInline
    public static final void A04(C22I c22i) {
        C22I.A01(c22i, new Exception("api disabled by GK"));
        C18960nH.A0E("EncryptedBackupsManagerApi", "api disabled by GK");
    }

    public final C22I A05(Integer num, boolean z) {
        C22I c22iA00 = C22I.A00();
        if (this.A03.A00()) {
            C22C c22c = this.A04;
            Boolean boolValueOf = Boolean.valueOf(z);
            C28284DTe c28284DTe = new C28284DTe(this, c22iA00, 1);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c28284DTe);
            if (!interfaceExecutorC879147rA0I.CtE(new C56241Ryq(1, c22c, boolValueOf, num, mailboxFutureImplA06))) {
                mailboxFutureImplA06.A08();
                return c22iA00;
            }
        } else {
            A04(c22iA00);
        }
        return c22iA00;
    }
}
