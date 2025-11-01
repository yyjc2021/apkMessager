package com.facebook.realtime.requeststream;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.realtime.requeststream.builder.dgw.StreamGroupDecider;
import p000X.C0M4;
import p000X.C1CO;
import p000X.C49082Ek;
import p000X.C49182Eu;
import p000X.C49202Ew;
import p000X.InterfaceC162097iB;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public class StreamGroupSelector implements StreamGroupDecider {
    public FbUserSession A00;
    public C0M4 A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00cd, code lost:
    
        if (p000X.C18N.A1X(r1, r3) != false) goto L45;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.realtime.requeststream.builder.dgw.StreamGroupDecider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StreamGroupDecider.StreamGroupDecision getStreamGroupDecision(final String str) {
        String string;
        long j;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (!mobileConfigUnsafeContext.Ac4(36313132448619311L)) {
            if (mobileConfigUnsafeContext.Ac4(36314944920429751L)) {
                C49082Ek c49082Ek = (C49082Ek) this.A01.get();
                C49182Eu c49182EuA00 = C49202Ew.A00(C49082Ek.A00(c49082Ek.A00.A00(36877894873776981L), new InterfaceC162097iB() { // from class: X.3Pf
                    @Override // p000X.InterfaceC162097iB
                    public C49182Eu AgY(String str2) {
                        if ("method".equals(str2)) {
                            return new C49182Eu(str);
                        }
                        return null;
                    }
                }, c49082Ek), "group");
                string = c49182EuA00 != null ? c49182EuA00.toString() : "";
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                switch (string.hashCode()) {
                    case -1237460590:
                        if (string.equals("group1")) {
                            j = 36314944920495288L;
                            break;
                        }
                        break;
                    case -1237460589:
                        if (string.equals("group2")) {
                            j = 36314944920560825L;
                            break;
                        }
                        break;
                    case -1237460588:
                        if (string.equals("group3")) {
                            j = 36314944920626362L;
                            break;
                        }
                        break;
                    case -1237460587:
                        if (string.equals("group4")) {
                            j = 36314944920691899L;
                            break;
                        }
                        break;
                    case -1237460586:
                        if (string.equals("group5")) {
                            j = 36314944920757436L;
                            break;
                        }
                        break;
                    case -1237460585:
                        if (string.equals("group6")) {
                            j = 36314944920822973L;
                            break;
                        }
                        break;
                    case -1237460584:
                        if (string.equals("group7")) {
                            j = 36314944920888510L;
                            break;
                        }
                        break;
                }
            }
            return new StreamGroupDecider.StreamGroupDecision();
        }
        string = "all";
        return new StreamGroupDecider.StreamGroupDecision(string);
    }
}
