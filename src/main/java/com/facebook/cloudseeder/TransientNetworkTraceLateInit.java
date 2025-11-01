package com.facebook.cloudseeder;

import android.os.Process;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AnonymousClass055;
import p000X.C00z;
import p000X.C06S;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18Q;
import p000X.C1GT;
import p000X.C271818c;
import p000X.C31131Rh;
import p000X.C4FV;
import p000X.C4I6;
import p000X.C57292Ske;
import p000X.C58536TMg;
import p000X.InterfaceC09780Mr;
import p000X.SAD;
import p000X.SAE;

/* loaded from: classes2.dex */
public final class TransientNetworkTraceLateInit extends C4I6 {
    public final C0M4 A00 = new C271818c(16494);
    public final AtomicReference A02 = new AtomicReference();
    public final AtomicReference A01 = new AtomicReference(AnonymousClass055.A03);

    public static long A00(InterfaceC09780Mr interfaceC09780Mr) {
        return (interfaceC09780Mr.BLs() << 16) & QplEventsProvider.UNIQUE_ID_MASK;
    }

    private C31131Rh A01() {
        C4FV c4fv;
        AtomicReference atomicReference = this.A02;
        C00z c00zA00 = C00z.A00();
        synchronized (c00zA00) {
            c4fv = c00zA00.A00;
        }
        C1GT.A00(atomicReference, null, c4fv);
        return (C31131Rh) atomicReference.get();
    }

