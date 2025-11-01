package p000X;

import android.content.SharedPreferences;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.log.LogSink;
import java.util.Map;

/* renamed from: X.5iX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118735iX extends LogSink {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public String A03;

    @Override // com.facebook.papaya.log.LogSink
    public void event(long j, long j2, long j3, int i, Map map, String str) {
    }

    @Override // com.facebook.papaya.log.LogSink
    public void log(long j, long j2, long j3, int i, String str, int i2, String str2) {
        String str3;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "papaya_client");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("message", str2);
            c62112rgA0A.A7f("precise_time_str", String.valueOf(j2));
            C118655iP c118655iP = (C118655iP) this.A02.get();
            synchronized (c118655iP) {
                str3 = c118655iP.A01;
                if (str3 == null) {
                    SharedPreferences sharedPreferences = c118655iP.A00;
                    C28061Ce c28061Ce = C118655iP.A03;
                    String string = sharedPreferences.getString(c28061Ce.A01(), null);
                    c118655iP.A01 = string;
                    if (string == null) {
                        c118655iP.A01 = C18O.A0e();
                        sharedPreferences.edit().putString(c28061Ce.A01(), c118655iP.A01).commit();
                    }
                    str3 = c118655iP.A01;
                }
            }
            c62112rgA0A.A7f("client_id", str3);
            c62112rgA0A.A7f(AbstractC50862Ofx.A00(6), ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36879840494552037L));
            c62112rgA0A.A7f("population_name", this.A03);
            c62112rgA0A.A6X("level", C18N.A0l(i));
            c62112rgA0A.Beo();
        }
    }
}
