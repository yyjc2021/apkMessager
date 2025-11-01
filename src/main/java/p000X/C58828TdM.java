package p000X;

import android.content.Context;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdM */
/* loaded from: classes11.dex */
public final class C58828TdM implements C48Y {

    /* renamed from: $t */
    public final int f3361$t;
    public final Object A00;
    public final Object A01;

    public C58828TdM(Object obj, Object obj2, int i) {
        this.f3361$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static void A00(C22I c22i, Object obj, Object obj2, int i) {
        c22i.A04(new C58828TdM(obj, obj2, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x000b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02d7  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C22I c22iA00;
        C48Y c58828TdM;
        String string;
        U9X u9x;
        String str;
        C22I c22i;
        C23227AzL c23227AzL;
        Object obj2;
        C22I c22i2;
        C59159TjN c59159TjNA00;
        EnumC56750SUk enumC56750SUk;
        String message;
        C22I c22i3;
        C22I c22i4;
        S9G s9g;
        C58351TBd c58351TBd;
        EnumC56750SUk enumC56750SUk2;
        C22I c22i5;
        C22K c22k;
        D9I d9iA00;
        Integer num;
        String str2;
        C22I c22i6;
        Object c0up;
        C22I c22i7;
        CP9 c23230AzO;
        switch (this.f3361$t) {
            case 1:
                CP8 cp8 = (CP8) obj;
                THD thd = (THD) this.A01;
                U9X u9x2 = thd.A03;
                if (u9x2 != null) {
                    u9x2.AV3("FETCH_TPID_API_END");
                }
                boolean z = cp8 instanceof C93844aN;
                U9X u9x3 = thd.A03;
                if (!z) {
                    if (u9x3 != null) {
                        u9x3.AV3("FETCH_TPID_API_ERROR");
                    }
                    THD.A00(cp8, (C22I) this.A00, "Delete recovery code");
                    return;
                }
                if (u9x3 != null) {
                    u9x3.AV3("FETCH_TPID_API_SUCCESS");
                }
                String str3 = (String) ((C93844aN) cp8).A00;
                c22iA00 = C22I.A00();
                A00(thd.A02.A00(C39P.A03, str3), c22iA00, thd, 2);
                if (thd.A06) {
                    if (thd.A04 != null) {
                        LockBoxStorageManager.logger = thd.A05;
                        A00(LockBoxStorageManager.lockBoxDeleteSecretAsync(str3, AbstractC68933Dq.A00(C0RG.A00)), c22iA00, thd, 3);
                    } else {
                        c22iA00.A05(new C0UP(null));
                    }
                }
                c58828TdM = new C58828TdM(this.A00, thd, 0);
                c22iA00.A04(c58828TdM);
                return;
            case 2:
                if (((THD) this.A01).A06) {
                    return;
                }
                c22i2 = (C22I) this.A00;
                if (obj != null) {
                    c22i2.A05(obj);
                    return;
                }
                c22i2.A03();
                return;
            case 3:
                if (((THD) this.A01).A04 != null) {
                    LockBoxStorageManager.logger = null;
                }
                boolean zA1Y = AbstractC22359AkK.A1Y(obj);
                C22I c22i8 = (C22I) this.A00;
                c22i7 = c22i8;
                c22i = c22i8;
                if (zA1Y) {
                    c0up = C11260To.A00;
                    c22i6 = c22i7;
                } else {
                    c0up = new C0UP(null);
                    c22i6 = c22i;
                }
                c22i6.A05(c0up);
                return;
            case 4:
                CP8 cp82 = (CP8) obj;
                if (cp82 instanceof C93844aN) {
                    obj2 = ((C93844aN) cp82).A00;
                    if (((CharSequence) obj2).length() <= 0) {
                        obj2 = null;
                    }
                    c22i2 = (C22I) this.A00;
                    if (obj2 != null) {
                        c22i2.A05(obj2);
                        return;
                    }
                }
                c22i2.A03();
                return;
            case 5:
                CP8 cp83 = (CP8) obj;
                THD thd2 = (THD) this.A01;
                U9X u9x4 = thd2.A03;
                if (u9x4 != null) {
                    u9x4.AV3("FETCH_TPID_API_END");
                }
                boolean z2 = cp83 instanceof C93844aN;
                U9X u9x5 = thd2.A03;
                if (z2) {
                    if (u9x5 != null) {
                        u9x5.AV3("FETCH_TPID_API_SUCCESS");
                    }
                    c22iA00 = thd2.A04((String) ((C93844aN) cp83).A00);
                    c58828TdM = new C27991DHn(this.A00, 3);
                    c22iA00.A04(c58828TdM);
                    return;
                }
                if (u9x5 != null) {
                    u9x5.AV3("FETCH_TPID_API_ERROR");
                }
                Exception exc = null;
                if ((cp83 instanceof C23227AzL) && (c23227AzL = (C23227AzL) cp83) != null) {
                    exc = c23227AzL.A00;
                }
                C18960nH.A0F("LocalStorageManager", AnonymousClass001.A0Z(exc, "retrieve recovery code when Fetch TPID Error: ", AnonymousClass001.A0k()));
                C22I c22i9 = (C22I) this.A00;
                c0up = new C23230AzO(S9B.A00);
                c22i6 = c22i9;
                c22i6.A05(c0up);
                return;
            case 6:
                AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
                if ((abstractC11950Wl instanceof C0V9) && (c59159TjNA00 = AbstractC57440SnK.A00(((C0V9) abstractC11950Wl).A00)) != null) {
                    obj2 = c59159TjNA00.A00;
                }
                c22i2 = (C22I) this.A00;
                if (obj2 != null) {
                }
                c22i2.A03();
                return;
            case 7:
                SfL sfL = (SfL) obj;
                THD thd3 = (THD) this.A01;
                if (sfL == null) {
                    c23230AzO = new C23230AzO(S9A.A00);
                } else {
                    Integer num2 = sfL.A00;
                    Integer num3 = C0RG.A00;
                    String str4 = sfL.A01;
                    String strA00 = num2 != num3 ? AbstractC68923Dp.A00(num2) : null;
                    C24750yX.A0G(str4, 1);
                    C23229AzN c23229AzN = new C23229AzN();
                    c23229AzN.A00 = str4;
                    c23229AzN.A01 = strA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c23230AzO = c23229AzN;
                }
                ((C22I) this.A00).A05(c23230AzO);
                if (thd3.A04 != null) {
                    LockBoxStorageManager.logger = null;
                    return;
                }
                return;
            case 8:
            case 10:
            default:
                c22i2 = (C22I) this.A00;
                if (obj != null) {
                }
                c22i2.A03();
                return;
            case 9:
                Number number = (Number) obj;
                THD thd4 = (THD) this.A01;
                if (thd4.A04 != null) {
                    LockBoxStorageManager.logger = null;
                }
                if (number == null || number.intValue() != 1) {
                    U9X u9x6 = thd4.A03;
                    if (u9x6 != null) {
                        if (number == null) {
                            str = "SAVE_RC_LOCK_BOX_ERROR";
                            u9x6.AV3(str);
                        } else {
                            int iIntValue = number.intValue();
                            if (iIntValue == 5) {
                                str = "SAVE_RC_NOT_INIT_ERROR";
                            } else if (iIntValue == 7) {
                                str = "SAVE_RC_JSON_ERROR";
                            } else if (iIntValue == 8) {
                                str = "SAVE_RC_NO_BYTES_WRITTEN_ERROR";
                            } else if (iIntValue == 10) {
                                str = "SAVE_RC_API_NOT_SUPPORT_ERROR";
                            } else if (iIntValue == 11) {
                                str = "SAVE_RC_API_OUT_OF_ENTRY_ERROR";
                            } else if (iIntValue == 12) {
                                str = "SAVE_RC_API_MAX_SIZE_EXCEEDED_ERROR";
                            }
                            u9x6.AV3(str);
                        }
                        c22i6.A05(c0up);
                        return;
                    }
                    if (number != null && number.intValue() == 10 && thd4.A01 != null && (string = Integer.valueOf(C48456N5w.A00()).toString()) != null && (u9x = thd4.A03) != null) {
                        u9x.AV0("PLAY_SERVICE_VERSION_CODE", string);
                    }
                    c22i = (C22I) this.A00;
                    c0up = new C0UP(null);
                    c22i6 = c22i;
                    c22i6.A05(c0up);
                    return;
                }
                c22i7 = (C22I) this.A00;
                c0up = C11260To.A00;
                c22i6 = c22i7;
                c22i6.A05(c0up);
                return;
            case 11:
                CP8 cp84 = (CP8) obj;
                if (cp84 == null) {
                    THA tha = (THA) this.A01;
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = tha.A02;
                    int i = tha.A00;
                    int i2 = tha.A01;
                    lightweightQuickPerformanceLogger.markerPoint(i, i2, "create_virtual_device_failed");
                    lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "create_virtual_device_error", "Missing result");
                    AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, "Missing result", i, i2);
                    C22I c22i10 = (C22I) this.A00;
                    enumC56750SUk = EnumC56750SUk.A0F;
                    c22i3 = c22i10;
                } else {
                    if (!(cp84 instanceof C23227AzL)) {
                        if (!(cp84 instanceof C93844aN)) {
                            throw C18N.A16();
                        }
                        THA tha2 = (THA) this.A01;
                        tha2.A02.markerPoint(tha2.A00, tha2.A01, "create_virtual_device_success");
                        C22I c22i11 = (C22I) this.A00;
                        c0up = S9H.A00;
                        c22i6 = c22i11;
                        c22i6.A05(c0up);
                        return;
                    }
                    String str5 = "createUniqueVirtualDevice failed";
                    THA tha3 = (THA) this.A01;
                    Exception exc2 = ((C23227AzL) cp84).A00;
                    if (exc2 != null && (message = exc2.getMessage()) != null) {
                        str5 = message;
                    }
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = tha3.A02;
                    int i3 = tha3.A00;
                    int i4 = tha3.A01;
                    lightweightQuickPerformanceLogger2.markerPoint(i3, i4, "create_virtual_device_failed");
                    lightweightQuickPerformanceLogger2.markerAnnotate(i3, i4, "create_virtual_device_error", str5);
                    AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger2, str5, i3, i4);
                    C22I c22i12 = (C22I) this.A00;
                    enumC56750SUk = EnumC56750SUk.A04;
                    c22i3 = c22i12;
                }
                S9G s9g2 = new S9G();
                s9g2.A00 = enumC56750SUk;
                s9g = s9g2;
                c22i4 = c22i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0up = s9g;
                c22i6 = c22i4;
                c22i6.A05(c0up);
                return;
            case 12:
                SZD szd = (SZD) obj;
                if (szd instanceof S9J) {
                    c22iA00 = (C22I) this.A00;
                    c58828TdM = new C58820TdE(this.A01, 1);
                    c22iA00.A04(c58828TdM);
                    return;
                }
                if (szd instanceof S9I) {
                    C22I c22i13 = (C22I) this.A01;
                    c58351TBd = new C58351TBd();
                    c58351TBd.A01 = false;
                    enumC56750SUk2 = ((S9I) szd).A00;
                    c22i5 = c22i13;
                } else {
                    if (szd != null) {
                        throw C18N.A16();
                    }
                    C22I c22i14 = (C22I) this.A01;
                    c58351TBd = new C58351TBd();
                    c58351TBd.A01 = false;
                    enumC56750SUk2 = EnumC56750SUk.A0D;
                    c22i5 = c22i14;
                }
                c58351TBd.A00 = enumC56750SUk2;
                SkN skN = new SkN();
                skN.A00 = enumC56750SUk2;
                skN.A01 = c58351TBd.A01;
                s9g = skN;
                c22i4 = c22i5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0up = s9g;
                c22i6 = c22i4;
                c22i6.A05(c0up);
                return;
            case 13:
                C27382Cty.A00((Context) this.A00, obj instanceof C11260To ? "Creating a Block Store VD succeeded" : "Failed to save the code to Block Store", 0);
                return;
            case 14:
                boolean z3 = obj instanceof C11260To;
                c22k = (C22K) this.A01;
                if (z3) {
                    d9iA00 = C22K.A00(c22k);
                    num = C0RG.A01;
                    str2 = "STATE_SYNC_INIT_PHASE_END";
                    d9iA00.A05(num, str2);
                    D9I d9iA002 = C22K.A00(c22k);
                    C24750yX.A0I(c22k.A00, num);
                    C273418w.A0C(d9iA002.A01).markerEnd(D9I.A00(num), (short) 2);
                    c22i7 = (C22I) this.A00;
                    c0up = C11260To.A00;
                    c22i6 = c22i7;
                    c22i6.A05(c0up);
                    return;
                }
                D9I d9iA003 = C22K.A00(c22k);
                Integer num4 = C0RG.A01;
                C24750yX.A0G(num4, 1);
                C273418w.A0C(d9iA003.A01).markerEnd(D9I.A00(num4), (short) 3);
                return;
            case 15:
                boolean z4 = obj instanceof C11260To;
                c22k = (C22K) this.A01;
                if (z4) {
                    if (C22K.A01(c22k).A08().A00 != null) {
                        ((CZS) C273418w.A0D(c22k.A04)).A03(!r2.A01);
                    }
                    d9iA00 = C22K.A00(c22k);
                    num = C0RG.A01;
                    str2 = "STATE_SYNC_ENABLED_PHASE_END";
                    d9iA00.A05(num, str2);
                    D9I d9iA0022 = C22K.A00(c22k);
                    C24750yX.A0I(c22k.A00, num);
                    C273418w.A0C(d9iA0022.A01).markerEnd(D9I.A00(num), (short) 2);
                    c22i7 = (C22I) this.A00;
                    c0up = C11260To.A00;
                    c22i6 = c22i7;
                    c22i6.A05(c0up);
                    return;
                }
                D9I d9iA0032 = C22K.A00(c22k);
                Integer num42 = C0RG.A01;
                C24750yX.A0G(num42, 1);
                C273418w.A0C(d9iA0032.A01).markerEnd(D9I.A00(num42), (short) 3);
                return;
        }
    }
}
