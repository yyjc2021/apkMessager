package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6F3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6F3 {
    public Integer A00;
    public String A02;
    public String A03;
    public boolean A05;
    public final List A06 = new ArrayList();
    public Integer A01 = 0;
    public boolean A04 = true;

    @NeverInline
    public C6F3() {
    }

    public void A00(String str) {
        if (str != null) {
            this.A06.add(str);
        }
    }
}
