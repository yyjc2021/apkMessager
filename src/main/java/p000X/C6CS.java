package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.6CS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CS {
    public static final /* synthetic */ C6CS A00 = new C6CS();

    public static final ImmutableList A00(InterfaceC22285Aj5 interfaceC22285Aj5) {
        C130386Bn c130386Bn = (C130386Bn) interfaceC22285Aj5;
        C5W0 c5w0 = c130386Bn.A09;
        if (c5w0 == null) {
            return c130386Bn.A0C;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) c5w0);
        builder.addAll(c130386Bn.A0C);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0F(immutableListBuild);
        return immutableListBuild;
    }
}