    public static void A02(C57292Ske c57292Ske, InterfaceC09780Mr interfaceC09780Mr, Integer num, long j) {
        c57292Ske.A01(new C58536TMg(num, Integer.valueOf(Process.myTid()), Integer.valueOf(interfaceC09780Mr.BLs()), Integer.valueOf(interfaceC09780Mr.getMarkerId()), Integer.valueOf(interfaceC09780Mr.AvJ()), Long.valueOf(interfaceC09780Mr.AvW()), Long.valueOf(j), null, null, null));
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return (AnonymousClass055) this.A01.get();
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "cloudseeder";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkEvent(InterfaceC09780Mr interfaceC09780Mr) {
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            SAE sae = C31131Rh.A00(c31131RhA01).A05;
            if (sae.A0H.isEmpty()) {
                return;
            }
            C57292Ske c57292Ske = sae.A02.A07;
            c57292Ske.A01(new C58536TMg(C0RG.A00, Integer.valueOf(Process.myTid()), C18Q.A0F(interfaceC09780Mr), Integer.valueOf(interfaceC09780Mr.getMarkerId()), null, Long.valueOf(interfaceC09780Mr.B10()), Long.valueOf(((interfaceC09780Mr.Amt() << 60) & QplEventsProvider.EVENT_LEVEL_MASK) | ((interfaceC09780Mr.BLs() << 16) & QplEventsProvider.UNIQUE_ID_MASK)), null, null, null));
            Integer num = C0RG.A01;
            c57292Ske.A01(new C58536TMg(num, Integer.valueOf(Process.myTid()), C18Q.A0F(interfaceC09780Mr), Integer.valueOf(interfaceC09780Mr.getMarkerId()), null, Long.valueOf(interfaceC09780Mr.B10()), Long.valueOf((interfaceC09780Mr.BLs() << 16) & QplEventsProvider.UNIQUE_ID_MASK), null, "type", interfaceC09780Mr.BGr()));
            List listAnV = interfaceC09780Mr.AnV();
            int i = 0;
            while (i < listAnV.size()) {
                int i2 = i + 1;
                String str = (String) listAnV.get(i);
                i = i2 + 1;
                c57292Ske.A01(new C58536TMg(num, Integer.valueOf(Process.myTid()), C18Q.A0F(interfaceC09780Mr), Integer.valueOf(interfaceC09780Mr.getMarkerId()), null, Long.valueOf(interfaceC09780Mr.B10()), Long.valueOf((interfaceC09780Mr.BLs() << 16) & QplEventsProvider.UNIQUE_ID_MASK), null, str, (String) listAnV.get(i2)));
            }
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr) {
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            String strAvM = interfaceC09780Mr.AvM();
            String strAvN = interfaceC09780Mr.AvN();
            SAE sae = C31131Rh.A00(c31131RhA01).A05;
            if (sae.A0H.isEmpty() || strAvM == null || strAvN == null) {
                return;
            }
            int length = strAvM.length();
            int length2 = strAvN.length();
            if (length == 0 || length2 == 0 || length + length2 > 256) {
                return;
            }
            sae.A02.A07.A01(new C58536TMg(C0RG.A01, Integer.valueOf(Process.myTid()), C18Q.A0F(interfaceC09780Mr), Integer.valueOf(interfaceC09780Mr.getMarkerId()), Integer.valueOf(interfaceC09780Mr.AvJ()), Long.valueOf(interfaceC09780Mr.AvW()), Long.valueOf(A00(interfaceC09780Mr) | interfaceC09780Mr.AvJ() | QplEventsProvider.SUSPECT_TIMESTAMP_FLAG), null, strAvM, strAvN));
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            SAE sae = C31131Rh.A00(c31131RhA01).A05;
            if (sae.A0H.isEmpty()) {
                return;
            }
            long jA00 = A00(interfaceC09780Mr) | interfaceC09780Mr.AvJ();
            if (!interfaceC09780Mr.BcP()) {
                jA00 |= QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
            }
            A02(sae.A02.A07, interfaceC09780Mr, C0RG.A0Y, jA00);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerPoint(InterfaceC09780Mr interfaceC09780Mr, String str, C06S c06s, long j, long j2, boolean z, int i) {
        String str2;
        String string;
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            SAE sae = ((SAD) c31131RhA01.A01.get()).A05;
            if (sae.A0H.isEmpty()) {
                return;
            }
            if (!z) {
                j = 0;
            }
            if (c06s != null) {
                string = c06s.toString();
                str2 = "QPL::data";
            } else {
                str2 = null;
                string = null;
            }
            sae.A02.A07.A01(new C58536TMg(C0RG.A0u, Integer.valueOf(Process.myTid()), C18Q.A0F(interfaceC09780Mr), Integer.valueOf(interfaceC09780Mr.getMarkerId()), Integer.valueOf(interfaceC09780Mr.AvJ()), Long.valueOf(j), Long.valueOf(A00(interfaceC09780Mr) | ((i << 60) & QplEventsProvider.EVENT_LEVEL_MASK)), str, str2, string));
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            C31131Rh.A00(c31131RhA01).A05.A07(interfaceC09780Mr);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            C31131Rh.A00(c31131RhA01).A05.A07(interfaceC09780Mr);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C31131Rh c31131RhA01 = A01();
        if (c31131RhA01 != null) {
            SAE sae = C31131Rh.A00(c31131RhA01).A05;
            if (sae.A0H.isEmpty()) {
                return;
            }
            long jA00 = A00(interfaceC09780Mr) | interfaceC09780Mr.AvJ();
            if (!interfaceC09780Mr.BcP()) {
                jA00 |= QplEventsProvider.SUSPECT_TIMESTAMP_FLAG;
            }
            String strA01 = SAE.A01(interfaceC09780Mr);
            if (!strA01.isEmpty()) {
                sae.A02.A07.A01(new C58536TMg(C0RG.A15, Integer.valueOf(Process.myTid()), C18Q.A0F(interfaceC09780Mr), Integer.valueOf(interfaceC09780Mr.getMarkerId()), null, Long.valueOf(interfaceC09780Mr.B10()), Long.valueOf(jA00), null, "TAGS", strA01));
            }
            A02(sae.A02.A07, interfaceC09780Mr, C0RG.A0N, jA00);
        }
    }
}
