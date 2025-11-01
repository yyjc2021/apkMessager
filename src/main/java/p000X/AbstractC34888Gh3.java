package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadResult;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gh3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34888Gh3 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AbstractMarkThreadMethod";
    public Integer A00;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        long j;
        StringBuilder sbA0k;
        String str;
        MarkThreadFields markThreadFields = (MarkThreadFields) obj;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r("name", C3KF.A00(this.A00));
        c2l6A0v.A0s("state", markThreadFields.A07);
        long j2 = markThreadFields.A04;
        if (j2 != -1) {
            c2l6A0v.A0r("watermark_timestamp", String.valueOf(j2));
        }
        c2l6A0v.A0r("attempt_id", String.valueOf(markThreadFields.A00));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair(FalcoACSProvider.TAG, c2l6A0v.toString()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        ThreadKey threadKey = markThreadFields.A06;
        if (ThreadKey.A0q(threadKey)) {
            j = threadKey.A02;
            sbA0k = AnonymousClass001.A0k();
            str = "ct_";
        } else {
            j = threadKey.A04;
            sbA0k = AnonymousClass001.A0k();
            str = "gt_";
        }
        sbA0k.append(str);
        sbA0k.append(j);
        return new C864740u(C0RG.A00, "markThread", "POST", sbA0k.toString(), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        ThreadKey threadKey = ((MarkThreadFields) obj).A06;
        MarkThreadResult markThreadResult = new MarkThreadResult();
        markThreadResult.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return markThreadResult;
    }
}
