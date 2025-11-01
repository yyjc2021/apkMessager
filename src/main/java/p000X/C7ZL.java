package p000X;

import android.text.TextUtils;
import com.facebook.proxygen.LigerHttpResponseHandler;
import java.util.Map;
import java.util.Random;

/* renamed from: X.7ZL, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7ZL {
    public final Random A00 = new Random();

    public int A00(String str) {
        if (!(this instanceof C117135et)) {
            return 1;
        }
        C117135et c117135et = (C117135et) this;
        int i = c117135et.A00;
        if (TextUtils.isEmpty(str) || LigerHttpResponseHandler.DEFAULT_REASON.equals(str)) {
            str = "MISSING_ENDPOINT_KEY";
        }
        Map map = c117135et.A02;
        return map.containsKey(str) ? AnonymousClass001.A01(map.get(str)) : i;
    }
}
