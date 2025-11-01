package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.35r */
/* loaded from: classes2.dex */
public abstract class AbstractC677835r extends C3CQ {
    public static AbstractC677835r A03(Iterator it) {
        return (AbstractC677835r) it.next();
    }

    public static Iterator A04(Object obj) {
        return ((C60722p9) obj).A00.iterator();
    }

    public static void A05(C60372oZ c60372oZ, String str, int i) {
        C60372oZ.A01(c60372oZ, C60372oZ.A00(i, str));
    }

    public void A07(int i) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            c60712p7.A01.markerAnnotate(c60712p7.A00, i, "cancel_install", true);
        } else if (this instanceof C60372oZ) {
            A05((C60372oZ) this, "onCancelInstall", i);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A07(i);
            }
        }
    }

    public void A08(int i) {
        if (this instanceof C60372oZ) {
            A05((C60372oZ) this, "onCanceledOrFailed", i);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A08(i);
            }
        }
    }

    public void A09(int i) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            c60712p7.A01.markerPoint(c60712p7.A00, i, "google_download_starting");
        } else if (this instanceof C60372oZ) {
            A05((C60372oZ) this, "onDownloadModulesStart", i);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A09(i);
            }
        }
    }

    public void A0A(int i) {
        if (this instanceof C60372oZ) {
            A05((C60372oZ) this, "onInstalled", i);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0A(i);
            }
        }
    }

    public void A0B(int i) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            c60712p7.A01.markerAnnotate(c60712p7.A00, i, "user_ack_intent_sent", true);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0B(i);
            }
        }
    }

    public void A0C(int i) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            c60712p7.A01.markerAnnotate(c60712p7.A00, i, "show_user_ack", true);
        } else if (this instanceof C60372oZ) {
            A05((C60372oZ) this, "onShowUserAckStart", i);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0C(i);
            }
        }
    }

    public void A0D(int i, int i2) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60712p7.A01;
            int i3 = c60712p7.A00;
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i, "google_download_id", i2);
            lightweightQuickPerformanceLogger.markerPoint(i3, i, "received_download_id");
            return;
        }
        if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0D(i, i2);
            }
        }
    }

    public void A0E(int i, String str) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            c60712p7.A01.markerAnnotate(c60712p7.A00, i, "last_installer", str);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0E(i, str);
            }
        }
    }

    public void A0F(int i, String str) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            C24750yX.A0G(str, 1);
            c60712p7.A01.markerAnnotate(c60712p7.A00, i, "user_ack_exception", str);
        } else if (this instanceof C60722p9) {
            C24750yX.A0G(str, 1);
            Iterator it = ((C60722p9) this).A00.iterator();
            while (it.hasNext()) {
                A03(it).A0F(i, str);
            }
        }
    }

    public void A0G(int i, String str, String str2) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            if (str != null) {
                c60712p7.A01.markerAnnotate(c60712p7.A00, i, "google_downloader_flight_recorder", str);
            }
            c60712p7.A01.markerAnnotate(c60712p7.A00, i, "split_install_flight_recorder", str2);
            return;
        }
        if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0G(i, str, str2);
            }
        }
    }

    public void A0H(C3L3 c3l3) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            C24750yX.A0G(c3l3, 0);
            c60712p7.A01.markerPoint(c60712p7.A00, c3l3.A00, "executor_starting");
        } else if (this instanceof C60372oZ) {
            C24750yX.A0G(c3l3, 0);
            A05((C60372oZ) this, "onExecutorStarting", c3l3.A00);
        } else if (this instanceof C60722p9) {
            C24750yX.A0G(c3l3, 0);
            Iterator it = ((C60722p9) this).A00.iterator();
            while (it.hasNext()) {
                A03(it).A0H(c3l3);
            }
        }
    }

    public void A0I(C3L3 c3l3) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            C24750yX.A0G(c3l3, 0);
            c60712p7.A01.markerPoint(c60712p7.A00, c3l3.A00, "extracting_modules");
        } else if (this instanceof C60372oZ) {
            C24750yX.A0G(c3l3, 0);
            A05((C60372oZ) this, "onExtractingModulesStart", c3l3.A00);
        } else if (this instanceof C60722p9) {
            C24750yX.A0G(c3l3, 0);
            Iterator it = ((C60722p9) this).A00.iterator();
            while (it.hasNext()) {
                A03(it).A0I(c3l3);
            }
        }
    }

    public void A0J(C3L3 c3l3) {
        if (this instanceof C60372oZ) {
            C24750yX.A0G(c3l3, 0);
            A05((C60372oZ) this, "onTaskAddedtoQueue", c3l3.A00);
        } else if (this instanceof C60722p9) {
            C24750yX.A0G(c3l3, 0);
            Iterator it = ((C60722p9) this).A00.iterator();
            while (it.hasNext()) {
                A03(it).A0J(c3l3);
            }
        }
    }

    public void A0K(C3L3 c3l3) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            C24750yX.A0G(c3l3, 0);
            c60712p7.A01.markerPoint(c60712p7.A00, c3l3.A00, "task_pulled_from_queue");
        } else if (this instanceof C60372oZ) {
            C24750yX.A0G(c3l3, 0);
            A05((C60372oZ) this, "onTaskPulledFromRunnableQueue", c3l3.A00);
        } else if (this instanceof C60722p9) {
            C24750yX.A0G(c3l3, 0);
            Iterator it = ((C60722p9) this).A00.iterator();
            while (it.hasNext()) {
                A03(it).A0K(c3l3);
            }
        }
    }

    public void A0L(C3L3 c3l3, int i) {
        if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0L(c3l3, i);
            }
        }
    }

    public void A0M(C3L3 c3l3, String str, int i, int i2) {
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            C18O.A1L(c3l3, 0, str);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60712p7.A01;
            int i3 = c60712p7.A00;
            int i4 = c3l3.A00;
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, TraceFieldType.ErrorCode, i2);
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, "exception", str);
            lightweightQuickPerformanceLogger.markerEnd(i3, i4, i == 1 ? (short) 2 : (short) 3);
            return;
        }
        if (this instanceof C60392ob) {
            C18O.A1L(c3l3, 0, str);
            A0N(c3l3, str, i, i2, 0L, 0L);
        } else if (this instanceof C60372oZ) {
            C18O.A1L(c3l3, 0, str);
            A0N(c3l3, str, i, i2, 0L, 0L);
        } else if (this instanceof C60722p9) {
            C18O.A1L(c3l3, 0, str);
            Iterator it = ((C60722p9) this).A00.iterator();
            while (it.hasNext()) {
                A03(it).A0M(c3l3, str, i, i2);
            }
        }
    }

    public void A0N(C3L3 c3l3, String str, int i, int i2, long j, long j2) {
        if (this instanceof C60392ob) {
            C24750yX.A0G(c3l3, 0);
            return;
        }
        if (!(this instanceof C60372oZ)) {
            if (!(this instanceof C60712p7)) {
                if (this instanceof C60722p9) {
                    C18O.A1L(c3l3, 0, str);
                    Iterator it = ((C60722p9) this).A00.iterator();
                    while (it.hasNext()) {
                        A03(it).A0N(c3l3, str, i, i2, j, j2);
                    }
                    return;
                }
                return;
            }
            C60712p7 c60712p7 = (C60712p7) this;
            C18O.A1L(c3l3, 0, str);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60712p7.A01;
            int i3 = c60712p7.A00;
            int i4 = c3l3.A00;
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, TraceFieldType.ErrorCode, i2);
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, "exception", str);
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, "bytesDownloaded", j);
            lightweightQuickPerformanceLogger.markerAnnotate(i3, i4, "totalBytesToDownload", j2);
            lightweightQuickPerformanceLogger.markerEnd(i3, i4, i == 1 ? (short) 2 : (short) 3);
            return;
        }
        C60372oZ c60372oZ = (C60372oZ) this;
        C24750yX.A0G(c3l3, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(c3l3.A00);
        sbA0k.append(" ");
        sbA0k.append("onDownloadEnd");
        sbA0k.append(" ");
        sbA0k.append("[DownloadResult:");
        sbA0k.append(AbstractC065906w.A00(1 - i != 0 ? 3 : 2));
        sbA0k.append("]");
        sbA0k.append(" ");
        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("SplitInstallErrorCode: %d", Integer.valueOf(i2)));
        sbA0k.append(" ");
        sbA0k.append(c3l3.A01);
        sbA0k.append(" ");
        C60372oZ.A02(sbA0k, c3l3.A02);
        sbA0k.append(" ");
        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("bytesDownloaded: %d", Long.valueOf(j)));
        sbA0k.append(" ");
        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("totalBytesToDownload: %d", Long.valueOf(j2)));
        sbA0k.append(" ");
        C60372oZ.A01(c60372oZ, sbA0k);
    }

    public void A0O(List list, int i) {
        if (this instanceof C2p8) {
            C06F c06fA0E = C18O.A0E(((C2p8) this).A00, "AppModules::GoogleModuleRequests");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c06fA0E.A0C(AnonymousClass001.A0h(it), true);
            }
            c06fA0E.A0D();
            return;
        }
        if (this instanceof C60712p7) {
            C60712p7 c60712p7 = (C60712p7) this;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60712p7.A01;
            int i2 = c60712p7.A00;
            lightweightQuickPerformanceLogger.markerPoint(i2, i, "request_sent_to_google");
            lightweightQuickPerformanceLogger.markerAnnotate(i2, i, "modules", C18N.A1b(list, 0));
            return;
        }
        if (this instanceof C60372oZ) {
            A05((C60372oZ) this, "onSendRequestToGooglePlayStart", i);
        } else if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0O(list, i);
            }
        }
    }

    public void A0P(Set set) {
        if (this instanceof C2p8) {
            C06F c06fA0E = C18O.A0E(((C2p8) this).A00, "AppModules::GoogleModuleRequests");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                c06fA0E.A07(AnonymousClass001.A0h(it));
            }
            c06fA0E.A0D();
            return;
        }
        if (this instanceof C60722p9) {
            Iterator itA04 = A04(this);
            while (itA04.hasNext()) {
                A03(itA04).A0P(set);
            }
        }
    }
}
