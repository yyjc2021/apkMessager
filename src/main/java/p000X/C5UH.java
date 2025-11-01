package p000X;

import com.facebook.litho.ComponentTree;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5UH, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5UH implements Function1 {
    public final /* synthetic */ ComponentTree A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public /* synthetic */ C5UH(ComponentTree componentTree, String str, boolean z) {
        this.A00 = componentTree;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComponentTree componentTree = this.A00;
        String str = this.A01;
        boolean z = this.A02;
        Map map = (Map) obj;
        C1GB c1gb = componentTree.A03;
        map.put("root", c1gb != null ? c1gb.getSimpleName() : "");
        map.put("attribution", str);
        map.put("async", Boolean.valueOf(!z));
        map.put("stack", AbstractC82123rU.A00());
        return C0Es.A00;
    }
}
