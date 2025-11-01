package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2fH */
/* loaded from: classes2.dex */
public final class C56292fH implements InterfaceC876346d {
    public long A00;
    public String A01;
    public String A02;
    public final InterfaceC17960lN A03;
    public final C273418w A04;
    public final Queue A05;
    public final FbUserSession A06;
    public final C0NH A07;
    public final InterfaceC90164Io A08;
    public final boolean A09;

    public C56292fH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A04 = C273318u.A00(67523);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A03 = interfaceC17960lN;
        this.A07 = c0nh;
        this.A05 = new ConcurrentLinkedQueue();
        this.A02 = "not inspected";
        this.A00 = interfaceC17960lN.now();
        this.A08 = interfaceC90164IoA08;
        this.A09 = !((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(2342153590448194178L);
    }

    public static final JSONObject A00(C56292fH c56292fH, int i) throws JSONException {
        JSONObject jSONObjectPut;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(c56292fH.A05);
        Collections.reverse(arrayListA0t);
        Iterator itA0z = C18N.A0z(arrayListA0t);
        int i2 = 1;
        while (itA0z.hasNext()) {
            C81213ps c81213ps = (C81213ps) itA0z.next();
            if (i2 > i) {
                break;
            }
            String strValueOf = String.valueOf(i2);
            if (c81213ps == null) {
                jSONObjectPut = null;
            } else {
                EnumC81203pr enumC81203pr = c81213ps.A02;
                JSONObject jSONObjectPut2 = AnonymousClass001.A15().put("recordTime", c81213ps.A00).put("category", enumC81203pr != null ? enumC81203pr.toString() : "not inspected").put(Property.SYMBOL_Z_ORDER_SOURCE, c81213ps.A04).put("dest", c81213ps.A05).put("operation", c81213ps.A03);
                String str = c81213ps.A06;
                if (str == null) {
                    str = "";
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("threadKey", str);
                long j = c81213ps.A01;
                jSONObjectPut = jSONObjectPut3.put("timeSpent", StringFormatUtil.formatStrLocaleSafe("%d s %d ms", Long.valueOf(j / 1000), Long.valueOf(j % 1000)));
            }
            jSONObjectA15.put(strValueOf, jSONObjectPut);
            i2++;
        }
        return jSONObjectA15;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str, String str2, String str3, String str4, String str5) {
        String str6 = str2;
        String str7 = str5;
        C24750yX.A0G(str3, 2);
        if (str.equals(str6)) {
            return;
        }
        this.A04.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317410232709621L) && str3.equals("tap_conversation_thread")) {
            if (str5 != null) {
                if (Long.parseLong(str7) <= 0) {
                    str7 = str4;
                }
                this.A01 = str7;
            }
        }
        if (str6.equals("orca_neue_main") && !C24750yX.areEqual(this.A02, "not inspected")) {
            str6 = this.A02;
        }
        if (!C24750yX.areEqual(str6, "not inspected") && !C24750yX.areEqual(str6, "orca_neue_main")) {
            this.A02 = str6;
        }
        EnumC81203pr enumC81203pr = (EnumC81203pr) EnumC81203pr.A00.get(str6);
        long jNow = this.A03.now();
        long j = jNow - this.A00;
        this.A00 = jNow;
        C81213ps c81213ps = new C81213ps(enumC81203pr, str, str6, str3, str4, jNow, j);
        Queue queue = this.A05;
        queue.add(c81213ps);
        if (queue.size() > 50) {
            queue.poll();
        }
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0G(file, 1);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            try {
                printWriter.write(A00(this, 50).toString());
                printWriter.flush();
                printWriter.close();
                fileOutputStream.close();
                return LVP.A00;
            } finally {
            }
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "recent_navigation_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return this.A09;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "RecentNavigationTracker";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
