package p000X;

import com.facebook.msys.mci.NotificationCenterInternal;
import java.util.Map;

/* renamed from: X.4MM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4MM implements NotificationCenterInternal.NotificationCallbackInternal, C4BH {

    /* renamed from: $t */
    public final int f348$t;
    public final Object A00;

    public C4MM(C39971oj c39971oj, int i) {
        this.f348$t = i;
        this.A00 = c39971oj;
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
    public final void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
        String strA0c;
        switch (this.f348$t) {
            case 0:
                if (map != null) {
                    C39971oj c39971oj = (C39971oj) this.A00;
                    Number number = (Number) map.get("MEMContextConnectionStateChangeUserInfoKey");
                    if (number != null) {
                        Object obj = map.get("MEMContextConnectionStateChangeSourceUserInfoKey");
                        if (obj != null) {
                            int iA01 = AnonymousClass001.A01(obj);
                            obj = map.get("MEMContextConnectionStateChangeReasonUserInfoKey");
                            if (obj != null) {
                                int iA012 = AnonymousClass001.A01(obj);
                                int iIntValue = number.intValue();
                                if (iIntValue == 2) {
                                    String str2 = (String) map.get("MEMContextConnectionIpAddressesUserInfoKey");
                                    String str3 = (String) map.get("MEMContextConnectionWinnerStreamIpAddressUserInfoKey");
                                    obj = map.get("MEMContextConnectionWinnerStreamPortUserInfoKey");
                                    if (obj != null) {
                                        int iA013 = AnonymousClass001.A01(obj);
                                        obj = map.get("MEMContextConnectionIdUserInfoKey");
                                        if (obj != null) {
                                            int iA014 = AnonymousClass001.A01(obj);
                                            obj = map.get("MEMContextDNSResolutionMethodUserInfoKey");
                                            if (obj != null) {
                                                c39971oj.A04.AHn(iA014, iA013, str3, AnonymousClass001.A01(obj), str2);
                                                return;
                                            }
                                        }
                                    }
                                } else if (iIntValue == 1) {
                                    obj = map.get("MEMContextConnectionTokenReasonUserInfoKey");
                                    if (obj != null) {
                                        c39971oj.A04.AHo(iA01, iA012, AnonymousClass001.A01(obj));
                                        return;
                                    }
                                } else {
                                    if (iIntValue != 0) {
                                        return;
                                    }
                                    obj = map.get("MEMContextConnectionFailureCodeUserInfoKey");
                                    if (obj != null) {
                                        int iA015 = AnonymousClass001.A01(obj);
                                        obj = map.get("MEMContextDisconnectFlagsUserInfoKey");
                                        if (obj != null) {
                                            int iA016 = AnonymousClass001.A01(obj);
                                            obj = map.get("MEMContextDNSResolutionMethodUserInfoKey");
                                            if (obj != null) {
                                                int iA017 = AnonymousClass001.A01(obj);
                                                c39971oj.A04.AOg((String) map.get("MEMContextSequenceStateUserInfoKey"), (String) map.get("MEMContextConnectionIpAddressesUserInfoKey"), iA01, iA012, iA015, iA016, iA017);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                return;
            case 1:
                ((C39971oj) this.A00).A04.AOB();
                return;
            case 2:
                ((C39971oj) this.A00).A04.Bhw();
                return;
            default:
                if (map != null) {
                    C39971oj c39971oj2 = (C39971oj) this.A00;
                    if (!map.containsKey("MEMContextClientExpirationUserInfoKey") || (strA0c = AnonymousClass001.A0c("MEMContextClientExpirationUserInfoKey", map)) == null) {
                        return;
                    }
                    c39971oj2.A04.AG6(Long.parseLong(strA0c));
                    return;
                }
                return;
        }
    }
}
