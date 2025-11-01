package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1Y1 */
/* loaded from: classes2.dex */
public final class C1Y1 {
    public InterfaceC76543fW A00;
    public Integer A01;
    public final Context A02;
    public final C02P A03;

    public C1Y1() {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = (C02P) C272118f.A01(131141);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:51|(2:53|(2:55|60)(6:56|(1:58)|91|62|(1:64)(2:65|(1:67)(2:68|(1:70)(2:71|(1:73)(2:74|(1:76)(2:77|78)))))|84))(1:59)|61|91|62|(0)(0)|84) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0065, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0067, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0068, code lost:
    
        p000X.C18960nH.A0Q("PresenceTransportSelection", r2, "Invalid value of presence transport from QE. Selecting MQTT_SUBSCRIPTION");
        r0 = p000X.C0RG.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0072, code lost:
    
        p000X.C18960nH.A0Q("PresenceTransportSelection", r2, "Invalid value of presence transport from QE. Selecting MQTT_SUBSCRIPTION");
        r0 = p000X.C0RG.A00;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0030 A[Catch: NullPointerException -> 0x0065, IllegalArgumentException -> 0x0067, all -> 0x007f, TryCatch #3 {IllegalArgumentException -> 0x0067, NullPointerException -> 0x0065, blocks: (B:62:0x0028, B:64:0x0030, B:65:0x0033, B:67:0x003b, B:68:0x003e, B:70:0x0046, B:71:0x0049, B:73:0x0051, B:74:0x0054, B:76:0x005c, B:77:0x005f, B:78:0x0064), top: B:91:0x0028, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0033 A[Catch: NullPointerException -> 0x0065, IllegalArgumentException -> 0x0067, all -> 0x007f, TryCatch #3 {IllegalArgumentException -> 0x0067, NullPointerException -> 0x0065, blocks: (B:62:0x0028, B:64:0x0030, B:65:0x0033, B:67:0x003b, B:68:0x003e, B:70:0x0046, B:71:0x0049, B:73:0x0051, B:74:0x0054, B:76:0x005c, B:77:0x005f, B:78:0x0064), top: B:91:0x0028, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Integer A00() {
        Integer num;
        String str;
        num = this.A01;
        if (num == null) {
            Context context = this.A02;
            C24750yX.A0B(context);
            C16390h0 c16390h0A01 = C16320gt.A01(context);
            int iOrdinal = this.A03.ordinal();
            if (iOrdinal == 1) {
                str = c16390h0A01.A2R;
            } else if (iOrdinal != 0) {
                str = c16390h0A01.A2Q;
            } else {
                str = c16390h0A01.A2P;
                if (str != null) {
                }
                if (!str.equals("MQTT_SUBSCRIPTION")) {
                    num = C0RG.A00;
                } else if (str.equals("RS_MQTT")) {
                    num = C0RG.A01;
                } else if (str.equals("RS_DGW")) {
                    num = C0RG.A0C;
                } else if (str.equals("MSYS")) {
                    num = C0RG.A0N;
                } else {
                    if (!str.equals("DGW")) {
                        throw new IllegalArgumentException(str);
                    }
                    num = C0RG.A0Y;
                }
                this.A01 = num;
            }
            C16390h0.A00(str);
            if (!str.equals("MQTT_SUBSCRIPTION")) {
            }
            this.A01 = num;
        }
        return num;
    }
}
