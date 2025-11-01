package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29694Dwn extends C0RQ implements Function1 {

    /* renamed from: $c */
    public final /* synthetic */ C137236bs f1524$c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29694Dwn(C137236bs c137236bs) {
        super(1);
        this.f1524$c = c137236bs;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        List list;
        C23959BSw c23959BSw = (C23959BSw) obj;
        C24750yX.A0G(c23959BSw, 0);
        String str2 = c23959BSw.A05;
        if (str2 == null || str2.length() == 0 || (str = c23959BSw.A03) == null || str.length() == 0 || (list = (List) c23959BSw.A00) == null || list.isEmpty()) {
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC93744aC.A0a(66216)).ACl("ScamSafetySeeDetailsHandlerPlugin", 193530301);
            interfaceC09250JqACl.CxF(new Throwable("Server safety cache results missing recommendations, header or subheading"));
            interfaceC09250JqACl.report();
        } else {
            Context context = this.f1524$c.A00;
            HXU.A00(context);
            Cf3.A00(context, c23959BSw);
        }
        return C0Es.A00;
    }
}
