package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KnS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43918KnS extends C0RQ implements Function1 {
    public static final C43918KnS A00 = new C43918KnS();

    public C43918KnS() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C0BU c0bu = (C0BU) obj;
        StringBuilder sbA13 = ECI.A13(c0bu);
        AbstractC40180J3u abstractC40180J3u = (AbstractC40180J3u) c0bu.A01;
        AbstractC36440HSv.A1D(sbA13, abstractC40180J3u.A00);
        sbA13.append(abstractC40180J3u.A01);
        return sbA13.toString();
    }
}
