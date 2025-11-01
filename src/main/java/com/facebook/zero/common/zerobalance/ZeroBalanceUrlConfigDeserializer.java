package com.facebook.zero.common.zerobalance;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class ZeroBalanceUrlConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ZeroBalanceUrlConfigDeserializer() {
        this.A00 = ZeroBalanceUrlConfig.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ZeroBalanceUrlConfigDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1509199206:
                        if (str.equals("timeout_paid_url")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mTimeoutPaidUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1445592876:
                        if (str.equals("ping_timeout_seconds")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mPingTimeoutSeconds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1349997042:
                        if (str.equals("timeout_total_paid_pings_retries")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mTimeoutTotalPaidPingsRetries");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -692107745:
                        if (str.equals("redirect_free_url")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mRedirectedFreeUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 331634234:
                        if (str.equals("timeout_free_url")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mTimeoutFreeUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 669946494:
                        if (str.equals("redirect_external_url")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mRedirectedExternalUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 720953421:
                        if (str.equals("timeout_total_external_pings_retries")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mTimeoutTotalExternalPingsRetries");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 816941486:
                        if (str.equals("timeout_total_free_pings_retries")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mTimeoutTotalFreePingsRetries");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1030233369:
                        if (str.equals("timeout_external_url")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mTimeoutExternalUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1261453427:
                        if (str.equals("zb_disable_interval")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mZbDisableInterval");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1762026111:
                        if (str.equals("redirect_paid_url")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mRedirectedPaidUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2059052503:
                        if (str.equals("redirect_total_ping_retries")) {
                            fbJsonFieldA0B = C18Q.A0A(ZeroBalanceUrlConfig.class, "mRedirectTotalPingRetries");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
