package p000X;

import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E2c, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29935E2c extends C0RQ implements Function1 {
    public static final C29935E2c A00 = new C29935E2c();

    public C29935E2c() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e == null || C18N.A04(ecsA0e) < 1) {
            return null;
        }
        Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 2);
        String strA0p = AbstractC22357AkI.A0p(ecsA0e, 0);
        if (nullableLong == null || strA0p == null) {
            return null;
        }
        long jLongValue = nullableLong.longValue();
        CommunityCategory communityCategory = new CommunityCategory();
        communityCategory.A00 = jLongValue;
        communityCategory.A01 = strA0p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityCategory;
    }
}
