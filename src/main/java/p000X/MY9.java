package p000X;

import android.os.Process;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MY9 {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Throwable A06;
    public Object[] A07;

    public String toString() throws JSONException {
        String strA0x;
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String str = this.A03;
            if (str != null && str.length() != 0) {
                sbA0k.append(str);
                sbA0k.append(": ");
            }
            Object[] objArr = this.A07;
            if (objArr != null) {
                Locale locale = Locale.ROOT;
                String str2 = this.A01;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                strA0x = C18N.A0x(locale, str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            } else {
                strA0x = C18N.A0x(Locale.ROOT, this.A01, Arrays.copyOf(new Object[]{null}, 1));
            }
            sbA0k.append(strA0x);
            AbstractC44814L6t.A1R(sbA0k, "content", jSONObjectA15);
            Throwable th = this.A06;
            if (th != null) {
                jSONObjectA15.put("traces", Log.getStackTraceString(th));
            }
            jSONObjectA15.put("time", this.A00);
            jSONObjectA15.put("thread", this.A05);
            jSONObjectA15.put("process", Process.myPid());
            String string = jSONObjectA15.toString();
            C24750yX.A0F(string);
            return string;
        } catch (Exception e) {
            return C18N.A0x(Locale.ROOT, "Invalid log: %s", AbstractC44811L6q.A1a(e.getMessage(), 1));
        }
    }
}
