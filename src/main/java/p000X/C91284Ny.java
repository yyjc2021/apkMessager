package p000X;

import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91284Ny extends C0RQ implements Function1 {
    public final /* synthetic */ Function1 $callback;
    public final /* synthetic */ boolean $includeOpenPersistentMenuInCallback = false;
    public final /* synthetic */ String $pageId;
    public final /* synthetic */ C866941r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C91284Ny(C866941r c866941r, String str, Function1 function1) {
        super(1);
        this.this$0 = c866941r;
        this.$pageId = str;
        this.$callback = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        this.this$0.A03.put(this.$pageId, list);
        boolean z = this.$includeOpenPersistentMenuInCallback;
        Function1 function1 = this.$callback;
        if (z) {
            function1.invoke(list);
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                if (!((AiPageCustomCommand) obj2).A06) {
                    arrayListA0t.add(obj2);
                }
            }
            function1.invoke(arrayListA0t);
        }
        return C0Es.A00;
    }
}
