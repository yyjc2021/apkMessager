package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMJ implements InterfaceC163237k7 {
    public static final AMJ A00 = new AMJ();

    private final boolean A00(ImmutableList.Builder builder, ImmutableList.Builder builder2, List list, boolean z) {
        if (list.size() < 2) {
            builder2.addAll(list);
            return false;
        }
        ImmutableList immutableListBuild = builder.build();
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) AbstractC12100Xa.A0U(list);
        String strA0Z = AbstractC10760Rg.A0Z("collapsedAdmin:", abstractC187088rA.A08);
        C22481AmL c22481AmL = new C22481AmL(strA0Z, immutableListBuild, 40);
        ImmutableList.Builder builder3 = ImmutableList.builder();
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 >= 0) {
            while (true) {
                int i = iA05 - 1;
                builder3.add(c22481AmL.invoke(AbstractC12100Xa.A0R(list, iA05)));
                if (i < 0) {
                    break;
                }
                iA05 = i;
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder3);
        C7M5 c7m5 = new C7M5(abstractC187088rA);
        ((C7MB) c7m5).A00 = C18N.A0c();
        c7m5.A03(strA0Z);
        c7m5.A06(immutableListA01);
        ((C7MB) c7m5).A00 = immutableListA01;
        if (z) {
            c7m5.A01(AM7.A00, AMC.A00);
        }
        builder2.add((Object) c7m5.A00());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @Override // p000X.InterfaceC163237k7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Ciy(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (immutableList.size() >= 2) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            boolean z = false;
            while (c4ggA0e.hasNext()) {
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c4ggA0e.next();
                if (interfaceC164647mX instanceof C130856Dp) {
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                    if (abstractC187088rA.B09(C6A8.A00) == null) {
                        arrayListA0t.add(interfaceC164647mX);
                        builder.add(abstractC187088rA.A08);
                    }
                }
                C24750yX.A0F(builder);
                C24750yX.A0F(builder2);
                boolean zA00 = A00(builder, builder2, arrayListA0t, !z);
                if (!z) {
                    z = zA00;
                    builder2.add((Object) interfaceC164647mX);
                    arrayListA0t.clear();
                    builder = ImmutableList.builder();
                }
            }
            C24750yX.A0F(builder);
            C24750yX.A0F(builder2);
            boolean zA002 = A00(builder, builder2, arrayListA0t, !z);
            if (z || zA002) {
                return C1C4.A01(builder2);
            }
        }
        return immutableList;
    }
}
