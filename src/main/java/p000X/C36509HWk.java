package p000X;

import android.view.View;
import com.facebook.proxygen.LigerHttpResponseHandler;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HWk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36509HWk {
    public static final C36509HWk A07 = new C36509HWk(null, null, null, LigerHttpResponseHandler.DEFAULT_REASON, LigerHttpResponseHandler.DEFAULT_REASON, Collections.emptyList());
    public String A00;
    public boolean A01;
    public final C36509HWk A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final List A06;

    public C36509HWk(C36509HWk c36509HWk, Object obj, Object obj2, String str, String str2, List list) {
        if (obj instanceof View) {
            throw AnonymousClass001.A0L("ViewpointData should not contain a view as model");
        }
        this.A03 = obj;
        this.A04 = obj2;
        this.A05 = str;
        this.A00 = str2;
        this.A02 = c36509HWk;
        this.A01 = false;
        this.A06 = list;
    }

    public C36509HWk(C36509HWk c36509HWk, Object obj, Object obj2, String str, List list) {
        this(c36509HWk, obj, obj2, str, str, list);
    }

    @NeverInline
    public void A00(HUH huh) {
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            ((InterfaceC44383Kvl) it.next()).ASW(this, huh);
        }
        if (huh.A03(this) == C0RG.A00) {
            this.A01 = true;
        }
    }
}
