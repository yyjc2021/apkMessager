package p000X;

import java.util.List;

/* renamed from: X.KWr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43069KWr implements Runnable {
    public static final String __redex_internal_original_name = "NativeTemplatesTabbedFragment$OnPageChangeListener$1";
    public final /* synthetic */ K37 A00;
    public final /* synthetic */ C37766Hx6 A01;
    public final /* synthetic */ List A02;

    public RunnableC43069KWr(K37 k37, C37766Hx6 c37766Hx6, List list) {
        this.A00 = k37;
        this.A01 = c37766Hx6;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = 0;
        while (true) {
            List list = this.A02;
            if (i >= list.size()) {
                return;
            }
            C58462jc c58462jc = (C58462jc) list.get(i);
            this.A00.A01[i] = c58462jc.A1A() != null ? c58462jc.A1A().A0t(-135387835) : null;
            i++;
        }
    }
}
