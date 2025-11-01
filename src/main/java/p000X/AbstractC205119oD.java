package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.9oD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC205119oD {
    public static final ImmutableList A00;
    public static final ImmutableMap A01;
    public static final ImmutableMap A02;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put(C9YF.A02, ImmutableList.m412of((Object) "WEBP", (Object) "GIF"));
        builder.put(C9YF.A04, ImmutableList.m411of((Object) "MP4"));
        builder.put(C9YF.A03, ImmutableList.m414of((Object) "JPG", (Object) "PNG", (Object) "WEBP", (Object) "GIF"));
        A01 = builder.build();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
        builder2.put("GIF", EnumC118355hZ.A02);
        builder2.put("JPG", EnumC118355hZ.A03);
        builder2.put("PNG", EnumC118355hZ.A05);
        builder2.put("MP4", EnumC118355hZ.A04);
        builder2.put("WEBM", EnumC118355hZ.A07);
        builder2.put("WEBP", EnumC118355hZ.A08);
        builder2.put("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", EnumC118355hZ.A06);
        A02 = AbstractC93744aC.A0R(builder2);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) "JPG", (Object) "PNG");
        C24750yX.A0C(immutableListM412of);
        A00 = immutableListM412of;
    }
}
