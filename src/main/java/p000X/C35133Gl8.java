package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Gl8 */
/* loaded from: classes7.dex */
public final class C35133Gl8 implements InterfaceC36347HOy {
    public final /* synthetic */ C35131Gl6 A00;

    public C35133Gl8(C35131Gl6 c35131Gl6) {
        this.A00 = c35131Gl6;
    }

    @Override // p000X.InterfaceC36347HOy
    public C64352vo ALi(String str, long j) {
        C64352vo c64352voA00 = C64352vo.A00(47);
        c64352voA00.A08("group_id", String.valueOf(j));
        c64352voA00.A08("name_filter", str);
        c64352voA00.A06("use_group_member_profiles", C18N.A0g());
        return c64352voA00;
    }

    @Override // p000X.InterfaceC36347HOy
    public /* bridge */ /* synthetic */ ImmutableList BMW(Object obj) {
        HT4 ht4A0J;
        ImmutableList immutableListA0a;
        HT4 ht4 = (HT4) obj;
        ImmutableList.Builder builderA0i = ECI.A0i(ht4);
        HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, -1096463820, 191383248);
        if (ht4A0J2 == null || ((ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, -47747331, 1947561804)) == null && ht4A0J2.A0L(1776946735, C58462jc.class, -986461305) == null)) {
            C273418w.A06(this.A00.A01).DBI("GroupAssociatedObjectAudienceFetcher", "Create chat audience fetcher white listed audience and group member profiles returned null from server.");
        } else if ((ht4A0J != null || (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, 1776946735, -986461305)) != null) && (immutableListA0a = ht4A0J.A0a(567424580, EL3.class)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA0a);
            while (c4ggA0e.hasNext()) {
                builderA0i.add((Object) EL7.A02((EL3) c4ggA0e.next()));
            }
        }
        return C1C4.A01(builderA0i);
    }
}
