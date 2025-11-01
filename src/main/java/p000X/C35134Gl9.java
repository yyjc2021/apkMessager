package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Gl9 */
/* loaded from: classes7.dex */
public final class C35134Gl9 implements InterfaceC36347HOy {
    public final /* synthetic */ C35132Gl7 A00;

    public C35134Gl9(C35132Gl7 c35132Gl7) {
        this.A00 = c35132Gl7;
    }

    @Override // p000X.InterfaceC36347HOy
    public C64352vo ALi(String str, long j) {
        C64352vo c64352voA00 = C64352vo.A00(48);
        c64352voA00.A08("thread_id", String.valueOf(j));
        c64352voA00.A08("name_filter", str);
        return c64352voA00;
    }

    @Override // p000X.InterfaceC36347HOy
    public /* bridge */ /* synthetic */ ImmutableList BMW(Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1026442562, 593411375);
        if (ht4A0J2 == null || (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, -413756418, -1287769885)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0m = ECI.A0m(ht4A0J.A0a(567424580, EL3.class));
            while (c4ggA0m.hasNext()) {
                builder.add((Object) EL7.A02((EL3) c4ggA0m.next()));
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
