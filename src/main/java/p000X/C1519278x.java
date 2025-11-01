package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.78x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1519278x extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1519278x(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    @NeverInline
    public static AbstractC187648sH A00(Iterator it) {
        AbstractC187648sH abstractC187648sHA02 = new C1519278x(((AbstractC187648sH) it.next()).A00).A02(C7G5.class, "template_data");
        Preconditions.checkNotNull(abstractC187648sHA02);
        C24750yX.A0C(abstractC187648sHA02);
        return abstractC187648sHA02;
    }
}
