package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.List;

/* renamed from: X.7u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168377u8 implements InterfaceC22068Af4 {
    public final ImmutableMap A00;
    public final List A01;

    public C168377u8(C1508770g c1508770g) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.putAll(c1508770g.A01);
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        this.A00 = immutableMapBuild;
        List list = c1508770g.A00;
        if (list == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = list;
    }

    public static C168337u4 A00(InterfaceC22069Af5 interfaceC22069Af5, C1508770g c1508770g, List list) {
        C24750yX.A0G(list, 0);
        c1508770g.A00 = list;
        return new C168337u4(new C168377u8(c1508770g), interfaceC22069Af5);
    }

    @Override // p000X.InterfaceC22068Af4
    public Iterable AWJ(InterfaceC22152Agc interfaceC22152Agc) {
        Iterable iterable = (Iterable) this.A00.get(interfaceC22152Agc.B9o());
        return iterable == null ? this.A01 : iterable;
    }
}
