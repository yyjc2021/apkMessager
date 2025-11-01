package p000X;

import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E2d, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29936E2d extends C0RQ implements Function1 {
    public static final C29936E2d A00 = new C29936E2d();

    public C29936E2d() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ImmutableList immutableListBuild;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                String strA0o = AbstractC22357AkI.A0o(ecsA0e, iA03);
                if (strA0o != null) {
                    long jA0A = AbstractC22358AkJ.A0A(ecsA0e, iA03);
                    CommunityCategory communityCategory = new CommunityCategory();
                    communityCategory.A00 = jA0A;
                    communityCategory.A01 = strA0o;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) communityCategory);
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
