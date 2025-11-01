package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DTM implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C4GJ A02;
    public final /* synthetic */ M4APSIAppJob A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ boolean A07;

    public DTM(C273418w c273418w, C4GJ c4gj, M4APSIAppJob m4APSIAppJob, Number number, List list, List list2, int i, boolean z) {
        this.A05 = list;
        this.A00 = i;
        this.A03 = m4APSIAppJob;
        this.A07 = z;
        this.A06 = list2;
        this.A02 = c4gj;
        this.A04 = number;
        this.A01 = c273418w;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004c A[SYNTHETIC] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractMap abstractMap;
        String string;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ECS ecs = (ECS) ((MailboxNullable) obj).value;
        if (ecs != null && (string = ecs.mResultSet.getString(0, 0)) != null) {
            hashSetA0x = new HashSet(C18O.A0w(string, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
        }
        Iterator it = AbstractC12100Xa.A0c(this.A05, this.A00).iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            boolean z = this.A07;
            List list2 = this.A06;
            CYC cyc = (CYC) C273418w.A0D(this.A01);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                if ((obj2 instanceof HashMap) && (abstractMap = (AbstractMap) obj2) != null) {
                    Object obj3 = abstractMap.get("kFTSResultMessageIdKey");
                    String str = (String) abstractMap.get(AbstractC93724aA.A00(88));
                    if (!AbstractC12100Xa.A15(hashSetA0x, obj3)) {
                        if (z) {
                            if (str != null) {
                                C46107LqW c46107LqWA00 = cyc.A00(str);
                                if (c46107LqWA00.A02 && list2.contains(((BRY) c46107LqWA00.A00).A01.code)) {
                                    if (obj3 == null) {
                                        arrayListA0t.add(obj3);
                                    }
                                }
                            }
                        } else if (str != null) {
                            if (obj3 == null) {
                            }
                        }
                    }
                }
            }
            if (!arrayListA0t.isEmpty()) {
                new C101754p6(this.A02).A04(this.A04, arrayListA0t);
            }
        }
    }
}
