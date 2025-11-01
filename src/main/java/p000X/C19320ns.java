package p000X;

import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19320ns extends C0RQ implements Function0 {
    public final /* synthetic */ C19280no this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19320ns(C19280no c19280no) {
        super(0);
        this.this$0 = c19280no;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        List list = this.this$0.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(Base64.encodeToString(((C19330nt) it.next()).A01, 11));
        }
        return arrayListA1R;
    }
}
