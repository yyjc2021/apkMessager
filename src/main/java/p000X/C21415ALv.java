package p000X;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ALv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21415ALv implements C68G {
    public final InterfaceC163117jv A00;
    public final InterfaceC21907AcR A01;
    public final Integer A02;

    public C21415ALv(InterfaceC163117jv interfaceC163117jv) {
        C24750yX.A0G(interfaceC163117jv, 1);
        this.A00 = interfaceC163117jv;
        this.A01 = C6EO.A00;
        this.A02 = 139;
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return this.A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C24750yX.A0G(interfaceC165077nI, 1);
        ECS ecs = (ECS) this.A00.AWM(interfaceC165077nI, i);
        ImmutableList.Builder builder = ImmutableList.builder();
        long j = 0;
        boolean z = false;
        if (ecs != null) {
            int iA04 = C18N.A04(ecs);
            boolean z2 = false;
            for (int i2 = 0; i2 < iA04; i2++) {
                String string = ecs.mResultSet.getString(i2, 4);
                if (string != null && string.length() > 0) {
                    boolean z3 = ecs.mResultSet.getBoolean(i2, 3);
                    long j2 = ecs.mResultSet.getLong(i2, 1);
                    builder.add((Object) new MessageReactionCount(string, null, ecs.mResultSet.getString(i2, 5), (int) j2, ecs.mResultSet.getLong(i2, 2), z3));
                    j += j2;
                    if (z3) {
                        z2 = true;
                    }
                }
            }
            z = z2;
        }
        ImmutableList.m410of();
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild != null) {
            return new MessageReactionsCount(immutableListBuild, j, z);
        }
        C2N6.A07(immutableListBuild, "reactions");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return this.A02;
    }
}
