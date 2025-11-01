package com.google.common.collect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MapMaker$Dummy {
    public static final /* synthetic */ MapMaker$Dummy[] A00;
    public static final MapMaker$Dummy A01;

    static {
        MapMaker$Dummy mapMaker$Dummy = new MapMaker$Dummy();
        A01 = mapMaker$Dummy;
        A00 = new MapMaker$Dummy[]{mapMaker$Dummy};
    }

    public static MapMaker$Dummy valueOf(String name) {
        return (MapMaker$Dummy) Enum.valueOf(MapMaker$Dummy.class, name);
    }

    public static MapMaker$Dummy[] values() {
        return (MapMaker$Dummy[]) A00.clone();
    }
}
