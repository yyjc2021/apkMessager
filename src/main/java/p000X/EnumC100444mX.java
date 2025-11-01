package p000X;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC100444mX implements InterfaceC161657hT {
    public static final Set A00;
    public static final /* synthetic */ EnumC100444mX[] A01;
    public static final EnumC100444mX A02;

    static {
        EnumC100444mX enumC100444mX = new EnumC100444mX();
        A02 = enumC100444mX;
        A01 = new EnumC100444mX[]{enumC100444mX};
        A00 = new CopyOnWriteArraySet();
    }

    public static EnumC100444mX valueOf(String name) {
        return (EnumC100444mX) Enum.valueOf(EnumC100444mX.class, name);
    }

    public static EnumC100444mX[] values() {
        return (EnumC100444mX[]) A01.clone();
    }
}
