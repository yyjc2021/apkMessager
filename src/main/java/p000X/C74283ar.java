package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3ar */
/* loaded from: classes2.dex */
public final class C74283ar implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f333$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C74283ar(Object obj, Object obj2, int i) {
        this.f333$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f333$t) {
            case 0:
                return ((C1GB) this.A00).m502lambda$measure$0$comfacebooklithoComponent((C41681s6) this.A01, (Map) obj);
            case 1:
                Object obj2 = this.A00;
                AbstractC874845h abstractC874845h = (AbstractC874845h) this.A01;
                Map map = (Map) obj;
                map.put("id", C18O.A0Y(obj2));
                map.put("name", abstractC874845h != null ? abstractC874845h.A0D : StrictModeDI.empty);
                map.put("async", C18N.A0g());
                break;
            default:
                C44101wk c44101wk = (C44101wk) this.A00;
                AbstractC874845h abstractC874845h2 = (AbstractC874845h) this.A01;
                Map map2 = (Map) obj;
                C44481xR c44481xR = c44101wk.A02;
                C18N.A1N("id", map2, c44481xR != null ? c44481xR.hashCode() : -1);
                map2.put("name", abstractC874845h2.A0D);
                break;
        }
        return C0Es.A00;
    }
}
