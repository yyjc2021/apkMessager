package p000X;

import com.facebook.messaging.communitymessaging.model.Community;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class HLP extends C0RQ implements Function2 {
    public HLP() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        Community community = (Community) obj;
        String str = community.A0W;
        C24750yX.A0C(str);
        return new BTL((BTF) obj2, str, community.A0a);
    }
}
