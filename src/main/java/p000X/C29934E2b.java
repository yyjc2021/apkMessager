package p000X;

import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E2b, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29934E2b extends C0RQ implements Function1 {
    public static final C29934E2b A00 = new C29934E2b();

    public C29934E2b() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0o;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e == null || C18N.A04(ecsA0e) < 1 || (strA0o = AbstractC22357AkI.A0o(ecsA0e, 0)) == null) {
            return null;
        }
        long jA07 = AbstractC22353AkE.A07(ecsA0e, 0, 1);
        CommunityCategory communityCategory = new CommunityCategory();
        communityCategory.A00 = jA07;
        communityCategory.A01 = strA0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityCategory;
    }
}
