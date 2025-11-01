package p000X;

import android.net.wifi.ScanResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4UK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4UK {
    public int A00;
    public long A01;
    public Boolean A02;
    public Integer A03;
    public String A04;
    public String A05;
    public ScanResult A06;

    public static ArrayList A00(InterfaceC17960lN interfaceC17960lN, C0Js c0Js, List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ScanResult scanResult = (ScanResult) it.next();
            sbA0k.setLength(0);
            String str = scanResult.capabilities;
            if (str != null) {
                sbA0k.append(str);
            }
            CharSequence charSequence = scanResult.operatorFriendlyName;
            if (charSequence != null && charSequence.length() > 0) {
                scanResult.operatorFriendlyName.toString();
            }
            CharSequence charSequence2 = scanResult.venueName;
            if (charSequence2 != null && charSequence2.length() > 0) {
                scanResult.venueName.toString();
            }
            if (scanResult.is80211mcResponder()) {
                sbA0k.append("[MC]");
            }
            long jNow = interfaceC17960lN.now() - (c0Js.now() - (scanResult.timestamp / 1000));
            String str2 = scanResult.BSSID;
            int i = scanResult.level;
            String str3 = scanResult.SSID;
            Integer numValueOf = Integer.valueOf(scanResult.frequency);
            C4UK c4uk = new C4UK();
            c4uk.A01 = jNow;
            c4uk.A04 = str2;
            c4uk.A00 = i;
            c4uk.A05 = str3;
            c4uk.A03 = numValueOf;
            c4uk.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4uk.A06 = scanResult;
            arrayListA0t.add(c4uk);
        }
        return arrayListA0t;
    }
}
