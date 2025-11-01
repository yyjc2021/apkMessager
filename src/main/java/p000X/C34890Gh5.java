package p000X;

import android.util.Pair;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Gh5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34890Gh5 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MemoryDumpUploadMethod";
    public long A00;
    public long A01;
    public boolean A02;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        FTr fTr = (FTr) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Pair pair : fTr.A01) {
            arrayListA0t.add(new BasicNameValuePair((String) pair.first, ((CharSequence) pair.second).toString()));
        }
        File file = fTr.A00;
        C864240o c864240o = new C864240o(this.A02 ? new C46049Loc(file, "application/octet-stream", file.getName(), this.A01, this.A00) : new C46048Lob(file, "application/octet-stream", file.getName()), "file");
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "hprofUpload");
        c864640t.A0F = "me/hprof";
        c864640t.A0J = arrayListA0t;
        Integer num = C0RG.A01;
        c864640t.A06 = num;
        c864640t.A0I = ImmutableList.m411of((Object) c864240o);
        c864640t.A07 = num;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return Boolean.valueOf(C0FA.A0L(ECG.A0h(c867842a).A0G("success"), false));
    }
}
