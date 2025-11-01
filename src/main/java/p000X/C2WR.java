package p000X;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import libraries.fxcache.model.FxClientCacheDataSource$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable
/* renamed from: X.2WR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2WR {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C2WR[] A02;
    public static final C2WR A03;
    public static final C2WR A04;
    public static final C2WR A05;
    public static final C2WR A06;
    public static final C2WR A07;
    public static final C2WR A08;
    public static final C2WR A09;
    public static final C2WR A0A;
    public static final C2WR A0B;
    public static final C2WR A0C;
    public static final C2WR A0D;
    public static final FxClientCacheDataSource$Companion Companion;

    static {
        C2WR c2wr = new C2WR("UNSET", 0);
        A0D = c2wr;
        C2WR c2wr2 = new C2WR("GRAPHQL", 1);
        A04 = c2wr2;
        C2WR c2wr3 = new C2WR("GRAPHQL_FROM_DISK", 2);
        A05 = c2wr3;
        C2WR c2wr4 = new C2WR("MSYS", 3);
        A08 = c2wr4;
        C2WR c2wr5 = new C2WR("MSYS_FROM_DISK", 4);
        A09 = c2wr5;
        C2WR c2wr6 = new C2WR("SWITCHER_GRAPHQL", 5);
        A0B = c2wr6;
        C2WR c2wr7 = new C2WR("SWITCHER_GRAPHQL_FROM_DISK", 6);
        A0C = c2wr7;
        C2WR c2wr8 = new C2WR("BLOKS_ACTION", 7);
        A03 = c2wr8;
        C2WR c2wr9 = new C2WR("NATIVE_TEMPLATE_ACTION", 8);
        A0A = c2wr9;
        C2WR c2wr10 = new C2WR("GRAPHQL_SERVICE_CACHE", 9);
        A06 = c2wr10;
        C2WR c2wr11 = new C2WR("GRAPHQL_SERVICE_CACHE_FROM_DISK", 10);
        A07 = c2wr11;
        C2WR[] c2wrArr = {c2wr, c2wr2, c2wr3, c2wr4, c2wr5, c2wr6, c2wr7, c2wr8, c2wr9, c2wr10, c2wr11};
        A02 = c2wrArr;
        A01 = AbstractC269016z.A00(c2wrArr);
        Companion = new FxClientCacheDataSource$Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C2WU.A00);
    }

    public C2WR(String str, int i) {
    }

    public static C2WR valueOf(String str) {
        return (C2WR) Enum.valueOf(C2WR.class, str);
    }

    public static C2WR[] values() {
        return (C2WR[]) A02.clone();
    }
}
